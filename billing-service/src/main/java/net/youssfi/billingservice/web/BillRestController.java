package net.youssfi.billingservice.web;

import net.youssfi.billingservice.entities.Bill;
import net.youssfi.billingservice.feign.CustomerServiceRestClient;
import net.youssfi.billingservice.feign.InventoryServiceRestClient;
import net.youssfi.billingservice.model.Customer;
import net.youssfi.billingservice.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BillRestController {
    @Autowired
    private BillRepository billRepository;
    @Autowired
    private CustomerServiceRestClient customerServiceRestClient;
    @Autowired
    private InventoryServiceRestClient inventoryServiceRestClient;

    // Complète la facture avec le client et les produits lus par OpenFeign.
    @GetMapping("/bills/{id}")
    public Bill getBillById(@PathVariable Long id) {
        Bill bill = billRepository.findById(id).get();
        Customer customer = customerServiceRestClient.findCustomerById(bill.getCustomerId());
        bill.setCustomer(customer);
        bill.getProductItems().forEach(pi -> {
            pi.setProduct(inventoryServiceRestClient.getProduct(pi.getProductId()));
        });
        return bill;
    }
}
