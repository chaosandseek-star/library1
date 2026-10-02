import java.util.ArrayList;

public class books {
    String Title;
    String Author;
    int year;
    boolean Borrowed;
    ArrayList<String> til=new ArrayList<>();
    ArrayList<String> aut=new ArrayList<>();
    ArrayList<Integer> yea=new ArrayList<>();
    ArrayList<Boolean> bor=new ArrayList<>();
    public books(String Title, String Author, int year, boolean borrowed) {
        this.Title = Title;
        this.Author = Author;
        this.year=year;
        this.Borrowed=false;
    }
    public void add(String a,String b,int c,boolean d){
      til.add(a);
      aut.add(b);
      yea.add(c);
      bor.add(d);
    }
    public void bor(String a){
        int pos = til.indexOf(a);
        bor.set(pos,true);
        System.out.print("The book"+til.get(pos)+"is now borrowed.");
    }
    public void ret(String a){
        int pos = til.indexOf(a);
        bor.set(pos,false);
        System.out.print("The book"+til.get(pos)+"is now available.");
    }
    public void show(){
        int length=til.size();
        for(int i=0;i<length;i++){
            System.out.println((i+1)+": "+"Title: "+til.get(i)+"Author: "+aut.get(i)+"Year: "+yea.get(i)+"Borrowed: "+bor.get(i)+"\n");
        }
    }
    public void search(String a){
        int pos=aut.indexOf(a);
        if (pos==-1){
            System.out.println("Sorry we do not have the book you want");
        }
        else{
            System.out.println("Yes!! We have the book you want. The borrowed condition is "+bor.get(pos));
        }

    }
}
