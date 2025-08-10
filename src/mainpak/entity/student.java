package mainpak.entity;

import java.util.Arrays;

public class student {
	
	private String name;
	private int rollnumber;
	private book alot[]=new book[3];
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRollnumber() {
		return rollnumber;
	}
	public void setRollnumber(int rollnumber) {
		this.rollnumber = rollnumber;
	}
	public book[] getAlot() {
		return alot;
	}
	public void setAlot(book[] alot) {
		this.alot = alot;
	}
	
	public void setalotinid(book book,int id) {
		alot[id]=book;
	}
	public student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public student(String name, int rollnumber, book[] alot) {
		super();
		this.name = name;
		this.rollnumber = rollnumber;
		this.alot = alot;
	}
	@Override
	public String toString() {
		return "student [name=" + name + ", rollnumber=" + rollnumber + ", alot=" + Arrays.toString(alot) + "]";
	}
	
	
	
	
	
	
	
}
