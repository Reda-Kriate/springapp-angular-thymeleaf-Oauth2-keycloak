package org.example.customerthymeleafapp.web;

import org.example.customerthymeleafapp.entities.Customer;
import org.example.customerthymeleafapp.repository.CustomerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CustomerController {
    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/customers")
    public String getCustomers(Model model){
        List<Customer> listCustomers = customerRepository.findAll();
        model.addAttribute("customers",listCustomers);
        return "customers";
    }
}
