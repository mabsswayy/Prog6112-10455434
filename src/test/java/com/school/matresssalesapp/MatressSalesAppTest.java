/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.school.matresssalesapp;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Student
 */
public class MatressSalesAppTest {
    
    public MatressSalesAppTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of main method, of class MatressSalesApp.
     */
    @Test
   public void GetTotalProductsSold() {
    Product instance = new Product();
    assertEquals(2, instance.GetTotalProductSold());
    
    
}
@Test
public void GetAverageProductSold() {
    Product instance = new Product();
    assertEquals(4, instance.GetAverageProductsSold());
}

    
}
