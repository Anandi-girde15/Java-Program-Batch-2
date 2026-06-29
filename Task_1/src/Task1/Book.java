package Task1;

public class Book {
	String bookName;
	double price;
	Book(String bookName, double price){
		this.bookName= bookName;
		this.price=price;
	}
	void displaybook() {
		System.out.println("Book name:"+ bookName);
		System.out.println("Price:"+price);
	}
	public static void main(String[] args) {
		Book b1 = new Book("Java",5000);
		Book b2 = new Book("c++",6500);
		Book b3 = new Book("Python",7000);
		b1.displaybook();
		System.out.println();
		b2.displaybook();
		System.out.println(); 
		b3.displaybook();
		System.out.println();
	}

}
