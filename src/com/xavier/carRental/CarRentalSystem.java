package com.xavier.carRental;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Scanner;

public class CarRentalSystem {
Scanner sc=new Scanner(System.in);
 private HashMap<String,Customer>customers=new HashMap<>();
 private HashMap<Integer,Reservation>reservations=new HashMap<>();
 private HashMap<Integer,Payment>payments=new HashMap<>();


    HashMap<Integer,Car> cars=new HashMap<>();
    int  Rid=0;
    int pId=0;

 CarRentalSystem(){

 }
 void addCustomers(Customer customer){
     customers.put(customer.getName(),customer);
 }
    Customer getCustomer(String name){
        return customers.get(name);
    }
 void addCar(int carId,String make,String model,int year,String numberPlate,double rentalPrice,carType carType){
     if(cars.containsKey(carId)){
         System.out.println("Car already Exists!!");
         return;
     }
     Car car=new Car(carId,make,model,year,numberPlate,rentalPrice,carType);
     cars.put(carId,car);
     System.out.println("Car added successfully!!");
 }
 void removeCar(int carId){
     if(!cars.containsKey(carId)){
         System.out.println("Car not found");
         return;
     }
     cars.remove(carId);
     System.out.println("Car Removed");
 }
 void searchCars(carType type,double priceRange){
     boolean flag=false;
     for(Car car :cars.values()){
         if(car.getCarType()==type && car.getRentalPrice()<=priceRange && car.isAvailable() ){
             flag=true;
             System.out.println("Car Id :"+car.getCarId());
             System.out.println("Model :"+car.getModel());
             System.out.println("Price :"+car.getRentalPrice());
             System.out.println("Availability :"+car.isAvailable());
         }
     }
     if(!flag){
         System.out.println("No Cars available");
     }
 }
 void viewCarDetails(int carId){
     if(!cars.containsKey(carId)){
         System.out.println("Car not found!");
         return;
     }
     Car car=cars.get(carId);
     System.out.println("----------Car Details---------");
     System.out.println("Car Id :"+car.getCarId());
     System.out.println("Car Make :"+car.getMake());
     System.out.println("Model :"+car.getModel());
     System.out.println("Price :"+car.getRentalPrice());
     System.out.println("NumberPlate : "+car.getNumberPlate());
     System.out.println("Availability :"+car.isAvailable());
     System.out.println("---------------------------------");

 }
    void bookCar(int carId, Customer c, carType type, LocalDate start, LocalDate end, String payMethod) {
        if (!cars.containsKey(carId)) {
            System.out.println("Car Not found");
            return;
        }

        Car car = cars.get(carId);

        if (type != car.getCarType()) {
            System.out.println("Car model Type mis Matched!!");
            return;
        }

        if (!car.isAvailable()) {
            System.out.println("Car Not available");
            return;
        }

        if (start.isAfter(end) || start.equals(end)) {
            System.out.println("Invalid Date Entry");
            return;
        }

        long days = ChronoUnit.DAYS.between(start, end);
        double totalAmount = days * car.getRentalPrice();

        System.out.println("Total Amount = " + totalAmount);

        if (!(payMethod.equalsIgnoreCase("cash") ||
                payMethod.equalsIgnoreCase("card") ||
                payMethod.equalsIgnoreCase("upi"))) {
            System.out.println("Invalid Payment Method");
            return;
        }

        pId++;
        Payment p = new Payment(payMethod, "Pending", totalAmount, pId);

        System.out.println("Confirm Payment? (yes/no)");
        String confirm = sc.next();

        if (confirm.equalsIgnoreCase("yes")) {
            p.setStatus("Paid");
            payments.put(pId, p);

            Rid++;
            Reservation rs = new Reservation(Rid, car, c, start, end, totalAmount);
            rs.setPayment(p);
            reservations.put(Rid, rs);

            car.setAvailable(false);

            System.out.println("Payment Successful");
            System.out.println("Car booked Successfully!");
            System.out.println("Reservation Id = " + Rid);
            System.out.println("Payment Id = " + pId);
        } else {
            p.setStatus("Failed");
            payments.put(pId, p);
            System.out.println("Payment Failed");
            System.out.println("Booking Cancelled");
        }
    }


 void viewReservations(){
     if(reservations.isEmpty()){
         System.out.println("No current Reservations");
     }
     for(Reservation r:reservations.values()){
         System.out.println("Reservation Id :"+ r.getReservationId());
         System.out.println("Car :"+ r.getCar());
         System.out.println("Current customer :"+ r.getCustomer());
         System.out.println("Start Date :"+ r.getStartDate());
         System.out.println("End Date :"+ r.getEndDate());
     }
 }
 void allCarDetails(){
     if(cars.isEmpty()){
         System.out.println("No car details available");
     }
     for(Car c:cars.values()){
         System.out.println("-------------------------------------------");
         System.out.println("Car Id :"+c.getCarId());
         System.out.println("Car Make :"+c.getMake());
         System.out.println("Model :"+c.getModel());
         System.out.println("Price :"+c.getRentalPrice());
         System.out.println("NumberPlate : "+c.getNumberPlate());
         if(c.isAvailable()){
             System.out.println("Available");
         }
         else{
             System.out.println(" Booked");
         }
         System.out.println("-------------------------------------------");
     }
 }
 void customerDetails(){
     if(customers.isEmpty()){
         System.out.println("No customers available");
     }
     boolean flag=false;
     for(Customer c:customers.values()){
         System.out.println("Name :"+c.getName());
         System.out.println("Customer Id"+c.getCustomerId());
         System.out.println("Contact No :"+c.getContactNo());
         System.out.println("Licence"+c.getLicenceNo());

     for(Reservation r:reservations.values()) {
         if (r.getCustomer().equals(c)) {
             flag=true;
             System.out.println("Reservation Id"+r.getReservationId());
             System.out.println("Car Reserved"+r.getCar());
             System.out.println("From"+r.getStartDate());
             System.out.println("To"+r.getEndDate());
         }
     }
     }
     if(!flag){
         System.out.println("-------------------------");
         System.out.println("No current Reservation");
         System.out.println("-------------------------");
     }
 }
 void availableCars(){
     for(Car c:cars.values()){
         if(c.isAvailable()){
             System.out.println("Car Id :"+c.getCarId());
             System.out.println("Model :"+c.getModel());
             System.out.println("Price :"+c.getRentalPrice());
             System.out.println("Available");
         }
     }
 }
 void viewPayment(int pid){
     if(!payments.containsKey(pid)){
         System.out.println("No such payments");
         return;
     }
     Payment p=payments.get(pid);

     System.out.println("Payment Id"+p.getPaymentId());
     System.out.println("Total amount paid"+p.getAmount());
     System.out.println("Paid via "+p.getMethod());
     System.out.println("Status"+p.getStatus());
 }
}
