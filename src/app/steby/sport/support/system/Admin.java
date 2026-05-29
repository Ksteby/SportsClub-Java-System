package app.steby.sport.support.system;

/**
 * Represents an administrator of the sports club.
 * An Admin is a special type of Member who has management privileges.
 *
 * @author Steby
 * @version 1.0
 */
public class Admin extends Member {

    /**
     * Constructs a new Administrator.
     * Calls the superclass (Member/Person) constructor.
     *
     * @param firstName The first name of the admin.
     * @param lastName  The last name of the admin.
     * @param email     The email address.
     * @param password  The password.
     */
    public Admin(String firstName, String lastName, String email, String password) {
        super(firstName, lastName, email, password);
    }
}