package com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MotionSensitivityHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Integer, Integer> f17378a = new HashMap<Integer, Integer>() { // from class: com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.MotionSensitivityHelper.1
        {
            put(5, 15);
            put(6, 18);
            put(7, 21);
            put(8, 24);
            put(9, 27);
            put(10, 30);
            put(11, 34);
            put(12, 37);
            put(13, 40);
            put(14, 43);
            put(15, 46);
            put(16, 49);
            put(17, 52);
            put(18, 55);
            put(19, 58);
            put(20, 61);
            put(21, 64);
            put(22, 67);
            put(23, 70);
            put(24, 73);
            put(25, 76);
        }
    };

    private static double a(int i11) {
        return ((double) i11) / 0.3048d;
    }

    public static int b(int i11) {
        Integer numC = c(i11);
        if (numC == null) {
            numC = Integer.valueOf((int) Math.round(a(i11) / 10.0d));
        }
        return numC.intValue();
    }

    public static Integer c(int i11) {
        for (Integer num : f17378a.keySet()) {
            if (f17378a.get(num).intValue() == i11) {
                return num;
            }
        }
        return null;
    }
}
