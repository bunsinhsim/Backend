package kh.edu.istad.restful_api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;
@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name="products")
public class Product {
@Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false,unique = true,length = 20)
    private String skuCode;
    @Column(nullable = false,length = 30)
    private String name;
    private String description;
    @Column(nullable = false)
    private BigDecimal price;
    @Column(nullable = false)
    private Integer quantity;
    @Column(nullable = false)
    private Boolean isAvailable;
    @ManyToOne
    private Business business;

}
