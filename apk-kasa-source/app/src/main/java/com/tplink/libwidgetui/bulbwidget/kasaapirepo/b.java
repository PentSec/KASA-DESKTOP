package com.tplink.libwidgetui.bulbwidget.kasaapirepo;

import android.graphics.Point;
import androidx.annotation.NonNull;
import com.tplink.libwidgetui.bulbwidget.kasaapirepo.ColorGridPickerRegistry;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: WhiteLightConfiguration.java */
/* JADX INFO: loaded from: classes6.dex */
class b implements ColorGridPickerRegistry.b<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer[][] f71438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NavigableMap<Integer, Point> f71439b = new TreeMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[][] f71440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f71442e;

    b(Integer[][] numArr, String[][] strArr, int i11, int i12) {
        this.f71441d = i11;
        this.f71442e = i12;
        this.f71440c = strArr;
        this.f71438a = numArr;
        d();
    }

    private void d() {
        for (int i11 = 0; i11 < this.f71441d; i11++) {
            for (int i12 = 0; i12 < this.f71442e; i12++) {
                this.f71439b.put(this.f71438a[i11][i12], new Point(i11, i12));
            }
        }
    }

    @Override // com.tplink.libwidgetui.bulbwidget.kasaapirepo.ColorGridPickerRegistry.b
    public String a(Point point) {
        return this.f71440c[point.x][point.y];
    }

    @Override // com.tplink.libwidgetui.bulbwidget.kasaapirepo.ColorGridPickerRegistry.b
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Point b(Integer num) {
        Integer num2;
        Integer numCeilingKey = this.f71439b.ceilingKey(num);
        Integer numFloorKey = this.f71439b.floorKey(num);
        if (numCeilingKey == null || numFloorKey == null) {
            num2 = null;
        } else {
            Integer numValueOf = Integer.valueOf(Math.abs(num.intValue() - numCeilingKey.intValue()));
            Integer numValueOf2 = Integer.valueOf(Math.abs(num.intValue() - numFloorKey.intValue()));
            num2 = Integer.valueOf(Math.min(numValueOf.intValue(), numValueOf2.intValue())).equals(numValueOf2) ? numFloorKey : numCeilingKey;
        }
        if (num2 != null || numCeilingKey == null) {
            if (num2 == null && numFloorKey != null) {
                numCeilingKey = numFloorKey;
            } else {
                if (num2 == null) {
                    return new Point(0, 0);
                }
                numCeilingKey = num2;
            }
        }
        return this.f71439b.get(numCeilingKey);
    }

    b(Integer[][] numArr, String[][] strArr) {
        this.f71441d = numArr.length;
        this.f71442e = numArr[0].length;
        this.f71440c = strArr;
        this.f71438a = numArr;
        d();
    }
}
