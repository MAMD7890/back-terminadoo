package com.example.back.entity;

import com.example.back.Dtos.AttributeEncryptor;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "component")
@Data
public class Component {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcomponent")
    private Integer idcomponent;

    @Convert(converter = AttributeEncryptor.class)
    @Column(name = "name")
    private String name; // nombre real (desencriptado automáticamente)

    @Column(name = "quantiy")
    private Integer quantity;

    @Column(name = "created_at")
    private Date createdAt;

    @Column(name = "updated_at")
    private Date updatedAt;

    @Column(name = "current_stock")
    private String currentStock;

    @Column(name = "minimum_stock")
    private String minimumStock;

    @Column(name = "unit_of_measurement")
    private String unitOfMeasurement;

    // ==============================
    // Nuevo campo transitorio
    // ==============================
    @Transient
    private String encryptedName;

    // Este método se ejecuta automáticamente después de cargar la entidad desde la BD
    @PostLoad
    public void populateEncryptedName() {
        if (this.name != null && !this.name.isEmpty()) {
            AttributeEncryptor encryptor = new AttributeEncryptor();
            this.encryptedName = encryptor.convertToDatabaseColumn(this.name);
        }
    }
}
