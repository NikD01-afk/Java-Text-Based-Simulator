package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;

public class QuitCommand extends Command{ //inherits from command class
    //Constructor
    public QuitCommand(List <String> words){
        super(words);
    }

    public String execute(Context ctx){
        break;
        return "You quit the game";
    }
}