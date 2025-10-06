package org.example.mybookstoreclient;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication(scanBasePackages = {"org.example.mybookstoreclient"})
@EnableFeignClients(basePackages = {"org.example.mybookstoreclient"})
public class MyBookStoreClientApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext= SpringApplication.run(MyBookStoreClientApplication.class, args);
        System.out.println("printing all beans");
        String[] beanDefinitionNames = applicationContext.getBeanDefinitionNames();
        System.out.println("bean names are: " + Arrays.toString(beanDefinitionNames));
    }

    @Bean
    CommandLineRunner commandLineRunner(MyBookStoreClient client) {

        return args -> {

            //step1 fetch the token
            JwtResponse authToken = client.getAuthToken("vishwachary.varanasi@gmail.com", "ADMIN");
            System.out.println("authToken: " + authToken);

            //step2 to call getbooks with the authtoken passed as bearer
            List<BookDto> books = client.getBooks("Bearer " + authToken.getAccess_token());

            System.out.println("listOfBooks: " + books);
        };
    }

}
