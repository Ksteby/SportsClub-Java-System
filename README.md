# Sports Club Management System 

A Java console application simulating the management of a sports club. This project demonstrates core Object-Oriented Programming (OOP) concepts, including inheritance, encapsulation, and automated file logging.

##  Features

* **Member Management:** Add and remove members and administrators.
* **Activity Registration:** Enroll members in specific courses or competitions.
* **Search Functionality:** Find members easily by their name.
* **Automated Logging:** Every critical action (adding/removing members, registrations) is automatically logged into a `journal.txt` file using Java's File I/O system.
* **Final Reporting:** Generates a structured summary of all members and activities at the end of the simulation.

## Technical Highlights

* **Language:** Java
* **Concepts Used:** * Class Inheritance (`Person` -> `Member` -> `Admin`)
    * Polymorphism & Encapsulation
    * Exception Handling (`try-catch` for I/O operations)
    * File Writing (`FileWriter` & `PrintWriter`)

##  How to Run

You can run the pre-compiled `.jar` file directly from your terminal.

1. Clone this repository.
2. Navigate to the project root directory (`System_supporting_sports_club`).
3. Execute the following command in your terminal (make sure Java is installed):

```bash
java -jar Progetto.jar
```
4.Check the generated journal.txt file to see the automated logs of the simulation.

👤 **Author**
Steby Kemo Touohou - Initial work