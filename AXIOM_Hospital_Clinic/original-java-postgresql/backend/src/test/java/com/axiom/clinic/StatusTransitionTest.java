package com.axiom.clinic;
import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;
class StatusTransitionTest {
 @Test void acceptsOnlyValidWorkflow(){assertTrue(ClinicService.validTransition("PENDING","CONFIRMED"));assertTrue(ClinicService.validTransition("CONFIRMED","CHECKED_IN"));assertTrue(ClinicService.validTransition("CHECKED_IN","COMPLETED"));assertFalse(ClinicService.validTransition("COMPLETED","PENDING"));assertFalse(ClinicService.validTransition("CANCELLED","CONFIRMED"));assertFalse(ClinicService.validTransition("PENDING","COMPLETED"));}
}
