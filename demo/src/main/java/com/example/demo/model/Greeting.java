package com.example.demo.model;

import java.util.concurrent.atomic.AtomicLong;

public class Greeting {
    long id  ;
    String content;
    public Greeting(AtomicLong counter , String content ){
        this.id  =  counter.incrementAndGet();
        this.content = content;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
//    @Override
//    public String toString() {
//        return "Greeting{" +
//                "counter=" + counter +
//                ", name='" + name + '\'' +
//                '}';
//    }
}
