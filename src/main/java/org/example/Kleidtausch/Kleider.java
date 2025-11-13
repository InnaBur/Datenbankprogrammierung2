package org.example.Kleidtausch;

public class Kleider {

    private Long kleidId;
    private String title;
    private int amount;

    public Kleider(Long kleidId, String title, int amount) {
        this.kleidId = kleidId;
        this.title = title;
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Long getKleidId() {
        return kleidId;
    }

    public void setKleidId(Long kleidId) {
        this.kleidId = kleidId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Kleiderschrank{" +
                "kleidId=" + kleidId +
                ", title='" + title + '\'' +
                '}';
    }
}
