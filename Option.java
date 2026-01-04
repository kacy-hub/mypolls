package com.pollsbyclaude.model;

public class Option {
    private final int id;
    private final String text;
    private int votes = 0;

    public Option(int id, String text) {
        this.id = id;
        this.text = text;
    }

    public int getId() { return id; }
    public String getText() { return text; }
    public int getVotes() { return votes; }
    public void addVote() { votes++; }
}
