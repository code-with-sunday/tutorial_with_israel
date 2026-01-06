package com.development.development;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DevelopmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(DevelopmentApplication.class, args);
        Payment payment = null;

        payment.getAmount();

        Payment payment2 = new Payment();
        payment2.setAmount(20000L);
        System.out.println(payment2);

	}
// jAVA IS A PROGRAMMING LANGUAGE
    // SPRINGBOOT IS A FRAMEWORK ON WHICH JAVA APPLICATION IS BUILT

    //Java is an object pragraming language OOP

    //ACCESS MODIFIERS
    /*
    * public
    * private
    * protected
    * */

    //PRINCIPLES OF OOP
    /*
    * ECAPSULATION :
    * ABSTRACTION : abstract
    * POLYMORPHISM
    * INHERITANCE : extend
    * */

    //SOLID
    /**
     * S = SINGLE RESPONSIBILITY
     * O = OPEN/CLOSED PRINCIPLE
     * L = LISKOV SUBSTITUTION PRINCIPLE
     * I = INTERFACE SEGREGATION PRINCIPLE
     * D = DEPENDENCY INVERSION PRINCIPLE
     * **/



}
