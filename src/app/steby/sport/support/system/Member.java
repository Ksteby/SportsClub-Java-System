package app.steby.sport.support.system;

/**
 * Represents a standard member of the sports club.
 * Inherits all attributes from the Person class.
 *
 * @author Steby
 * @version 1.0
 */
public class Member extends Person {

    /**
     * Constructs a new Member.
     * Calls the superclass (Person) constructor.
     *
     * @param firstName The first name of the member.
     * @param lastName  The last name of the member.
     * @param email     The email address.
     * @param password  The password.
     */
    public Member(String firstName, String lastName, String email, String password) {
        super(firstName, lastName, email, password);
    }
}