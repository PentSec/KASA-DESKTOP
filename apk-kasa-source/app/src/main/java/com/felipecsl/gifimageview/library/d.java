package com.felipecsl.gifimageview.library;

import android.util.Log;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f3664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f3665c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f3663a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3666d = 0;

    private boolean a() {
        return this.f3665c.f3651b != 0;
    }

    private int c() {
        try {
            return this.f3664b.get() & 255;
        } catch (Exception unused) {
            this.f3665c.f3651b = 1;
            return 0;
        }
    }

    private void d() {
        this.f3665c.f3653d.f3639a = m();
        this.f3665c.f3653d.f3640b = m();
        this.f3665c.f3653d.f3641c = m();
        this.f3665c.f3653d.f3642d = m();
        int iC = c();
        boolean z11 = (iC & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iC & 7) + 1);
        b bVar = this.f3665c.f3653d;
        bVar.f3643e = (iC & 64) != 0;
        if (z11) {
            bVar.f3649k = f(iPow);
        } else {
            bVar.f3649k = null;
        }
        this.f3665c.f3653d.f3648j = this.f3664b.position();
        r();
        if (a()) {
            return;
        }
        c cVar = this.f3665c;
        cVar.f3652c++;
        cVar.f3654e.add(cVar.f3653d);
    }

    private int e() {
        int iC = c();
        this.f3666d = iC;
        int i11 = 0;
        if (iC > 0) {
            int i12 = 0;
            while (true) {
                try {
                    i12 = this.f3666d;
                    if (i11 >= i12) {
                        break;
                    }
                    i12 -= i11;
                    this.f3664b.get(this.f3663a, i11, i12);
                    i11 += i12;
                } catch (Exception e11) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i11 + " count: " + i12 + " blockSize: " + this.f3666d, e11);
                    }
                    this.f3665c.f3651b = 1;
                }
            }
        }
        return i11;
    }

    private int[] f(int i11) {
        byte[] bArr = new byte[i11 * 3];
        int[] iArr = null;
        try {
            this.f3664b.get(bArr);
            iArr = new int[256];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11) {
                int i14 = i13 + 1;
                int i15 = i14 + 1;
                int i16 = i15 + 1;
                int i17 = i12 + 1;
                iArr[i12] = ((bArr[i13] & 255) << 16) | ViewCompat.MEASURED_STATE_MASK | ((bArr[i14] & 255) << 8) | (bArr[i15] & 255);
                i13 = i16;
                i12 = i17;
            }
        } catch (BufferUnderflowException e11) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e11);
            }
            this.f3665c.f3651b = 1;
        }
        return iArr;
    }

    private void g() {
        h(Integer.MAX_VALUE);
    }

    private void h(int i11) {
        boolean z11 = false;
        while (!z11 && !a() && this.f3665c.f3652c <= i11) {
            int iC = c();
            if (iC == 33) {
                int iC2 = c();
                if (iC2 == 1) {
                    q();
                } else if (iC2 == 249) {
                    this.f3665c.f3653d = new b();
                    i();
                } else if (iC2 == 254) {
                    q();
                } else if (iC2 != 255) {
                    q();
                } else {
                    e();
                    String str = "";
                    for (int i12 = 0; i12 < 11; i12++) {
                        str = str + ((char) this.f3663a[i12]);
                    }
                    if (str.equals("NETSCAPE2.0")) {
                        l();
                    } else {
                        q();
                    }
                }
            } else if (iC == 44) {
                c cVar = this.f3665c;
                if (cVar.f3653d == null) {
                    cVar.f3653d = new b();
                }
                d();
            } else if (iC != 59) {
                this.f3665c.f3651b = 1;
            } else {
                z11 = true;
            }
        }
    }

    private void i() {
        c();
        int iC = c();
        b bVar = this.f3665c.f3653d;
        int i11 = (iC & 28) >> 2;
        bVar.f3645g = i11;
        if (i11 == 0) {
            bVar.f3645g = 1;
        }
        bVar.f3644f = (iC & 1) != 0;
        int iM = m();
        if (iM < 2) {
            iM = 10;
        }
        b bVar2 = this.f3665c.f3653d;
        bVar2.f3647i = iM * 10;
        bVar2.f3646h = c();
        c();
    }

    private void j() {
        String str = "";
        for (int i11 = 0; i11 < 6; i11++) {
            str = str + ((char) c());
        }
        if (!str.startsWith("GIF")) {
            this.f3665c.f3651b = 1;
            return;
        }
        k();
        if (!this.f3665c.f3657h || a()) {
            return;
        }
        c cVar = this.f3665c;
        cVar.f3650a = f(cVar.f3658i);
        c cVar2 = this.f3665c;
        cVar2.f3661l = cVar2.f3650a[cVar2.f3659j];
    }

    private void k() {
        this.f3665c.f3655f = m();
        this.f3665c.f3656g = m();
        int iC = c();
        c cVar = this.f3665c;
        cVar.f3657h = (iC & 128) != 0;
        cVar.f3658i = 2 << (iC & 7);
        cVar.f3659j = c();
        this.f3665c.f3660k = c();
    }

    private void l() {
        do {
            e();
            byte[] bArr = this.f3663a;
            if (bArr[0] == 1) {
                this.f3665c.f3662m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f3666d <= 0) {
                return;
            }
        } while (!a());
    }

    private int m() {
        return this.f3664b.getShort();
    }

    private void n() {
        this.f3664b = null;
        Arrays.fill(this.f3663a, (byte) 0);
        this.f3665c = new c();
        this.f3666d = 0;
    }

    private void q() {
        int iC;
        do {
            try {
                iC = c();
                ByteBuffer byteBuffer = this.f3664b;
                byteBuffer.position(byteBuffer.position() + iC);
            } catch (IllegalArgumentException unused) {
                return;
            }
        } while (iC > 0);
    }

    private void r() {
        c();
        q();
    }

    public c b() {
        if (this.f3664b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f3665c;
        }
        j();
        if (!a()) {
            g();
            c cVar = this.f3665c;
            if (cVar.f3652c < 0) {
                cVar.f3651b = 1;
            }
        }
        return this.f3665c;
    }

    public d o(ByteBuffer byteBuffer) {
        n();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f3664b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f3664b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public d p(byte[] bArr) {
        if (bArr != null) {
            o(ByteBuffer.wrap(bArr));
        } else {
            this.f3664b = null;
            this.f3665c.f3651b = 2;
        }
        return this;
    }
}
