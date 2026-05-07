import java.util.*;

public class Book implements Comparable, Comparator {
    int price;
    String name;

    Book(String name, int price) {
        this.price = price;
        this.name = name;
    }

    @Override
    public int compareTo(Object o) {
        Book b = (Book) o;
        int f=0;
        if(this.price>b.price){
            f=1;
        }
        if(this.price<b.price){
            f=-1;
        }
        if(this.price==b.price){
            f=0;
        }
        return f;
    }

    @Override
    public int compare(Object o1, Object o2) {
        Book b1 = (Book) o1;
        Book b2 = (Book) o2;
        return b1.name.compareTo(b2.name);

    }
}



