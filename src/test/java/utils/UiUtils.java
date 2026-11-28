package utils;

import java.util.List;

public class UiUtils {


    public static Double getPriceAsDouble(String price){

       return Double.parseDouble(price.replace("€","")) ;
    }

    public static String generateRandomProductName(){
        List<String> productNames = List.of(
                "Wireless Headphones",
                "Mechanical Keyboard",
                "USB-C Hub",
                "Portable Monitor",
                "Bluetooth Speaker",
                "Gaming Mouse",
                "Laptop Stand",
                "Webcam",
                "Noise Cancelling Earbuds",
                "Smart Watch",
                "Running Backpack",
                "Travel Mug",
                "Insulated Water Bottle",
                "Yoga Mat",
                "Resistance Bands",
                "Adjustable Dumbbells",
                "Foam Roller",
                "Camping Lantern",
                "Portable Power Bank",
                "Solar Charger",
                "Desk Lamp",
                "Office Chair",
                "Ergonomic Footrest",
                "LED Light Strip",
                "Air Purifier",
                "Coffee Grinder",
                "French Press",
                "Digital Kitchen Scale",
                "Cast Iron Skillet",
                "Storage Organizer"
        );

        return productNames.get((int) (Math.random() * productNames.size()));
    }


}
