
package com.progamming.stock_boulangerie.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 *
 * @author Faustin PADINGANYI
 */
@lombok.Getter
@lombok.Setter
@lombok.AllArgsConstructor
@Entity
@Table(name = "TypeProduit")
public class TypeProduit {
    @Id
    @Column(name = "idType", length = 20, nullable = false)
    private String idType;
    @Column(name = "libeTypePro", length = 200, nullable = false)
    private String libeTypePro;
    @Column(name = "createdAt", nullable = false)
    private LocalDateTime createdAt;
    public TypeProduit(){
        
    }
    @PrePersist
    public void prePersist(){
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}
