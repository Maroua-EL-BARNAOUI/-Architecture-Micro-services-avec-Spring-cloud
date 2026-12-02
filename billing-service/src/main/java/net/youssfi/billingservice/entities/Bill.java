package net.youssfi.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.youssfi.billingservice.model.Customer;

import java.util.Date;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Bill {
    @Id @GeneratedValue
    private Long id;
    private Date billingDate;
    private Long customerId;
    @OneToMany(mappedBy = "bill")
    private List<ProductItem> productItems;

    // Le client est chargé depuis customer-service lors de la consultation.
    @Transient
    private Customer customer;
}
