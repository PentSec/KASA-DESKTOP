package x;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import x.a;

/* JADX INFO: compiled from: StandardGifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f92390u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ColorInt
    private int[] f92391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ColorInt
    private final int[] f92392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0792a f92393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f92394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f92395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f92396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f92397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f92398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f92399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @ColorInt
    private int[] f92400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f92401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f92402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f92403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f92404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f92405o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f92406p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f92407q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f92408r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private Boolean f92409s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    private Bitmap.Config f92410t;

    public e(@NonNull a.InterfaceC0792a interfaceC0792a, c cVar, ByteBuffer byteBuffer, int i11) {
        this(interfaceC0792a);
        q(cVar, byteBuffer, i11);
    }

    @ColorInt
    private int i(int i11, int i12, int i13) {
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = i11; i19 < this.f92406p + i11; i19++) {
            byte[] bArr = this.f92399i;
            if (i19 >= bArr.length || i19 >= i12) {
                break;
            }
            int i21 = this.f92391a[bArr[i19] & 255];
            if (i21 != 0) {
                i14 += (i21 >> 24) & 255;
                i15 += (i21 >> 16) & 255;
                i16 += (i21 >> 8) & 255;
                i17 += i21 & 255;
                i18++;
            }
        }
        int i22 = i11 + i13;
        for (int i23 = i22; i23 < this.f92406p + i22; i23++) {
            byte[] bArr2 = this.f92399i;
            if (i23 >= bArr2.length || i23 >= i12) {
                break;
            }
            int i24 = this.f92391a[bArr2[i23] & 255];
            if (i24 != 0) {
                i14 += (i24 >> 24) & 255;
                i15 += (i24 >> 16) & 255;
                i16 += (i24 >> 8) & 255;
                i17 += i24 & 255;
                i18++;
            }
        }
        if (i18 == 0) {
            return 0;
        }
        return ((i14 / i18) << 24) | ((i15 / i18) << 16) | ((i16 / i18) << 8) | (i17 / i18);
    }

    private void j(b bVar) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr = this.f92400j;
        int i16 = bVar.f92365d;
        int i17 = this.f92406p;
        int i18 = i16 / i17;
        int i19 = bVar.f92363b / i17;
        int i21 = bVar.f92364c / i17;
        int i22 = bVar.f92362a / i17;
        boolean z11 = this.f92401k == 0;
        int i23 = this.f92408r;
        int i24 = this.f92407q;
        byte[] bArr = this.f92399i;
        int[] iArr2 = this.f92391a;
        Boolean bool = this.f92409s;
        int i25 = 8;
        int i26 = 0;
        int i27 = 0;
        int i28 = 1;
        while (i27 < i18) {
            Boolean bool2 = bool;
            if (bVar.f92366e) {
                if (i26 >= i18) {
                    int i29 = i28 + 1;
                    i11 = i18;
                    if (i29 == 2) {
                        i26 = 4;
                    } else if (i29 == 3) {
                        i25 = 4;
                        i28 = i29;
                        i26 = 2;
                    } else if (i29 == 4) {
                        i28 = i29;
                        i26 = 1;
                        i25 = 2;
                    }
                    i28 = i29;
                } else {
                    i11 = i18;
                }
                i12 = i26 + i25;
            } else {
                i11 = i18;
                i12 = i26;
                i26 = i27;
            }
            int i31 = i26 + i19;
            boolean z12 = i17 == 1;
            if (i31 < i24) {
                int i32 = i31 * i23;
                int i33 = i32 + i22;
                int i34 = i33 + i21;
                int i35 = i32 + i23;
                if (i35 < i34) {
                    i34 = i35;
                }
                i13 = i12;
                int i36 = i27 * i17 * bVar.f92364c;
                if (z12) {
                    int i37 = i33;
                    while (i37 < i34) {
                        int i38 = i19;
                        int i39 = iArr2[bArr[i36] & 255];
                        if (i39 != 0) {
                            iArr[i37] = i39;
                        } else if (z11 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i36 += i17;
                        i37++;
                        i19 = i38;
                    }
                } else {
                    i15 = i19;
                    int i41 = ((i34 - i33) * i17) + i36;
                    int i42 = i33;
                    while (true) {
                        i14 = i21;
                        if (i42 < i34) {
                            int i43 = i(i36, i41, bVar.f92364c);
                            if (i43 != 0) {
                                iArr[i42] = i43;
                            } else if (z11 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i36 += i17;
                            i42++;
                            i21 = i14;
                        }
                    }
                    bool = bool2;
                    i27++;
                    i19 = i15;
                    i18 = i11;
                    i21 = i14;
                    i26 = i13;
                }
            } else {
                i13 = i12;
            }
            i15 = i19;
            i14 = i21;
            bool = bool2;
            i27++;
            i19 = i15;
            i18 = i11;
            i21 = i14;
            i26 = i13;
        }
        Boolean bool3 = bool;
        if (this.f92409s == null) {
            this.f92409s = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
        }
    }

    private void k(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f92400j;
        int i11 = bVar2.f92365d;
        int i12 = bVar2.f92363b;
        int i13 = bVar2.f92364c;
        int i14 = bVar2.f92362a;
        boolean z11 = this.f92401k == 0;
        int i15 = this.f92408r;
        byte[] bArr = this.f92399i;
        int[] iArr2 = this.f92391a;
        int i16 = 0;
        byte b11 = -1;
        while (i16 < i11) {
            int i17 = (i16 + i12) * i15;
            int i18 = i17 + i14;
            int i19 = i18 + i13;
            int i21 = i17 + i15;
            if (i21 < i19) {
                i19 = i21;
            }
            int i22 = bVar2.f92364c * i16;
            int i23 = i18;
            while (i23 < i19) {
                byte b12 = bArr[i22];
                int i24 = i11;
                int i25 = b12 & 255;
                if (i25 != b11) {
                    int i26 = iArr2[i25];
                    if (i26 != 0) {
                        iArr[i23] = i26;
                    } else {
                        b11 = b12;
                    }
                }
                i22++;
                i23++;
                i11 = i24;
            }
            i16++;
            bVar2 = bVar;
        }
        Boolean bool = this.f92409s;
        this.f92409s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f92409s == null && z11 && b11 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    private void l(b bVar) {
        int i11;
        int i12;
        short s11;
        e eVar = this;
        if (bVar != null) {
            eVar.f92394d.position(bVar.f92371j);
        }
        if (bVar == null) {
            c cVar = eVar.f92402l;
            i11 = cVar.f92378f;
            i12 = cVar.f92379g;
        } else {
            i11 = bVar.f92364c;
            i12 = bVar.f92365d;
        }
        int i13 = i11 * i12;
        byte[] bArr = eVar.f92399i;
        if (bArr == null || bArr.length < i13) {
            eVar.f92399i = eVar.f92393c.a(i13);
        }
        byte[] bArr2 = eVar.f92399i;
        if (eVar.f92396f == null) {
            eVar.f92396f = new short[4096];
        }
        short[] sArr = eVar.f92396f;
        if (eVar.f92397g == null) {
            eVar.f92397g = new byte[4096];
        }
        byte[] bArr3 = eVar.f92397g;
        if (eVar.f92398h == null) {
            eVar.f92398h = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        byte[] bArr4 = eVar.f92398h;
        int iP = p();
        int i14 = 1 << iP;
        int i15 = i14 + 1;
        int i16 = i14 + 2;
        int i17 = iP + 1;
        int i18 = (1 << i17) - 1;
        int i19 = 0;
        for (int i21 = 0; i21 < i14; i21++) {
            sArr[i21] = 0;
            bArr3[i21] = (byte) i21;
        }
        byte[] bArr5 = eVar.f92395e;
        int i22 = i17;
        int i23 = i16;
        int i24 = i18;
        int iO = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i31 = 0;
        int i32 = -1;
        while (true) {
            if (i19 >= i13) {
                break;
            }
            if (iO == 0) {
                iO = o();
                if (iO <= 0) {
                    eVar.f92405o = 3;
                    break;
                }
                i25 = 0;
            }
            i27 += (bArr5[i25] & 255) << i26;
            i25++;
            iO--;
            int i33 = i26 + 8;
            int i34 = i23;
            int i35 = i22;
            int i36 = i32;
            int i37 = i17;
            int i38 = i29;
            while (true) {
                if (i33 < i35) {
                    i32 = i36;
                    i23 = i34;
                    i26 = i33;
                    eVar = this;
                    i29 = i38;
                    i17 = i37;
                    i22 = i35;
                    break;
                }
                int i39 = i16;
                int i41 = i27 & i24;
                i27 >>= i35;
                i33 -= i35;
                if (i41 == i14) {
                    i24 = i18;
                    i35 = i37;
                    i34 = i39;
                    i16 = i34;
                    i36 = -1;
                } else {
                    if (i41 == i15) {
                        i26 = i33;
                        i29 = i38;
                        i23 = i34;
                        i17 = i37;
                        i16 = i39;
                        i32 = i36;
                        i22 = i35;
                        eVar = this;
                        break;
                    }
                    if (i36 == -1) {
                        bArr2[i28] = bArr3[i41];
                        i28++;
                        i19++;
                        i36 = i41;
                        i38 = i36;
                        i16 = i39;
                        i33 = i33;
                    } else {
                        if (i41 >= i34) {
                            bArr4[i31] = (byte) i38;
                            i31++;
                            s11 = i36;
                        } else {
                            s11 = i41;
                        }
                        while (s11 >= i14) {
                            bArr4[i31] = bArr3[s11];
                            i31++;
                            s11 = sArr[s11];
                        }
                        i38 = bArr3[s11] & 255;
                        byte b11 = (byte) i38;
                        bArr2[i28] = b11;
                        while (true) {
                            i28++;
                            i19++;
                            if (i31 <= 0) {
                                break;
                            }
                            i31--;
                            bArr2[i28] = bArr4[i31];
                        }
                        byte[] bArr6 = bArr4;
                        if (i34 < 4096) {
                            sArr[i34] = (short) i36;
                            bArr3[i34] = b11;
                            i34++;
                            if ((i34 & i24) == 0 && i34 < 4096) {
                                i35++;
                                i24 += i34;
                            }
                        }
                        i36 = i41;
                        i16 = i39;
                        i33 = i33;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i28, i13, (byte) 0);
    }

    private Bitmap n() {
        Boolean bool = this.f92409s;
        Bitmap bitmapB = this.f92393c.b(this.f92408r, this.f92407q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f92410t);
        bitmapB.setHasAlpha(true);
        return bitmapB;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.f92394d;
        byteBuffer.get(this.f92395e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.f92394d.get() & 255;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i11;
        int i12;
        Bitmap bitmap;
        int[] iArr = this.f92400j;
        int i13 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f92403m;
            if (bitmap2 != null) {
                this.f92393c.d(bitmap2);
            }
            this.f92403m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f92368g == 3 && this.f92403m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i12 = bVar2.f92368g) > 0) {
            if (i12 == 2) {
                if (!bVar.f92367f) {
                    c cVar = this.f92402l;
                    int i14 = cVar.f92384l;
                    if (bVar.f92372k == null || cVar.f92382j != bVar.f92369h) {
                        i13 = i14;
                    }
                }
                int i15 = bVar2.f92365d;
                int i16 = this.f92406p;
                int i17 = i15 / i16;
                int i18 = bVar2.f92363b / i16;
                int i19 = bVar2.f92364c / i16;
                int i21 = bVar2.f92362a / i16;
                int i22 = this.f92408r;
                int i23 = (i18 * i22) + i21;
                int i24 = (i17 * i22) + i23;
                while (i23 < i24) {
                    int i25 = i23 + i19;
                    for (int i26 = i23; i26 < i25; i26++) {
                        iArr[i26] = i13;
                    }
                    i23 += this.f92408r;
                }
            } else if (i12 == 3 && (bitmap = this.f92403m) != null) {
                int i27 = this.f92408r;
                bitmap.getPixels(iArr, 0, i27, 0, 0, i27, this.f92407q);
            }
        }
        l(bVar);
        if (bVar.f92366e || this.f92406p != 1) {
            j(bVar);
        } else {
            k(bVar);
        }
        if (this.f92404n && ((i11 = bVar.f92368g) == 0 || i11 == 1)) {
            if (this.f92403m == null) {
                this.f92403m = n();
            }
            Bitmap bitmap3 = this.f92403m;
            int i28 = this.f92408r;
            bitmap3.setPixels(iArr, 0, i28, 0, 0, i28, this.f92407q);
        }
        Bitmap bitmapN = n();
        int i29 = this.f92408r;
        bitmapN.setPixels(iArr, 0, i29, 0, 0, i29, this.f92407q);
        return bitmapN;
    }

    @Override // x.a
    public void a(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f92410t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // x.a
    public void b() {
        this.f92401k = -1;
    }

    @Override // x.a
    public int c() {
        return this.f92401k;
    }

    @Override // x.a
    public void clear() {
        this.f92402l = null;
        byte[] bArr = this.f92399i;
        if (bArr != null) {
            this.f92393c.e(bArr);
        }
        int[] iArr = this.f92400j;
        if (iArr != null) {
            this.f92393c.f(iArr);
        }
        Bitmap bitmap = this.f92403m;
        if (bitmap != null) {
            this.f92393c.d(bitmap);
        }
        this.f92403m = null;
        this.f92394d = null;
        this.f92409s = null;
        byte[] bArr2 = this.f92395e;
        if (bArr2 != null) {
            this.f92393c.e(bArr2);
        }
    }

    @Override // x.a
    public int d() {
        return this.f92394d.limit() + this.f92399i.length + (this.f92400j.length * 4);
    }

    @Override // x.a
    @Nullable
    public synchronized Bitmap e() {
        if (this.f92402l.f92375c <= 0 || this.f92401k < 0) {
            String str = f92390u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f92402l.f92375c + ", framePointer=" + this.f92401k);
            }
            this.f92405o = 1;
        }
        int i11 = this.f92405o;
        if (i11 != 1 && i11 != 2) {
            this.f92405o = 0;
            if (this.f92395e == null) {
                this.f92395e = this.f92393c.a(255);
            }
            b bVar = this.f92402l.f92377e.get(this.f92401k);
            int i12 = this.f92401k - 1;
            b bVar2 = i12 >= 0 ? this.f92402l.f92377e.get(i12) : null;
            int[] iArr = bVar.f92372k;
            if (iArr == null) {
                iArr = this.f92402l.f92373a;
            }
            this.f92391a = iArr;
            if (iArr == null) {
                String str2 = f92390u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.f92401k);
                }
                this.f92405o = 1;
                return null;
            }
            if (bVar.f92367f) {
                System.arraycopy(iArr, 0, this.f92392b, 0, iArr.length);
                int[] iArr2 = this.f92392b;
                this.f92391a = iArr2;
                iArr2[bVar.f92369h] = 0;
                if (bVar.f92368g == 2 && this.f92401k == 0) {
                    this.f92409s = Boolean.TRUE;
                }
            }
            return r(bVar, bVar2);
        }
        String str3 = f92390u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.f92405o);
        }
        return null;
    }

    @Override // x.a
    public void f() {
        this.f92401k = (this.f92401k + 1) % this.f92402l.f92375c;
    }

    @Override // x.a
    public int g() {
        return this.f92402l.f92375c;
    }

    @Override // x.a
    @NonNull
    public ByteBuffer getData() {
        return this.f92394d;
    }

    @Override // x.a
    public int h() {
        int i11;
        if (this.f92402l.f92375c <= 0 || (i11 = this.f92401k) < 0) {
            return 0;
        }
        return m(i11);
    }

    public int m(int i11) {
        if (i11 >= 0) {
            c cVar = this.f92402l;
            if (i11 < cVar.f92375c) {
                return cVar.f92377e.get(i11).f92370i;
            }
        }
        return -1;
    }

    public synchronized void q(@NonNull c cVar, @NonNull ByteBuffer byteBuffer, int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i11);
        }
        int iHighestOneBit = Integer.highestOneBit(i11);
        this.f92405o = 0;
        this.f92402l = cVar;
        this.f92401k = -1;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f92394d = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f92394d.order(ByteOrder.LITTLE_ENDIAN);
        this.f92404n = false;
        Iterator<b> it = cVar.f92377e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().f92368g == 3) {
                this.f92404n = true;
                break;
            }
        }
        this.f92406p = iHighestOneBit;
        int i12 = cVar.f92378f;
        this.f92408r = i12 / iHighestOneBit;
        int i13 = cVar.f92379g;
        this.f92407q = i13 / iHighestOneBit;
        this.f92399i = this.f92393c.a(i12 * i13);
        this.f92400j = this.f92393c.c(this.f92408r * this.f92407q);
    }

    public e(@NonNull a.InterfaceC0792a interfaceC0792a) {
        this.f92392b = new int[256];
        this.f92410t = Bitmap.Config.ARGB_8888;
        this.f92393c = interfaceC0792a;
        this.f92402l = new c();
    }
}
