
package com.example.model;

import java.util.ArrayList;
import java.util.List;

public class BeanNode {

    private String beanName;
    private String beanClass;
    private boolean proxied;
    private long startupTime;

    private List<String> dependencies = new ArrayList<>();
    private List<String> proxyChain = new ArrayList<>();

    public String getBeanName() {
        return beanName;
    }

    public void setBeanName(String beanName) {
        this.beanName = beanName;
    }

    public String getBeanClass() {
        return beanClass;
    }

    public void setBeanClass(String beanClass) {
        this.beanClass = beanClass;
    }

    public boolean isProxied() {
        return proxied;
    }

    public void setProxied(boolean proxied) {
        this.proxied = proxied;
    }

    public long getStartupTime() {
        return startupTime;
    }

    public void setStartupTime(long startupTime) {
        this.startupTime = startupTime;
    }

    public List<String> getDependencies() {
        return dependencies;
    }

    public void setDependencies(List<String> dependencies) {
        this.dependencies = dependencies;
    }

    public List<String> getProxyChain() {
        return proxyChain;
    }

    public void setProxyChain(List<String> proxyChain) {
        this.proxyChain = proxyChain;
    }
}
