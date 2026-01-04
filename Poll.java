package com.pollsbyclaude.model;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Poll {
    private final int id;
    private String question;
    private final List<Option> options = new ArrayList<>();
    private final AtomicInteger optionIdGen = new AtomicInteger(1);

    public Poll(int id, String question) {
        this.id = id;
        this.question = question;
    }

    public int getId() { return id; }
    public String getQuestion() { return question; }
    public void setQuestion(String q) { this.question = q; }
    public List<Option> getOptions() { return options; }

    public Option addOption(String text) {
        Option o = new Option(optionIdGen.getAndIncrement(), text);
        options.add(o);
        return o;
    }

    public Option getOptionById(int optId) {
        for (Option o: options) if (o.getId() == optId) return o;
        return null;
    }
}
