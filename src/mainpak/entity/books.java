package mainpak.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class books {
	Scanner sc=new Scanner(System.in);
	
	ArrayList<book> objbook=new ArrayList<>();
	
	
	// 1
	public void addu() {
		book book =new book();
		System.out.println("Enter book Auther Name");
		String authname=sc.nextLine();
		book.setAuthorName(authname);
		System.out.println("Enter book  Name");
		String name=sc.nextLine();
		book.setBookName(name);
		System.out.println("Enter book sNO code");
		int sno=sc.nextInt();
		sc.nextLine();
		book.setsNo(sno);
		System.out.println("Enter book Qty");
		int qtu=sc.nextInt();
		sc.nextLine();
		book.setBookQty(qtu);
		objbook.add(book);
			
	}
	
	//2
	public void showall() {
		System.out.println(objbook);
	}
	//3
	public void showbysNo(int id) {
		boolean flag=true;
		for(book ele:objbook) {
			if(id==ele.getsNo()) {
				System.out.println(ele);
				flag=false;
				break;
			}
		}
		if(flag) {
			System.out.println("Book of this sNO not Exists");
		}
	}
	//4
	public book sharchbyauthorName(String name) {
		boolean flag=true;
		for(book ele:objbook) {
			if(ele.getAuthorName().equals(name)) {
				return ele;
			}
		}
		
		if(flag) {
			System.out.println("Book of this Author not Exists");
			return null;
		}
		return null;
	}
	//5
	public void removebook() {
		boolean flag=true;
		System.out.println("enter book name");
		String bookname =sc.next();
		for(book b:objbook) {
			if(b.getBookName().equals(bookname)) {
				objbook.remove(b);
				flag=false;
			}
		}
		
		if(flag) {
			System.out.println("Book of this Author not Exists");
		}
	}
	
	//6
	public void displaymanu() {
        // Displaying menu
        System.out.println(
            "----------------------------------------------------------------------------------------------------------");
        System.out.println("Press 1 to Add new Book.");
        System.out.println("Press 0 to Exit Application.");
        System.out.println(
            "Press 2 to Upgrade Quantity of a Book.");
        System.out.println("Press 3 to Search a Book.");
        System.out.println("Press 4 to Show All Books.");
        System.out.println("Press 5 to Register Student.");
        System.out.println(
            "Press 6 to Show All Registered Students.");
        System.out.println("Press 7 to  Search a student. ");
        System.out.println("Press 8 to change  student name ");
        System.out.println("Press 9 to book issue  in student");
       
        System.out.println(
            "-------------------------------------------------------------------------------------------------------");
	}
	
	
	
	
	
	
	
	
	
}
