package com.devsuperior.desafio;

import com.devsuperior.desafio.entities.Order;
import com.devsuperior.desafio.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {

    @Autowired
    private OrderService orderService;


	public static void main(String[] args) {
		SpringApplication.run(DesafioApplication.class, args);
	}


    @Override
    public void run(String... args) throws Exception {
        
        Order o1 = new Order(1034, 150.0, 20.0);
        Order o2 = new Order(2282, 800.0, 10.0);
        Order o3 = new Order(1309, 95.90, 0.0);

        printResult(o1);
        printResult(o2);
        printResult(o3);
    }

    private void printResult(Order order) {
        double total = orderService.total(order);
        System.out.printf("Pedido código %d%nValor total: R$ %.2f%n%n",
                order.getCode(), total);
    }
}
