package tech.yann.sa.entity;

import jakarta.persistence.*;


@Entity
public class Sentiment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 50)
    private String text;


    private TypeSentiment type;

    @ManyToOne
    @JoinColumn(name="client_id",referencedColumnName = "id",nullable = false) /*Table will have a column {name} referencing the */
    private Client client;                                            /* {referencedColumnName} attribute of the client object*/
                                                                    /*  JPA will manage the implementation. Worry no more  01/08/2025 13h59 yn*/

    public Sentiment() {
    }

    public Sentiment(int id, String text, TypeSentiment type, Client client) {
        this.id = id;
        this.text = text;
        this.type = type;
        this.client = client;
    }

    public TypeSentiment getType() {
        return type;
    }

    public void setType(TypeSentiment type) {
        this.type = type;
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



    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
