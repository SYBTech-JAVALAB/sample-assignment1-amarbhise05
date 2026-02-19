class Book{
	public String Title;
	public String Author;
	public String ISBN;
	public double Price;
	public int Current_Stock_Level;
	
	
	Book(String Title,String Author,String ISBN,double Price,int Current_Stock_Level){
		this.Title=Title;
		this.Author=Author;
		this.ISBN=ISBN;
		this.Price=Price;
		this.Current_Stock_Level=Current_Stock_Level;
		
	}
	
	public void Discounted_Price(double Percentage) {
		Price=Price-(Percentage*Price/100);
		System.out.println("Discounted Price: "+Price);
		
	}
	public void Add_Stock(int Quantity) {
		Current_Stock_Level+=Quantity;
	}
	
	public void IsAvailable() {
		if( Current_Stock_Level>0) {
			System.out.println("Book is Available");
		}
		
	}
	
	public void Display_Details() {
		System.out.println("====Book Details====");
		System.out.println("Tile: "+ Title);
		System.out.println("Author:"+ Author);
		System.out.println("ISBN: "+ ISBN);
		System.out.println("Price: "+ Price);
		System.out.println("Current Stock Level: "+ Current_Stock_Level);
		
	}
	
	
	
}
public class Assignment1 {

	public static void main(String[] args) {
		Book Novel = new Book("The beginning after the end","arthur leywin","d5865",500,5);
		
		Novel.Display_Details();
		Novel.IsAvailable();
		Novel.Discounted_Price(10);
		
		Book TextBook=new Book("Java","james","db5434",1000,10);
		TextBook.Display_Details();
		TextBook.IsAvailable();
		TextBook.Discounted_Price(20);
		

		
	}

}