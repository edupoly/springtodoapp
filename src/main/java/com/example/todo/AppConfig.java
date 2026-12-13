package com.example.todo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebMvc
@EnableMongoRepositories
@ComponentScan("com.example.todo")
public class AppConfig extends AbstractMongoClientConfiguration {

    @Bean
    @Override
    public MongoClient mongoClient() {
        String connectionString = System.getenv().getOrDefault(
                "MONGODB_URI", "mongodb://localhost:27017");
        return MongoClients.create(connectionString);
    }

    @Override
    protected String getDatabaseName() {
        return "todo_app";
    }
}