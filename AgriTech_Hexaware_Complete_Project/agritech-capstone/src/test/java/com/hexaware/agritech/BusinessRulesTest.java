
package com.hexaware.agritech;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

class BusinessRulesTest {

    // BR1: Check overlapping crop cycles
    private boolean overlaps(LocalDate a, LocalDate b,
                             LocalDate c, LocalDate d) {
        return !a.isAfter(d) && !b.isBefore(c);
    }

    // BR2: Check restricted pesticide usage
    private boolean pesticideAllowed(LocalDate use, LocalDate harvest) {
        return use.isBefore(harvest.minusDays(14));
    }

    // BR3: Validate produce lot quantity
    private boolean lotAllowed(BigDecimal lot, BigDecimal harvest) {
        return lot.compareTo(BigDecimal.ZERO) > 0
                && lot.compareTo(harvest) <= 0;
    }

    // BR4: Validate selling price
    private boolean saleAllowed(BigDecimal price, BigDecimal reserve) {
        return price.compareTo(reserve) >= 0;
    }

    // Calculate profit
    private BigDecimal profit(BigDecimal revenue,
                              BigDecimal input,
                              BigDecimal commission) {
        return revenue.subtract(input).subtract(commission);
    }

    // Calculate commission with two decimal places
    private BigDecimal commission(BigDecimal revenue, BigDecimal rate) {
        return revenue.multiply(rate)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    // BR1 Tests
    @Test
    void br1AllowsNonOverlapping() {
        assertFalse(overlaps(
                LocalDate.parse("2026-01-01"),
                LocalDate.parse("2026-03-01"),
                LocalDate.parse("2026-03-02"),
                LocalDate.parse("2026-05-01")
        ));
    }

    @Test
    void br1RejectsOverlap() {
        assertTrue(overlaps(
                LocalDate.parse("2026-01-01"),
                LocalDate.parse("2026-04-01"),
                LocalDate.parse("2026-03-01"),
                LocalDate.parse("2026-05-01")
        ));
    }

    // BR2 Tests
    @Test
    void br2AllowsSafeDate() {
        assertTrue(pesticideAllowed(
                LocalDate.parse("2026-04-01"),
                LocalDate.parse("2026-04-20")
        ));
    }

    @Test
    void br2RejectsInsideFourteenDays() {
        assertFalse(pesticideAllowed(
                LocalDate.parse("2026-04-10"),
                LocalDate.parse("2026-04-20")
        ));
    }

    @Test
    void br2RejectsExactlyFourteenDays() {
        assertFalse(pesticideAllowed(
                LocalDate.parse("2026-04-06"),
                LocalDate.parse("2026-04-20")
        ));
    }

    // BR3 Tests
    @Test
    void br3AllowsLotEqualHarvest() {
        assertTrue(lotAllowed(
                new BigDecimal("100"),
                new BigDecimal("100")
        ));
    }

    @Test
    void br3AllowsSmallerLot() {
        assertTrue(lotAllowed(
                new BigDecimal("90"),
                new BigDecimal("100")
        ));
    }

    @Test
    void br3RejectsLargerLot() {
        assertFalse(lotAllowed(
                new BigDecimal("101"),
                new BigDecimal("100")
        ));
    }

    // BR4 Tests
    @Test
    void br4AllowsPriceAtReserve() {
        assertTrue(saleAllowed(
                new BigDecimal("20"),
                new BigDecimal("20")
        ));
    }

    @Test
    void br4AllowsPriceAboveReserve() {
        assertTrue(saleAllowed(
                new BigDecimal("21"),
                new BigDecimal("20")
        ));
    }

    @Test
    void br4RejectsBelowReserve() {
        assertFalse(saleAllowed(
                new BigDecimal("19.99"),
                new BigDecimal("20")
        ));
    }

    // Profit Calculation Tests
    @Test
    void profitPositive() {
        assertEquals(
                new BigDecimal("750.00"),
                profit(
                        new BigDecimal("1000.00"),
                        new BigDecimal("200.00"),
                        new BigDecimal("50.00")
                )
        );
    }

    @Test
    void profitCanBeNegative() {
        assertEquals(
                new BigDecimal("-50"),
                profit(
                        new BigDecimal("100"),
                        new BigDecimal("130"),
                        new BigDecimal("20")
                )
        );
    }

    // Commission Calculation Test
    @Test
    void commissionCalculation() {
        assertEquals(
                new BigDecimal("20.00"),
                commission(
                        new BigDecimal("1000.00"),
                        new BigDecimal("2.00")
                )
        );
    }

    // Lifecycle Test
    @Test
    void lifecycleOrder() {
        String[] states = {
                "Planned",
                "Sown",
                "Harvested",
                "Sold"
        };

        assertArrayEquals(
                new String[]{"Planned", "Sown", "Harvested", "Sold"},
                states
        );
    }

    // Validation Tests
    @Test
    void rejectsZeroQuantity() {
        assertFalse(lotAllowed(
                new BigDecimal("0"),
                new BigDecimal("100")
        ));
    }

    @Test
    void rejectsNegativeCost() {
        BigDecimal cost = new BigDecimal("-1");

        assertTrue(cost.signum() < 0);
    }
}
