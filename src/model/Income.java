package model;

import java.sql.Date;

public class Income {
    private int id;
    private String source;
    private double amount;
    private Date date;
    private String category;

    public Income() {
    }

    public Income(int id, String source, double amount, Date date, String category) {
        this.id = id;
        this.source = source;
        this.amount = amount;
        this.date = date;
        this.category = category;
    }

    public Income(String source, double amount, Date date, String category) {
        this.source = source;
        this.amount = amount;
        this.date = date;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
