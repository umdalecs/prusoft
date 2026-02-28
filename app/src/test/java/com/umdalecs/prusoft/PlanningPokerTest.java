package com.umdalecs.prusoft;

import net.jqwik.api.*;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;


public class PlanningPokerTest {
    @Test
    public void rejectNullInput() {
        assertThatThrownBy(() ->
                new PlanningPoker()
                        .identifyExtremes(null)
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void rejectEmptyList() {
        assertThatThrownBy(() ->
                new PlanningPoker()
                        .identifyExtremes(Collections.emptyList())
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void rejectSingleElement() {
        assertThatThrownBy(() ->
                new PlanningPoker()
                        .identifyExtremes(List.of(new Estimate("Eleonor", 2)))
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void twoEstimates() {
        var estimates = List.of(
                new Estimate("Mauricio", 2),
                new Estimate("Frank", 4)
        );

        var devs = new PlanningPoker()
                .identifyExtremes(estimates);

        assertThat(devs)
                .containsExactlyInAnyOrder("Mauricio", "Frank");
    }

    /*@Test
    public void manyEstimates() {
        var estimates = List.of(
                new Estimate("Mauricio", 10),
                new Estimate("Arie", 5),
                new Estimate("Frank", 7)
        );

        var devs = new PlanningPoker().identifyExtremes(estimates);

        assertThat(devs)
                .containsExactlyInAnyOrder("Mauricio", "Arie");
    }*/

    @Property
    public void inAnyOrder(@ForAll("estimates")  List<Estimate> estimates) {
        estimates.add(new Estimate("MrLowEstimate", 1));
        estimates.add(new Estimate("MrHighEstimate", 100));

        Collections.shuffle(estimates);

        var devs = new PlanningPoker().identifyExtremes(estimates);

        assertThat(devs)
                .containsExactlyInAnyOrder("MrLowEstimate", "MrHighEstimate");
    }

    @Provide
    public Arbitrary<List<Estimate>> estimates() {
        var names = Arbitraries.strings().withChars('a', 'z').ofLength(5);
        var numbers = Arbitraries.integers().between(2, 99);

        var estimates = Combinators.combine(names, numbers)
                .as(Estimate::new);

        return estimates.list().ofMinSize(1);
    }

    @Test
    public void developersWithSameEstimates() {
        var estimates = List.of(
                new Estimate("Mauricio", 10),
                new Estimate("Arie", 5),
                new Estimate("Arie", 5),
                new Estimate("Frank", 7),
                new Estimate("Annibale", 5)
        );

        var devs = new PlanningPoker().identifyExtremes(estimates);

        assertThat(devs)
                .containsExactlyInAnyOrder("Mauricio", "Arie");
    }
}
