package t2;

import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.s0;
import t2.i0;

/* JADX INFO: compiled from: SectionReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f89534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89535b = new com.google.android.exoplayer2.util.d0(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f89538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f89539f;

    public c0(b0 reader) {
        this.f89534a = reader;
    }

    @Override // t2.i0
    public void a() {
        this.f89539f = true;
    }

    @Override // t2.i0
    public void b(o0 timestampAdjuster, k2.j extractorOutput, i0.d idGenerator) {
        this.f89534a.b(timestampAdjuster, extractorOutput, idGenerator);
        this.f89539f = true;
    }

    @Override // t2.i0
    public void c(com.google.android.exoplayer2.util.d0 data, int flags) {
        boolean z11 = (flags & 1) != 0;
        int iE = z11 ? data.e() + data.D() : -1;
        if (this.f89539f) {
            if (!z11) {
                return;
            }
            this.f89539f = false;
            data.P(iE);
            this.f89537d = 0;
        }
        while (data.a() > 0) {
            int i11 = this.f89537d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iD = data.D();
                    data.P(data.e() - 1);
                    if (iD == 255) {
                        this.f89539f = true;
                        return;
                    }
                }
                int iMin = Math.min(data.a(), 3 - this.f89537d);
                data.j(this.f89535b.d(), this.f89537d, iMin);
                int i12 = this.f89537d + iMin;
                this.f89537d = i12;
                if (i12 == 3) {
                    this.f89535b.P(0);
                    this.f89535b.O(3);
                    this.f89535b.Q(1);
                    int iD2 = this.f89535b.D();
                    int iD3 = this.f89535b.D();
                    this.f89538e = (iD2 & 128) != 0;
                    this.f89536c = (((iD2 & 15) << 8) | iD3) + 3;
                    int iB = this.f89535b.b();
                    int i13 = this.f89536c;
                    if (iB < i13) {
                        this.f89535b.c(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i13, this.f89535b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(data.a(), this.f89536c - this.f89537d);
                data.j(this.f89535b.d(), this.f89537d, iMin2);
                int i14 = this.f89537d + iMin2;
                this.f89537d = i14;
                int i15 = this.f89536c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f89538e) {
                        this.f89535b.O(i15);
                    } else {
                        if (s0.t(this.f89535b.d(), 0, this.f89536c, -1) != 0) {
                            this.f89539f = true;
                            return;
                        }
                        this.f89535b.O(this.f89536c - 4);
                    }
                    this.f89535b.P(0);
                    this.f89534a.c(this.f89535b);
                    this.f89537d = 0;
                }
            }
        }
    }
}
