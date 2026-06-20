package com.example.falloutquestsystem;

import java.util.Objects;

public class Stage1 extends Stage{

    String stageDescription = "Type a";

    String inputChar;
    public boolean onInput(String input){
        if (Objects.equals(input, inputChar)){
            //System.out.println("Input accepted");
            System.out.println("Stage completed");
            return true;
        }
        if (Objects.equals(input, "t")){
            System.out.println("Input accepted");
            System.out.println("Incorrect");
            return false;
        }
        else{
            System.out.println("Input invalid");
            System.out.println("Stage not yet completed");
            return false;
        }
    }

    @Override
    public boolean onStart() {
        System.out.println("Stage 1 has started");
        return super.onStart();
    }

    @Override
    public boolean onFinish() {
        System.out.println("Stage 1 has finished");
        return false;
    }
}
