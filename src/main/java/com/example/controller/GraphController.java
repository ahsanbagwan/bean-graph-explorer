
package com.example.controller;

import com.example.model.BeanNode;
import com.example.service.BeanGraphRegistry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class GraphController {

    private final BeanGraphRegistry registry;

    public GraphController(BeanGraphRegistry registry) {
        this.registry = registry;
    }

    @GetMapping("/graph/beans")
    public Collection<BeanNode> beans() {
        return registry.getAll();
    }
}
