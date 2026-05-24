
package com.example.service;

import com.example.model.BeanNode;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class BeanGraphRegistry {

    private final Map<String, BeanNode> nodes = new ConcurrentHashMap<>();

    public void register(BeanNode node) {
        nodes.put(node.getBeanName(), node);
    }

    public Collection<BeanNode> getAll() {
        return nodes.values();
    }
}
