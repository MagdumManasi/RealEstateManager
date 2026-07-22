public record Property(
        int id,
        String owner,
        String city,
        double price
) {}


/*  

public record Property(
        int id,
        String owner,
        String city,
        double price
) {}

This is called a Record in Java.

A record is a special type of class in Java used to store data.
It automatically generates the constructor, getter methods, toString(),
equals(), and hashCode(), so we can write less code. 
I used it because the project only needs to store property details.

 */


