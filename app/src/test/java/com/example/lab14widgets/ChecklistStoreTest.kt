package com.example.lab14widgets
import org.junit.Assert.assertEquals
import org.junit.Test

class ChecklistStoreTest {
    @Test fun emptyIsZero() = assertEquals(0, ChecklistStore.percent(0))
    @Test fun halfIsFifty() = assertEquals(50, ChecklistStore.percent(3))
    @Test fun completeIsOneHundred() = assertEquals(100, ChecklistStore.percent(6))
    @Test fun outOfRangeIsClamped() {
        assertEquals(0, ChecklistStore.percent(-1))
        assertEquals(100, ChecklistStore.percent(7))
    }
}
