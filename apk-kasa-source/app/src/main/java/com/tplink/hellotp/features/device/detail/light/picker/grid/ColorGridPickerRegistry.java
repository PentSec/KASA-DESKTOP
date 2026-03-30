package com.tplink.hellotp.features.device.detail.light.picker.grid;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.color.HSB;

/* JADX INFO: loaded from: classes3.dex */
public class ColorGridPickerRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f14205a = "ColorGridPickerRegistry";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[][] f14206b = {new String[]{"#fe1484", "#ff246d", "#ff3157", "#fe3e48", "#fe4d3e", "#ff6936", "#ff8929", "#ffa91a"}, new String[]{"#ff35ab", "#ff4795", "#ff6388", "#ff6c76", "#ff7b6c", "#ff9662", "#ffb450", "#ffce3a"}, new String[]{"#ff52ce", "#ff74c1", "#ff8bb1", "#ff98a1", "#ffa697", "#ffbf8a", "#ffd972", "#ffed55"}, new String[]{"#ff6aec", "#ff92e3", "#ffafd8", "#ffc0ca", "#ffcebf", "#ffe4ae", "#fef590", "#f8fd6d"}, new String[]{"#f87cfd", "#fca8fa", "#ffcbf5", "#ffe1ec", "#ffefe0", "#fbfbc9", "#f0ffa5", "#ddff7e"}, new String[]{"#da81ff", "#e6b0ff", "#f0d4ff", "#f8f1fd", "#f5fef0", "#e5ffd3", "#ceffad", "#b6ff84"}, new String[]{"#ab7aff", "#bda6ff", "#cecbff", "#dfeeff", "#defff3", "#c8ffd1", "#aaffa7", "#8cff7d"}, new String[]{"#7a68ff", "#9394ff", "#acbfff", "#bde9ff", "#bcfdf6", "#abffd4", "#8effa6", "#53ff7c"}, new String[]{"#5055ff", "#7088ff", "#87b9ff", "#93e5ff", "#94fcf9", "#86ffdb", "#6fffad", "#40ff80"}, new String[]{"#324eff", "#4e84ff", "#5fb6ff", "#69e1ff", "#68fafb", "#5effe1", "#4dffb7", "#1fff78"}, new String[]{"#1850ff", "#2c84ff", "#38b4ff", "#3fddff", "#3ff9fc", "#38ffe6", "#2cffc1", "#00fc87"}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[][] f14207c = {new String[]{"#ffd39c", "#ffe2ba", "#ffedd1", "#fffcf5", "#fcffff", "#f3faff", "#e9f2ff"}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[][] f14208d = {new String[]{"#ffd39c", "#ffe2ba", "#ffedd1", "#fffcf5"}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[][] f14209e = {new String[]{"#fecb8c", "#ffd9a7", "#ffeccf", "#fffbf3", "#fbfeff", "#f0f7ff", "#e2edff", "#d7e2ff"}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Integer[][] f14210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Integer[][] f14211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[][] f14212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[][] f14213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[][] f14214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Integer[][] f14215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Integer[][] f14216l;

    public enum Type {
        RGB_LIGHT("rgb_light"),
        WHITE_LIGHT("white_light"),
        WHITE_LIGHT_EXPANDED("white_light_expanded"),
        WHITE_LIGHT_EFFICIENT("white_light_efficient"),
        WHITE_LIGHT_LINEAR("white_light_linear"),
        WHITE_LIGHT_LINEAR_EXPANDED("white_light_linear_expanded"),
        WHITE_LIGHT_LINEAR_EFFICIENT("white_light_linear_efficient");

        private String value;

        Type(String str) {
            this.value = str;
        }

        @Nullable
        public static Type fromValue(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            for (Type type : values()) {
                if (type.getValue().equalsIgnoreCase(str)) {
                    return type;
                }
            }
            return null;
        }

        public String getValue() {
            return this.value;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14217a;

        static {
            int[] iArr = new int[Type.values().length];
            f14217a = iArr;
            try {
                iArr[Type.RGB_LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14217a[Type.WHITE_LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14217a[Type.WHITE_LIGHT_EXPANDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14217a[Type.WHITE_LIGHT_EFFICIENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14217a[Type.WHITE_LIGHT_LINEAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14217a[Type.WHITE_LIGHT_LINEAR_EXPANDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14217a[Type.WHITE_LIGHT_LINEAR_EFFICIENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface b<DATA> {
        String a(Point point);

        Point b(DATA data);

        boolean c(DATA data);

        DATA d(Point point);

        PointF e(DATA data, Point point, RectF rectF);

        Point f(DATA data);

        String[][] g();
    }

    static {
        Integer numValueOf = Integer.valueOf(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
        f14210f = new Integer[][]{new Integer[]{2700, 3000, 4000, 5000, 5500, numValueOf, 6500}};
        f14211g = new Integer[][]{new Integer[]{2500, 2700, 4000, 5000, 5500, 6500, 7700, 9000}};
        f14212h = new String[][]{new String[]{"#ffd39c"}, new String[]{"#ffe2ba"}, new String[]{"#fff1df"}, new String[]{"#fffcf5"}, new String[]{"#fcffff"}, new String[]{"#f3faff"}, new String[]{"#e9f2ff"}};
        f14213i = new String[][]{new String[]{"#ffca8a"}, new String[]{"#ffd9a7"}, new String[]{"#ffedd1"}, new String[]{"#fffbf3"}, new String[]{"#fbfeff"}, new String[]{"#f0f7ff"}, new String[]{"#e2edff"}, new String[]{"#d7e2ff"}};
        f14214j = new String[][]{new String[]{"#ffd39c"}, new String[]{"#ffe2ba"}, new String[]{"#ffedd1"}, new String[]{"#fffcf5"}};
        f14215k = new Integer[][]{new Integer[]{2700}, new Integer[]{3000}, new Integer[]{4000}, new Integer[]{5000}, new Integer[]{5500}, new Integer[]{numValueOf}, new Integer[]{6500}};
        f14216l = new Integer[][]{new Integer[]{2500}, new Integer[]{2700}, new Integer[]{4000}, new Integer[]{5000}, new Integer[]{5500}, new Integer[]{6500}, new Integer[]{7700}, new Integer[]{9000}};
    }

    public static int a(Type type) {
        switch (a.f14217a[type.ordinal()]) {
            case 1:
                return f14206b[0].length;
            case 2:
                return f14207c[0].length;
            case 3:
                return f14209e[0].length;
            case 4:
                return f14208d[0].length;
            case 5:
                return f14212h[0].length;
            case 6:
                return f14213i[0].length;
            case 7:
                return f14214j[0].length;
            default:
                return 1;
        }
    }

    public static int b(Type type) {
        switch (a.f14217a[type.ordinal()]) {
            case 1:
                return f14206b.length;
            case 2:
                return f14207c.length;
            case 3:
                return f14209e.length;
            case 4:
                return f14208d.length;
            case 5:
                return f14212h.length;
            case 6:
                return f14213i.length;
            case 7:
                return f14214j.length;
            default:
                return 1;
        }
    }

    static int c(int[] iArr, int[] iArr2, int i11) {
        int i12 = iArr2[0];
        try {
            int i13 = iArr[0];
            i12 += ((i11 - i13) * (iArr2[1] - i12)) / (iArr[1] - i13);
        } catch (ArithmeticException e11) {
            r.b(f14205a, Log.getStackTraceString(e11));
        }
        return Math.round(i12);
    }

    @NonNull
    public static b d(Type type, int i11) {
        return e(type, i11, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static <DATA> b e(Type type, int i11, @Nullable DATA data) {
        Integer[][] numArr = f14210f;
        String[][] strArr = f14207c;
        com.tplink.hellotp.features.device.detail.light.picker.grid.b bVar = new com.tplink.hellotp.features.device.detail.light.picker.grid.b(numArr, strArr);
        if (type == null) {
            return bVar;
        }
        switch (a.f14217a[type.ordinal()]) {
            case 1:
                return new com.tplink.hellotp.features.device.detail.light.picker.grid.a(f14206b, i11, (HSB) data);
            case 2:
                return new com.tplink.hellotp.features.device.detail.light.picker.grid.b(numArr, strArr);
            case 3:
                return new com.tplink.hellotp.features.device.detail.light.picker.grid.b(f14211g, f14209e);
            case 4:
                String[][] strArr2 = f14208d;
                return new com.tplink.hellotp.features.device.detail.light.picker.grid.b(numArr, strArr2, strArr2.length, strArr2[0].length);
            case 5:
                return new com.tplink.hellotp.features.device.detail.light.picker.grid.b(f14215k, f14212h);
            case 6:
                return new com.tplink.hellotp.features.device.detail.light.picker.grid.b(f14216l, f14213i);
            case 7:
                Integer[][] numArr2 = f14215k;
                String[][] strArr3 = f14214j;
                return new com.tplink.hellotp.features.device.detail.light.picker.grid.b(numArr2, strArr3, strArr3.length, strArr3[0].length);
            default:
                return bVar;
        }
    }
}
