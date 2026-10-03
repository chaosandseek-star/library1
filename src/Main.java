import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Books> arr=new ArrayList<>();
        Books book1 = new Books("The Great Gatsby", "F. Scott Fitzgerald", 1925);
        Books book2 = new Books("1984", "George Orwell",1949);
        Books book3 = new Books("To Kill a Mockingbird", "Harper Lee", 1960);
        Books book4 = new Books("Pride and Prejudice", "Jane Austen", 1813);
        Books book5 = new Books("The Hobbit", "J.R.R. Tolkien", 1937);
        arr.add(book1);
        arr.add(book2);
        arr.add(book3);
        arr.add(book4);
        arr.add(book5);
        Scanner sc = new Scanner(System.in);
        System.out.print("Hello I am the library system. " +
            "1.Add a book\n 2.Show all books\n 3.Searchfor a book\n 4.Borrow a book\n 5.Return a book\n " +
            "input the number in front of the operation you want to enter \n" +
            "input 6 if you want to exit the system");
        int choice = sc.nextInt();
        while(true){
            switch(choice){
                case 1->{
                    sc.nextLine();
                    System.out.println("Enter the title of the book you want to add ");
                    String title = sc.nextLine();
                    System.out.println("Enter the author of the book you want to add ");
                    String author = sc.nextLine();
                    System.out.println("Enter the year of the book you want to add ");
                    int year = sc.nextInt();
                    Books newBook=new Books(title,author,year);
                    arr.add(newBook);
                    System.out.println("The book has been added to the library");
                }
                case 2->{
                    int size=arr.size();
                    for(int i=0;i<size;i++){
                        Books b=arr.get(i);
                        System.out.println("Title: "+b.gettitle()+"\nAuthor: "+b.getAuthor()+"\nyear "+b.getYear()+"\nBorrowed or not "+b.getBorrowed());
                    }
                }
                case 3->{
                    String book=sc.nextLine();
                    int size2=arr.size();
                    int a=0;
                    for(int i=0;i<size2;i++){
                        if(arr.get(i).gettitle().equals(book)){
                            System.out.println("Yes we have this book");
                            a=1;
                            break;
                        }
                    }
                    if (a==0){
                        System.out.println("Unfortunately we don't have this book");
                    }

                }
                case 4->{
                        sc.nextLine();
                        System.out.println("Enter the book you want to borrow");
                        String book=sc.nextLine();
                        int size=arr.size();
                        int a=0;
                        for(int i=0;i<size;i++){
                        if(arr.get(i).gettitle().equals(book)){
                            System.out.println("Yes we have this book");
                            a=1;
                            if(arr.get(i).getBorrowed()==true){
                                System.out.println("Unfortunately the book has been borrowed");
                            }
                            else{
                                arr.get(i).setBorrowed();
                                System.out.println("You have borrowed the book");
                            }
                        }
                        }
                        if (a==0){
                            System.out.println("Unfortunately we don't have this book");
                        }
                }
                case 5->{
                    System.out.println("Enter the book you want to return");
                    String book=sc.next();
                    int size=arr.size();
                    for(int i=0;i<size;i++) {
                        if (arr.get(i).gettitle().equals(book)) {
                            arr.get(i).setreturn();
                            System.out.println("You have returned the book");
                        }
                    }
                }
                case 6->{
                    System.out.println("The System has been terminated");
                    System.exit(0);
                }
                default ->  System.out.println("Invalid choice. Try again");
            }
            System.out.println("Do you want to continue the program?\nyou can still use" +
                    " it by inputting the numbers\nif not press 6 to exit");
            choice=sc.nextInt();
        }
        }
    }
