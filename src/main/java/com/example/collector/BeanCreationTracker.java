
package com.example.collector;

import com.example.model.BeanNode;
import com.example.service.BeanGraphRegistry;
import org.springframework.aop.framework.Advised;
import org.springframework.aop.support.AopUtils;
import org.springframework.aop.Advisor;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class BeanCreationTracker implements BeanPostProcessor, ApplicationContextAware {

    private ConfigurableApplicationContext context;
    private final BeanGraphRegistry registry;
    private final Map<String, Long> startTimes = new ConcurrentHashMap<>();

    public BeanCreationTracker(BeanGraphRegistry registry) {
        this.registry = registry;
    }

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName)
            throws BeansException {

        startTimes.put(beanName, System.currentTimeMillis());
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName)
            throws BeansException {

        BeanNode node = new BeanNode();

        node.setBeanName(beanName);
        node.setBeanClass(bean.getClass().getName());

        node.setStartupTime(
                System.currentTimeMillis()
                        - startTimes.getOrDefault(beanName, 0L)
        );

        node.setProxied(AopUtils.isAopProxy(bean));

        String[] deps = context.getBeanFactory()
                .getDependenciesForBean(beanName);

        node.setDependencies(Arrays.asList(deps));

        if (bean instanceof Advised advised) {
            for (Advisor advisor : advised.getAdvisors()) {
                node.getProxyChain().add(
                        advisor.getAdvice().getClass().getSimpleName()
                );
            }
        }

        registry.register(node);

        return bean;
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext)
            throws BeansException {

        this.context =
                (ConfigurableApplicationContext) applicationContext;
    }
}
