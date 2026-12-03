package com.pluralsight.util;

import com.pluralsight.models.Order;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static void saveReceipt(Order order) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = now.format(formatter) + ".txt";

        try {
            FileWriter writer = new FileWriter("receipts/" + fileName);
            writer.write(order.getOrderDetails());
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save receipt.");
        }
    }
}