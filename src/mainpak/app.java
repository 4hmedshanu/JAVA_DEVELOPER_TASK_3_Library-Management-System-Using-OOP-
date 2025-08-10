package mainpak;

import java.util.Scanner;

import mainpak.entity.book;
import mainpak.entity.books;
import mainpak.entity.student;
import mainpak.entity.students;

public class app {
	public static void main(String [] args) {
		books lib=new books();
		book book=new book();
		students st=new students();
		
		while(true) {
			lib.displaymanu();
			Scanner sc=new Scanner(System.in);
			System.out.println("Select From The Following Options: ");
			int id=sc.nextInt();
			sc.nextLine();
			if(id==0) {
				break;
			}
			else if(id==1) {
				lib.addu();
				System.out.println("done Book add");
			}
			else if(id==4) {
				lib.showall();
			}
			else if(id==3) {
				System.out.println("Enter book Auther Name");
				String authname=sc.nextLine();
				book bo= lib.sharchbyauthorName(authname);
				System.out.println(bo);
			}
			else if(id==5) {
				System.out.println("how much book requred rang 1 to 3");
				int rang=sc.nextInt();
				sc.nextLine();
				book arr[]=new book[3];
				if(rang<4) {
					for(int i=0; i<rang; i++) {
						System.out.println("Enter book Auther Name");
						String authname=sc.nextLine();
						book bo= lib.sharchbyauthorName(authname);
						arr[i]=bo;
					}
					st.addstudent(arr);
					sc.nextLine();
					System.out.println("done add student ");
				}
				else {
					System.out.println("each student can borrow upto 3 books at a time");
				}
				
				
			}
			else if(id==6) {
					st.showallstudent();
			}
			
			else if(id==9) {
				student singstudet=st.showsinglestudent();
				
				
				System.out.println("how much book requred rang 1 to 3");
				int rang=sc.nextInt();
				sc.nextLine();
				book arr[]=new book[3];
				if(rang<4) {
					for(int i=0; i<rang; i++) {
						System.out.println("Enter book Auther Name");
						String authname=sc.nextLine();
						book bo= lib.sharchbyauthorName(authname);
						arr[i]=bo;
					}
					singstudet.setAlot(arr);
				}
				else {
					System.out.println("each student can borrow upto 3 books at a time");
				}
				
				
			}
			
			else if(id==8) {
				student singstudet=st.showsinglestudent();

				System.out.println("enter update name ");
				String name=sc.nextLine();
				singstudet.setName(name);
			}
			
			else if(id==7) {
				student singstudet=st.showsinglestudent();
			}
				
		}
	}
	
}
