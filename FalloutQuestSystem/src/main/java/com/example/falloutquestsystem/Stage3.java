package com.example.falloutquestsystem;

import java.util.Objects;

public class Stage3 extends Stage{
    public boolean onInput(String input){
        if (Objects.equals(input, "c")){
            System.out.println("Input accepted");
            System.out.println("Stage completed");
            return true;
        }
        else{
            System.out.println("Input invalid");
            System.out.println("Stage not yet completed");
            return false;
        }
    }
}
