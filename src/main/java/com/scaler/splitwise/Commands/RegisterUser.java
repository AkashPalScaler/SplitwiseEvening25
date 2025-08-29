package com.scaler.splitwise.Commands;

import org.springframework.stereotype.Component;

@Component
public class RegisterUser implements Command{
    @Override
    public boolean match(String[] input) {
        return "registerUser".equals(input[0]);
    }

    @Override
    public void execute(String[] input) {
        System.out.println("Register user function called!");
    }
}
