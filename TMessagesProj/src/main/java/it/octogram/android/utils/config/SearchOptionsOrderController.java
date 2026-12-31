/*
 * This is the source code of OctoGram for Android
 * It is licensed under GNU GPL v2 or later.
 * You should have received a copy of the license in this archive (see LICENSE).
 *
 * Copyright OctoGram, 2023-2027.
 */

package it.octogram.android.utils.config;

import java.util.Collections;
import java.util.List;

public class SearchOptionsOrderController {
    private static boolean isOptionValid(int option) {
        return false;
    }

    public static void resetOrdering() {
    }

    public static List<Integer> getCurrentOrder() {
        return Collections.emptyList();
    }

    public static void saveCurrentOrder(List<Integer> options) {
    }

    public static boolean isOrderValid(String items) {
        return false;
    }

    public static boolean isUsingCustomVersion() {
        return false;
    }
}
