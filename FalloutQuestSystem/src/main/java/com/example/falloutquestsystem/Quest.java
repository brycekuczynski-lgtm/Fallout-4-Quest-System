package com.example.falloutquestsystem;

import java.lang.reflect.InvocationTargetException;
import java.util.*;


class QuestDefinition{
    String QuestName;

}

class Trigger {


    TriggerType triggerType;

    //public Trigger()
    String inputChar;

    public Trigger(String triggerType, String inputChar) {
        TriggerType trigger =
                TriggerType.valueOf(triggerType.toUpperCase());
        this.triggerType = trigger;
        this.inputChar = inputChar;
    }

    //IDEA Consideration to execute = TriggerType + Stagenumber
    public boolean onStart() {
        return false;
    }

    public boolean onFinish() {
        return false;
    }

    //This keeps triggering the first
    public boolean onInput(String input) {
        if (Objects.equals(input, inputChar)) {
            //System.out.println("Input accepted");
            System.out.println("Stage completed FROM TRIGGER");
            return true;
        }
        System.out.println("Stage Not Completed FROM TRIGGER");
        return false;
    }

    public boolean execute(String input) {
        switch (triggerType) {
            case ONSTART:
                return onStart();
            case ONCOMPLETE:
                return onFinish();
            case ONINPUTRECEIVED:
                return onInput(input);
            default:
                return false;
        }
    }

    public void print(){
        System.out.println("This trigger will go off on " + triggerType + " and it's input character is " + inputChar);
    }
}

class Action{
    ActionType actionType;
    String data;

    public Action(String actionType, String data){
        ActionType _actionType =
                ActionType.valueOf(actionType.toUpperCase());
        this.actionType = _actionType;
        this.data = data;
    }

    public void execute(){
        switch (actionType){
            case PRINT:
                System.out.println(data);
            case ADVANCE:

        }
    }

    public void Print(){
        System.out.println("This action is " + actionType + " and the data is " + data);
    }
}

class Rule{
    Trigger trigger;
    ArrayList<Action> actions;
}

class QuestState{

}

public class Quest {

    int currentStage = 0;
    Stage nextCurrentStage;
    LinkedList<Stage> stages = new LinkedList<Stage>();

    //Can now move some stuff into this file again. Or maybe to put them somewhere else?
    int stagesLength = 0;
    // throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException
    public void startQuest(ArrayList stage){

        //Need to clean this up; Currently it's able to add stage actions dynamically
        //But it can be really easily replaced with a for loop/while loop
        //For hashmap in the array list, add a stage and create it with triggers and code
        //i'm sleepy, the
        System.out.println(stage);
        for (Object item: stage){
            Stage stg = new Stage();
            stg.stageActions = (HashMap<Trigger, Action>) item;
            stages.add(stg);
            stagesLength++;
            System.out.println("New stage initialized");
            stg.printStageActions();
        }
        //stages.add(new Stage()); stages.add(new Stage());
        nextCurrentStage = stages.get(0);
        //nextCurrentStage.stageActions = stageActions1;
        //nextCurrentStage.inputChar = "a"; nextCurrentStage.stageDescription = "Type a";
        //stages.get(1).stageActions = stageActions2;
        //stages.get(1).inputChar = "b"; stages.get(1).stageDescription = "Type b";
        currentStage = 0;
        //System.out.println(stagesLength);

        //stages.getLast().onCompletionString = endText;
    }

    public void testing(){
        String triggerString = "onInputReceived";
        TriggerType trigger =
                TriggerType.valueOf(triggerString.toUpperCase());
        Trigger trg = new Trigger(triggerString, "a");
        Action act = new Action("PRINT", "a");
        nextCurrentStage.stageActions.put(trg, act);
        System.out.println(trigger);
    }

    String questName = "Test Quest";
    String stage2Description = "Type b";
    String stageDescription = "Type a";

    public String returnQuestDetails(){
        return "----------------------------------------------------------------------------\n" +
                "Quest Name: " + questName + "\n" + "Stage Name: " + currentStage + "\n" + "Objective: " + stageDescription ;
    }

    //Okay, now I know what is happening.
    //We need to make this be able to cause stage advance from an action.
    public boolean onInput(String input){

        nextCurrentStage.doStageAction("INPUT", input);
        if (nextCurrentStage.onInput(input)) {
            if (currentStage != stagesLength) {
                advanceStage();
            } else {
                return true;
            }
        }
        return false;
    }

    private void advanceStage(){
            nextCurrentStage.onFinish();
            currentStage += 1;
            stageDescription = stages.get(currentStage).stageDescription;
            nextCurrentStage = stages.get(currentStage);
            nextCurrentStage.onStart();
            nextCurrentStage.printStageActions();
    }
}
