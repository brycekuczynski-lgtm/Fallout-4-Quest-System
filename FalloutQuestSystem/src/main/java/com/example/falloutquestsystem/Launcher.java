package com.example.falloutquestsystem;

import java.lang.reflect.InvocationTargetException;
import java.util.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Launcher {

    //Everything here has gone into trying to set up trying to get it all to be more extensible.
    //I.E. the Actions are created from values paired together in a HashMap
    //I think I'm absolutely going to retool this to fit the project better
    //But for now, it can take a relatively smaller amount of boilerplate to write quest elements.
    //throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException
    public static void main(String[] args) {
        //String jsonString = "{\"name\":\"Alice\", \"age\":30}";
        //String jsonString = "{\"name\":\"Alex\", \"age\":30}";

        //Okay import hell was annoying
        //I need to start abstracting the Action creation process, starting by creating a hashmap with a String and a... String, I guess.
        Map<String, String> sampleActionMap = c("PRINT", "Stage Completed");//Map.of("action", "PRINT", "data", "Stage completed");
        Action act = new Action(sampleActionMap.get("action"), sampleActionMap.get("data"));
        ArrayList actList = new ArrayList<>();
        actList.add(c("PRINT", "Stage Completed"));
        actList.add(c("PRINT", "Stage Completed"));
        ArrayList<Action> nextList = (ArrayList<Action>) createActions(actList);
        //for (Action i : nextList) {
          //  System.out.println(i);
        //}
        //Between here and previous comment, it's scrappable
        Scanner scnr = new Scanner(System.in);
        Quest q = new Quest();
        //Can start adding things to the start quest system.
        //Giving it arguments
        HashMap<Trigger, Action> stageActions1 = new HashMap<>();
        stageActions1.put(new Trigger("ONINPUTRECEIVED", "a"), new Action("PRINT", "Stage completed"));
        HashMap<Trigger, Action> stageActions2 = new HashMap<>();
        stageActions2.put(new Trigger("ONINPUTRECEIVED", "b"), new Action("PRINT", "Stage completed"));
        ArrayList<HashMap<Trigger, Action>> stages = new ArrayList<>();

        //What do I do from here?
        //We have a String: String pairing that could be passed around.
        //We just need a way to add the triggers for pairing.
        //stage: {"stagedata": [], "triggers": [{"trigger": "ONINPUTRECEIVED", "data": "a"}], "actions": [{"action": "PRINT", "data": "Stage completed"}]}}
        stages.add(stageActions1);
        stages.add(stageActions2);
        q.startQuest(stages);
        //q.testing();
        while (true) {
            System.out.println(q.returnQuestDetails());
            System.out.println("Input here: ");
            String input = scnr.next();
            if (Objects.equals(input, "e")) {
                break;
            }
            boolean result = q.onInput(input);
            if (result){
                break;
            }
        }
    }

    public static void processQuest(Quest quest, String input){

    }

    public static List<Action> createActions(ArrayList<Map<String, String>> actList){
        List<Action> list = new ArrayList<>();
        for (Map<String, String> i : actList) {
            list.add(new Action(i.get("action"), i.get("data")));
        }
        //Instantiate as many actions as we have data for. So for a JSON of Prints
        return list;
    }
    //Function because I'm lazy, meant for creating debug work faster
    public static Map<String, String> c(String action, String data){
        Map<String, String> map = Map.of("action", action, "data", data);
        return map;
    }
}
