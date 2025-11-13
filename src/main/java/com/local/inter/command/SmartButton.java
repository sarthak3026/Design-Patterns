package com.local.inter.command;

import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.util.Stack;

@Slf4j
public class SmartButton {
    @Setter
    private Command command;
    private final Stack<Command> history = new Stack<>();

    public void press() {
        if(command!=null) {
            command.execute();
            history.push(command);
        } else {
            System.out.println("No command assigned.");
        }
    }

    public void undoLast() {
        if(!history.empty()) {
            Command lastCommand = history.pop();
            lastCommand.undo();
        } else {
            System.out.println("Nothing to undo.");
        }
    }
}
