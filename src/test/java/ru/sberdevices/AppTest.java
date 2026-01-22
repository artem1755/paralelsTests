package ru.sberdevices;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void checkAnswer() throws InterruptedException {
        System.out.println("test1 → " + Thread.currentThread().getName());
        
        RestAssured.given()
                .baseUri("https://petstore.swagger.io/v2/pet/10")
                .when()
                .get()
                .then()
                .statusCode(200);
    }

    @Test
    public void checkPet() throws InterruptedException {
        System.out.println("test2 → " + Thread.currentThread().getName());
        
        RestAssured.given()
                .baseUri("https://petstore.swagger.io/v2/pet/10")
                .when()
                .get()
                .then()
                .statusCode(200);
    }

    @Test
    public void thirdTest() throws InterruptedException {
        System.out.println("test3 → " + Thread.currentThread().getName());
        
        RestAssured.given()
                .baseUri("https://petstore.swagger.io/v2/pet/10")
                .when()
                .get()
                .then()
                .statusCode(200);
    }

    @Test
    public void fourTest() throws InterruptedException {
        System.out.println("test4 → " + Thread.currentThread().getName());
        
        RestAssured.given()
                .baseUri("https://petstore.swagger.io/v2/pet/10")
                .when()
                .get()
                .then()
                .statusCode(200);
    }

    @Test
    public void fiveAnswer() throws InterruptedException {
        System.out.println("test5 → " + Thread.currentThread().getName());
        
        RestAssured.given()
                .baseUri("https://petstore.swagger.io/v2/pet/10")
                .when()
                .get()
                .then()
                .statusCode(200);
    }

    @Test
    public void sixPet() throws InterruptedException {
        System.out.println("test6 → " + Thread.currentThread().getName());
        
        RestAssured.given()
                .baseUri("https://petstore.swagger.io/v2/pet/10")
                .when()
                .get()
                .then()
                .statusCode(200);
    }

    @Test
    public void sevenTest() throws InterruptedException {
        System.out.println("test7 → " + Thread.currentThread().getName());
        
        RestAssured.given()
                .baseUri("https://petstore.swagger.io/v2/pet/10")
                .when()
                .get()
                .then()
                .statusCode(200);
    }

    @Test
    public void eightTest() throws InterruptedException {
        System.out.println("test8 → " + Thread.currentThread().getName());
        
        RestAssured.given()
                .baseUri("https://petstore.swagger.io/v2/pet/10")
                .when()
                .get()
                .then()
                .statusCode(200);
    }


}
