public class ReferenceBook extends Resource{
   public ReferenceBook( String ISBN, String title, String author){
        super(ISBN,title,author);

    }
    @Override
    int CalculateFine(int days){
       return days * 10;
    }
}
