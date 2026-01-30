package com.example.coral.dto;

public class HelloResponse {
    private String message;
    private String datum;

    public HelloResponse(String message, String datum) {
        this.message = message;
        this.datum = datum;
    }

    public String getMessage(){
        return message;
    }

    public String getDatum(){
        return datum;
    }
}
