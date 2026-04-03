Sam Nojoredjo - 2505325
Software Engineering Book tracker is an application that allows us to manage user reading data stored in a SQLite database. 

I used Java, SQLite and Java Database.
All calculation are being done using SQL

Contents
/src - Java codes
bookassignment.db - SQLite database
README.md documentation

Database Structure
The DataBase has these tables: 

User
-------------
|userId      |INTEGER PRIMARY KEY
|age         | INTEGER
|gender      | TEXT
|Name        | TEXT

ReadingHabit
--------------
|habitId     | INTEGER PRIMARY KEY
|userId      | INTEGER
|pagesRead   | INTEGER
|book        | TEXT
|submissonMoment | TEXT

TO Run the code
1. Open the project
2. Check if bookassignment.db is in the project directory
3. Run the main class
4. A menu will open in the terminal
5. Enter what you want to do

Functionalities
1. Show Users (Gives us all users with info about them)
2. Show All Books (Shows all books from the data)
3. Add User (Adds a new user to the database)
4. Show Reading Habits (Displays all reading habits from on user)
5. Change Book Title (Updates the title of a book)
6. Delete Row From ReadingHabit 
7. Mean Age of Users (Shows average age of users)
8. Number of Users that Read a Specific Book 
9. Total Number of Pages Read of All Users (Gives amount of total pages read from all users combined)
10. All Users that Read more than 1 Book (Gives amount of how many users read more than 1 book)
11. Stop (Stops running the code)

Menu
Book Assignment Menu
1. Show all Users
2. Show all Books
3. Add User
4. Show Reading Habits
5. Change Book Title
6. Delete Row from ReadingHabits
7. Mean age of Users
8. Number of Users that Read a Specific Book
9. Total Number of Pages Read of All Users
10. All Users that Read more than 1 Book
11. Stop





