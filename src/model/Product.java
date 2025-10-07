package model;

public class Product {
    private int id;
    private String name;
    private double price;
    private boolean status;
    private static int nextId=0;

     public Product() {

         nextId++;
    }
    public Product(String name, double price){
       this.id=nextId+1;
        this.name=name;
        this.price=price;
        nextId++;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return
                "id=" + id +
                ", nombre='" + name + '\'' +
                ", precio=" + price ;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
