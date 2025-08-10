package mainpak.entity;

import java.util.ArrayList;
import java.util.*;

public class students {
	Scanner sc=new Scanner(System.in);
	ArrayList<student> stulist=new ArrayList<student>();
	
	
	public void addstudent(book []a) {
		student st=new student();
		System.out.println("enter student name");
		String name=sc.nextLine();
		st.setName(name);
		System.out.println("enter student rollnumber");
		int rollnumber=sc.nextInt();
		sc.nextLine();
		st.setRollnumber(rollnumber);
		st.setAlot(a);
		stulist.add(st);
		System.out.println("done");
	}
	
	public void showallstudent() {
		System.out.println(stulist);
	}
	
	public student showsinglestudent() {
		System.out.println("Enter Reg Number:");
		int rollno=sc.nextInt();
		boolean flag=true;
		sc.nextLine();
		for(student ele:stulist) {
			if(rollno==ele.getRollnumber()) {
				System.out.println(ele);
				
				flag=false;
				return ele;
			}
		
		}
		if(flag) {
			System.out.println("Student is not Registered.");
	        System.out.println("Get Registered First.");
		}
		
		return null;
		
		
	}
	
	
	
	
	
	
	
	
	
	
}
