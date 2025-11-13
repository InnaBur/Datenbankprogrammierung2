package org.example.Kleidtausch;

public class SQLHelper {

    public static final String createPersonTable =
            "CREATE TABLE IF NOT EXISTS Person (" +
                    "id INTEGER PRIMARY KEY, " +
                    "Name TEXT NOT NULL, " +
                    "LastName TEXT NOT NULL" +
                    ");";

    public static final String insertPerson =
            "INSERT INTO Person (Name, LastName) VALUES (?, ?);";


    public static final String selectAllPersons =
            "SELECT * FROM Person;";

    public static final String createKleidTable =
            "CREATE TABLE IF NOT EXISTS Kleiderschrank (" +
                    "kleidId INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "title TEXT NOT NULL," +
                    "amount INTEGER NOT NULL" +
                    ");";

    public static final String insertKleid =
            "INSERT INTO Kleiderschrank (title, amount) VALUES (?, ?);";

    public static final String selectAllKleider =
            "SELECT * FROM Kleiderschrank;";

    public static final String createAusleichlisteTable =
            "CREATE TABLE IF NOT EXISTS Ausleichliste (" +
                    "personId INTEGER NOT NULL, " +
                    "kleidId INTEGER NOT NULL, " +
                    "FOREIGN KEY(personId) REFERENCES Person(id), " +
                    "FOREIGN KEY(kleidId) REFERENCES Kleiderschrank(kleidId), " +
                    "PRIMARY KEY (personId, kleidId)" +
                    ");";

    public static final String insertAusleichliste =
            "INSERT INTO Ausleichliste (personId, kleidId) VALUES (?, ?);";

    public static final String selectAllAusleichliste =
            "SELECT * FROM Ausleichliste;";

    public static final String countQuery = "SELECT COUNT(*) FROM Ausleichliste WHERE personId = ?";
    public static final String checkQuery = "SELECT COUNT(*) FROM Ausleichliste WHERE personId = ? AND kleidId = ?";
    public static final String amountQuery = "SELECT amount FROM Kleiderschrank WHERE kleidId = ?";
    public static final String updateAmount = "UPDATE Kleiderschrank SET amount = amount - 1 WHERE kleidId = ?";
    public static final String personName = "SELECT Name FROM Person WHERE personId = ?";
}
