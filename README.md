\# DCIT 201 Java Assignment 1



\*\*Name:\*\* Eliza Maame Yaa Dansoa Appiah



\*\*Student ID:\*\* 22456519



\## Question 1 – Encapsulation



\### Why does the class have no setBalance() method?



The class does not have a setBalance() method because the balance should not be changed directly. Instead, users must use methods such as deposit(), withdraw(), and transfer() to manage money. These methods ensure that transactions follow the necessary rules and validations.



\### Why does the class have no getPin() method?



The class does not have a getPin() method because the PIN is private and confidential. Allowing other classes or users to retrieve the PIN could expose the wallet owner's security information and make unauthorized access easier.



\### What could go wrong if balance were public?



If the balance were public, any part of the program could change it directly without using the deposit or withdrawal methods. Someone could increase the balance without depositing money or reduce it without making a withdrawal. This would bypass the wallet's security checks and could lead to incorrect balances and fraudulent transactions.

