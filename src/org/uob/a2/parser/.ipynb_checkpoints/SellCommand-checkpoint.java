package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;
import java.util.Random;
import org.uob.a2.model.*;

public class SellCommand extends Command{
    public SellCommand(List<String> words){
        super(words);
    }

    public String execute(Context ctx){
        if (words.size()<2){
            return "Must be in form sell <consumer>";
        }

        String item = String.join(" ", words.subList(1, words.size())); 
        if(!item.equals("exotic jacket")){
            return "You can not sell that!!";
        }

        ExoticJacket jacketToSell = null;

        //check if Exotic jacket is there in the data structure
        for (var consumer : ctx.state().getConsumers()){
            if (consumer instanceof ExoticJacket){
                jacketToSell = (ExoticJacket) consumer;
                break;
            }
        }

        if (jacketToSell == null){ //not built yet
            return "You can't sell an exotic jacket that has not been built yet!";
        }

        ctx.state().getConsumers().remove(jacketToSell); //remove jacket after sale
        
        int max = 1000;
        int min = 1;
        Random generator = new Random();
        int randomNumber = generator.nextInt(max-min+1) + 1;
        if (randomNumber <= 500 ){
            return "A low profit of $" + randomNumber + " was made!";
        }

        else if (randomNumber > 500 && randomNumber<=750){
            return "A pretty decent profit of $" + randomNumber + " has been made!";
        }

        else if (randomNumber > 750 && randomNumber<=900){
            return "A very profitable sale earns you $" + randomNumber + "!!";
        }

        else{
            return "You have hit the JACKPOT!!! A sale earnt you $" + randomNumber + "!!!!!";
        }
    }
}


        
        
    
