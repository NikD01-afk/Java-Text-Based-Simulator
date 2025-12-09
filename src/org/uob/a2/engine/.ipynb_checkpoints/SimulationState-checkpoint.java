package org.uob.a2.engine;

import org.uob.a2.model.*;

import java.util.List;
import java.util.ArrayList;

import java.util.EnumMap;
import java.util.Map;
import org.uob.a2.model.ExoticJacket;

public class SimulationState {

    private List<Producer> producers;
    private List<Converter> converters;
    private List<Consumer> consumers;
    private Map<ResourceType, Integer> inventory = new EnumMap<>(ResourceType.class);
    private List<Map<ResourceType, Integer>> resourceHistory = new ArrayList<>();

    //constructor
    public SimulationState(){
        this.producers = new ArrayList<>();
        this.converters = new ArrayList<>();
        this.consumers = new ArrayList<>();
        //this.consumers.add(new ExoticJacket());
    }

    public List<Producer> getProducers() {
        return producers;
    }

    public List<Converter> getConverters() {
        return converters;
    }

    public List<Consumer> getConsumers() {
        return consumers;
    }

    //required methods
    public void updateResource(ResourceType resource, int amount){
        inventory.put(resource, amount); //Used hashmap put method for updating resources
    }

    //adding resource
    public void addResource(ResourceType resource, int amount){
        inventory.put(resource, amount +(inventory.getOrDefault(resource,0)));
    }

    //get resource amount
    public int getResourceAmount(ResourceType resource){
        return inventory.getOrDefault(resource, 0); //gets resource amount.If it doesn't exist returns 0
    }

    public boolean removeResource(ResourceType resource, int amount){
        int currentAmount = inventory.getOrDefault(resource,0); //basically the getResourceAmount method
        if (amount<=currentAmount){
            inventory.put(resource, currentAmount-amount); //subtract current amount by amount
            return true;
        }
        else{
            return false;
        }
    }

    //update history
    public void updateHistory(){
        Map<ResourceType, Integer> copy = new EnumMap<>(ResourceType.class); //new map created

        for (ResourceType type : ResourceType.values()) { //loop
            copy.put(type, inventory.getOrDefault(type, 0)); //adds the current resource if it exists
        }

        resourceHistory.add(copy);
    }

    public List<Map<ResourceType, Integer>> getHistory(){
        return resourceHistory;
    }

    
}