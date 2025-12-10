package org.uob.a2;
import org.uob.a2.engine.*;
import org.uob.a2.parser.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner inputDevice = new Scanner(System.in);
        boolean running = true;
        
        //objects
        SimulationState state = new SimulationState();
        Engine engine = new Engine(state);
        Context ctx = new Context(engine,state);
        System.out.println("WELCOME to the Simulation");
        Parser parser = new Parser();

        while (running){
            System.out.print("[" + ctx.engine().getCurrentTick() + "]" + "Enter Command> ");
            String userInput = inputDevice.nextLine().trim().toLowerCase();
            Command cmd = parser.parse(userInput); //call parse method from parser class
            //then we must execute it
            String result = cmd.execute(ctx);
            System.out.println(result);

            //what if the user types quit
            if (cmd instanceof QuitCommand){
                System.out.println("Simulation ending.....");
                running = false;
            }
        }
    }
   
} 