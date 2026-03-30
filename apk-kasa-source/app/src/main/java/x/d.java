package x;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f92387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f92388c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f92386a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92389d = 0;

    private boolean b() {
        return this.f92388c.f92374b != 0;
    }

    private int d() {
        try {
            return this.f92387b.get() & 255;
        } catch (Exception unused) {
            this.f92388c.f92374b = 1;
            return 0;
        }
    }

    private void e() {
        this.f92388c.f92376d.f92362a = n();
        this.f92388c.f92376d.f92363b = n();
        this.f92388c.f92376d.f92364c = n();
        this.f92388c.f92376d.f92365d = n();
        int iD = d();
        boolean z11 = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f92388c.f92376d;
        bVar.f92366e = (iD & 64) != 0;
        if (z11) {
            bVar.f92372k = g(iPow);
        } else {
            bVar.f92372k = null;
        }
        this.f92388c.f92376d.f92371j = this.f92387b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f92388c;
        cVar.f92375c++;
        cVar.f92377e.add(cVar.f92376d);
    }

    private void f() {
        int iD = d();
        this.f92389d = iD;
        if (iD <= 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            try {
                i12 = this.f92389d;
                if (i11 >= i12) {
                    return;
                }
                i12 -= i11;
                this.f92387b.get(this.f92386a, i11, i12);
                i11 += i12;
            } catch (Exception e11) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i11 + " count: " + i12 + " blockSize: " + this.f92389d, e11);
                }
                this.f92388c.f92374b = 1;
                return;
            }
        }
    }

    @Nullable
    private int[] g(int i11) {
        byte[] bArr = new byte[i11 * 3];
        int[] iArr = null;
        try {
            this.f92387b.get(bArr);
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
            this.f92388c.f92374b = 1;
        }
        return iArr;
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i11) {
        boolean z11 = false;
        while (!z11 && !b() && this.f92388c.f92375c <= i11) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f92388c.f92376d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i12 = 0; i12 < 11; i12++) {
                        sb2.append((char) this.f92386a[i12]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f92388c;
                if (cVar.f92376d == null) {
                    cVar.f92376d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f92388c.f92374b = 1;
            } else {
                z11 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f92388c.f92376d;
        int i11 = (iD & 28) >> 2;
        bVar.f92368g = i11;
        if (i11 == 0) {
            bVar.f92368g = 1;
        }
        bVar.f92367f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f92388c.f92376d;
        bVar2.f92370i = iN * 10;
        bVar2.f92369h = d();
        d();
    }

    private void k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 6; i11++) {
            sb2.append((char) d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f92388c.f92374b = 1;
            return;
        }
        l();
        if (!this.f92388c.f92380h || b()) {
            return;
        }
        c cVar = this.f92388c;
        cVar.f92373a = g(cVar.f92381i);
        c cVar2 = this.f92388c;
        cVar2.f92384l = cVar2.f92373a[cVar2.f92382j];
    }

    private void l() {
        this.f92388c.f92378f = n();
        this.f92388c.f92379g = n();
        int iD = d();
        c cVar = this.f92388c;
        cVar.f92380h = (iD & 128) != 0;
        cVar.f92381i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f92388c.f92382j = d();
        this.f92388c.f92383k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f92386a;
            if (bArr[0] == 1) {
                this.f92388c.f92385m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f92389d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f92387b.getShort();
    }

    private void o() {
        this.f92387b = null;
        Arrays.fill(this.f92386a, (byte) 0);
        this.f92388c = new c();
        this.f92389d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f92387b.position(Math.min(this.f92387b.position() + iD, this.f92387b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f92387b = null;
        this.f92388c = null;
    }

    @NonNull
    public c c() {
        if (this.f92387b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f92388c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f92388c;
            if (cVar.f92375c < 0) {
                cVar.f92374b = 1;
            }
        }
        return this.f92388c;
    }

    public d p(@NonNull ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f92387b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f92387b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
