/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.school.matresssalesapp;

/**
 *
 * @author Student
 */
public class Product implements IProduct {

    /**
     * Loops through all rows (years) and columns (quarters) to sum every sale.
     */
    @Override
    public int TotalSales(int[][] product) {
        int total = 0;
        for (int row = 0; row < product.length; row++) {
            for (int col = 0; col < product[row].length; col++) {
                total += product[row][col]; // Add each quarter's sale to total
            }
        }
        return total;
    }

    /**
     * Calculates the average sale across all recorded quarters.
     */
    @Override
    public double AverageSales() {
        int total = TotalSales(product); // Reuse TotalSales to avoid duplicate code
        int count = 0;

        // Count total number of data elements (2 years x 3 quarters = 6)
        for (int row = 0; row < product.length; row++) {
            count += product[row].length;
        }

        // Cast to double so decimal precision is preserved before rounding in output
        return (double) total / count;
    }
    
}
