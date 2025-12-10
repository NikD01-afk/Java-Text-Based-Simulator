package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;

public class HelpCommand extends Command{
    public HelpCommand(List<String> words){
        super(words);
    }

    public String execute(Context ctx){
        if (words.size()<2){
            return generalHelp();
        }

        String topic = words.get(1);

        if (topic.equals("build")){
            return "Use build|b <entity> to Build a producer or converter";
            
        }

        else if (topic.equals("graph")){
            return "Use graph<resource> to Display a text base graph of the specified resource";
        }
        else{
            return "Can not get help on this topic.";
        }
    }

    public String generalHelp(){
        String result = "Available commands\n\n  help<topic>:      Shows info about a certain topic\n  build|b <entity>:      Builds a producer or converter\n  tick:      Advance the simulation one tick\n  cheat:      A cheat code option that creates a large amount of each resource for testing\n  info|i <resources|entities>:       Display information about the current resources or entities in the simulation\n  graph|g <resource>:      Display a text-based graph of the specified resource over time\n   save|s <filename>:      Save the current current state of the simulation to a text file\n   load|l <filename>:      Load the current state of the simulation from a text file";
        return result;
    }
}