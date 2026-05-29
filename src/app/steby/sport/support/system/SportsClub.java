package app.steby.sport.support.system;

import java.util.ArrayList;
import java.io.PrintWriter;

/**
 * Represents the central system of the Sports Club.
 * Manages the list of members and handles automatic file logging.
 *
 * @author Steby
 * @version 1.0
 */
public class SportsClub {

    /** List of all members in the club */
    public ArrayList<Person> memberList;

    /** The logger used to write actions to the file */
    private final PrintWriter logger;

    /**
     * Constructs a new SportsClub system.
     *
     * @param logger The PrintWriter object used to write log entries to a file.
     */
    public SportsClub(PrintWriter logger) {
        this.memberList = new ArrayList<Person>();
        this.logger = logger;
    }

    /**
     * Adds a new member to the club and logs the action.
     *
     * @param p The person to add to the club.
     */
    public void addMember(Person p) {
        this.memberList.add(p);
        // Automatic logging
        if (this.logger != null) {
            this.logger.println(" New member added : " + p.toString());
            this.logger.flush();
        }
    }

    /**
     * Removes a member from the club and logs the action.
     *
     * @param p The person to remove.
     */
    public void removeMember(Person p) {
        this.memberList.remove(p);
        if (this.logger != null) {
            this.logger.println("[AUTO] Member removed : " + p.toString());
            this.logger.flush();
        }
    }

    /**
     * Searches for a member by name and prints the result to the console.
     *
     * @param nameToFind The last name (or part of the name) to search for.
     */
    public void searchMember(String nameToFind) {
        boolean found = false;
        System.out.println(">>> Search results for: " + nameToFind);

        for (Person p : this.memberList) {
            if (p.lastName.equalsIgnoreCase(nameToFind) || p.firstName.equalsIgnoreCase(nameToFind)) {
                System.out.println("FOUND: " + p.toString());
                found = true;
            }
        }

        if (!found) {
            System.out.println("NOT FOUND: No member found with the name " + nameToFind);
        }
    }
}




