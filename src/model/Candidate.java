
package model;

public class Candidate {

    private int id;
    private String name;
    private int totalVotes;

    public Candidate(int id, String name, int totalVotes) {
        this.id = id;
        this.name = name;
        this.totalVotes = totalVotes;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTotalVotes() {
        return totalVotes;
    }
}
