package net.youssfi.inventoryservice.repository;

import net.youssfi.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Spring Data REST publie les opérations du dépôt sur la ressource products.
@RepositoryRestResource
public interface ProductRepository extends JpaRepository<Product, Long> {
}
