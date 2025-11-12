package com.example.back.services;

import com.example.back.entity.Component;
import com.example.back.repository.ComponentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ComponentService {

    @Autowired
    private ComponentRepository componentRepository;

    // Obtener todos los componentes
    public List<Component> getAllComponents() {
        List<Component> components = componentRepository.findAll();
        // Genera el valor cifrado para cada componente antes de enviarlo al controlador
        components.forEach(Component::populateEncryptedName);
        return components;
    }

    // Obtener un componente por su ID
    public Optional<Component> getComponentById(Integer id) {
        Optional<Component> componentOpt = componentRepository.findById(id);
        componentOpt.ifPresent(Component::populateEncryptedName);
        return componentOpt;
    }

    // Crear un nuevo componente
    public Component createComponent(Component component) {
        component.setCreatedAt(new Date());
        Component saved = componentRepository.save(component);
        saved.populateEncryptedName(); // genera el valor cifrado al devolverlo
        return saved;
    }

    // Actualizar un componente existente
    public Component updateComponent(Integer id, Component componentDetails) {
        Component component = componentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Componente no encontrado con id: " + id));

        component.setName(componentDetails.getName());
        component.setQuantity(componentDetails.getQuantity());
        component.setCurrentStock(componentDetails.getCurrentStock());
        component.setMinimumStock(componentDetails.getMinimumStock());
        component.setUnitOfMeasurement(componentDetails.getUnitOfMeasurement());
        component.setUpdatedAt(new Date());

        Component updated = componentRepository.save(component);
        updated.populateEncryptedName(); // genera el cifrado para respuesta inmediata
        return updated;
    }

    // Eliminar un componente por su ID
    public void deleteComponent(Integer id) {
        Component component = componentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Componente no encontrado con id: " + id));
        componentRepository.delete(component);
    }
}
