package com.tplink.hellotp.features.device.detail.light.picker.grid;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.color.ColorUtils;
import com.tplinkra.common.color.HSB;
import com.tplinkra.common.utils.Utils;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: RgbLightConfiguration.java */
/* JADX INFO: loaded from: classes3.dex */
class a implements ColorGridPickerRegistry.b<HSB> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f14248e = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, Integer> f14250b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Integer, Integer> f14251c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f14252d;

    /* JADX INFO: compiled from: RgbLightConfiguration.java */
    private static class b implements Comparator<HSB> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<Comparator<HSB>> f14253a;

        @SafeVarargs
        public b(Comparator<HSB>... comparatorArr) {
            this.f14253a = Arrays.asList(comparatorArr);
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(HSB hsb, HSB hsb2) {
            Iterator<Comparator<HSB>> it = this.f14253a.iterator();
            while (it.hasNext()) {
                int iCompare = it.next().compare(hsb, hsb2);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: RgbLightConfiguration.java */
    private static class c implements ColorGridPickerRegistry.b<HSB> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HSB[][] f14254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private NavigableMap<HSB, Point> f14255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[][] f14256c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f14257d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Comparator<HSB> f14258e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Comparator<HSB> f14259f;

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.picker.grid.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RgbLightConfiguration.java */
        class C0262a implements Comparator<HSB> {
            C0262a() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(HSB hsb, HSB hsb2) {
                Double hue = hsb.getHue();
                Double hue2 = hsb2.getHue();
                if (hue == null && hue2 == null) {
                    return 0;
                }
                if (hue == null) {
                    return 1;
                }
                if (hue2 == null) {
                    return -1;
                }
                return Integer.valueOf(hue.intValue()).compareTo(Integer.valueOf(hue2.intValue()));
            }
        }

        /* JADX INFO: compiled from: RgbLightConfiguration.java */
        class b implements Comparator<HSB> {
            b() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(HSB hsb, HSB hsb2) {
                Double saturation = hsb.getSaturation();
                Double saturation2 = hsb2.getSaturation();
                if (saturation == null && saturation2 == null) {
                    return 0;
                }
                if (saturation == null) {
                    return 1;
                }
                if (saturation2 == null) {
                    return -1;
                }
                return Integer.valueOf(saturation.intValue()).compareTo(Integer.valueOf(saturation2.intValue()));
            }
        }

        private int i(HSB hsb, Point point, RectF rectF) {
            int iM = m() - 1;
            int i11 = point.x;
            int i12 = point.y;
            Point point2 = new Point(i11, Math.min(Math.abs(i12 - 1), i12));
            Point point3 = new Point(i11, Math.min(i12 + 1, iM));
            HSB hsbD = d(point);
            HSB hsbD2 = d(point2);
            HSB hsbD3 = d(point3);
            Double dValueOf = Double.valueOf(Utils.I(hsbD.getSaturation(), 0.0d));
            Double dValueOf2 = Double.valueOf(Utils.I(hsbD2.getSaturation(), 0.0d));
            Double dValueOf3 = Double.valueOf(Utils.I(hsbD3.getSaturation(), 0.0d));
            Double dValueOf4 = Double.valueOf(Utils.I(hsb.getSaturation(), 0.0d));
            int i13 = (int) rectF.left;
            int i14 = (int) rectF.right;
            if (dValueOf.equals(dValueOf4)) {
                return (i13 + i14) / 2;
            }
            Double dValueOf5 = Double.valueOf(Math.abs(dValueOf4.doubleValue() - dValueOf2.doubleValue()));
            return Double.valueOf(Math.min(dValueOf5.doubleValue(), Double.valueOf(Math.abs(dValueOf4.doubleValue() - dValueOf3.doubleValue())).doubleValue())).equals(dValueOf5) ? i13 : i14;
        }

        private int j(HSB hsb, Point point, RectF rectF) {
            int iN = n() - 1;
            int i11 = point.x;
            int i12 = point.y;
            Point point2 = new Point(Math.min(Math.abs(i11 - 1), i11), i12);
            Point point3 = new Point(Math.min(i11 + 1, iN), i12);
            HSB hsbD = d(point);
            HSB hsbD2 = d(point2);
            HSB hsbD3 = d(point3);
            Double dValueOf = Double.valueOf(Utils.I(hsbD.getHue(), 0.0d));
            Double dValueOf2 = Double.valueOf(Utils.I(hsbD2.getHue(), 0.0d));
            Double dValueOf3 = Double.valueOf(Utils.I(hsbD3.getHue(), 0.0d));
            Double dValueOf4 = Double.valueOf(Utils.I(hsb.getHue(), 0.0d));
            int i13 = (int) rectF.top;
            int i14 = (int) rectF.bottom;
            if (dValueOf.equals(dValueOf4)) {
                return (i13 + i14) / 2;
            }
            Double dValueOf5 = Double.valueOf(Math.abs(dValueOf4.doubleValue() - dValueOf2.doubleValue()));
            return Double.valueOf(Math.min(dValueOf5.doubleValue(), Double.valueOf(Math.abs(dValueOf4.doubleValue() - dValueOf3.doubleValue())).doubleValue())).equals(dValueOf5) ? i13 : i14;
        }

        private int m() {
            return this.f14256c[0].length;
        }

        private int n() {
            return this.f14256c.length;
        }

        private void p(NavigableMap<HSB, Point> navigableMap, String[][] strArr, HSB[][] hsbArr) {
            for (int i11 = 0; i11 < strArr.length; i11++) {
                for (int i12 = 0; i12 < strArr[0].length; i12++) {
                    float[] fArrA = ColorUtils.a(strArr[i11][i12]);
                    hsbArr[i11][i12] = new HSB(Double.valueOf(Float.valueOf(fArrA[0] * 360.0f).doubleValue()), Double.valueOf(Float.valueOf(fArrA[1] * 100.0f).doubleValue()), Double.valueOf(Float.valueOf(fArrA[2] * 100.0f).doubleValue()));
                    navigableMap.put(hsbArr[i11][i12], new Point(i11, i12));
                }
            }
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
        public String a(Point point) {
            return this.f14256c[point.x][point.y];
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
        public String[][] g() {
            return this.f14256c;
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public PointF e(HSB hsb, Point point, RectF rectF) {
            if (rectF == null) {
                return null;
            }
            return new PointF(i(hsb, point, rectF), j(hsb, point, rectF));
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
        @NonNull
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Point b(HSB hsb) {
            HSB hsb2;
            HSB hsbCeilingKey = this.f14255b.ceilingKey(hsb);
            HSB hsbFloorKey = this.f14255b.floorKey(hsb);
            if (hsbCeilingKey == null || hsbFloorKey == null) {
                hsb2 = null;
            } else {
                Double dValueOf = Double.valueOf(Double.valueOf(Math.abs(hsb.getHue().doubleValue() - hsbCeilingKey.getHue().doubleValue())).doubleValue() + Double.valueOf(Math.abs(hsb.getSaturation().doubleValue() - hsbCeilingKey.getSaturation().doubleValue())).doubleValue());
                Double dValueOf2 = Double.valueOf(Double.valueOf(Math.abs(hsb.getHue().doubleValue() - hsbFloorKey.getHue().doubleValue())).doubleValue() + Double.valueOf(Math.abs(hsb.getSaturation().doubleValue() - hsbFloorKey.getSaturation().doubleValue())).doubleValue());
                hsb2 = Double.valueOf(Math.min(dValueOf.doubleValue(), dValueOf2.doubleValue())).equals(dValueOf2) ? hsbFloorKey : hsbCeilingKey;
            }
            if (hsb2 != null || hsbCeilingKey == null) {
                if (hsb2 == null && hsbFloorKey != null) {
                    hsbCeilingKey = hsbFloorKey;
                } else {
                    if (hsb2 == null) {
                        return new Point(0, 0);
                    }
                    hsbCeilingKey = hsb2;
                }
            }
            return this.f14255b.get(hsbCeilingKey);
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
        @Nullable
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Point f(HSB hsb) {
            return this.f14255b.get(hsb);
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public HSB d(Point point) {
            return this.f14254a[point.x][point.y];
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public boolean c(HSB hsb) {
            return false;
        }

        private c(String[][] strArr, int i11) {
            this.f14258e = new C0262a();
            this.f14259f = new b();
            this.f14256c = strArr;
            this.f14257d = i11;
            this.f14254a = (HSB[][]) Array.newInstance((Class<?>) HSB.class, strArr.length, strArr[0].length);
            TreeMap treeMap = new TreeMap(new b(this.f14258e, this.f14259f));
            this.f14255b = treeMap;
            p(treeMap, strArr, this.f14254a);
        }
    }

    a(String[][] strArr, int i11, @Nullable HSB hsb) {
        this.f14252d = new c(strArr, i11);
        this.f14249a = i11;
        c(hsb);
    }

    private Point i(Point point) {
        Integer num = this.f14250b.get(Integer.valueOf(m(point)));
        return num == null ? new Point() : new Point(num.intValue(), k(point));
    }

    private int k(Point point) {
        return point.y;
    }

    private int m(Point point) {
        return point.x;
    }

    private boolean o() {
        return this.f14249a == this.f14252d.g().length;
    }

    private boolean p(Point point) {
        return this.f14251c.containsKey(Integer.valueOf(m(point)));
    }

    private void q(String[][] strArr, int i11, int i12) {
        this.f14250b.clear();
        this.f14251c.clear();
        int iMin = Math.min(Math.abs(i12 - 1), i12);
        int i13 = 0;
        if (iMin + i11 > strArr.length) {
            iMin = strArr.length - i11;
        }
        for (int i14 = iMin; i14 < iMin + i11; i14++) {
            this.f14250b.put(Integer.valueOf(i13), Integer.valueOf(i14));
            this.f14251c.put(Integer.valueOf(i14), Integer.valueOf(i13));
            i13++;
        }
    }

    private static String[][] r(String[][] strArr, Integer[] numArr) {
        String[][] strArr2 = (String[][]) Array.newInstance((Class<?>) String.class, numArr.length, strArr[0].length);
        for (int i11 = 0; i11 < numArr.length; i11++) {
            String[] strArr3 = strArr[numArr[i11].intValue()];
            System.arraycopy(strArr3, 0, strArr2[i11], 0, strArr3.length);
        }
        return strArr2;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    public String a(Point point) {
        if (o()) {
            return this.f14252d.a(point);
        }
        return this.f14252d.a(i(point));
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    public String[][] g() {
        if (o()) {
            return this.f14252d.g();
        }
        Collection<Integer> collectionValues = this.f14250b.values();
        return r(this.f14252d.g(), (Integer[]) collectionValues.toArray(new Integer[collectionValues.size()]));
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    @Nullable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public PointF e(HSB hsb, Point point, RectF rectF) {
        if (o()) {
            return this.f14252d.e(hsb, point, rectF);
        }
        return this.f14252d.e(hsb, i(point), rectF);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Point b(HSB hsb) {
        if (o()) {
            return this.f14252d.b(hsb);
        }
        Point pointB = this.f14252d.b(hsb);
        r.a(f14248e, "getCellFrom(): real cell coordinate " + pointB.toString() + " for hue = " + hsb.getHue() + " sat = " + hsb.getSaturation());
        return new Point(Integer.valueOf(Utils.J(this.f14251c.get(Integer.valueOf(m(pointB))), 0)).intValue(), k(pointB));
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    @Nullable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Point f(HSB hsb) {
        if (o()) {
            return this.f14252d.f(hsb);
        }
        Point pointF = this.f14252d.f(hsb);
        if (pointF == null) {
            return null;
        }
        return new Point(Integer.valueOf(Utils.J(this.f14251c.get(Integer.valueOf(m(pointF))), 0)).intValue(), k(pointF));
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public HSB d(Point point) {
        if (o()) {
            return this.f14252d.d(point);
        }
        return this.f14252d.d(i(point));
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry.b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean c(HSB hsb) {
        if (hsb != null) {
            Point pointB = this.f14252d.b(hsb);
            if (!p(pointB)) {
                q(this.f14252d.g(), this.f14249a, m(pointB));
                return true;
            }
        } else if (this.f14250b.isEmpty() || this.f14251c.isEmpty()) {
            q(this.f14252d.g(), this.f14249a, 0);
            return true;
        }
        return false;
    }
}
