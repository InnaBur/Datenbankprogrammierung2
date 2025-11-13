package org.example.Kleidtausch;

public class Ausleichliste {

    private Long personId;
    private Long kleidId;

    public Ausleichliste(Long personId, Long kleidId) {
        this.personId = personId;
        this.kleidId = kleidId;
    }



    public Long getPersonId() {
        return personId;
    }

    public void setPersonId(Long personId) {
        this.personId = personId;
    }

    public Long getKleidId() {
        return kleidId;
    }

    public void setKleidId(Long kleidId) {
        this.kleidId = kleidId;
    }
}
