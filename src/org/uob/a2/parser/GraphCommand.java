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

        List <Integer> resourceValues = new ArrayList<>();
        for (Map<ResourceType, Integer> snap : history){
            resourceValues.add(snap.getOrDefault(type, 0));
        }

        String result = type.name() + "\n";
        int max = Collections.max(resourceValues);

        //50 wide
        double scale = (max == 0) ? 1 : (max / 50.0);

        for (int val : resourceValues){
            int bars = (int)(val/scale);
            for (int i = 0; i<bars; i++) {
                result += "#";
            }
            result += "\n";
        }

        return result;
    }
}