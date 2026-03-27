package com.xavier.carRental;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int adminCode=111;
        int adId=0;
        int c_Id=0;
        HashMap<String,Admin> admins=new HashMap<>();
        CarRentalSystem cr=new CarRentalSystem();
        while(true){
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");

            int choice=sc.nextInt();
            switch (choice){
                case 1:{
                    System.out.println("<----Admin Menu---->");
                    System.out.println("1.Signup");
                    System.out.println("2.Login");
                    System.out.println("3.Back");
                    int option =sc.nextInt();
                    if(option==1) {
                        System.out.println("Enter Admin Access Code");
                        int code = sc.nextInt();
                        if (code == adminCode) {
                            adId++;
                            System.out.println("Enter Admin User Name");
                            String uname = sc.next();
                            if(admins.containsKey(uname)){
                                System.out.println("Admin already exists --> go to login");
                            }
                            System.out.println("Enter Admin Password");
                            String pass = sc.next();
                            Admin admin = new Admin(adId, uname, pass);
                            admins.put(admin.getAdName(),admin);

                            break;
                        } else {
                            System.out.println("Admin Access code is Incorrect !!");
                            break;
                        }
                    }
                    else if(option==2){
                        System.out.println("Enter Admin User Name");
                        String uname = sc.next();
                        System.out.println("Enter Admin Password");
                        String pass = sc.next();
                        boolean loggedIn=true;
                        if(admins.containsKey(uname) && (pass.equals(admins.get(uname).getPassword()))){
                            while(loggedIn){
                                System.out.println("1.Add Car");
                                System.out.println("2. Remove Car");
                                System.out.println("3.Search Car");
                                System.out.println("4.View Reservations");
                                System.out.println("5. View Customer Details");
                                System.out.println("6. View Specific Car Details");
                                System.out.println("7. View All Car Details");
                                System.out.println("8. Exit");
                                int opt=sc.nextInt();
                                switch (opt){
                                    case 1:{
                                        System.out.println("Enter Car Id");
                                        int carId=sc.nextInt();
                                        System.out.println("Enter Make");
                                        String make=sc.next();
                                        System.out.println("Enter Model");
                                        String model=sc.next();
                                        System.out.println("Enter year");
                                        int year=sc.nextInt();
                                        System.out.println("Enter Car Number Plate ");
                                        String numberPlate=sc.next();
                                        System.out.println("Enter Rent price per day");
                                        double rentPrice=sc.nextDouble();
                                        System.out.println("Enter car type  \n 1.Sedan \n 2. HatchBack \n 3.SUV");
                                        int typeOpt=sc.nextInt();
                                        carType type=null;
                                        if(typeOpt==1){
                                            type=carType.SEDAN;
                                        } else if (typeOpt==2) {
                                            type=carType.HATCHBACK;
                                        }
                                        else if(typeOpt==3) {
                                            type=carType.SUV;
                                        }
                                        else{
                                            System.out.println("Enter correct type");
                                        }
                                        cr.addCar(carId,make,model,year,numberPlate,rentPrice,type);
                                        break;
                                    }
                                    case 2:{
                                        System.out.println("Enter Car Id to remove");
                                        int carId=sc.nextInt();
                                        cr.removeCar(carId);
                                        break;
                                    }
                                    case 3:{
                                        System.out.println("------Search Car-----");
                                        System.out.println("Enter car details to search");
                                        System.out.println("Enter Car type to search \n 1.Sedan \n 2. HatchBack \n 3.SUV");
                                        int typeOpt=sc.nextInt();
                                        carType type=null;
                                        if(typeOpt==1){
                                            type=carType.SEDAN;
                                        } else if (typeOpt==2) {
                                            type=carType.HATCHBACK;
                                        }
                                        else if(typeOpt==3) {
                                            type=carType.SUV;
                                        }
                                        else{
                                            System.out.println("Enter correct type");
                                        }
                                        System.out.println("Enter Price range");
                                        double priceRange=sc.nextInt();
                                        cr.searchCars(type,priceRange);
                                        break;
                                    }
                                    case 4:{
                                        System.out.println("All reservations");
                                        cr.viewReservations();
                                        break;
                                    }
                                    case 5:{
                                        System.out.println("         Customer Details          ");
                                        cr.customerDetails();
                                        break;
                                    }

                                    case 6:{
                                        System.out.println("Enter CarId to search");
                                        int carId=sc.nextInt();
                                        cr.viewCarDetails(carId);
                                        break;
                                    }
                                    case 7:{
                                        System.out.println("         All car Details        ");
                                        cr.allCarDetails();
                                        break;

                                    }
                                    case 8:{
                                        loggedIn=false;
                                        break;
                                    }

                                    default:{
                                        System.out.println("Enter Valid Choice");
                                    }
                                }
                            }
                        }
                        else{
                            System.out.println("Incorrect Credentials");
                            break;
                        }

                    }
                    else{
                        break;
                    }
                    break;
                }
                case 2:{
                    System.out.println("Welcome Customer");
                    System.out.println("1.Signup");
                    System.out.println("2.Login");
                    System.out.println("3.Exit");

                    int option = sc.nextInt();

                    if(option == 1) {
                        System.out.println("Enter User Name");
                        String name = sc.next();

                        if(cr.getCustomer(name) != null){
                            System.out.println("Customer already exists");
                            break;
                        }

                        System.out.println("Enter Contact No");
                        String contact = sc.next();

                        System.out.println("Enter your LicenceNo");
                        String licence = sc.next();

                        c_Id++;
                        Customer customer = new Customer(c_Id, name, contact, licence);
                        cr.addCustomers(customer);

                        System.out.println("Signup successful");
                        break;
                    }
                    else if(option == 2){
                        System.out.println("Enter User Name");
                        String name = sc.next();

                        Customer c = cr.getCustomer(name);
                        if(c == null){
                            System.out.println("No customer found");
                            break;
                        }

                        boolean customerLoggedIn = true;

                        while(customerLoggedIn){
                            System.out.println("<-----Customer Menu---->");
                            System.out.println("1.Book Car");
                            System.out.println("2.View Available Cars");
                            System.out.println("3.Search Car");
                            System.out.println("4.View payment Details");
                            System.out.println("5.Exit");

                            int opt = sc.nextInt();

                            switch(opt){
                                case 1:{
                                    System.out.println("-----Car Reservation----");
                                    System.out.println("Enter Car type\n1.Sedan \n2.HatchBack \n3.SUV");
                                    int typeOpt = sc.nextInt();

                                    carType type = null;
                                    if(typeOpt == 1){
                                        type = carType.SEDAN;
                                    } else if(typeOpt == 2){
                                        type = carType.HATCHBACK;
                                    } else if(typeOpt == 3){
                                        type = carType.SUV;
                                    } else {
                                        System.out.println("Enter correct type");
                                        break;
                                    }

                                    System.out.println("Enter Car Id");
                                    int carId = sc.nextInt();



                                    System.out.println("Enter Start Date(From) -- yyyy-MM-dd");
                                    LocalDate start = LocalDate.parse(sc.next());

                                    System.out.println("Enter End Date(To) -- yyyy-MM-dd");
                                    LocalDate end = LocalDate.parse(sc.next());
                                    System.out.println("Can we procees to payment ? \n 1.Yes \n 2.No");
                                    int yN=sc.nextInt();
                                    if(yN==1) {
                                        System.out.println("Select Payment Method");
                                        System.out.println("1.Cash");
                                        System.out.println("2.UPI");
                                        System.out.println("3.Card");
                                        int payOpt = sc.nextInt();
                                        String payMethod = "";
                                        if (payOpt == 1) {
                                            payMethod = "Cash";
                                        } else if (payOpt == 2) {
                                            payMethod = "UPI";
                                        } else {
                                            payMethod = "Card";
                                        }

                                        cr.bookCar(carId, c, type, start, end, payMethod);
                                        break;
                                    }
                                    else{
                                        System.out.println("Payment Cancelled");
                                    break;
                                    }
                                }
                                case 2:{
                                    System.out.println("Available Cars");
                                    cr.availableCars();
                                    break;

                                }

                                case 3:{
                                    System.out.println("------Search Car-----");
                                    System.out.println("Enter Car type to search \n1.Sedan \n2.HatchBack \n3.SUV");
                                    int typeOpt = sc.nextInt();

                                    carType type = null;
                                    if(typeOpt == 1){
                                        type = carType.SEDAN;
                                    } else if(typeOpt == 2){
                                        type = carType.HATCHBACK;
                                    } else if(typeOpt == 3){
                                        type = carType.SUV;
                                    } else {
                                        System.out.println("Enter correct type");
                                        break;
                                    }

                                    System.out.println("Enter Price range");
                                    double priceRange = sc.nextDouble();

                                    cr.searchCars(type, priceRange);
                                    break;
                                }
                                case 4:{
                                    System.out.println("Payment Details");
                                    System.out.println("Enter Payment ID");
                                    int pid=sc.nextInt();

                                    cr.viewPayment(pid);
                                    break;
                                }
                                case 5:{
                                    customerLoggedIn = false;
                                    break;
                                }

                                default:
                                    System.out.println("Enter valid choice");
                            }
                        }
                        break;
                    }
                    else{
                        break;
                    }
                }
                case 3:
                    return;
                default:
                    System.out.println("Enter Valid Choice");

            }
        }
    }
}