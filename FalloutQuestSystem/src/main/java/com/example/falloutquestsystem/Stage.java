package com.example.falloutquestsystem;

import java.util.HashMap;
import java.util.Objects;

public class Stage {

    public String stageDescription;
    String onCompletionString;

    String inputChar;
    //Trigger[] trgs;
    HashMap<Trigger, Action> stageActions = new HashMap<>();

    public void doStageAction(String action, String input){
        HashMap.Entry<Trigger, Action> firstEntry = stageActions.entrySet().iterator().next();
        firstEntry.getKey().execute(input);
        //This is uh... this is uh........
        //Just grabbing the first stage and item?
    }

//A stage will have a bunch of rules, essentially like the stageActions variables here.

    public boolean onInput(String input) {
        if (Objects.equals(input, inputChar)){
            //System.out.println("Input accepted");
            System.out.println("Stage completed");
            return true;
        }
        return false;
    }

    public boolean onStart(){
        return false;
    }

    public boolean onFinish(){
        return false;
    }

    public void printStageActions(){
        for (Trigger trg: stageActions.keySet()){
            trg.print();
            stageActions.get(trg).Print();
        }
    }
}
