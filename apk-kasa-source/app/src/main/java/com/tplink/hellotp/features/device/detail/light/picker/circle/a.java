package com.tplink.hellotp.features.device.detail.light.picker.circle;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.features.device.light.LightType;

/* JADX INFO: compiled from: ColorCirclePickerRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Integer[] f14003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Integer[] f14004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Integer[] f14005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Integer[] f14006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f14007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f14008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f14009g;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.picker.circle.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ColorCirclePickerRegistry.java */
    static /* synthetic */ class C0258a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14010a;

        static {
            int[] iArr = new int[LightType.values().length];
            f14010a = iArr;
            try {
                iArr[LightType.WHITE_LIGHT_KL125.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14010a[LightType.WHITE_LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14010a[LightType.WHITE_LIGHT_EXPANDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14010a[LightType.WHITE_LIGHT_EFFICIENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: ColorCirclePickerRegistry.java */
    public interface b<DATA> {
        DATA[] a();

        int[] getGradientColors();
    }

    static {
        Integer numValueOf = Integer.valueOf(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
        f14003a = new Integer[]{2500, 2700, 4000, 5000, 5500, numValueOf, 6500};
        f14004b = new Integer[]{2700, 3000, 4000, 5000, 5500, numValueOf, 6500};
        f14005c = new Integer[]{2500, 2700, 4000, 5000, 5500, 6500, 7700, 9000};
        f14006d = new Integer[]{2700, 3000, 4000, 5000};
        f14007e = new int[]{-11364, -7494, -3617, -779, -196609, -787713, -1445121};
        f14008f = new int[]{-13686, -9817, -4655, -1037, -262401, -985089, -1905153, -2628865};
        f14009g = new int[]{-11364, -7494, -4655, -779};
    }

    @NonNull
    public static <DATA> b<DATA> a(LightType lightType) {
        if (lightType == null) {
            return new com.tplink.hellotp.features.device.detail.light.picker.circle.b(f14007e, f14004b);
        }
        int i11 = C0258a.f14010a[lightType.ordinal()];
        if (i11 == 1) {
            return new com.tplink.hellotp.features.device.detail.light.picker.circle.b(f14007e, f14003a);
        }
        if (i11 == 2) {
            return new com.tplink.hellotp.features.device.detail.light.picker.circle.b(f14007e, f14004b);
        }
        if (i11 == 3) {
            return new com.tplink.hellotp.features.device.detail.light.picker.circle.b(f14008f, f14005c);
        }
        if (i11 != 4) {
            return null;
        }
        return new com.tplink.hellotp.features.device.detail.light.picker.circle.b(f14009g, f14006d);
    }

    public static Integer[] b(LightType lightType) {
        if (lightType == null) {
            return null;
        }
        int i11 = C0258a.f14010a[lightType.ordinal()];
        if (i11 == 1) {
            return f14003a;
        }
        if (i11 == 2) {
            return f14004b;
        }
        if (i11 == 3) {
            return f14005c;
        }
        if (i11 != 4) {
            return null;
        }
        return f14006d;
    }
}
