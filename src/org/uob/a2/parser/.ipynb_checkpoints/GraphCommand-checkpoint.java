package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;

public class GraphCommand extends Command{ //inherits from command class
    //Constructor
    public GraphCommand(List <String> words){
        super(words);
    }

    public String execute(Context ctx){
        return "The graph shows the following:";
    }
}