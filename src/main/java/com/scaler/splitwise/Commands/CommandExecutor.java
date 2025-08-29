package com.scaler.splitwise.Commands;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CommandExecutor {
    List<Command> commands = new ArrayList<>();

    public void addCommand(Command command){
        commands.add(command);
    }

    public void removeCommand(Command command){
        commands.remove(command);
    }

    public void execute(String[] input){
        for(Command cmd : this.commands){
            if(cmd.match(input)) cmd.execute(input);
        }
    }
}
