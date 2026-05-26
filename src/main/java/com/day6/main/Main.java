package com.day6.main;

import java.util.Scanner;

import com.day6.dao.BugDAO;
import com.day6.model.Bug;
import com.day6.model.Task;
import com.day6.service.IssueService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IssueService service =
                new IssueService();

        BugDAO dao = new BugDAO();

        int choice;

        do {

            System.out.println("\n===== Bug Tracker =====");

            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View Issues");
            System.out.println("4. View Bugs From DB");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Assigned To: ");
                        String assigned = sc.nextLine();

                        System.out.print("Enter Severity: ");
                        String severity = sc.nextLine();

                        Bug bug = new Bug(
                                id,
                                title,
                                assigned,
                                severity);

                        service.addIssue(bug);

                        dao.insertBug(bug);

                        break;

                    case 2:

                        System.out.print("Enter ID: ");
                        int taskId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String taskTitle = sc.nextLine();

                        System.out.print("Enter Assigned To: ");
                        String taskAssigned = sc.nextLine();

                        System.out.print("Enter Hours: ");
                        int hours = sc.nextInt();

                        Task task = new Task(
                                taskId,
                                taskTitle,
                                taskAssigned,
                                hours);

                        service.addIssue(task);

                        break;

                    case 3:

                        service.displayAllIssues();

                        break;

                    case 4:

                        dao.getAllBugs();

                        break;

                    case 5:

                        System.out.println("Exiting...");
                        break;

                    default:

                        System.out.println("Invalid Choice");
                }

            } catch (Exception e) {

                System.out.println(e.getMessage());
            }

        } while (choice != 5);

        sc.close();
    }
}