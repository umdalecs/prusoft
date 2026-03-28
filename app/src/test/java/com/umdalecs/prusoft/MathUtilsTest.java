package com.umdalecs.prusoft;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.LinkedList;
import java.util.List;

public class MathUtilsTest {
    @Test
    public void leftNull() {
        var mathutils = new MathUtils();

        LinkedList<Integer> left = null;
        var right = List.of(1);

        var result = mathutils.add(left, right);

        assertThat(result).isNull();
    }

    @Test
    public void leftEmpty() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>();
        var right = List.of(1);

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(1);
    }

    @Test
    public void rightNull() {
        var mathutils = new MathUtils();

        var left = List.of(1);
        LinkedList<Integer> right = null;

        var result = mathutils.add(left, right);

        assertThat(result).isNull();
    }

    @Test
    public void rightEmpty() {
        var mathutils = new MathUtils();

        var left = List.of(1);
        var right = new LinkedList<Integer>();

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(1);
    }

    @Test
    public void oneDigitWithoutCarry() {
        var mathutils = new MathUtils();

        var left = List.of(1);
        var right = List.of(1);

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(2);
    }

    @Test
    public void oneDigitWithCarry() {
        var mathutils = new MathUtils();

        var left = List.of(9);
        var right = List.of(1);

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(1, 0);
    }

    @Test
    public void multipleDigitWithoutCarry() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(1, 2, 3));
        var right = new LinkedList<Integer>(List.of(1, 2, 3));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(2, 4, 6);
    }

    @Test
    public void multipleDigitWithCarryInLessSignificant() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(1, 2, 9));
        var right = new LinkedList<Integer>(List.of(1, 2, 1));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(2, 5, 0);
    }

    @Test
    public void multipleDigitWithCarryBetweenDigits() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(1, 9, 4));
        var right = new LinkedList<Integer>(List.of(1, 1, 2));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(3, 0, 6);
    }

    @Test
    public void multipleDigitWithMultipleCarry() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(1, 9, 9));
        var right = new LinkedList<Integer>(List.of(1, 1, 1));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(3, 1, 0);
    }

    @Test
    public void multipleDigitWithNotConsecutiveMultipleCarry() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(1, 0, 9, 0, 9));
        var right = new LinkedList<Integer>(List.of(1, 0, 1, 0, 1));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(2, 1, 0, 1, 0);
    }

    @Test
    public void multipleDigitInMostSignificant() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(9, 0, 9));
        var right = new LinkedList<Integer>(List.of(1, 0, 1));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(1, 0, 1, 0);
    }

    @Test
    public void differentLengthWithoutCarry() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(1, 5));
        var right = new LinkedList<Integer>(List.of(3));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(1, 8);
    }

    @Test
    public void differentLengthWithCarryInLessSignificant() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(1, 9));
        var right = new LinkedList<Integer>(List.of(1));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(2, 0);
    }

    @Test
    public void differentLengthWithCarryBetweenDigits() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(1, 9, 0));
        var right = new LinkedList<Integer>(List.of(1, 0));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(2, 0, 0);
    }

    @Test
    public void differentLengthWithMultipleCarry() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(1, 9, 9, 9));
        var right = new LinkedList<Integer>(List.of(1, 1, 1));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(2, 1, 1, 0);
    }

    @Test
    public void differentLengthWithNotConsecutiveMultipleCarry() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(9, 9, 0, 9, 0, 9));
        var right = new LinkedList<Integer>(List.of(1, 0, 1, 0, 1));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(1, 0, 0, 1, 0, 1, 0);
    }

    @Test
    public void leftZeroesWithoutCarry() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(0, 2));
        var right = new LinkedList<Integer>(List.of(1));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(0, 3);
    }

    @Test
    public void leftZeroesWithCarry() {
        var mathutils = new MathUtils();

        var left = new LinkedList<Integer>(List.of(0, 9));
        var right = new LinkedList<Integer>(List.of(1));

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(1, 0);
    }

    @Test
    public void invalidLeft() {
        assertThatThrownBy(() -> {
            var mathutils = new MathUtils();

            var left = new LinkedList<Integer>(List.of(10));
            var right = new LinkedList<Integer>(List.of(1));

            var result = mathutils.add(left, right);
        }).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void invalidRight() {
        assertThatThrownBy(() -> {
            var mathutils = new MathUtils();

            var left = new LinkedList<Integer>(List.of(1));
            var right = new LinkedList<Integer>(List.of(10));

            var result = mathutils.add(left, right);
        }).isInstanceOf(IllegalArgumentException.class);
    }
}
