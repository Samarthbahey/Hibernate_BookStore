package com.tester;

// 1. Imports
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pojo.Book;
import com.util.HibUtil;

// 2. Class
public class Test_util {

    public static void main(String[] args) {

        // 3. Scanner
        Scanner sc = new Scanner(System.in);

        // 4. Open Session
        Session session = HibUtil.getSessionFactory().openSession();

        // 5. Begin Transaction
        Transaction trans = session.beginTransaction();

        // 6. Take Input
        System.out.println("Enter id:");
        int id = sc.nextInt();

        System.out.println("Enter book name:");
        String name = sc.next();

        System.out.println("Enter author:");
        String author = sc.next();

        System.out.println("Enter price:");
        double price = sc.nextDouble();

        // 7. Create Object
        Book bk = new Book(id, name, author, price);

        // 8. Save
        session.save(bk);

        // 9. Commit
        trans.commit();

        // 10. Close
        session.close();
        sc.close();

        System.out.println("Data inserted successfully!");
    }
}