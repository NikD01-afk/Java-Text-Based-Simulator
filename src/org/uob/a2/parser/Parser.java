package org.uob.a2.parser;

import org.uob.a2.*;

import java.util.List;
import java.util.Arrays;


public class Parser {
      //Attribute
    private String command;


    //required method
    public Command parse(String command){
        List<String> words = Arrays.asList(command.trim().split("//s+")); //sanitise input
        String firstPart = words.get(0); //first part of the command is what we check below

        if (firstPart.equals("b") | firstPart.equals("build")){
            return new BuildCommand(words); //an instance of the build command
        }

        if (firstPart.equals("i") | firstPart.equals("info")){
            return new InfoCommand(words); //an instance of the info command
        }

        if (firstPart.equals("quit")){
            return new QuitCommand(words); //instance of quit command
        }

        if (firstPart.equals("cheat")){
            return new CheatCommand(words); //an instance of the cheat command
        }

        if (firstPart.equals("tick")){
            return new TickCommand(words);
        }

        
            
    }
}
