package com.parkease.util;
import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;
class ValidationTest {
 @Test void normalizesPlate(){assertEquals("ABC 123",Validation.plate("abc 123"));}
 @Test void rejectsShortPlate(){assertThrows(IllegalArgumentException.class,()->Validation.plate("A1"));}
 @Test void acceptsSpace(){assertEquals("P-01",Validation.space("p-01"));}
 @Test void rejectsSpaceWithWhitespace(){assertThrows(IllegalArgumentException.class,()->Validation.space("P 01"));}
 @Test void trimsOwner(){assertEquals("Ali Hassan",Validation.owner(" Ali Hassan "));}
}
