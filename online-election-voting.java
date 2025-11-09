import java.util.*;

class Voter {
    private String voterId;
    private String name;
    private boolean hasVoted;

    public Voter(String voterId, String name) {
        this.voterId = voterId;
        this.name = name;
        this.hasVoted = false;
    }

    public String getVoterId() {
        return voterId;
    }
    public String getName() {
        return name;
    }
    public boolean hasVoted() {
        return hasVoted;
    }
    public void setHasVoted(boolean voted) {
        this.hasVoted = voted;
    }
}


class Candidate {
    private String candidateId;
    private String name;
    private int voteCount;

    public Candidate(String candidateId, String name) {
        this.candidateId = candidateId;
        this.name = name;
        this.voteCount = 0;
    }

    public String getCandidateId() {
        return candidateId;
    }
    public String getName() {
        return name;
    }
    public int getVoteCount() {
        return voteCount;
    }
    public void addVote() {
        this.voteCount++;
    }
}




class VotingSystem {
    private Map<String, Voter> voters = new HashMap<>();
    private Map<String, Candidate> candidates = new HashMap<>();

    public void registerVoter(String id, String name) {
        voters.put(id, new Voter(id, name));
        System.out.println("Voter registered successfully.");
    }

    public void addCandidate(String id, String name) {
        candidates.put(id, new Candidate(id, name));
        System.out.println("Candidate added successfully.");
    }

    public void vote(String voterId, String candidateId) {
        Voter voter = voters.get(voterId);
        Candidate candidate = candidates.get(candidateId);

        if (voter == null || candidate == null) {
            System.out.println("Invalid voter or candidate.");
            return;
        }

        if (voter.hasVoted()) {
            System.out.println("You have already voted.");
        } else {
            candidate.addVote();
            voter.setHasVoted(true);
            System.out.println("Vote cast successfully.");
        }
    }

    public void showResults() {
        System.out.println("Voting Results:");
        for (Candidate c : candidates.values()) {
            System.out.println(c.getName() + " - " + c.getVoteCount() + " votes");
        }
    }

    public boolean isVoterRegistered(String id) {
        return voters.containsKey(id);
    }

    public boolean isAdmin(String username, String password) {
        return username.equals("admin") && password.equals("admin123");
    }

    public Set<String> getCandidateIds() {
        return candidates.keySet();
    }

    public void listCandidates() {
        System.out.println("Candidates:");
        for (Candidate c : candidates.values()) {
            System.out.println(c.getCandidateId() + ": " + c.getName());
        }
    }
}


public class Main {
    public static void main(String[] args) {
        VotingSystem system = new VotingSystem();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Voting System Menu ---");
            System.out.println("1. Admin Login");
            System.out.println("2. Register Voter");
            System.out.println("3. Voter Login");
            System.out.println("4. Exit");
            System.out.print("Enter option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1:
                    System.out.print("Enter admin username: ");
                    String user = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String pass = scanner.nextLine();
                    if (system.isAdmin(user, pass)) {
                        boolean adminMenu = true;
                        while (adminMenu) {
                            System.out.println("\n--- Admin Panel ---");
                            System.out.println("1. Add Candidate");
                            System.out.println("2. Show Results");
                            System.out.println("3. Back");
                            System.out.print("Enter option: ");
                            int adminOption = scanner.nextInt();
                            scanner.nextLine();

                            switch (adminOption) {
                                case 1:
                                    System.out.print("Candidate ID: ");
                                    String cid = scanner.nextLine();
                                    System.out.print("Candidate Name: ");
                                    String cname = scanner.nextLine();
                                    system.addCandidate(cid, cname);
                                    break;
                                case 2:
                                    system.showResults();
                                    break;
                                case 3:
                                    adminMenu = false;
                                    break;
                            }
                        }
                    } else {
                        System.out.println("Invalid admin credentials.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Voter ID: ");
                    String voterId = scanner.nextLine();
                    System.out.print("Enter Voter Name: ");
                    String voterName = scanner.nextLine();
                    system.registerVoter(voterId, voterName);
                    break;

                case 3:
                    System.out.print("Enter Voter ID: ");
                    String vid = scanner.nextLine();
                    if (system.isVoterRegistered(vid)) {
                        system.listCandidates();
                        System.out.print("Enter Candidate ID to vote: ");
                        String voteFor = scanner.nextLine();
                        system.vote(vid, voteFor);
                    } else {
                        System.out.println("Voter not found. Please register first.");
                    }
                    break;

                case 4:
                    running = false;
                    break;
            }
        }

        System.out.println("Exiting Voting System. Goodbye!");
    }
}
