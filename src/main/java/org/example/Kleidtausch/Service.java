package org.example.Kleidtausch;

import java.util.List;

public class Service {
    private final KleidDBHelper dbHelper;
    public Service(KleidDBHelper helper) {
        this.dbHelper = helper;
    }

    public void printAllPersons() {
        List<Personen> personenList = dbHelper.getAllPersons(SQLHelper.selectAllPersons);
        System.out.println("List of people:");
        for (Personen p : personenList) {
            System.out.println(p.getId() + ": " + p.getName() + " " + p.getLastName());
        }
    }

    public void printAllKleider() {
        List<Kleider> kleiderList = dbHelper.getAllKleider(SQLHelper.selectAllKleider);
        System.out.println("List of cloth:");
        for (Kleider k : kleiderList) {
            System.out.println(k.getKleidId() + ": " + k.getTitle());
        }
    }

    public void printAllAusleichliste() {
        List<Ausleichliste> ausleichList = dbHelper.getAllAusleichliste(SQLHelper.selectAllAusleichliste);
        System.out.println("List of borrowing:");
        for (Ausleichliste a : ausleichList) {
            System.out.println("PersonId: " + a.getPersonId() + ", KleidId: " + a.getKleidId());
        }
    }


}
