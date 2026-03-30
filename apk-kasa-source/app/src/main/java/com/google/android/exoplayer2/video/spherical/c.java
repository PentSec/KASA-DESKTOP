package com.google.android.exoplayer2.video.spherical;

/* JADX INFO: compiled from: Projection.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f6796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6798d;

    /* JADX INFO: compiled from: Projection.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b[] f6799a;

        public a(b... subMeshes) {
            this.f6799a = subMeshes;
        }

        public b a(int index) {
            return this.f6799a[index];
        }

        public int b() {
            return this.f6799a.length;
        }
    }

    /* JADX INFO: compiled from: Projection.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f6802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f6803d;

        public b(int textureId, float[] vertices, float[] textureCoords, int mode) {
            this.f6800a = textureId;
            com.google.android.exoplayer2.util.a.a(((long) vertices.length) * 2 == ((long) textureCoords.length) * 3);
            this.f6802c = vertices;
            this.f6803d = textureCoords;
            this.f6801b = mode;
        }

        public int a() {
            return this.f6802c.length / 3;
        }
    }

    public c(a mesh, int stereoMode) {
        this(mesh, mesh, stereoMode);
    }

    public static c a(float radius, int latitudes, int longitudes, float verticalFovDegrees, float horizontalFovDegrees, int stereoMode) {
        int i11;
        float f11;
        int i12;
        int i13;
        int i14;
        float[] fArr;
        int i15;
        int i16 = latitudes;
        int i17 = longitudes;
        com.google.android.exoplayer2.util.a.a(radius > 0.0f);
        com.google.android.exoplayer2.util.a.a(i16 >= 1);
        com.google.android.exoplayer2.util.a.a(i17 >= 1);
        com.google.android.exoplayer2.util.a.a(verticalFovDegrees > 0.0f && verticalFovDegrees <= 180.0f);
        com.google.android.exoplayer2.util.a.a(horizontalFovDegrees > 0.0f && horizontalFovDegrees <= 360.0f);
        float radians = (float) Math.toRadians(verticalFovDegrees);
        float radians2 = (float) Math.toRadians(horizontalFovDegrees);
        float f12 = radians / i16;
        float f13 = radians2 / i17;
        int i18 = i17 + 1;
        int i19 = ((i18 * 2) + 2) * i16;
        float[] fArr2 = new float[i19 * 3];
        float[] fArr3 = new float[i19 * 2];
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i21 < i16) {
            float f14 = radians / 2.0f;
            float f15 = (i21 * f12) - f14;
            int i24 = i21 + 1;
            float f16 = (i24 * f12) - f14;
            int i25 = 0;
            while (i25 < i18) {
                float f17 = f15;
                int i26 = i24;
                int i27 = 0;
                int i28 = 2;
                while (i27 < i28) {
                    if (i27 == 0) {
                        f11 = f17;
                        i11 = i18;
                    } else {
                        i11 = i18;
                        f11 = f16;
                    }
                    float f18 = i25 * f13;
                    float f19 = f13;
                    int i29 = i22 + 1;
                    int i31 = i25;
                    double d11 = radius;
                    float f21 = f12;
                    double d12 = (f18 + 3.1415927f) - (radians2 / 2.0f);
                    int i32 = i27;
                    double d13 = f11;
                    float[] fArr4 = fArr3;
                    float f22 = f16;
                    fArr2[i22] = -((float) (Math.sin(d12) * d11 * Math.cos(d13)));
                    int i33 = i29 + 1;
                    int i34 = i21;
                    fArr2[i29] = (float) (d11 * Math.sin(d13));
                    int i35 = i33 + 1;
                    fArr2[i33] = (float) (d11 * Math.cos(d12) * Math.cos(d13));
                    int i36 = i23 + 1;
                    fArr4[i23] = f18 / radians2;
                    int i37 = i36 + 1;
                    fArr4[i36] = ((i34 + i32) * f21) / radians;
                    if (i31 == 0 && i32 == 0) {
                        i12 = longitudes;
                        i13 = i31;
                        i14 = i32;
                    } else {
                        i12 = longitudes;
                        i13 = i31;
                        i14 = i32;
                        if (i13 != i12 || i14 != 1) {
                            fArr = fArr4;
                            i15 = 2;
                        }
                        i23 = i37;
                        i22 = i35;
                        i27 = i14 + 1;
                        i17 = i12;
                        i25 = i13;
                        fArr3 = fArr;
                        i28 = i15;
                        i21 = i34;
                        i18 = i11;
                        f13 = f19;
                        f12 = f21;
                        f16 = f22;
                    }
                    System.arraycopy(fArr2, i35 - 3, fArr2, i35, 3);
                    i35 += 3;
                    fArr = fArr4;
                    i15 = 2;
                    System.arraycopy(fArr, i37 - 2, fArr, i37, 2);
                    i37 += 2;
                    i23 = i37;
                    i22 = i35;
                    i27 = i14 + 1;
                    i17 = i12;
                    i25 = i13;
                    fArr3 = fArr;
                    i28 = i15;
                    i21 = i34;
                    i18 = i11;
                    f13 = f19;
                    f12 = f21;
                    f16 = f22;
                }
                float f23 = f12;
                int i38 = i25;
                int i39 = i17;
                int i41 = i38 + 1;
                f15 = f17;
                i24 = i26;
                i18 = i18;
                f12 = f23;
                f16 = f16;
                i17 = i39;
                i25 = i41;
            }
            i16 = latitudes;
            i21 = i24;
        }
        return new c(new a(new b(0, fArr2, fArr3, 1)), stereoMode);
    }

    public static c b(int stereoMode) {
        return a(50.0f, 36, 72, 180.0f, 360.0f, stereoMode);
    }

    public c(a leftMesh, a rightMesh, int stereoMode) {
        this.f6795a = leftMesh;
        this.f6796b = rightMesh;
        this.f6797c = stereoMode;
        this.f6798d = leftMesh == rightMesh;
    }
}
