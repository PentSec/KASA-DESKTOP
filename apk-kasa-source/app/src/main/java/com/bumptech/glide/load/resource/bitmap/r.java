package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.x;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: Downsampler.java */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y.d<DecodeFormat> f3039f = y.d.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y.d<PreferredColorSpace> f3040g = y.d.f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static final y.d<DownsampleStrategy> f3041h = DownsampleStrategy.f2990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y.d<Boolean> f3042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y.d<Boolean> f3043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set<String> f3044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b f3045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set<ImageHeaderParser.ImageType> f3046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Queue<BitmapFactory.Options> f3047n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0.d f3048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f3049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0.b f3050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ImageHeaderParser> f3051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f3052e = w.b();

    /* JADX INFO: compiled from: Downsampler.java */
    public interface b {
        void a(a0.d dVar, Bitmap bitmap) throws IOException;

        void b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f3042i = y.d.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f3043j = y.d.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f3044k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f3045l = new a();
        f3046m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f3047n = r0.j.f(0);
    }

    public r(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, a0.d dVar, a0.b bVar) {
        this.f3051d = list;
        this.f3049b = (DisplayMetrics) r0.i.d(displayMetrics);
        this.f3048a = (a0.d) r0.i.d(dVar);
        this.f3050c = (a0.b) r0.i.d(bVar);
    }

    private static int a(double d11) {
        int iL = l(d11);
        int iX = x(((double) iL) * d11);
        return x((d11 / ((double) (iX / iL))) * ((double) iX));
    }

    private void b(x xVar, DecodeFormat decodeFormat, boolean z11, boolean z12, BitmapFactory.Options options, int i11, int i12) {
        boolean zHasAlpha;
        if (this.f3052e.i(i11, i12, options, z11, z12)) {
            return;
        }
        if (decodeFormat == DecodeFormat.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = xVar.d().hasAlpha();
        } catch (IOException e11) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e11);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, x xVar, b bVar, a0.d dVar, DownsampleStrategy downsampleStrategy, int i11, int i12, int i13, int i14, int i15, BitmapFactory.Options options) throws IOException {
        int i16;
        int i17;
        int iFloor;
        int iFloor2;
        if (i12 <= 0 || i13 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i14 + "x" + i15 + "]");
                return;
            }
            return;
        }
        if (r(i11)) {
            i17 = i12;
            i16 = i13;
        } else {
            i16 = i12;
            i17 = i13;
        }
        float fB = downsampleStrategy.b(i16, i17, i14, i15);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + downsampleStrategy + ", source: [" + i12 + "x" + i13 + "], target: [" + i14 + "x" + i15 + "]");
        }
        DownsampleStrategy.SampleSizeRounding sampleSizeRoundingA = downsampleStrategy.a(i16, i17, i14, i15);
        if (sampleSizeRoundingA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f11 = i16;
        float f12 = i17;
        int iX = i16 / x(fB * f11);
        int iX2 = i17 / x(fB * f12);
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(sampleSizeRoundingA == sampleSizeRounding ? Math.max(iX, iX2) : Math.min(iX, iX2)));
        if (sampleSizeRoundingA == sampleSizeRounding && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            iFloor = (int) Math.ceil(f11 / fMin);
            iFloor2 = (int) Math.ceil(f12 / fMin);
            int i18 = iMax / 8;
            if (i18 > 0) {
                iFloor /= i18;
                iFloor2 /= i18;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f13 = iMax;
            iFloor = (int) Math.floor(f11 / f13);
            iFloor2 = (int) Math.floor(f12 / f13);
        } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
            float f14 = iMax;
            iFloor = Math.round(f11 / f14);
            iFloor2 = Math.round(f12 / f14);
        } else if (i16 % iMax == 0 && i17 % iMax == 0) {
            iFloor = i16 / iMax;
            iFloor2 = i17 / iMax;
        } else {
            int[] iArrM = m(xVar, options, bVar, dVar);
            iFloor = iArrM[0];
            iFloor2 = iArrM[1];
        }
        double dB = downsampleStrategy.b(iFloor, iFloor2, i14, i15);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i12 + "x" + i13 + "], degreesToRotate: " + i11 + ", target: [" + i14 + "x" + i15 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fB + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dB + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    private com.bumptech.glide.load.engine.s<Bitmap> e(x xVar, int i11, int i12, y.e eVar, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f3050c.c(65536, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) eVar.c(f3039f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) eVar.c(f3040g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) eVar.c(DownsampleStrategy.f2990h);
        boolean zBooleanValue = ((Boolean) eVar.c(f3042i)).booleanValue();
        y.d<Boolean> dVar = f3043j;
        try {
            return e.d(h(xVar, optionsK, downsampleStrategy, decodeFormat, preferredColorSpace, eVar.c(dVar) != null && ((Boolean) eVar.c(dVar)).booleanValue(), i11, i12, zBooleanValue, bVar), this.f3048a);
        } finally {
            v(optionsK);
            this.f3050c.put(bArr);
        }
    }

    private Bitmap h(x xVar, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z11, int i11, int i12, boolean z12, b bVar) throws IOException {
        int i13;
        int i14;
        String str;
        int i15;
        int iRound;
        int iRound2;
        long jB = r0.e.b();
        int[] iArrM = m(xVar, options, bVar, this.f3048a);
        boolean z13 = false;
        int i16 = iArrM[0];
        int i17 = iArrM[1];
        String str2 = options.outMimeType;
        boolean z14 = (i16 == -1 || i17 == -1) ? false : z11;
        int iB = xVar.b();
        int iJ = e0.j(iB);
        boolean zM = e0.m(iB);
        if (i11 == Integer.MIN_VALUE) {
            i13 = i12;
            i14 = r(iJ) ? i17 : i16;
        } else {
            i13 = i12;
            i14 = i11;
        }
        int i18 = i13 == Integer.MIN_VALUE ? r(iJ) ? i16 : i17 : i13;
        ImageHeaderParser.ImageType imageTypeD = xVar.d();
        c(imageTypeD, xVar, bVar, this.f3048a, downsampleStrategy, iJ, i16, i17, i14, i18, options);
        b(xVar, decodeFormat, z14, zM, options, i14, i18);
        int i19 = Build.VERSION.SDK_INT;
        int i21 = options.inSampleSize;
        if (z(imageTypeD)) {
            if (i16 < 0 || i17 < 0 || !z12) {
                float f11 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i22 = options.inSampleSize;
                float f12 = i22;
                int iCeil = (int) Math.ceil(i16 / f12);
                int iCeil2 = (int) Math.ceil(i17 / f12);
                iRound = Math.round(iCeil * f11);
                iRound2 = Math.round(iCeil2 * f11);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + iRound + "x" + iRound2 + "] for source [" + i16 + "x" + i17 + "], sampleSize: " + i22 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f11);
                }
            } else {
                str = "Downsampler";
                iRound = i14;
                iRound2 = i18;
            }
            if (iRound > 0 && iRound2 > 0) {
                y(options, this.f3048a, iRound, iRound2);
            }
        } else {
            str = "Downsampler";
        }
        if (i19 >= 28) {
            if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) {
                z13 = true;
            }
            options.inPreferredColorSpace = ColorSpace.get(z13 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        } else if (i19 >= 26) {
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Bitmap bitmapI = i(xVar, options, bVar, this.f3048a);
        bVar.a(this.f3048a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            i15 = iB;
            t(i16, i17, str2, options, bitmapI, i11, i12, jB);
        } else {
            i15 = iB;
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.f3049b.densityDpi);
        Bitmap bitmapN = e0.n(this.f3048a, bitmapI, i15);
        if (bitmapI.equals(bitmapN)) {
            return bitmapN;
        }
        this.f3048a.c(bitmapI);
        return bitmapN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Bitmap i(com.bumptech.glide.load.resource.bitmap.x r5, android.graphics.BitmapFactory.Options r6, com.bumptech.glide.load.resource.bitmap.r.b r7, a0.d r8) throws java.io.IOException {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.b()
            r5.a()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = com.bumptech.glide.load.resource.bitmap.e0.i()
            r4.lock()
            android.graphics.Bitmap r5 = r5.c(r6)     // Catch: java.lang.Throwable -> L25 java.lang.IllegalArgumentException -> L27
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.e0.i()
            r6.unlock()
            return r5
        L25:
            r5 = move-exception
            goto L50
        L27:
            r4 = move-exception
            java.io.IOException r1 = u(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L25
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L25
            if (r2 == 0) goto L38
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L25
        L38:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L4f
            r8.c(r0)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            r0 = 0
            r6.inBitmap = r0     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            android.graphics.Bitmap r5 = i(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.e0.i()
            r6.unlock()
            return r5
        L4e:
            throw r1     // Catch: java.lang.Throwable -> L25
        L4f:
            throw r1     // Catch: java.lang.Throwable -> L25
        L50:
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.e0.i()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.r.i(com.bumptech.glide.load.resource.bitmap.x, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.r$b, a0.d):android.graphics.Bitmap");
    }

    @Nullable
    @TargetApi(19)
    private static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = f3047n;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            w(optionsPoll);
        }
        return optionsPoll;
    }

    private static int l(double d11) {
        if (d11 > 1.0d) {
            d11 = 1.0d / d11;
        }
        return (int) Math.round(d11 * 2.147483647E9d);
    }

    private static int[] m(x xVar, BitmapFactory.Options options, b bVar, a0.d dVar) throws IOException {
        options.inJustDecodeBounds = true;
        i(xVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean r(int i11) {
        return i11 == 90 || i11 == 270;
    }

    private static boolean s(BitmapFactory.Options options) {
        int i11;
        int i12 = options.inTargetDensity;
        return i12 > 0 && (i11 = options.inDensity) > 0 && i12 != i11;
    }

    private static void t(int i11, int i12, String str, BitmapFactory.Options options, Bitmap bitmap, int i13, int i14, long j11) {
        Log.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i11 + "x" + i12 + "] " + str + " with inBitmap " + n(options) + " for [" + i13 + "x" + i14 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + r0.e.a(j11));
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i11, int i12, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i11 + ", outHeight: " + i12 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = f3047n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int x(double d11) {
        return (int) (d11 + 0.5d);
    }

    @TargetApi(26)
    private static void y(BitmapFactory.Options options, a0.d dVar, int i11, int i12) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = dVar.e(i11, i12, config);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    @RequiresApi(21)
    public com.bumptech.glide.load.engine.s<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i11, int i12, y.e eVar) throws IOException {
        return e(new x.b(parcelFileDescriptor, this.f3051d, this.f3050c), i11, i12, eVar, f3045l);
    }

    public com.bumptech.glide.load.engine.s<Bitmap> f(InputStream inputStream, int i11, int i12, y.e eVar) throws IOException {
        return g(inputStream, i11, i12, eVar, f3045l);
    }

    public com.bumptech.glide.load.engine.s<Bitmap> g(InputStream inputStream, int i11, int i12, y.e eVar, b bVar) throws IOException {
        return e(new x.a(inputStream, this.f3051d, this.f3050c), i11, i12, eVar, bVar);
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    /* JADX INFO: compiled from: Downsampler.java */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r.b
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.r.b
        public void a(a0.d dVar, Bitmap bitmap) {
        }
    }
}
