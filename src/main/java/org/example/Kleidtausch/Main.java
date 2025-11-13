package org.example.Kleidtausch;

public class Main {

    public static void main(String[] args) throws ClassNotFoundException {

        System.out.println("Start Programm");
        KleidDBHelper dbHelper = new KleidDBHelper();
        Service service = new Service(dbHelper);

        dbHelper.connectToDatabase();
        dbHelper.createTable(SQLHelper.createPersonTable, "Person");
        dbHelper.createTable(SQLHelper.createKleidTable, "Kleid");
        dbHelper.createTable(SQLHelper.createAusleichlisteTable, "List");

//        dbHelper.insertDataIntoPersonen(SQLHelper.insertPerson, new Personen(0L, "Anna", "Müller"));
//        dbHelper.insertDataIntoPersonen(SQLHelper.insertPerson, new Personen(0L, "Lukas", "Schneider"));
//        dbHelper.insertDataIntoPersonen(SQLHelper.insertPerson, new Personen(0L, "Sofia", "Bauer"));
//        dbHelper.insertDataIntoPersonen(SQLHelper.insertPerson, new Personen(0L, "Jonas", "Fischer"));
//        dbHelper.insertDataIntoPersonen(SQLHelper.insertPerson, new Personen(0L, "Emma", "Wagner"));
//        dbHelper.insertDataIntoPersonen(SQLHelper.insertPerson, new Personen(0L, "Leon", "Becker"));
//        dbHelper.insertDataIntoPersonen(SQLHelper.insertPerson, new Personen(0L, "Mia", "Hoffmann"));
//
//        dbHelper.insertDataIntoKleider(SQLHelper.insertKleid, new Kleider(-1L, "Bluse", 3));
//        dbHelper.insertDataIntoKleider(SQLHelper.insertKleid, new Kleider(-1L, "Hose",4 ));
//        dbHelper.insertDataIntoKleider(SQLHelper.insertKleid, new Kleider(-1L, "Jacke",1 ));
//        dbHelper.insertDataIntoKleider(SQLHelper.insertKleid, new Kleider(-1L, "Rock", 2));
//        dbHelper.insertDataIntoKleider(SQLHelper.insertKleid, new Kleider(-1L, "Mantel", 3));

        service.printAllAusleichliste();
        service.printAllKleider();
        service.printAllPersons();

        dbHelper.borrowItem(1,1);
        dbHelper.borrowItem(1,4);
        dbHelper.borrowItem(1,3);
        dbHelper.borrowItem(1,2);

        dbHelper.borrowItem(2,3);
        dbHelper.borrowItem(3,3);

        dbHelper.borrowItem(5,4);
        dbHelper.borrowItem(4,4);



        service.printAllAusleichliste();
    }
}
