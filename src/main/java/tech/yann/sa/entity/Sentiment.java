package tech.yann.sa.entity;

import jakarta.persistence.*;


@Entity
public class Sentiment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 50)
    private String text;

    @Column(length = 10)
    private String type;

    @ManyToOne
    @JoinColumn(name="client_id",referencedColumnName = "id")//,nullable = false)
    private Client client;

    public Sentiment() {
    }

    public Sentiment(int id, String text, String type, Client client) {
        this.id = id;
        this.text = text;
        this.type = type;
        this.client = client;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
