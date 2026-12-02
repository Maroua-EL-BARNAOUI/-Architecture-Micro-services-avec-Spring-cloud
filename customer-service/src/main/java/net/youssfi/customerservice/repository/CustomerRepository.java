package net.youssfi.customerservice.repository;

import net.youssfi.customerservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Spring Data REST publie les opérations du dépôt sur la ressource customers.
@RepositoryRestResource
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
