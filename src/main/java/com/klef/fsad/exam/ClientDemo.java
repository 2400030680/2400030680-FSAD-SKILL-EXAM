package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Session session = null;

        try
        {
            System.out.println("Enter Project Name:");
            String name = sc.nextLine();

            System.out.println("Enter Description:");
            String desc = sc.nextLine();

            System.out.println("Enter Status:");
            String status = sc.nextLine();

            session = HibernateUtil.getSessionFactory().openSession();
            Transaction tx = session.beginTransaction();

            Project p = new Project();
            p.setName(name);
            p.setDescription(desc);
            p.setDate(new Date());
            p.setStatus(status);

            session.save(p);
            tx.commit();

            System.out.println("Project Inserted Successfully");

            System.out.println("Enter ID to View:");
            int id = sc.nextInt();

            Project pr = session.get(Project.class, id);

            if(pr != null)
            {
                System.out.println("ID: " + pr.getId());
                System.out.println("Name: " + pr.getName());
                System.out.println("Description: " + pr.getDescription());
                System.out.println("Date: " + pr.getDate());
                System.out.println("Status: " + pr.getStatus());
            }
            else
            {
                System.out.println("Project Not Found");
            }
        }
        catch(Exception e)
        {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
        finally
        {
            if(session != null)
            {
                session.close();
            }
            sc.close();
        }
    }
}