package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;

public class LoadCommand extends Command{
    public LoadCommand(List<String> words){
        super(words);
    }

    public String execute(Context ctx){
        if (words.size()<2){
            return "Must be in form load|l <filename>";
        }
        String filename = words.get(1);

        return ctx.engine().load(filename);
    }
}