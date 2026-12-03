import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Player {

    private String name;
    private String position;
    private String club;
    private int age;
    private int overall;
    private int shooting;
    private int pace;
    private int passing;
    private int stamina;

    // Parameterized constructor
    @SuppressWarnings("OverridableMethodCallInConstructor")
    public Player(String name, String position, String club, int age, int shooting, int pace, int passing, int stamina) {
        this.name = name;
        this.position = position;
        this.club = club;
        setAge(age);
        setShooting(shooting);
        setPace(pace);
        setPassing(passing);
        setStamina(stamina);
        updateOverall();
    }

    // Default constructor
    public Player() {
    }

    // Getters
    public String getName() {
        return this.name;
    }

    public String getPosition() {
        return this.position;
    }

    public String getClub() {
        return this.club;
    }

    public int getAge() {
        return this.age;
    }

    public int getOverall() {
        return this.overall;
    }

    public int getShooting() {
        return this.shooting;
    }

    public int getPace() {
        return this.pace;
    }

    public int getPassing() {
        return this.passing;
    }

    public int getStamina() {
        return this.stamina;
    }

    // Setters for player information
    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setClubName(String club) {
        this.club = club;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be positive.");
        }
    }

    // Validate attributes between 0 and 100
    public void setShooting(int shooting) {
        if (shooting >= 0 && shooting <= 100) {
            this.shooting = shooting;
            updateOverall();
        } else {
            System.out.println("Shooting must be between 0 and 100.");
        }
    }

    public void setPace(int pace) {
        if (pace >= 0 && pace <= 100) {
            this.pace = pace;
            updateOverall();
        } else {
            System.out.println("Pace must be between 0 and 100.");
        }
    }

    public void setPassing(int passing) {
        if (passing >= 0 && passing <= 100) {
            this.passing = passing;
            updateOverall();
        } else {
            System.out.println("Passing must be between 0 and 100.");
        }
    }

    public void setStamina(int stamina) {
        if (stamina >= 0 && stamina <= 100) {
            this.stamina = stamina;
            updateOverall();
        } else {
            System.out.println("Stamina must be between 0 and 100.");
        }
    }

    // Calculate average skill
    public double calculateAverageSkill() {
        return (this.pace + this.shooting + this.passing + this.stamina) / 4.0;
    }

    // Update overall rating after attribute changes
    public int updateOverall() {
        this.overall = (int) Math.round(calculateAverageSkill());
        return this.overall;
    }

    // Training methods: increase an attribute by 2, maximum 100
    public int trainShooting() {
        this.shooting = Math.min(100, this.shooting + 2);
        updateOverall();
        return this.shooting;
    }

    public int trainPace() {
        this.pace = Math.min(100, this.pace + 2);
        updateOverall();
        return this.pace;
    }

    public int trainPassing() {
        this.passing = Math.min(100, this.passing + 2);
        updateOverall();
        return this.passing;
    }

    public int trainStamina() {
        this.stamina = Math.min(100, this.stamina + 2);
        updateOverall();
        return this.stamina;
    }

    // Display profile
    public void displayProfile() {
        System.out.println("Name: " + this.name);
        System.out.println("Position: " + this.position);
        System.out.println("Club: " + this.club);
        System.out.println("Age: " + this.age);
        System.out.println("Overall: " + this.overall);
        System.out.println("Pace: " + this.pace);
        System.out.println("Shooting: " + this.shooting);
        System.out.println("Passing: " + this.passing);
        System.out.println("Stamina: " + this.stamina);
    }
}

class Tracker extends Player {
    private int appearances = 0;
    private int goals = 0;
    private int assists = 0;
    @SuppressWarnings("FieldMayBeFinal")
    private double[] matchRatings = new double[38];

    // Child Constructor
    public Tracker(String name, String position, String club, int age, int shooting, int pace, int passing, int stamina){
        super(name, position, club, age, shooting, pace, passing, stamina);
    }

    public void playMatch(int goals, int assists, double ratings){
        if (goals >= 0 && assists >= 0 && (ratings >= 0.0 && ratings <= 10.0) && appearances < 38){
            
            matchRatings[appearances] = ratings;
            
            this.appearances += 1;
            this.goals += goals;   
            this.assists += assists; 
        }
    }

    // Getters
    public int getGoals(){
        return this.goals;
    }
    public int getAssists(){
        return this.assists;
    }
    public int getAppearances(){
        return this.appearances;
    }
    public double getGoalsPerAppearance(){
        double GPA = 0;
        if (getAppearances() > 0){
            GPA = (double) getGoals() / getAppearances();
        }
        return GPA;
    }
    
    public double calculateAverageRating(){
        if (getAppearances() == 0) {
            return 0.0;
        }

        double sum = 0.0;
        for (int i = 0; i < getAppearances(); i++) {
            sum += matchRatings[i];
        }
        return sum / getAppearances();
    }

    public void displaySeasonStats(){
        System.out.println( "=".repeat(8) + " PLAYER SEASON STATS " + "=".repeat(8));
        System.out.println( " Name:                  " + this.getName());
        System.out.println( " Appearances:           " + this.getAppearances());
        System.out.println( " Goals:                 " + this.getGoals());
        System.out.println( " Goals per Appearances: " + String.format("%.2f", this.getGoalsPerAppearance()));
        System.out.println( " Assists:               " + this.getAssists());
        System.out.println( " Average Ratings:       " + String.format("%.2f", this.calculateAverageRating())+ "\n");
    }
}
class MatchDay{
    String homeTeam;
    String awayTeam;
    int homeTeamScore;
    int awayTeamScore;
    int matchDuration = 90;


    public MatchDay(String homeTeam, String awayTeam, int homeTeamScore, int awayTeamScore, int matchDuration){
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeTeamScore = homeTeamScore;
        this.awayTeamScore = awayTeamScore;
        this.matchDuration = matchDuration;
    }

    public void simulateMatch() {

        this.homeTeamScore = 0;
        this.awayTeamScore = 0;

        System.out.println("=========And its show Time!========= " + this.homeTeam + " vs " + this.awayTeam + "\n");


        // Array Object of player - so as to be able to include goal scorers 
        Tracker[] track = new Tracker[4];
        track[0] = new Tracker("Anthony", "LW", "Leeds", 21, 77, 78, 78, 80);
        track[1] = new Tracker("Williams", "LW", "Leeds", 29, 97, 78, 78, 80);
        track[2] = new Tracker("Jake", "ST", "Spurs", 24, 79, 78, 78, 80);
        track[3] = new Tracker("Green", "DM", "Spurs", 21, 77, 78, 78, 80);

        // A random object rand is created from the java utility Random class
        Random rand = new Random();

        // Array to keep track of goal and one for assists 
        int[] matchGoals = new int[track.length];
        int[] matchAssists = new int[track.length];

        // For loop - simulates match including goals, goal scorers, events like yellow cards, red cards. This is made possible using randomness.
        for (int minute = 1; minute <= matchDuration; minute++) {
            
            // eventChance a value probability evaluation
            int eventChance = rand.nextInt(100);

            // goals, simulate goals and goal scorers 
            if (eventChance < 3) {
                boolean isHomeGoal = rand.nextBoolean(); // generates between 0 and 1
                String scoringTeam;

                if (isHomeGoal) {
                    this.homeTeamScore++;
                    scoringTeam = this.homeTeam;
                } else {
                    this.awayTeamScore++;
                    scoringTeam = this.awayTeam;
                }

                // 1. Collect all players from the scoring team
                List <Tracker> eligibleScorers = new ArrayList<>();
                List <Tracker> eligibleAssisters = new ArrayList<>();

                for (Tracker player : track) {
                    // If a player in the track array, is in the scoring team, then add that player to the eligibleScorers list
                    if (player.getClub().equals(scoringTeam)) {
                        eligibleScorers.add(player);
                    }
                    
                }

                /* To pick one random player from that list at random, first check if list is not empty if not
                then using the .nextInt() method of random, choose a random interger based on the size of the list 
                */
                if (!eligibleScorers.isEmpty()) {
                    Tracker scorer = eligibleScorers.get(rand.nextInt(eligibleScorers.size()));

                    for (int i = 0; i < track.length; i++){
                        if (track[i] == scorer){
                            matchGoals[i]++;
                            break;
                        }
                    }

                    for (Tracker track1 : track) {
                        if (track1.getClub().equals(scoringTeam) && track1 != scorer) {
                            eligibleAssisters.add(track1);
                        }
                    }

                    if (!eligibleAssisters.isEmpty()){
                        Tracker assister = eligibleAssisters.get(rand.nextInt(eligibleAssisters.size()));

                        for (int i = 0; i < track.length; i++) {
                            
                            if (track[i] == assister){
                                matchAssists[i]++;
                                break;
                            }
                            
                        }
                    }
                        

                    System.out.println(minute + "' - Goal! " + scorer.getName() + " (" + scoringTeam + ") "
                        + this.homeTeam + " " + this.homeTeamScore + " - "
                        + this.awayTeam + " " + this.awayTeamScore
                    );
                } else {
                    // Fallback if no players in 'track' belong to scoringTeam
                    System.out.println(minute + "' - Goal! " + this.homeTeam + " " + this.homeTeamScore + " - "
                        + this.awayTeam + " " + this.awayTeamScore
                    );
                }

            // Yellow card offenses based on chances less than 8%
            } else if (eventChance < 8) {
                String bookedTeam = rand.nextBoolean() ? this.homeTeam : this.awayTeam;
                System.out.println(minute + "' - YELLOW CARD for " + bookedTeam + ".");
            }
            // ~1% chance for a red card
            else if (eventChance == 8) {
                String sentOffTeam = rand.nextBoolean() ? this.homeTeam : this.awayTeam;
                System.out.println(minute + "' - RED CARD! A player from " + sentOffTeam + " is sent off!");
            }
            // ~6% chance for a near-miss / big save to add flavor
            else if (eventChance < 15) {
                String attackingTeam = rand.nextBoolean() ? this.homeTeam : this.awayTeam;
                System.out.println(minute + "' - Close call! Great save!!!!! " + attackingTeam + ".");
            }

            // Halftime marker
            if (minute == 45) {
                System.out.println("\n--- HALF TIME: " + this.homeTeam + " " + this.homeTeamScore + " - "
                        + this.awayTeamScore + " " + this.awayTeam + " ---\n");
            }
            
        }

        for (int i = 0; i < track.length; i++){
            track[i].playMatch(matchGoals[i], matchAssists[i], 7.0);
        }
        for (Tracker player : track) {
            player.displaySeasonStats();
        }
    
        System.out.println("\n=========== FULL TIME ===========");
        System.out.println("Final Score: " + this.homeTeam + " " + this.homeTeamScore + " - " + this.awayTeamScore + " " + this.awayTeam);

        if (this.homeTeamScore > this.awayTeamScore) {
            System.out.println("\nA wonderful home win " + this.homeTeam + "\n");
        }else if(this.homeTeamScore < this.awayTeamScore){
            System.out.println("\nAnd they snatch the win away from home " + this.awayTeam + "\n");
        }else{
            System.out.println("\nAnd it ends in a Draw\n");
        }
    }


}


public class Match {
    public static void main(String[] args){

        MatchDay match = new MatchDay("Leeds", "Spurs", 0, 0, 
        90);
        match.simulateMatch();

        MatchDay day2 = new MatchDay("Hull", "Brentford", 0, 0, 
        90);
        match.simulateMatch();

    }
}
