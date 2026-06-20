package com.example.falloutquestsystem;

import java.util.Objects;

public class Stage2 extends Stage{
    String stageDescription = "Type b";

    String inputChar = "b";
    public boolean onInput(String input){
        if (Objects.equals(input, inputChar)){
            System.out.println("Input accepted");
            System.out.println("Stage completed");
            System.out.println(onCompletionString);
            return true;
        }
        else{
            System.out.println("Input invalid");
            return false;
        }
    }
}
