package com.example.Conditional;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class ConditionalApplicationTests {
    @Autowired
  TestRestTemplate restTemplate;

@Container
    private final GenericContainer<?> devApp = new GenericContainer<>("devapp")
            .withExposedPorts(8080);
@Container
    private final GenericContainer<?> prodApp = new GenericContainer<>("prodapp")
            .withExposedPorts(8081);


    @Test
    void contextLoads() {
        Integer devPort = devApp.getMappedPort(8080);

        ResponseEntity<String> devEntity = restTemplate.getForEntity(
                "http://localhost:" + devPort + "/profile",
                String.class
        );
        System.out.println("Dev app: " + devEntity.getBody());


         Integer prodPort = prodApp.getMappedPort(8081);

        ResponseEntity<String> prodEntity = restTemplate.getForEntity(
                "http://localhost:" + prodPort + "/profile",
                String.class
        );
        System.out.println("Prod app: " + prodEntity.getBody());

        assertEquals(200, devEntity.getStatusCodeValue());
        assertEquals(200, prodEntity.getStatusCodeValue());
    }

    @Test
    void testDevProfileContent() {
        Integer devPort = devApp.getMappedPort(8080);
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + devPort + "/profile",
                String.class
        );
        assertEquals("This is dev profile", response.getBody());
    }

    @Test
    void testProdProfileContent() {
        Integer prodPort = prodApp.getMappedPort(8081);
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + prodPort + "/profile",
                String.class
        );
        assertEquals("This is production profile", response.getBody());
    }


}