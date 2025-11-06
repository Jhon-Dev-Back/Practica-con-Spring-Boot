package sql.controllers;

import org.springframework.web.bind.annotation.*;
import sql.domain.Customer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class CustomerController {

    List<Customer> customers = new ArrayList<>(Arrays.asList(
            new Customer(123, "Jhon Deibys", "Jhon_Back", "jhon123"),
            new Customer(124, "Lized Villanueva", "Lized07", "lized123"),
            new Customer(125, "Jaider Torres", "Next_JM", "jaider16"),
            new Customer(126, "Jhonnys Andres", "Jhony_T", "jhonys123")
            ));


    @GetMapping("/clientes")
    public List<Customer> getCustomers() {
        return customers;
    }

    @GetMapping("/clientes/{id}")
    public Customer getCustomer(@PathVariable int id){

        for (Customer c : customers){
            if (c.getId() == id){
                return c;
            }

        }
        return null;
    }

    @PostMapping("/clientes")
    public Customer addCustomer(@RequestBody Customer user){
        customers.add(user);
        return user;
    }


    @PutMapping("/clientes")
    public Customer updateCustomer(@RequestBody Customer user){
        for (Customer c : customers){
            if (c.getId() == user.getId()){
                c.setName(user.getName());
                c.setUsername(user.getUsername());
                c.setPassword(user.getPassword());
                return c;
            }
        }
        return null;
    }

    @DeleteMapping("/clientes/{id}")
    public Customer deleteCustomer(@PathVariable int id){
        for (Customer c : customers){
            if (c.getId() == id){
                customers.remove(c);
                return c;
            }
        }
        return  null;
    }
}
