package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;

public class SaveCommand extends Command{
    public SaveCommand(List<String> words){
        super(words);
    }

    public String execute(Context ctx){
        //what if the user types just "save"
        String filename = words.get(1);
        if (words.size()<2){
            return "Must be in form save|s <filename>";
        }

        else{
            try{
                ctx.engine().save(filename);
                return "Saved to" + filename + ".";
            }

            catch(Exception e){
                return "There is no such file";
            }
        }

        
    }
}