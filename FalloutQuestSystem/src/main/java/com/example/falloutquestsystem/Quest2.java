package com.example.falloutquestsystem;

public class Quest2 extends Quest{

    public void startQuest(){
        stages.add(new Stage3());
        nextCurrentStage = stages.get(0);
    }
}
