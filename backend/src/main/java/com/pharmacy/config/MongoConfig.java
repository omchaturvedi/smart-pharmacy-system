package com.pharmacy.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = "com.pharmacy.repository.mongodb")
@Profile("mongodb")
public class MongoConfig {
}
