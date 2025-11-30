package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;

public class LoadCommand extends Command{
    public LoadCommand(List<String> words){
        super(words);
    }

    public String execute(Context ctx){
        String filename = words.get(1);
        if (words.size()<2){
            return "Must be in form load|l <filename>";
        }

        else{
            try{
                ctx.engine().load(filename);
                return "Loaded the file" + filename + ".";
            }

            catch (Exception e){
                return "File doesn't exist";
            }
        }
    }
}