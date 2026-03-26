package Rationcard;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        RationCardDAO dao = new RationCardDAO();
        int choice;

        do {
            System.out.println("\n1.Add  2.View  3.View All  4.Update  5.Delete  0.Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");    String name    = sc.nextLine();
                    System.out.print("Address: "); String address = sc.nextLine();
                    System.out.print("Members: "); int members    = sc.nextInt(); sc.nextLine();
                    System.out.print("Type(APL/BPL/AAY): "); String type = sc.nextLine();
                    System.out.print("Mobile: ");  String mobile  = sc.nextLine();
                    dao.createCard(name, address, members, type, mobile);
                    break;

                case 2:
                    System.out.print("Enter Card ID: ");
                    dao.viewCard(sc.nextInt()); sc.nextLine();
                    break;

                case 3:
                    dao.viewAllCards();
                    break;

                case 4:
                    System.out.print("Card ID to update: "); int uid = sc.nextInt(); sc.nextLine();
                    System.out.print("New Name: ");    String uname = sc.nextLine();
                    System.out.print("New Address: "); String uaddr = sc.nextLine();
                    System.out.print("New Members: "); int umem     = sc.nextInt(); sc.nextLine();
                    System.out.print("New Type: ");    String utype = sc.nextLine();
                    System.out.print("New Mobile: ");  String umob  = sc.nextLine();
                    dao.updateCard(uid, uname, uaddr, umem, utype, umob);
                    break;

                case 5:
                    System.out.print("Card ID to delete: ");
                    dao.deleteCard(sc.nextInt()); sc.nextLine();
                    break;

                case 0:
                    System.out.println("Bye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}