package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        CellPhone myPhone = new CellPhone();

        System.out.print("What is your Serial Number?: ");
        int serialNumber = scanner.nextInt();
        scanner.nextLine();

        myPhone.setSerialNumber(serialNumber);



        //model
        System.out.print("\nwhat is the model of your Phone?: ");
        String model = scanner.nextLine();

        myPhone.setModel(model);




        //carrier
        System.out.print("\nWhat is your Carrier?: ");
        String carrier = scanner.nextLine();
        myPhone.setCarrier(carrier);


        //Phoner number


        System.out.print("\nWhat is your Phone Number?: ");

        String phoneNumber = scanner.nextLine();
        myPhone.setPhoneNumber(phoneNumber);


        // Owner

        System.out.print("\nWho Is the owner?: ");
        String Owner = scanner.nextLine();
        myPhone.setOwner(Owner);


        myPhone.dial("(704-352-9653)");
        display(myPhone);
    }

    private static void display(CellPhone phone){
        System.out.println("------------------");
        System.out.println("CELL PHONE");
        System.out.println("Owner:  " + phone.getOwner());
        System.out.println("Model: "+ phone.getModel());
        System.out.println("Phone Number: "+ phone.getPhoneNumber());

    }
}
