package com.anandi;

class Book{
	private int bookid;
	private String bookname,authorname;
	public int getBookid() {
		return bookid;
	}
	public void setBookid(int bookid) {
		this.bookid = bookid;
	}
	public String getBookname() {
		return bookname;
	}
	public void setBookname(String bookname) {
		this.bookname = bookname;
	}
	public String getAuthorname() {
		return authorname;
	}
	public void setAuthorname(String authorname) {
		this.authorname = authorname;
	}

}
public class Encapsulation2 {
	public static void main(String[] args) {
		Book b = new Book();
		b.setBookid(5);
		b.setBookname("Java can change Our future");
		b.setAuthorname("Anandi");
		
		System.out.println(b.getBookid());
		System.out.println(b.getBookname());
		System.out.println(b.getAuthorname());
	}

}
