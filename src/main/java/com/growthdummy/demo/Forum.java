package com.growthdummy.demo;

public class Forum {
    private Long id;
    private String name;
    private String priority;

    public Forum() {
    }

    public Forum(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
