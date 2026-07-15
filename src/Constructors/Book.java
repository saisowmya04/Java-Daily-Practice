//Practice Question - Default question
package Constructors;

public class Book {

	int id;
	String title;
	String author;
	int price;
	
	public Book() {
		id=101;
		title="Java Programming";
		author="James Gosling";
		price=650;
	}
	
	public void display() {
		System.out.println("Book ID  : "+id);
		System.out.println("Title    : "+title);
		System.out.println("Author   : "+author);
		System.out.println("Price    : "+price);
	}
	
	public static void main(String args[]) {
		Book b=new Book();
		b.display();
	}
	

}
