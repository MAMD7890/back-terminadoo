package com.example.back.controller;

import com.example.back.entity.Component;
import com.example.back.services.ComponentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/components")
@CrossOrigin(origins = "*")
public class ComponentController {

    @Autowired
    private ComponentService componentService;

    @GetMapping
    public List<Component> getAllComponents() {
        List<Component> components = componentService.getAllComponents();
        // Asegura que el campo encryptedName se genere incluso en consultas masivas
        components.forEach(Component::populateEncryptedName);
        return components;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Component> getComponentById(@PathVariable Integer id) {
        Optional<Component> component = componentService.getComponentById(id);
        if (component.isPresent()) {
            component.get().populateEncryptedName(); // asegura el valor en una sola entidad
            return ResponseEntity.ok(component.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping
    public ResponseEntity<Component> createComponent(@RequestBody Component component) {
        Component createdComponent = componentService.createComponent(component);
        createdComponent.populateEncryptedName();
        return ResponseEntity.status(HttpStatus.CREATED).body(createdComponent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Component> updateComponent(@PathVariable Integer id, @RequestBody Component componentDetails) {
        try {
            Component updatedComponent = componentService.updateComponent(id, componentDetails);
            updatedComponent.populateEncryptedName();
            return ResponseEntity.ok(updatedComponent);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComponent(@PathVariable Integer id) {
        try {
            componentService.deleteComponent(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
