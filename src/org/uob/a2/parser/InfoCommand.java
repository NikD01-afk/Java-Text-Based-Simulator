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
        String resourceORentity = words.get(1);
        if (words.size()<2){
            return "Needs to be in the form info|i <resource OR entity>";
        }

        else{
            return "You want more information about" + resourceORentity + ".";
        }
    }
}