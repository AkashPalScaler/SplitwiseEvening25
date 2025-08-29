package com.scaler.splitwise.Commands;

public interface Command {
    boolean match(String[] input);
    void execute(String[] input);
}
