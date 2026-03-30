package u2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import k2.i;

/* JADX INFO: compiled from: WavHeaderReader.java */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: compiled from: WavHeaderReader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f90444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f90445b;

        private a(int id2, long size) {
            this.f90444a = id2;
            this.f90445b = size;
        }

        public static a a(i input, d0 scratch) throws IOException {
            input.g(scratch.d(), 0, 8);
            scratch.P(0);
            return new a(scratch.n(), scratch.t());
        }
    }

    @Nullable
    public static c a(i input) throws IOException {
        byte[] bArr;
        com.google.android.exoplayer2.util.a.e(input);
        d0 d0Var = new d0(16);
        if (a.a(input, d0Var).f90444a != 1380533830) {
            return null;
        }
        input.g(d0Var.d(), 0, 4);
        d0Var.P(0);
        int iN = d0Var.n();
        if (iN != 1463899717) {
            StringBuilder sb2 = new StringBuilder(36);
            sb2.append("Unsupported RIFF format: ");
            sb2.append(iN);
            s.c("WavHeaderReader", sb2.toString());
            return null;
        }
        a aVarA = a.a(input, d0Var);
        while (aVarA.f90444a != 1718449184) {
            input.k((int) aVarA.f90445b);
            aVarA = a.a(input, d0Var);
        }
        com.google.android.exoplayer2.util.a.g(aVarA.f90445b >= 16);
        input.g(d0Var.d(), 0, 16);
        d0Var.P(0);
        int iV = d0Var.v();
        int iV2 = d0Var.v();
        int iU = d0Var.u();
        int iU2 = d0Var.u();
        int iV3 = d0Var.v();
        int iV4 = d0Var.v();
        int i11 = ((int) aVarA.f90445b) - 16;
        if (i11 > 0) {
            byte[] bArr2 = new byte[i11];
            input.g(bArr2, 0, i11);
            bArr = bArr2;
        } else {
            bArr = s0.f6674f;
        }
        return new c(iV, iV2, iU, iU2, iV3, iV4, bArr);
    }

    public static Pair<Long, Long> b(i input) throws IOException {
        com.google.android.exoplayer2.util.a.e(input);
        input.i();
        d0 d0Var = new d0(8);
        a aVarA = a.a(input, d0Var);
        while (true) {
            int i11 = aVarA.f90444a;
            if (i11 == 1684108385) {
                input.l(8);
                long position = input.getPosition();
                long j11 = aVarA.f90445b + position;
                long length = input.getLength();
                if (length != -1 && j11 > length) {
                    StringBuilder sb2 = new StringBuilder(69);
                    sb2.append("Data exceeds input length: ");
                    sb2.append(j11);
                    sb2.append(", ");
                    sb2.append(length);
                    s.h("WavHeaderReader", sb2.toString());
                    j11 = length;
                }
                return Pair.create(Long.valueOf(position), Long.valueOf(j11));
            }
            if (i11 != 1380533830 && i11 != 1718449184) {
                StringBuilder sb3 = new StringBuilder(39);
                sb3.append("Ignoring unknown WAV chunk: ");
                sb3.append(i11);
                s.h("WavHeaderReader", sb3.toString());
            }
            long j12 = aVarA.f90445b + 8;
            int i12 = aVarA.f90444a;
            if (i12 == 1380533830) {
                j12 = 12;
            }
            if (j12 > 2147483647L) {
                StringBuilder sb4 = new StringBuilder(51);
                sb4.append("Chunk is too large (~2GB+) to skip; id: ");
                sb4.append(i12);
                throw ParserException.createForUnsupportedContainerFeature(sb4.toString());
            }
            input.l((int) j12);
            aVarA = a.a(input, d0Var);
        }
    }
}
