package com.tplink.hellotp.features.device.detail.light.picker.grid;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: WhiteLightConfiguration.java */
/* JADX INFO: loaded from: classes3.dex */
class b implements ColorGridPickerRegistry.b<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer[][] f14262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NavigableMap<Integer, Point> f14263b = new TreeMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[][] f14264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14266e;

    b(Integer[][] numArr, String[][] strArr, int i11, int i12) {
        this.f14265d = i11;
        this.f14266e = i12;
        this.f14264c = strArr;
        this.f14262a = numArr;
        l();
    }

    private void l() {
        for (int i11 = 0; i11 < this.f14265d; i11++) {
            for (int i12 = 0; i12 < this.f14266e; i12++) {
                this.f14263b.put(this.f14262a[i11][i12], new Point(i11, i12));
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    public String a(Point point) {
        return this.f14264c[point.x][point.y];
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    public String[][] g() {
        return this.f14264c;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    @Nullable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public PointF e(Integer num, Point point, RectF rectF) {
        if (rectF == null) {
            return null;
        }
        int length = this.f14262a[0].length - 1;
        int[] iArr = {(int) rectF.left, (int) rectF.right};
        Integer numValueOf = Integer.valueOf(point.y);
        return new PointF(ColorGridPickerRegistry.c(new int[]{this.f14262a[0][Math.min(Math.abs(numValueOf.intValue() - 1), numValueOf.intValue())].intValue(), this.f14262a[0][Math.min(numValueOf.intValue() + 1, length)].intValue()}, iArr, num.intValue()), (int) rectF.centerY());
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    @NonNull
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Point b(Integer num) {
        Integer num2;
        Integer numCeilingKey = this.f14263b.ceilingKey(num);
        Integer numFloorKey = this.f14263b.floorKey(num);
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
        return this.f14263b.get(numCeilingKey);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    @Nullable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Point f(Integer num) {
        return this.f14263b.get(num);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer d(Point point) {
        return this.f14262a[point.x][point.y];
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public boolean c(Integer num) {
        return false;
    }

    b(Integer[][] numArr, String[][] strArr) {
        this.f14265d = numArr.length;
        this.f14266e = numArr[0].length;
        this.f14264c = strArr;
        this.f14262a = numArr;
        l();
    }
}
