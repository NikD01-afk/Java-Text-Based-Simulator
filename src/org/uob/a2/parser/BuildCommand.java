package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;

public class BuildCommand extends Command{ //inherits from command class
    //Constructor
    public BuildCommand(List <String> words){
        super(words);
    }

    public String execute(Context ctx){
        String entity = words.get(1);
        if (words.size() < 2){
            return "If you want to build something it needs to be in form build <producer OR converter>";
        }

        else{
            return ("You built" + entity + ".");
        }
    }
}