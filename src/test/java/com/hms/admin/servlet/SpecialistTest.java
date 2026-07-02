package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInstance;

    @BeforeEach
    public void setup() {
        specialistInstance = new Specialist();
    }

    @Test
    public void testConstructor_NoArgs() {
        Specialist specialist = new Specialist();
        assertEquals(0, specialist.getId());
        assertEquals(null, specialist.getSpecialistName());
    }

    @Test
    public void testConstructor_WithArgs() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertEquals(1, specialist.getId());
        assertEquals("John Doe", specialist.getSpecialistName());
    }

    @Test
    public void testGetId() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertEquals(1, specialist.getId());
    }

    @Test
    public void testGetId_NullSpecialist() {
        Specialist specialist = null;
        assertThrows(NullPointerException.class, () -> specialist.getId());
    }

    @Test
    public void testSetId() {
        Specialist specialist = new Specialist(1, "John Doe");
        specialist.setId(2);
        assertEquals(2, specialist.getId());
    }

    @Test
    public void testSetId_NullSpecialist() {
        Specialist specialist = null;
        assertThrows(NullPointerException.class, () -> specialist.setId(2));
    }

    @Test
    public void testGetSpecialistName() {
        Specialist specialist = new Specialist(1, "John Doe");
        assertEquals("John Doe", specialist.getSpecialistName());
    }

    @Test
    public void testGetSpecialistName_NullSpecialist() {
        Specialist specialist = null;
        assertThrows(NullPointerException.class, () -> specialist.getSpecialistName());
    }

    @Test
    public void testSetSpecialistName() {
        Specialist specialist = new Specialist(1, "John Doe");
        specialist.setSpecialistName("Jane Doe");
        assertEquals("Jane Doe", specialist.getSpecialistName());
    }

    @Test
    public void testSetSpecialistName_NullSpecialist() {
        Specialist specialist = null;
        assertThrows(NullPointerException.class, () -> specialist.setSpecialistName("Jane Doe"));
    }
}