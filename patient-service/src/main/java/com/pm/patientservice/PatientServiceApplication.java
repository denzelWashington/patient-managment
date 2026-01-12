package com.pm.patientservice;

import com.pm.patientservice.threads.MyRunnable;
import com.pm.patientservice.threads.MyRunnable2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

@SpringBootApplication
public class PatientServiceApplication {

    public static void main(String[] args) {
        /*record Car(String type, String make, String model, Integer engineCapacity) {
        }

        List<Car> cars = List.of(
                new Car("sedan", "BMW", "530i", 1998),
                new Car("sedan", "Audi", "A5", 1998),
                new Car("sedan", "Mercedes", "E-Class", 2500),
                new Car("hatchback", "Skoda", "Octavia", 1600),
                new Car("hatchback", "Toyota", "Yaris", 1450)
        );

        List<Car> sedanCar = cars.stream().filter(e -> e.type.equals("sedan")).toList();
        System.out.println("Cars found: " + sedanCar + sedanCar.size());


        Predicate<Car> predicate = e -> e.type.equals("sedan");
        List<Car> sedanCar2 = cars.stream().filter(predicate).toList();
        System.out.println(sedanCar2.size());
        List<String> make = cars.stream().map(c -> c.make).toList();
        System.out.println(make);

        List<String> makeModel = cars.stream()
                .flatMap(c -> Stream.of(c.make, c.model)).toList();
        System.out.println(makeModel);*/

        SpringApplication.run(PatientServiceApplication.class, args);

    }

}
