public class TestLibrary {
   public static void main(String[] args){
       Resource book1 = new Textbook("T101","Java Programming","James Gosling");
       Resource book2= new ReferenceBook( "R202", "Data Structures", "Mark Allen");

       System.out.println("Fine for text book(5days)" + book1.CalculateFine(5 ));
       System.out.println("Fine for reference book(5days" + book1.CalculateFine(5));

       System.out.println("Searching by title:");
       book1.search("Java Programming");

       System.out.println("Searching by title and author:");
       book2.search(" Data Structures","Mark Allen");

       System.out.println("Total Books Added"  + Library.TotalBooks);
       System.out.println("Library" + Library.LibraryName);

   }
}
