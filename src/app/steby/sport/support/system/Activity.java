package app.steby.sport.support.system;

import java.util.ArrayList;

/**
 * Represents a generic activity (like a Course or a Competition) in the sports club.
 * Manages the list of participants enrolled in this activity.
 *
 * @author Steby
 * @version 1.0
 */
public class Activity {

    /** The name of the activity */
    protected String name;

    /** The list of people registered for this activity */
    protected ArrayList<Person> participants;

    /**
     * Constructs a new Activity with a specific name.
     * Initializes an empty list of participants.
     *
     * @param name The name of the activity (e.g., "Tennis", "Zumba").
     */
    public Activity(String name) {
        this.name = name;
        this.participants = new ArrayList<Person>();
    }

    /**
     * Registers a person to this activity.
     * Checks if the person is already registered to avoid duplicates.
     *
     * @param p The person to register.
     */
    public void registerParticipant(Person p) {
        if (!this.participants.contains(p)) {
            this.participants.add(p);
            System.out.println("Success: " + p.firstName + " has been registered for " + this.name);
        } else {
            System.out.println("Error: This person is already registered!");
        }
    }

    /**
     * Unsubscribes (removes) a person from this activity.
     *
     * @param p The person to remove from the list.
     */
    public void removeParticipant(Person p) {
        if (this.participants.contains(p)) {
            this.participants.remove(p);
            System.out.println("Success: Registration canceled for " + this.name);
        } else {
            System.out.println("Error: This person was not registered.");
        }
    }

    /**
     * Returns a string representation of the activity.
     * Used for the final report.
     *
     * @return A string with the activity name and participant count.
     */
    @Override
    public String toString() {
        return this.name + " (" + this.participants.size() + " participants) : " + this.participants;
    }
}