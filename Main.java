public class Main {
    public static void main(String[] args) {
        Book b1= new Book("Okina Kabu","chaikohusukii");
       // b1.displayInfo();
       b1.borrowBook("Anica","2026-01-01");
       // b1.borrowBook("Wren","2026-02-01");
       //b1.returnBook();
       //b1.displayInfo();
    
       Book[] booklist = new Book[3];
       booklist[0]=new Book("Okina Kabu","baby1");
       booklist[1]=new Book("Elizabethhaitta","baby2");
       booklist[2]=new Book("カッコウの卵は誰のもの","baby3");

       Menu(booklist);
    }

    public static void OutputSummary(Book[] booklist){
        System.out.println("===== BOOKLIST SUMMARY =====");
        for(int i=0;i<booklist.length;i++){
            System.out.println("< BOOK " + i + " >");
            booklist[i].displayInfo();    
        }
        System.out.println("============================");
    }

    public static void ShowBorrowedBooks(Book[] booklist){
        System.out.println("====== BORROWED BOOKS ======");
        for(int i=0;i<booklist.length;i++){
            if(booklist[i].status==true){
                System.out.println("< BOOK " + i + " >");
                booklist[i].displayInfo();  
            }
        }
        System.out.println("============================");
    }

    public static void BorrowBook(Book[] booklist){
        System.out.println("Type your name");
        String username = new java.util.Scanner(System.in).nextLine();

        System.out.println("Type today's date (YYYY-MM-DD)");
        String borrowdate = new java.util.Scanner(System.in).nextLine();

        System.out.println("Type the number of the book you would like to borrow");
        int number = new java.util.Scanner(System.in).nextInt();
        
        if(number>=booklist.length||number<0){
            System.out.println("ERROR DETECTED. The number of the book entered is invalid.");
        }else{
            booklist[number].borrowBook(username, borrowdate);
        }       
    }   

    public static void ReturnBook(Book[] booklist){
        System.out.println("Type the number of the book you would like to return");
        int number = new java.util.Scanner(System.in).nextInt();
        
        if(number>=booklist.length||number<0){
            System.out.println("ERROR DETECTED. The number of the book entered is invalid.");
        }else{
            booklist[number].returnBook();
        }       
    }   

    public static void Menu(Book[] booklist){
        System.out.println(); 
        System.out.println("***********************************************");
        System.out.println("**              SYSTEM ACTIVATED             **");
        System.out.println("***********************************************");


        for(int i=0; i<10000; i++){
            System.out.println(); 
            System.out.println("===== LIBRARY MENU =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Borrow a Book");
            System.out.println("3. Return a Book");
            System.out.println("4. Show Borrowed Books");
            System.out.println("5. Exit");        
            System.out.println(); 
            
            int number = new java.util.Scanner(System.in).nextInt();
            if(number==1){
                OutputSummary(booklist);
            }else if(number==2){
                BorrowBook(booklist);
            }else if(number==3){
                ReturnBook(booklist);
            }else if(number==4){
                ShowBorrowedBooks(booklist);
            }else{
                break;
            }       
        }  

        System.out.println("***********************************************");
        System.out.println("**                SYSTEM CLOSED              **");
        System.out.println("***********************************************");      
        System.out.println(); 
    }
}
