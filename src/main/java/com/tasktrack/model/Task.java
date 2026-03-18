package com.tasktrack.model;

public class Task {
    private int id;
    private String title;
    private String description;
    private boolean done;

    public Task(String title, String description){
        this.title = title;
        this.description = description;
        this.done = false;
    }

    public Task(int id, String title, String description, boolean done){
        this.id = id;
        this.title = title;
        this.description = description;
        this.done = done;
    }

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getTitle(){
        return this.title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getDescription(){
        return this.description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public boolean getDone(){
        return this.done;
    }

    public void setDone(boolean done){
        this.done = done;
    }

}
