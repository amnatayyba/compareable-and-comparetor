import java.util.*;
import java.util.Arrays;

public class Demo {
    public static void main(String[] args) {
        Book[] book=new Book[3];
        book[0]=new Book("Java", 700);
        book[1]=new Book("C++", 1000);
        book[2]=new Book("Python", 500);

        Arrays.sort(book);

        for(Book b:book){
            System.out.println(b.price+ " "+b.name);
        }

        System.out.println();

        Arrays.sort(book,new Book("",0));
        for(Book b:book){
            System.out.println(b.price+ " "+b.name);
        }
        System.out.println();
        System.out.println("By using lambda Expression:");

        Arrays.sort(book,(b1,b2) ->b1.price);
        for(Book b:book){
            System.out.println(b.price+ " "+b.name);
        }

    }


}
