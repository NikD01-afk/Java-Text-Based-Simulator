package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;
import org.uob.a2.model.*;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;

public class GraphCommand extends Command{ //inherits from command class
    //Constructor
    public GraphCommand(List <String> words){
        super(words);
    }

    public String execute(Context ctx){
        String resource = words.get(1).toUpperCase(); //to upper case cause thats how they are stored in ResourceType.java
        if (words.size()<2){
            return "You must write in form graph <resource>";
        }

        //initialise
        ResourceType type;
        try{
            type = ResourceType.valueOf(resource);
        }
        catch(Exception e){
            return "That resource doesn't exist";
        }

        //we need to use getHistory()
        List<Map<ResourceType, Integer>> history = ctx.state().getHistory();

        if (history.isEmpty()){//no history
            return "Nothing to graph for this topic";
        }

        int max = history.get(history.size() - 1).getOrDefault(type,0); // final value

        //graph height
        int rows = Math.min(history.size(), 5); //we will go back last 5 ticks or the si
        String result = type.name() + ":\n"; //e.g. "silk" then go to next line

        // for last 5 ticks
        for (int i = history.size() - rows; i < history.size(); i++) {
            int val = history.get(i).getOrDefault(type,0); //gets value of resource
            int barLength = (max > 0) ? (val * 40 / max) : 0; //length of bar is now set
            for (int j = 0; j < barLength; j++) {
                result += "#"; //display hash for graph visualisation
            }
            result +="\n"; //next line after row is complete
        }

        //scale just like vid demonstration
        result += "0   "+ (max/2) + "   "+ max;

        return result;
    }
}