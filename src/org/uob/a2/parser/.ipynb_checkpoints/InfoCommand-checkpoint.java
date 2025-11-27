package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;

public class InfoCommand extends Command{ //inherits from command class
    //Constructor
    public InfoCommand(List <String> words){
        super(words);
    }

    public String execute(Context ctx){
        return "You want to know more information";
    }
}