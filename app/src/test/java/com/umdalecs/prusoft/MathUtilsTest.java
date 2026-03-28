package com.umdalecs.prusoft;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.LinkedList;
import java.util.List;

public class MathUtilsTest {
    @Test
    public void addDigitsWithoutCarry() {
        var mathutils = new MathUtils();

        var left = List.of(1);
        var right = List.of(1);

        var result = mathutils.add(left, right);

        assertThat(result)
                .containsExactly(2);
    }

//    @Test
//    public void addDigitsWithCarry() {
//        var mathutils = new MathUtils();
//
//        var left = List.of(9);
//        var right = List.of(1);
//
//        var result = mathutils.add(left, right);
//
//        System.out.println(result);
//
//        assertThat(result)
//                .containsExactly(1, 0);
//    }

    @Test
    public void addMultiDigit() {
        var mathutils = new MathUtils();

        LinkedList<Integer> left =  new LinkedList<>();
        left.add(1);
        left.add(7);

        LinkedList<Integer> right =  new LinkedList<>();
        right.add(2);
        right.add(3);

        var result = mathutils.add(left, right);

        System.out.println(result);

        assertThat(result)
                .containsExactly(4, 0);
    }

    @Test
    public void bothListsNull() {
        var mathutils = new MathUtils();

        var result = mathutils.add(null, null);

        assertThat(result).isNull();
    }
}
