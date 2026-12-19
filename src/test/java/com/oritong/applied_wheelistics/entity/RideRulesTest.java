package com.oritong.applied_wheelistics.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RideRulesTest {
    @Test
    void clampsCardsToZeroThroughFour() {
        assertEquals(0, RideRules.cards(-3));
        assertEquals(0, RideRules.cards(0));
        assertEquals(2, RideRules.cards(2));
        assertEquals(4, RideRules.cards(4));
        assertEquals(4, RideRules.cards(9));
    }

    @Test
    void computesGroundAndCableSpeeds() {
        assertEquals(5.612 / 20.0, RideRules.speed(false, 0), 1e-6);
        assertEquals(5.612 / 20.0 * 1.8, RideRules.speed(false, 4), 1e-6);
        assertEquals(0.8, RideRules.speed(true, 0), 1e-6);
        assertEquals(0.8 * 1.8, RideRules.speed(true, 4), 1e-6);
    }

    @Test
    void evaluatesEjectionAndMinimumHealth() {
        assertFalse(RideRules.eject(0.0, 0.0));
        assertFalse(RideRules.eject(0.54, 0.55));
        assertTrue(RideRules.eject(0.55, 0.55));
        assertEquals(1.0F, RideRules.landingHealth(2.0F, 5.0));
        assertEquals(1.0F, RideRules.landingHealth(1.0F, 1.0));
        assertEquals(0.5F, RideRules.landingHealth(0.5F, 1.0));
        assertEquals(15.0F, RideRules.landingHealth(20.0F, 1.0));
    }

    @Test
    void cyclesBangyouModes() {
        assertEquals(1, RideRules.nextMode(0));
        assertEquals(2, RideRules.nextMode(1));
        assertEquals(0, RideRules.nextMode(2));
    }
}
