package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    public void checkIn_RoomIsOccupiedAndDirty_RoomIsAvailable() {
        // arrange
        Room room1 = new Room(10, 150);
        boolean isOccupied = false;
        boolean isDirty = false;

        // act
        room1.checkIn();

        // assert
        assertTrue(room1.isOccupied());
        assertTrue(room1.isDirty());
    }
    @Test
    public void checkOut_RoomIsNotOccupied_RoomIsOccupied() {
        // arrange
        Room room2 = new Room(10, 150);
        boolean isOccupied = true;

        // act
        room2.checkout();

        // assert
        assertFalse(room2.isOccupied());
    }
    @Test
    public void cleanRoom_RoomIsNotDirty_RoomIsDirty() {
        // arrange
        Room room3 = new Room(10, 150);
        boolean isDirty = true;

        // act
        room3.cleanRoom();

        // assert
        assertFalse(room3.isDirty());
    }
}