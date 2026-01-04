package com.pollsbyclaude.storage;

import com.pollsbyclaude.model.Option;
import com.pollsbyclaude.model.Poll;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class PollRepository {
    private static final PollRepository INSTANCE = new PollRepository();
    private final Map<Integer, Poll> polls = new ConcurrentHashMap<>();
    private final AtomicInteger idGen = new AtomicInteger(1);

    private PollRepository() {
        // sample poll
        Poll p = createPoll("Quel est votre langage de programmation préféré?", Arrays.asList("Java","Python","JavaScript","C#"));
        polls.put(p.getId(), p);
    }

    public static PollRepository getInstance() { return INSTANCE; }

    public List<Poll> listPolls() { return new ArrayList<>(polls.values()); }

    public Poll createPoll(String question, List<String> options) {
        int id = idGen.getAndIncrement();
        Poll p = new Poll(id, question);
        for (String o: options) p.addOption(o);
        polls.put(id, p);
        return p;
    }

    public Poll getPoll(int id) { return polls.get(id); }

    public boolean deletePoll(int id) { return polls.remove(id) != null; }

    public boolean vote(int pollId, int optionId) {
        Poll p = polls.get(pollId);
        if (p == null) return false;
        Option o = p.getOptionById(optionId);
        if (o == null) return false;
        o.addVote();
        return true;
    }
}
