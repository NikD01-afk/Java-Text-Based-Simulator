package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;

public class HelpCommand extends Command{
    public HelpCommand(list<String> words){
        super(words);
    }

    public String execute(Context ctx){
        String topic = words.get(1);
        if (words<2){
            return "Must be in form help <topic> e.g. topic could be build or graph";
        }

        else if (topic.equals("build")){
            return "Use build|b <producer or converter> to build an entity";
            
        }
    }
}