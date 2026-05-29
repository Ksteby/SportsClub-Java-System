package app.steby.sport.support.system;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

/**
 * The main entry point for the Sports Club simulation.
 * Executes the scenario: Creation, Admin actions, Member actions, and Reporting.
 *
 * @author Steby
 * @version 1.0
 */
public class Main {

    /**
     * The main method that runs the simulation.
     *
     * @param args Command line arguments (not used here).
     */
    public static void main(String[] args) {

        // START OF SECURITY BLOCK FOR FILE I/O
        try {
            // 1. Prepare the file writer (The Pen)
            FileWriter fw = new FileWriter("journal.txt");
            PrintWriter myLogger = new PrintWriter(fw);

            // 2. Create the Club system, injecting the logger
            SportsClub myClub = new SportsClub(myLogger);

            // 3. Create characters (Objects)
            Admin admin1 = new Admin("Steby", "Kemo", "kemosteby@gmail.com", "pass123");
            Member socio1 = new Member("Mario", "Rossi", "mario@email.com", "1234");
            Member socio2 = new Member("Luigi", "Verdi", "luigi@email.com", "5678");
            Member socio3 = new Member("Luca", "Cavallo", "luca@email.com", "9045");

            // Create activities
            Course myCourse = new Course("Tennis");
            Competition competition = new Competition("Handball tournament");

            // 4. SCENARIO: Admin manages the club (Step 2 of instructions)
            System.out.println("--- Adding members ---");
            myClub.addMember(admin1);
            myClub.addMember(socio1);
            myClub.addMember(socio2);
            myClub.addMember(socio3);

            System.out.println("--- Deletion of a member ---");
            myClub.removeMember(socio2); // Luigi is removed

            // 5. SCENARIO: Activity Registration
            // We select a member (Mario)
            if (myClub.memberList.size() > 1) {
                Person selectedMember = myClub.memberList.get(1);

                // Action A: Registration
                myCourse.registerParticipant(selectedMember);
                // Manual logging for activity actions
                myLogger.println("Action : " + selectedMember.firstName + " registered for Tennis.");

                // Action B: Unsubscribing
                myCourse.removeParticipant(selectedMember);
                // Manual logging
                myLogger.println("Action : " + selectedMember.firstName + " canceled his registration for Tennis.");

                // Action C: Registering again to show something in final report
                competition.registerParticipant(selectedMember);
                myLogger.println("Action : " + selectedMember.firstName + " registered for Handball.");
            }

            // 6. INTERACTION: Search functionality (Step 3 of instructions)
            Scanner keyBoard = new Scanner(System.in);
            System.out.println("\nWhat name do you want to check in the club ?");
            String enterUser = keyBoard.nextLine();

            myClub.searchMember(enterUser);
            keyBoard.close();

            // 7. FINAL REPORT (Step 5 of instructions) - MANDATORY
            System.out.println("\n=========================================");
            System.out.println("          FINAL SIMULATION REPORT        ");
            System.out.println("=========================================");

            // Display all members
            System.out.println("--> Club Members List:");
            for (Person p : myClub.memberList) {
                System.out.println("   - " + p.toString());
            }

            // Display activities status
            System.out.println("\n--> Activities Status:");
            System.out.println("   - " + myCourse.toString());
            System.out.println("   - " + competition.toString());

            // 8. FINAL: Close the file
            myLogger.close();
            System.out.println("\nSimulation complete. All actions saved in journal.txt");

        } catch (IOException e) {
            System.out.println("CRITICAL ERROR: Could not write to file. " + e.getMessage());
        }
    }
}