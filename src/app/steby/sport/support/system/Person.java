package app.steby.sport.support.system;

/**
 * Represents a generic person within the sports club system.
 * This is the base class for all users (Members and Admins).
 *
 * @author Steby
 * @version 1.0
 */
public class Person {
    protected String firstName;
    protected String lastName;
    protected String email;
    protected String password;

    /**
     * Constructs a new Person with the specified personal details.
     *
     * @param firstName The first name of the person.
     * @param lastName  The last name of the person.
     * @param email     The email address (used as a unique identifier/login).
     * @param password  The password for authentication.
     */
    public Person(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    /**
     * Returns a string representation of the person.
     * Overrides the default method to display readable names instead of memory addresses.
     *
     * @return A formatted string containing the First Name, Last Name, and Email.
     */
    @Override
    public String toString() {
        return this.firstName + " " + this.lastName + " (" + this.email + ")";
    }
}
