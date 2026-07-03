/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.qn3.aquasmart;

/**
 *
 * @author mujunijoshua
 */
public class Main {
    public static void main(String[] args) {
        SmartMeter meter = new SmartMeter("MTR001", 0);

        System.out.println("Loaded token, new balance: " + meter.loadToken(1000));
        System.out.println("Consumption 1 (5 litres): " + meter.recordConsumption(5));
        System.out.println("Consumption 2 (15 litres): " + meter.recordConsumption(15));
        System.out.println("Consumption 3, valve should be closed: " + meter.recordConsumption(1));
    }
}
