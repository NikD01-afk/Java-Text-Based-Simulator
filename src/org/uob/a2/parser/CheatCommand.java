package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;
import org.uob.a2.model.*;

public class CheatCommand extends Command{
    public CheatCommand(List<String> words){
        super(words);
    }

    public String execute(Context ctx){

        //lets loop through the resources and add large amounts
        for (ResourceType type: ResourceType.values()){
            ctx.state().addResource(type,1000); //adds 1000 to each resource
        }
        return "Activated cheat command - Adding resources and credits!";
    }
}