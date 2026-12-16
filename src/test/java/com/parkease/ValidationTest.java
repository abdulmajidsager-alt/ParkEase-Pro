package com.parkease;
import com.parkease.util.Validation;import com.parkease.service.FeeCalculator;import java.time.LocalDateTime;import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;
class ValidationTest {
 @Test void normalizesPlate(){assertEquals("ABC-123",Validation.plate(" abc-123 "));}
 @Test void rejectsInvalidPlate(){assertThrows(IllegalArgumentException.class,()->Validation.plate("!bad!"));}
 @Test void roundsStartedHoursUp(){LocalDateTime start=LocalDateTime.of(2026,1,1,10,0);assertEquals(2.0,FeeCalculator.calculate(start,start.plusMinutes(1),2.0));assertEquals(4.0,FeeCalculator.calculate(start,start.plusMinutes(61),2.0));assertEquals(2.0,FeeCalculator.calculate(start,start.plusMinutes(60),2.0));}
 @Test void rejectsNegativeInterval(){LocalDateTime start=LocalDateTime.of(2026,1,1,10,0);assertThrows(IllegalArgumentException.class,()->FeeCalculator.calculate(start,start.minusMinutes(1),2.0));}
 @Test void validatesSpot(){assertEquals("A01",Validation.spot("a01"));assertThrows(IllegalArgumentException.class,()->Validation.spot("A 01"));}
}
