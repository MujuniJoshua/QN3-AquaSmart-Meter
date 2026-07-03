package com.library.qn3.aquasmart;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensClosedValve() {
        SmartMeter meter = new SmartMeter("MTR001", 100);
        
        meter.recordConsumption(3);
        assertFalse(meter.isValveOpen());
        
        meter.loadToken(500);
        assertTrue(meter.isValveOpen());
    }

    @Test
    public void testConsumptionBeyondCreditClosesValve() {
        SmartMeter meter = new SmartMeter("MTR002", 100);
        
        boolean result = meter.recordConsumption(5);
        
        assertTrue(result);
        assertFalse(meter.isValveOpen());
    }
}