package org.uob.a2.engine;

import org.uob.a2.model.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.*;
import static java.nio.file.StandardOpenOption.*;

public class Engine {

    //atributes
    private int currentTick;
    private SimulationState state;

    //constructor that adds 1000 credits using addResource from SimulationState
    public Engine(SimulationState state){
        this.state = state;
        state.addResource(ResourceType.CREDITS,1000);
    }

    public int getCurrentTick(){
        return currentTick;
    }

    public String nextTick(){
        currentTick++;
        return "Completed " + currentTick + ".";
    }

    
    // USED FOR TESTING
    public void initialiseDefaults() {
        //ADD ALL THE ENTITIES YOU CREATE TO THE PRODUCER, CONVERTER AND CONSUMER LISTS IN SIMULATIONSTATE HERE.
        //My entities
        //producers
        
    }

    //Save(writing to file)
    public String save(String filename){
        Path file = Paths.getPath(filename);
        try{
            OutputStream output = new BufferedOutputStream(Files.newOutputStream(file,CREATE,TRUNCATE_EXISTING));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output));

            writer.write("CurrentTick," + state.getCurrentTick());
            writer.newLine();

            writer.write("CREDITS," + state.getResourceAmount(ResourceType.CREDITS));
            writer.newLine();

            writer.write("METAL," + state.getResourceAmount(ResourceType.METAL));
            writer.newLine();

            writer.write("ORE," + state.getResourceAmount(ResourceType.ORE));
            writer.newLine();

            for (Producer p : state.getProducers()){
                writer.write(p.toCSV());
                writer.newLine();
            }

            for (Converter c : state.getConverters){
                writer.write(c.toCSV());
                writer.newLine();
            }

            for (Consumer con : state.getConsumers){
                writer.write(con.toCSV());
                writer.newLine();
            }

            writer.flush();
            writer.close();
        }

        catch(Exception e){
            return "No such file";
        }
    }

    public String load(String filename){
        Path file = Paths.getPath(filename);
        try{
            InputStream input = new BufferedInputStream(Files.newInputStream(file)); //link between program and file
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            currentTick = 0;
            for (ResourceType  r : ResourceType.values()){
                state.updateResource(0);
            }
            
            String s = reader.readLine();
            while (s!=null){ //continue readin until end of file reached
                for (ResourceType r: ResourceType.values()){
                    if (s.startsWith(r.name() + ",")){ //if we see a resource like "metal,"
                        //split at comma because CSV
                        String [] array = s.split(",");
                        //get amount of that resource
                        int amount = Integer.parseInt(array[1]);
                        state.updateResource(r,amount);
                    }
                }

                s = reader.readLine();
            }

            reader.close();
            return "Loaded " + filename + ".";
        }

        catch(Exception e){
            return "No such file";
        }
    }

    

}