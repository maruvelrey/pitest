package com.rdelgatte.pitest;

import org.junit.Before;
import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RangeValidatorTest {

    private RangeValidator cut;

    @Before
    public void setUp() {
        cut = new RangeValidator();
    }

    /**
     * Pruebas para el método {@link RangeValidator#isValid(int)}
     */

    @Test
    public void shouldReturnTrueGiven50() {
        assertThat(cut.isValid(50)).isTrue();
    }

    @Test
    public void shouldReturnFalseGiven200() {
        assertThat(cut.isValid(200)).isFalse();
    }

    @Test
    public void shouldReturnTrueGiven100() {
        assertThat(cut.isValid(100)).isTrue();
    }

    @Test
    public void shouldReturnFalseGiven0() {
        assertThat(cut.isValid(0)).isFalse();
    }
}
