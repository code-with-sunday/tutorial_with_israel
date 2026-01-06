package com.development.development;

import com.development.development.solutions.Solution;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Payment extends Solution {

    private Long amount;
    private String currency;
    private String description;

    //CONSTRUCTOR
    public Payment(Long amount, String currency, String description) {
        super();
        this.amount = amount;
        this.currency = currency;
        this.description = description;
    }

    public Payment() {
    }
}
