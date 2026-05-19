import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Book {
    String title;
    String author;
    String studentName;
    String borrowDate;
    boolean status;      //true=borrowed false=available

    public Book(String title, String author){
        this.title=title;
        this.author=author;
        this.status=false;
    }

    public void displayInfo(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        if(status){
            System.out.println("Status: Borrowed");
        }
        else{
            System.out.println("Status: Available");
        }
        System.out.println("Borrowed by: " + studentName);
        System.out.println("Borrow date: " + borrowDate);
        
        if(status){
            System.out.println("Days Borrowed: " + calculateDaysBorrowed());
        }

        System.out.println();

    }

    public void borrowBook(String name, String date){
        if(verifyDate(date)){   
        if(status){
            System.out.println("ERROR: The book is already borrowed");
        }
        else{
            this.status=true;
            this.studentName=name;
            this.borrowDate=date;
            System.out.println("Borrow approved: "+ this.title); 
        }
        }
    }

    public void returnBook(){
        this.status=false;
        this.studentName="None";
        this.borrowDate="N/A";
        System.out.println("Return succesful: "+ this.title); 
    }

    public long calculateDaysBorrowed(){
        if(status==false){
            return 0;
        }
        LocalDate bdate = LocalDate.parse(borrowDate);
        LocalDate today = LocalDate.now();
        long daysBetween = ChronoUnit.DAYS.between(bdate, today);
    
        if(daysBetween<0){
            System.out.println("ERROR!!Type in a diffrent date.");
            return 0;
        }
        
        return daysBetween;
    }

    public boolean verifyDate(String date) {
        LocalDate date_ = LocalDate.parse(date);
        LocalDate today = LocalDate.now();
        long daysBetween = ChronoUnit.DAYS.between(date_, today);

        if(daysBetween<0){
            return false;
        }
        else{
            return true;
        }
    
    }
}