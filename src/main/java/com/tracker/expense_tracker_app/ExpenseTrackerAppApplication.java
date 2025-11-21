package com.tracker.expense_tracker_app;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "Expense Tracker Project",
                description = "Description of Expense TRacker Project",
                version = "1.0",
                contact = @Contact(
                        name = "Shreyas",
                        email = "shreyasbhatkar@gmail.com",
                        url = "http://localhost:8080/swagger-ui/index.html"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.youtube.com"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Description for Expense Tracker Project",
                url = "https://www.youtube.com/"
        )
)
@SpringBootApplication
public class ExpenseTrackerAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExpenseTrackerAppApplication.class, args);
	}

}
