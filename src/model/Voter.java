
package model;

public class Voter {

    private String voterId;
    private String voterName;
    private boolean hasVoted;

    public Voter(String voterId, String voterName, boolean hasVoted) {
        this.voterId = voterId;
        this.voterName = voterName;
        this.hasVoted = hasVoted;
    }

    public String getVoterId() {
        return voterId;
    }

    public String getVoterName() {
        return voterName;
    }

    public boolean isHasVoted() {
        return hasVoted;
    }
}
