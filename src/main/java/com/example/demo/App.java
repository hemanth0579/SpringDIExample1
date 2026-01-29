package com.example.demo;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {

        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Car car = context.getBean(Car.class);
        car.run();

        Bike bike = context.getBean(Bike.class);
        bike.ride();

        context.close(); // close resources
    }
}
