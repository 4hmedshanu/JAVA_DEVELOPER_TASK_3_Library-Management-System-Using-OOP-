📚 Library Management System (OOP in Java)
A Library Management System built using Java and Object-Oriented Programming (OOP) concepts.
This project manages books, members, and transactions (borrow/return) in a library using a menu-driven interface.

🚀 Features
Add Books – Store title, author, ISBN, and availability.

Register Members – Add library members with unique IDs.

Borrow & Return Books – Update availability dynamically.

Search Books – Find by title, author, or ISBN.

View Inventory – Display all books and registered members.

🛠️ Technologies Used
Language: Java (Core)

Concepts: Encapsulation, Inheritance, Polymorphism, Abstraction

IDE: Eclipse (Project includes .classpath & .project files)

Data Structures: ArrayList for storing data

📂 Project Structure
LibraryManagementSystem/
│
├── .settings/           # Eclipse project settings
├── bin/mainpak/         # Compiled .class files
├── src/mainpak/         # Java source files
│   ├── entity/
│         ├──book.java
│         ├──books.java
│         ├──student.java
│         ├──firstcommit
│         ├──students.java
|   
│   ├──app.java
│
├── .classpath           # Eclipse classpath file
├── .project             # Eclipse project file
└── README.md            # Project documentation
💻 How to Run
Open in Eclipse

Go to File → Import → Existing Projects into Workspace

Select this project folder.

Run the Program

Open Main.java from src/mainpak

Right-click → Run As → Java Application

🎯 Example Menu
===== Library Management System =====
1. Add Book
2. Register Member
3. Borrow Book
4. Return Book
5. Search Book
6. View All Books
7. View All Members
8. Exit
📌 Future Enhancements
File-based storage for persistence

Fine calculation for late returns

Multiple copies per book

GUI using JavaFX/Swing

📜 License
MIT License – You are free to use and modify.
