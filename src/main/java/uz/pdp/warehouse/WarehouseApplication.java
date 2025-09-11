package uz.pdp.warehouse;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import uz.pdp.warehouse.model.Warehouse;
import uz.pdp.warehouse.repository.WarehouseRepository;

@SpringBootApplication
public class WarehouseApplication {


    public static void main(String[] args) {
        SpringApplication.run(WarehouseApplication.class, args);
    }

//    @Bean
    CommandLineRunner run(WarehouseRepository repository) {
        return args -> {
            Warehouse warehouse = new Warehouse();
            warehouse.setId("1");
            warehouse.setName("Initial");
            repository.save(warehouse);
        };
    }
}
