package s2;

import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import java.util.Arrays;
import k2.k;

/* JADX INFO: compiled from: OggPacket.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f88555a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f88556b = new d0(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f88557c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f88558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f88559e;

    e() {
    }

    private int a(int startSegmentIndex) {
        int i11;
        int i12 = 0;
        this.f88558d = 0;
        do {
            int i13 = this.f88558d;
            int i14 = startSegmentIndex + i13;
            f fVar = this.f88555a;
            if (i14 >= fVar.f88566g) {
                break;
            }
            int[] iArr = fVar.f88569j;
            this.f88558d = i13 + 1;
            i11 = iArr[i13 + startSegmentIndex];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public f b() {
        return this.f88555a;
    }

    public d0 c() {
        return this.f88556b;
    }

    public boolean d(k2.i input) throws IOException {
        int i11;
        com.google.android.exoplayer2.util.a.g(input != null);
        if (this.f88559e) {
            this.f88559e = false;
            this.f88556b.L(0);
        }
        while (!this.f88559e) {
            if (this.f88557c < 0) {
                if (!this.f88555a.c(input) || !this.f88555a.a(input, true)) {
                    return false;
                }
                f fVar = this.f88555a;
                int iA = fVar.f88567h;
                if ((fVar.f88561b & 1) == 1 && this.f88556b.f() == 0) {
                    iA += a(0);
                    i11 = this.f88558d + 0;
                } else {
                    i11 = 0;
                }
                if (!k.e(input, iA)) {
                    return false;
                }
                this.f88557c = i11;
            }
            int iA2 = a(this.f88557c);
            int i12 = this.f88557c + this.f88558d;
            if (iA2 > 0) {
                d0 d0Var = this.f88556b;
                d0Var.c(d0Var.f() + iA2);
                if (!k.d(input, this.f88556b.d(), this.f88556b.f(), iA2)) {
                    return false;
                }
                d0 d0Var2 = this.f88556b;
                d0Var2.O(d0Var2.f() + iA2);
                this.f88559e = this.f88555a.f88569j[i12 + (-1)] != 255;
            }
            if (i12 == this.f88555a.f88566g) {
                i12 = -1;
            }
            this.f88557c = i12;
        }
        return true;
    }

    public void e() {
        this.f88555a.b();
        this.f88556b.L(0);
        this.f88557c = -1;
        this.f88559e = false;
    }

    public void f() {
        if (this.f88556b.d().length == 65025) {
            return;
        }
        d0 d0Var = this.f88556b;
        d0Var.N(Arrays.copyOf(d0Var.d(), Math.max(65025, this.f88556b.f())), this.f88556b.f());
    }
}
