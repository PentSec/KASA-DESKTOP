package p2;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import k2.i;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f86209a = new d0(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f86210b;

    private long a(i input) throws IOException {
        int i11 = 0;
        input.g(this.f86209a.d(), 0, 1);
        int i12 = this.f86209a.d()[0] & 255;
        if (i12 == 0) {
            return Long.MIN_VALUE;
        }
        int i13 = 128;
        int i14 = 0;
        while ((i12 & i13) == 0) {
            i13 >>= 1;
            i14++;
        }
        int i15 = i12 & (~i13);
        input.g(this.f86209a.d(), 1, i14);
        while (i11 < i14) {
            i11++;
            i15 = (this.f86209a.d()[i11] & 255) + (i15 << 8);
        }
        this.f86210b += i14 + 1;
        return i15;
    }

    public boolean b(i input) throws IOException {
        long length = input.getLength();
        long j11 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (length != -1 && length <= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            j11 = length;
        }
        int i11 = (int) j11;
        input.g(this.f86209a.d(), 0, 4);
        long jF = this.f86209a.F();
        this.f86210b = 4;
        while (jF != 440786851) {
            int i12 = this.f86210b + 1;
            this.f86210b = i12;
            if (i12 == i11) {
                return false;
            }
            input.g(this.f86209a.d(), 0, 1);
            jF = ((jF << 8) & (-256)) | ((long) (this.f86209a.d()[0] & 255));
        }
        long jA = a(input);
        long j12 = this.f86210b;
        if (jA == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j12 + jA >= length) {
            return false;
        }
        while (true) {
            int i13 = this.f86210b;
            long j13 = j12 + jA;
            if (i13 >= j13) {
                return ((long) i13) == j13;
            }
            if (a(input) == Long.MIN_VALUE) {
                return false;
            }
            long jA2 = a(input);
            if (jA2 < 0 || jA2 > 2147483647L) {
                break;
            }
            if (jA2 != 0) {
                int i14 = (int) jA2;
                input.k(i14);
                this.f86210b += i14;
            }
        }
        return false;
    }
}
