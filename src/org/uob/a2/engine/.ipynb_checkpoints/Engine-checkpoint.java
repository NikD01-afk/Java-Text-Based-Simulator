package org.uob.a2.engine;

import org.uob.a2.model.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.*;
import static java.nio.file.StandardOpenOption.*;
//producer imports for initialiseDefaults()
import org.uob.a2.model.Crocodile;
import org.uob.a2.model.Snake;
import org.uob.a2.model.Goat;
import org.uob.a2.model.SilkWorm;
//converters
import org.uob.a2.model.TanningMachine;
import org.uob.a2.model.ShearingMachine;

//consumer
import org.uob.a2.model.ExoticJacket;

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
        //creating context for this nextTick method
        Context ctx = new Context(this,state);
        currentTick++;
        //tick on all entities using for loop
        for (Producer p : state.getProducers()){
            p.tick(ctx);
        }
        
        for (Converter c : state.getConverters()){
            c.tick(ctx);
        }
        for (Consumer c : state.getConsumers()){
            c.tick(ctx);
        }

        state.updateHistory(); //updates history
        return "Completed " + currentTick + ".";
    }

    
    // USED FOR TESTING
    public void initialiseDefaults() {
        //ADD ALL THE ENTITIES YOU CREATE TO THE PRODUCER, CONVERTER AND CONSUMER LISTS IN SIMULATIONSTATE HERE.
        //My entities
        //producers
        Producer crocodile = new Crocodile();
        Producer snake = new Snake();
        Producer silkWorm = new SilkWorm();
        Producer goat = new Goat();

        // converters
        Converter shearingMachine = new ShearingMachine();
        Converter tanningMachine = new TanningMachine();

        //Consumers
        Consumer exoticJacket = new ExoticJacket();

        // Add all entities to state
        state.getProducers().add(crocodile);
        state.getProducers().add(snake);
        state.getProducers().add(silkWorm);
        state.getProducers().add(goat);
        state.getConverters().add(shearingMachine);
        state.getConverters().add(tanningMachine);
        state.getConsumers().add(exoticJacket);        
        
    }

    //Save(writing to file)
    public String save(String filename){
        try{ //data directory created now
            Path dataPath = Paths.get("data");

            //what if file doesn't exist
            if (!Files.exists(dataPath)){
                Files.createDirectories(dataPath);
            }
            
            Path file = dataPath.resolve(filename); //full path
            OutputStream output = new BufferedOutputStream(Files.newOutputStream(file,CREATE,TRUNCATE_EXISTING));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output));

            writer.write("CurrentTick," + getCurrentTick()); //writes the current tick to the file
            writer.newLine(); 

            /*writer.write("CREDITS," + state.getResourceAmount(ResourceType.CREDITS)); //writes the no. of credits to the file
            writer.newLine();

            writer.write("METAL," + state.getResourceAmount(ResourceType.METAL));
            writer.newLine();

            writer.write("ORE," + state.getResourceAmount(ResourceType.ORE));
            writer.newLine();*/

            for (ResourceType type : ResourceType.values()){
                writer.write(type.name() + "," + state.getResourceAmount(type));
                writer.newLine();
            }
            
            for (Producer p : state.getProducers()){ //loop through all producers
                writer.write(p.toCSV()); //write them in the file
                writer.newLine();
            }

            for (Converter c : state.getConverters()){
                writer.write(c.toCSV());
                writer.newLine();
            }

            for (Consumer con : state.getConsumers()){
                writer.write(con.toCSV());
                writer.newLine();
            }

            writer.flush();
            writer.close(); //close file
            return "Saved " + filename + ".";
        }

        catch(Exception e){
            return "No such file";
        }
    }

    public String load(String filename){
        try{

            Path dataPath = Paths.get("data"); //data directory
            Path file = dataPath.resolve(filename);

            //what if file doesn't exist
            if (!Files.exists(file)){
                return "File not found";
            }
            InputStream input = new BufferedInputStream(Files.newInputStream(file)); //link between program and file
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            currentTick = 0;

            for (ResourceType  r : ResourceType.values()){
                state.updateResource(r, 0);
            }
            
            StringBuilder output = new StringBuilder();
            String s = reader.readLine();
            while (s!=null){ //continue readin until end of file reached
                output.append(s).append("\n");
                for (ResourceType r: ResourceType.values()){
                    if (s.startsWith(r.name() + ",")){ //if we see a resource like "metal,"
                        //split at comma because CSV
                        String [] array = s.split(",");
                        //get amount of that resource
                        int amount = Integer.parseInt(array[1]);
                        state.updateResource(r,amount);
                    }
                }
                //if current line starts with any of these entities we recover them
                if (s.startsWith("Crocodile,")){ 
                    state.getProducers().add(new Crocodile());
                }

                if (s.startsWith("Silk Worm,")){
                    state.getProducers().add(new SilkWorm());
                }
                if (s.startsWith("Snake,")){
                    state.getProducers().add(new Snake());
                }
                if (s.startsWith("Goat,")){
                    state.getProducers().add(new Goat());
                }

                if (s.startsWith("Tanning Machine,")){
                    state.getConverters().add(new TanningMachine());
                }

                if (s.startsWith("Shearing Machine,")){
                    state.getConverters().add(new ShearingMachine());
                }

                s = reader.readLine();
            }

            reader.close();
            return "Loaded " + filename + ":" + output.toString();
        }

        catch(Exception e){
            return "No such file";
        }
    }



}