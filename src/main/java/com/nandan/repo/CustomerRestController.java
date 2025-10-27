package com.nandan.repo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nandan.bind.Address;
import com.nandan.bind.Customer;

@RestController
public class CustomerRestController {

	@GetMapping("/")
	public Customer getCustomer() {
		Address address = new Address();
		address.setCity("Shujalpur");
		address.setState("MP");
		address.setCountry("India");
		address.setZip(465333);
		
		Customer customer = new Customer();
		customer.setId(101);
		customer.setName("Nandan");
		customer.setEmail("nts@gmail.com");
		customer.setPhno("7869236794");
		customer.setAdr(address);
		
		return customer;
	}
}
