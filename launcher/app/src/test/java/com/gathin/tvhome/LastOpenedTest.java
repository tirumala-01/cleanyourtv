package com.gathin.tvhome;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

/** grid_recent_first: the order the grid takes from when Home last opened each app. */
public class LastOpenedTest {

    @Test
    public void newestOpenedComesFirstAndNeverOpenedGoesLast() {
        List<Long> openedAt = new ArrayList<>(Arrays.asList(0L, 1_000L, 5_000L, 0L, 3_000L));
        openedAt.sort(LastOpened::newestFirst);
        assertEquals(Arrays.asList(5_000L, 3_000L, 1_000L, 0L, 0L), openedAt);
    }

    @Test
    public void sameTimeLeavesTheOrderToTheNextRule() {
        assertEquals(0, LastOpened.newestFirst(0L, 0L));
        assertEquals(0, LastOpened.newestFirst(42L, 42L));
    }
}
