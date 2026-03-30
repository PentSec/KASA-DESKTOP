package com.felipecsl.gifimageview.library;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: GifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f3616w = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f3617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f3618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f3619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private byte[] f3620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f3623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private short[] f3624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f3625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f3626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f3627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f3628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3629m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f3630n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private InterfaceC0066a f3631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Bitmap f3632p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3633q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3634r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3635s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f3636t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3637u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f3638v;

    /* JADX INFO: renamed from: com.felipecsl.gifimageview.library.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GifDecoder.java */
    interface InterfaceC0066a {
        byte[] a(int i11);

        @NonNull
        Bitmap b(int i11, int i12, Bitmap.Config config);

        int[] c(int i11);
    }

    a(InterfaceC0066a interfaceC0066a) {
        this.f3621e = 0;
        this.f3622f = 0;
        this.f3631o = interfaceC0066a;
        this.f3630n = new c();
    }

    private int b(int i11, int i12, int i13) {
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = i11; i19 < this.f3635s + i11; i19++) {
            byte[] bArr = this.f3627k;
            if (i19 >= bArr.length || i19 >= i12) {
                break;
            }
            int i21 = this.f3617a[bArr[i19] & 255];
            if (i21 != 0) {
                i14 += (i21 >> 24) & 255;
                i15 += (i21 >> 16) & 255;
                i16 += (i21 >> 8) & 255;
                i17 += i21 & 255;
                i18++;
            }
        }
        int i22 = i11 + i13;
        for (int i23 = i22; i23 < this.f3635s + i22; i23++) {
            byte[] bArr2 = this.f3627k;
            if (i23 >= bArr2.length || i23 >= i12) {
                break;
            }
            int i24 = this.f3617a[bArr2[i23] & 255];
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v27, types: [short] */
    /* JADX WARN: Type inference failed for: r1v29 */
    private void c(b bVar) {
        int i11;
        int i12;
        int i13;
        short s11;
        this.f3621e = 0;
        this.f3622f = 0;
        if (bVar != null) {
            this.f3618b.position(bVar.f3648j);
        }
        if (bVar == null) {
            c cVar = this.f3630n;
            i11 = cVar.f3655f;
            i12 = cVar.f3656g;
        } else {
            i11 = bVar.f3641c;
            i12 = bVar.f3642d;
        }
        int i14 = i11 * i12;
        byte[] bArr = this.f3627k;
        if (bArr == null || bArr.length < i14) {
            this.f3627k = this.f3631o.a(i14);
        }
        if (this.f3624h == null) {
            this.f3624h = new short[4096];
        }
        if (this.f3625i == null) {
            this.f3625i = new byte[4096];
        }
        if (this.f3626j == null) {
            this.f3626j = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        int iN = n();
        int i15 = 1;
        int i16 = 1 << iN;
        int i17 = i16 + 1;
        int i18 = i16 + 2;
        int i19 = iN + 1;
        int i21 = (1 << i19) - 1;
        for (int i22 = 0; i22 < i16; i22++) {
            this.f3624h[i22] = 0;
            this.f3625i[i22] = (byte) i22;
        }
        int i23 = -1;
        int i24 = i19;
        int i25 = 0;
        int iM = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = i18;
        int i34 = i21;
        int i35 = -1;
        while (true) {
            if (i25 >= i14) {
                break;
            }
            int i36 = 3;
            if (iM == 0) {
                iM = m();
                if (iM <= 0) {
                    this.f3634r = 3;
                    break;
                }
                i26 = 0;
            }
            i28 += (this.f3619c[i26] & 255) << i27;
            i27 += 8;
            i26 += i15;
            iM += i23;
            int i37 = i33;
            int i38 = i24;
            int i39 = i35;
            int i41 = i31;
            while (i27 >= i38) {
                int i42 = i28 & i34;
                i28 >>= i38;
                i27 -= i38;
                if (i42 != i16) {
                    if (i42 > i37) {
                        this.f3634r = i36;
                    } else if (i42 != i17) {
                        int i43 = i19;
                        int i44 = i39;
                        if (i44 == -1) {
                            this.f3626j[i32] = this.f3625i[i42];
                            i39 = i42;
                            i41 = i39;
                            i19 = i43;
                            i32++;
                            i36 = 3;
                            i23 = -1;
                        } else {
                            if (i42 >= i37) {
                                i13 = i17;
                                this.f3626j[i32] = (byte) i41;
                                s11 = i44;
                                i32++;
                            } else {
                                i13 = i17;
                                s11 = i42;
                            }
                            while (s11 >= i16) {
                                this.f3626j[i32] = this.f3625i[s11];
                                s11 = this.f3624h[s11];
                                i32++;
                                i16 = i16;
                            }
                            int i45 = i16;
                            byte[] bArr2 = this.f3625i;
                            int i46 = bArr2[s11] & 255;
                            int i47 = i32 + 1;
                            int i48 = i18;
                            byte b11 = (byte) i46;
                            this.f3626j[i32] = b11;
                            if (i37 < 4096) {
                                this.f3624h[i37] = (short) i44;
                                bArr2[i37] = b11;
                                i37++;
                                if ((i37 & i34) == 0 && i37 < 4096) {
                                    i38++;
                                    i34 += i37;
                                }
                            }
                            i32 = i47;
                            while (i32 > 0) {
                                i32--;
                                this.f3627k[i29] = this.f3626j[i32];
                                i25++;
                                i29++;
                            }
                            i39 = i42;
                            i16 = i45;
                            i17 = i13;
                            i18 = i48;
                            i36 = 3;
                            i23 = -1;
                            i41 = i46;
                            i19 = i43;
                        }
                    }
                    i33 = i37;
                    i24 = i38;
                    i35 = i39;
                    i31 = i41;
                    i15 = 1;
                    i23 = -1;
                    break;
                }
                i38 = i19;
                i37 = i18;
                i34 = i21;
                i23 = -1;
                i39 = -1;
            }
            i35 = i39;
            i33 = i37;
            i24 = i38;
            i31 = i41;
            i17 = i17;
            i15 = 1;
        }
        for (int i49 = i29; i49 < i14; i49++) {
            this.f3627k[i49] = 0;
        }
    }

    private d f() {
        if (this.f3623g == null) {
            this.f3623g = new d();
        }
        return this.f3623g;
    }

    private Bitmap h() {
        Bitmap bitmapB = this.f3631o.b(this.f3637u, this.f3636t, this.f3638v ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        p(bitmapB);
        return bitmapB;
    }

    private int m() {
        int iN = n();
        if (iN > 0) {
            try {
                if (this.f3619c == null) {
                    this.f3619c = this.f3631o.a(255);
                }
                int i11 = this.f3621e;
                int i12 = this.f3622f;
                int i13 = i11 - i12;
                if (i13 >= iN) {
                    System.arraycopy(this.f3620d, i12, this.f3619c, 0, iN);
                    this.f3622f += iN;
                } else if (this.f3618b.remaining() + i13 >= iN) {
                    System.arraycopy(this.f3620d, this.f3622f, this.f3619c, 0, i13);
                    this.f3622f = this.f3621e;
                    o();
                    int i14 = iN - i13;
                    System.arraycopy(this.f3620d, 0, this.f3619c, i13, i14);
                    this.f3622f += i14;
                } else {
                    this.f3634r = 1;
                }
            } catch (Exception e11) {
                Log.w(f3616w, "Error Reading Block", e11);
                this.f3634r = 1;
            }
        }
        return iN;
    }

    private int n() {
        try {
            o();
            byte[] bArr = this.f3620d;
            int i11 = this.f3622f;
            this.f3622f = i11 + 1;
            return bArr[i11] & 255;
        } catch (Exception unused) {
            this.f3634r = 1;
            return 0;
        }
    }

    private void o() {
        if (this.f3621e > this.f3622f) {
            return;
        }
        if (this.f3620d == null) {
            this.f3620d = this.f3631o.a(16384);
        }
        this.f3622f = 0;
        int iMin = Math.min(this.f3618b.remaining(), 16384);
        this.f3621e = iMin;
        this.f3618b.get(this.f3620d, 0, iMin);
    }

    @TargetApi(12)
    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
    }

    private Bitmap t(b bVar, b bVar2) {
        int i11;
        int i12;
        int i13;
        Bitmap bitmap;
        int i14;
        int[] iArr = this.f3628l;
        int i15 = 3;
        int i16 = 2;
        int i17 = 0;
        int i18 = 1;
        if (bVar2 != null && (i13 = bVar2.f3645g) > 0) {
            if (i13 == 2) {
                if (bVar.f3644f) {
                    if (this.f3629m == 0) {
                        this.f3638v = true;
                    }
                    i14 = 0;
                } else {
                    i14 = this.f3630n.f3661l;
                }
                Arrays.fill(iArr, i14);
            } else if (i13 == 3 && (bitmap = this.f3632p) != null) {
                int i19 = this.f3637u;
                bitmap.getPixels(iArr, 0, i19, 0, 0, i19, this.f3636t);
            }
        }
        c(bVar);
        int i21 = bVar.f3642d;
        int i22 = this.f3635s;
        int i23 = i21 / i22;
        int i24 = bVar.f3640b / i22;
        int i25 = bVar.f3641c / i22;
        int i26 = bVar.f3639a / i22;
        boolean z11 = this.f3629m == 0;
        int i27 = 8;
        int i28 = 0;
        int i29 = 1;
        while (i17 < i23) {
            if (bVar.f3643e) {
                if (i28 >= i23) {
                    i29++;
                    if (i29 == i16) {
                        i28 = 4;
                    } else if (i29 == i15) {
                        i28 = i16;
                        i27 = 4;
                    } else if (i29 == 4) {
                        i27 = i16;
                        i28 = i18;
                    }
                }
                i12 = i28 + i27;
            } else {
                i12 = i28;
                i28 = i17;
            }
            int i31 = i28 + i24;
            if (i31 < this.f3636t) {
                int i32 = this.f3637u;
                int i33 = i31 * i32;
                int i34 = i33 + i26;
                int i35 = i34 + i25;
                if (i33 + i32 < i35) {
                    i35 = i33 + i32;
                }
                int i36 = this.f3635s;
                int i37 = i17 * i36 * bVar.f3641c;
                int i38 = ((i35 - i34) * i36) + i37;
                int i39 = i34;
                while (i39 < i35) {
                    int i41 = i23;
                    int iB = b(i37, i38, bVar.f3641c);
                    if (iB != 0) {
                        iArr[i39] = iB;
                    } else if (!this.f3638v && z11) {
                        this.f3638v = true;
                    }
                    i37 += this.f3635s;
                    i39++;
                    i23 = i41;
                }
            }
            i17++;
            i23 = i23;
            i28 = i12;
            i15 = 3;
            i16 = 2;
            i18 = 1;
        }
        if (this.f3633q && ((i11 = bVar.f3645g) == 0 || i11 == 1)) {
            if (this.f3632p == null) {
                this.f3632p = h();
            }
            Bitmap bitmap2 = this.f3632p;
            int i42 = this.f3637u;
            bitmap2.setPixels(iArr, 0, i42, 0, 0, i42, this.f3636t);
        }
        Bitmap bitmapH = h();
        int i43 = this.f3637u;
        bitmapH.setPixels(iArr, 0, i43, 0, 0, i43, this.f3636t);
        return bitmapH;
    }

    void a() {
        int i11 = this.f3630n.f3652c;
        if (i11 > 0) {
            this.f3629m = (this.f3629m + 1) % i11;
        }
    }

    int d(int i11) {
        if (i11 >= 0) {
            c cVar = this.f3630n;
            if (i11 < cVar.f3652c) {
                return cVar.f3654e.get(i11).f3647i;
            }
        }
        return -1;
    }

    int e() {
        return this.f3630n.f3652c;
    }

    int g() {
        return this.f3630n.f3656g;
    }

    int i() {
        int i11;
        if (this.f3630n.f3652c <= 0 || (i11 = this.f3629m) < 0) {
            return 0;
        }
        return d(i11);
    }

    synchronized Bitmap j() {
        if (this.f3630n.f3652c <= 0 || this.f3629m < 0) {
            String str = f3616w;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "unable to decode frame, frameCount=" + this.f3630n.f3652c + " framePointer=" + this.f3629m);
            }
            this.f3634r = 1;
        }
        int i11 = this.f3634r;
        if (i11 != 1 && i11 != 2) {
            int i12 = 0;
            this.f3634r = 0;
            b bVar = this.f3630n.f3654e.get(this.f3629m);
            int i13 = this.f3629m - 1;
            b bVar2 = i13 >= 0 ? this.f3630n.f3654e.get(i13) : this.f3630n.f3654e.get(e() - 1);
            c cVar = this.f3630n;
            int i14 = cVar.f3661l;
            int[] iArr = bVar.f3649k;
            if (iArr == null) {
                this.f3617a = cVar.f3650a;
            } else {
                this.f3617a = iArr;
                if (cVar.f3659j == bVar.f3646h) {
                    cVar.f3661l = 0;
                }
            }
            if (bVar.f3644f) {
                int[] iArr2 = this.f3617a;
                int i15 = bVar.f3646h;
                int i16 = iArr2[i15];
                iArr2[i15] = 0;
                i12 = i16;
            }
            if (this.f3617a == null) {
                String str2 = f3616w;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No Valid Color Table");
                }
                this.f3634r = 1;
                return null;
            }
            Bitmap bitmapT = t(bVar, bVar2);
            if (bVar.f3644f) {
                this.f3617a[bVar.f3646h] = i12;
            }
            this.f3630n.f3661l = i14;
            return bitmapT;
        }
        String str3 = f3616w;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.f3634r);
        }
        return null;
    }

    int k() {
        return this.f3630n.f3655f;
    }

    synchronized int l(byte[] bArr) {
        c cVarB = f().p(bArr).b();
        this.f3630n = cVarB;
        if (bArr != null) {
            s(cVarB, bArr);
        }
        return this.f3634r;
    }

    synchronized void q(c cVar, ByteBuffer byteBuffer) {
        r(cVar, byteBuffer, 1);
    }

    synchronized void r(c cVar, ByteBuffer byteBuffer, int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i11);
        }
        int iHighestOneBit = Integer.highestOneBit(i11);
        this.f3634r = 0;
        this.f3630n = cVar;
        this.f3638v = false;
        this.f3629m = -1;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f3618b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f3618b.order(ByteOrder.LITTLE_ENDIAN);
        this.f3633q = false;
        Iterator<b> it = cVar.f3654e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().f3645g == 3) {
                this.f3633q = true;
                break;
            }
        }
        this.f3635s = iHighestOneBit;
        this.f3627k = this.f3631o.a(cVar.f3655f * cVar.f3656g);
        this.f3628l = this.f3631o.c((cVar.f3655f / iHighestOneBit) * (cVar.f3656g / iHighestOneBit));
        this.f3637u = cVar.f3655f / iHighestOneBit;
        this.f3636t = cVar.f3656g / iHighestOneBit;
    }

    synchronized void s(c cVar, byte[] bArr) {
        q(cVar, ByteBuffer.wrap(bArr));
    }

    a() {
        this(new e());
    }
}
