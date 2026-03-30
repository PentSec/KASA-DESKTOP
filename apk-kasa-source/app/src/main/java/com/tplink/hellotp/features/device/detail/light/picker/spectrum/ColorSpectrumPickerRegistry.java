package com.tplink.hellotp.features.device.detail.light.picker.spectrum;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ColorSpectrumPickerRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f14267a = {2700, 6500};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f14268b = {2500, 9000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f14269c = {2700, 5000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f14270d = {-11364, -7494, -3617, -779, -196609, -787713, -1445121};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f14271e = {-13686, -9817, -4655, -1037, -262401, -985089, -1905153, -2628865};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f14272f = {-11364, -7494, -4655, -779};

    public enum Type {
        WHITE_LIGHT("white_light"),
        WHITE_LIGHT_EXPANDED("white_light_expanded"),
        WHITE_LIGHT_EFFICIENT("white_light_efficient");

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
        static final /* synthetic */ int[] f14273a;

        static {
            int[] iArr = new int[Type.values().length];
            f14273a = iArr;
            try {
                iArr[Type.WHITE_LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14273a[Type.WHITE_LIGHT_EXPANDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14273a[Type.WHITE_LIGHT_EFFICIENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface b {
        int[] a();

        int[] getGradientColors();
    }

    private static class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f14274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f14275b;

        c(int[] iArr, int[] iArr2) {
            this.f14274a = iArr;
            this.f14275b = iArr2;
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.spectrum.ColorSpectrumPickerRegistry.b
        public int[] a() {
            return this.f14275b;
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.spectrum.ColorSpectrumPickerRegistry.b
        public int[] getGradientColors() {
            return this.f14274a;
        }
    }

    @NonNull
    public static b a(Type type) {
        c cVar = type == null ? new c(f14270d, f14267a) : null;
        int i11 = a.f14273a[type.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? cVar : new c(f14272f, f14269c) : new c(f14271e, f14268b) : new c(f14270d, f14267a);
    }
}
