/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.school.matresssalesapp;

/**
 *
 * @author Student
 */
public class MatressSalesApp {

    public static void main(String[] args) {
           // 1. Single-dimensional arrays for row and column labels (Q.1.1)
   
      
System.out.println("Entre number of sales for month 1 Cozy Monarch Mattress:");
System.out.println("Entre number of sales for month 1 Cozy Monarch Mattress:");
System.out.println("Entre number of sales for month 1 Cozy Monarch Mattress:");

System.out.println("Entre number of sales for month 1 Restonic Barbados mattress:");
System.out.println("Entre number of sales for month 1 Restonic Barbados mattress:");
System.out.println("Entre number of sales for month 1 Restonic Barbados mattress:");

System.out.println("Entre number of sales for month 1 Sealy Phuket mattress:");
System.out.println("Entre number of sales for month 1 Sealy Phuket mattress:");
System.out.println("Entre number of sales for month 1 Sealy Phuket mattress:");
        


        // 1. Single-dimensional arrays to store month headings and movie titles (Q.1.1)
        String[] months = {"JAN", "FEB", "MAR"};
        String[] movies = {"Napoleon", "Oppenheimer"};

        // 2. Two-dimensional array storing ticket sales: rows = movies, columns = months (Q.1.1)
        int[][] ticketSales = {
            {3000, 1500, 1700}, // Napoleon sales for JAN, FEB, MAR
            {3500, 1200, 1600}  // Oppenheimer sales for JAN, FEB, MAR
        };

        // 3. Single-dimensional array to hold each movie's calculated total sales
        int[] totalSales = new int[movies.length];

        // Instantiate the MovieTickets class to access calculation methods (Q.1.2)
        MovieTickets movieTickets = new MovieTickets();

        // 4. Print the report title and column headers using individual array indices, [1], [2]
        System.out.println("MOVIE TICKET SALES REPORT - 2024\n");
        System.out.printf("%-18s %-10s %-10s %-10s%n", "", months[0], months[1], months[2]);
        System.out.println("------------------------------------------------------------");

        // 5. Loop through each movie row to print monthly figures and calculate totals
        for (int row = 0; row < movies.length; row++) {
            System.out.printf("%-18s %-10d %-10d %-10d%n",
                    movies[row],
                    ticketSales[row][0], // JAN sales (column 0)
                    ticketSales[row][1], // FEB sales (column 1)
                    ticketSales[row][2]  // MAR sales (column 2)
            );

            // Calculate and store total sales for the current movie using MovieTickets class
            totalSales[row] = movieTickets.TotalMovieSales(ticketSales[row]);
        }

        System.out.println(); // Blank line for spacing

        // 6. Display total movie ticket sales for each movie (Q.1.1)
        for (int i = 0; i < movies.length; i++) {
            System.out.println("Total movie ticket sales for " + movies[i] + " " + totalSales[i]);
        }

       
    }
}
    

