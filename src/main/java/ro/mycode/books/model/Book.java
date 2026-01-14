package ro.mycode.books.model;

public class Book {
    private String name;
    private String author;
    private int price;
    private int quantity;


    public Book(String text) {
       String[] split = text.split(",");
       this.name = split[0];
       this.author = split[1];
       this.price = Integer.parseInt(split[2]);
       this.quantity = Integer.parseInt(split[3]);

    }
    public String toString(){
        return this.name + "," + this.author + "," + this.price + "," + this.quantity;
    }
}
