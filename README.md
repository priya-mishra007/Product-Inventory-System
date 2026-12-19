\# Product Inventory Management System



\*\*SkillMe Internship - Week 1 Project\*\*  

\*Java Console Application\*



\---



\## 📋 Project Overview



This is a Java console-based application that manages a product catalog and tracks stock levels in memory. The project demonstrates object-oriented programming concepts including classes, objects, collections, and user input handling.



\---



\## 🎯 Features



\- ✅ Add new products with ID, name, price, and stock quantity

\- ✅ List all products in the inventory

\- ✅ Increase stock for existing products

\- ✅ Decrease stock with validation (prevents negative stock)

\- ✅ Interactive menu-driven interface

\- ✅ Input validation and error handling



\---



\## 🛠️ Technologies Used



\- \*\*Language:\*\* Java

\- \*\*Collections:\*\* ArrayList

\- \*\*Input:\*\* Scanner class

\- \*\*IDE:\*\* IntelliJ IDEA



\---



\## 📁 Project Structure



```

ProductInventorySystem/

│

├── Product.java          # Product class with fields and stock management methods

├── Inventory.java        # Inventory class managing List<Product>

└── Main.java            # Main class with menu-driven interface

```



\---



\## 🚀 How to Compile and Run



\### Using IntelliJ IDEA:



1\. \*\*Open Project:\*\*

&#x20;  - Open IntelliJ IDEA

&#x20;  - File → Open → Select project folder



2\. \*\*Run the Program:\*\*

&#x20;  - Right-click on `Main.java`

&#x20;  - Select "Run 'Main.main()'"

&#x20;  - OR press `Shift + F10`



3\. \*\*Use the Application:\*\*

&#x20;  - Follow the on-screen menu

&#x20;  - Choose options 1-5 to interact with the inventory



\### Using Command Line:



1\. \*\*Compile:\*\*

&#x20;  ```bash

&#x20;  javac Main.java Product.java Inventory.java

&#x20;  ```



2\. \*\*Run:\*\*

&#x20;  ```bash

&#x20;  java Main

&#x20;  ```



\---



\## 💡 Usage Example



```

═══════════════════ MAIN MENU ═══════════════════

&#x20; 1) Add product

&#x20; 2) List products

&#x20; 3) Increase stock

&#x20; 4) Decrease stock

&#x20; 5) Exit

═════════════════════════════════════════════════

Enter your choice: 1



\--- ADD NEW PRODUCT ---

Enter Product ID: 101

Enter Product Name: Laptop

Enter Product Price (₹): 45000

Enter Initial Stock Quantity: 10

✓ Product added successfully!

```



\---



\## ✅ Testing Checklist



\- \[x] Add at least 3 products successfully

\- \[x] List products with correct details

\- \[x] Increase stock updates quantity correctly

\- \[x] Decrease stock updates quantity correctly

\- \[x] Decreasing stock below zero is rejected with error message

\- \[x] Program runs in a loop until user selects Exit



\---



\## 📚 What I Learned



\- \*\*Object-Oriented Programming:\*\* Created classes with fields, constructors, getters/setters

\- \*\*Collections:\*\* Used ArrayList to store and manage products

\- \*\*Control Flow:\*\* Implemented if/else conditions and loops

\- \*\*User Input:\*\* Read and validate user input using Scanner

\- \*\*Error Handling:\*\* Prevented negative stock with proper validation



\---



\## 🔮 Future Enhancements (Optional)



\- Add `lowStockAlert()` method to show products below threshold

\- Implement search by product name

\- Add ability to update product details

\- Save/load inventory from file

\- Add categories for products



\---



\## 👨‍💻 Author



\*\*Priya Mishra\*\*  

SkillMe Java/Spring Boot Internship  

Week 1 Submission



\---

