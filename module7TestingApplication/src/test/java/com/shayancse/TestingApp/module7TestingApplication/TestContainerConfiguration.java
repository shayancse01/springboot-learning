package com.shayancse.TestingApp.module7TestingApplication;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

@TestConfiguration
public class TestContainerConfiguration {

    @Bean
    @ServiceConnection
    PostgreSQLContainer<?> postgresContainer() { //This is actually a instance of postgreSql Container
        return new PostgreSQLContainer<>(DockerImageName.parse("postgres:latest"));
        //It is returning a docker image
    }

}
