package k2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.util.c0;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import k2.q;

/* JADX INFO: compiled from: FlacMetadataReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: compiled from: FlacMetadataReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public q f80527a;

        public a(@Nullable q flacStreamMetadata) {
            this.f80527a = flacStreamMetadata;
        }
    }

    public static boolean a(i input) throws IOException {
        d0 d0Var = new d0(4);
        input.g(d0Var.d(), 0, 4);
        return d0Var.F() == 1716281667;
    }

    public static int b(i input) throws IOException {
        input.i();
        d0 d0Var = new d0(2);
        input.g(d0Var.d(), 0, 2);
        int iJ = d0Var.J();
        if ((iJ >> 2) == 16382) {
            input.i();
            return iJ;
        }
        input.i();
        throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
    }

    @Nullable
    public static Metadata c(i input, boolean parseData) throws IOException {
        Metadata metadataA = new t().a(input, parseData ? null : z2.b.f93528b);
        if (metadataA == null || metadataA.d() == 0) {
            return null;
        }
        return metadataA;
    }

    @Nullable
    public static Metadata d(i input, boolean parseData) throws IOException {
        input.i();
        long j11 = input.j();
        Metadata metadataC = c(input, parseData);
        input.l((int) (input.j() - j11));
        return metadataC;
    }

    public static boolean e(i input, a metadataHolder) throws IOException {
        input.i();
        c0 c0Var = new c0(new byte[4]);
        input.g(c0Var.f6584a, 0, 4);
        boolean zG = c0Var.g();
        int iH = c0Var.h(7);
        int iH2 = c0Var.h(24) + 4;
        if (iH == 0) {
            metadataHolder.f80527a = i(input);
        } else {
            q qVar = metadataHolder.f80527a;
            if (qVar == null) {
                throw new IllegalArgumentException();
            }
            if (iH == 3) {
                metadataHolder.f80527a = qVar.c(h(input, iH2));
            } else if (iH == 4) {
                metadataHolder.f80527a = qVar.d(k(input, iH2));
            } else if (iH == 6) {
                metadataHolder.f80527a = qVar.b(Collections.singletonList(f(input, iH2)));
            } else {
                input.l(iH2);
            }
        }
        return zG;
    }

    private static PictureFrame f(i input, int length) throws IOException {
        d0 d0Var = new d0(length);
        input.readFully(d0Var.d(), 0, length);
        d0Var.Q(4);
        int iN = d0Var.n();
        String strB = d0Var.B(d0Var.n(), com.google.common.base.c.f7129a);
        String strA = d0Var.A(d0Var.n());
        int iN2 = d0Var.n();
        int iN3 = d0Var.n();
        int iN4 = d0Var.n();
        int iN5 = d0Var.n();
        int iN6 = d0Var.n();
        byte[] bArr = new byte[iN6];
        d0Var.j(bArr, 0, iN6);
        return new PictureFrame(iN, strB, strA, iN2, iN3, iN4, iN5, bArr);
    }

    public static q.a g(d0 data) {
        data.Q(1);
        int iG = data.G();
        long jE = ((long) data.e()) + ((long) iG);
        int i11 = iG / 18;
        long[] jArrCopyOf = new long[i11];
        long[] jArrCopyOf2 = new long[i11];
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            long jW = data.w();
            if (jW == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i12);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i12);
                break;
            }
            jArrCopyOf[i12] = jW;
            jArrCopyOf2[i12] = data.w();
            data.Q(2);
            i12++;
        }
        data.Q((int) (jE - ((long) data.e())));
        return new q.a(jArrCopyOf, jArrCopyOf2);
    }

    private static q.a h(i input, int length) throws IOException {
        d0 d0Var = new d0(length);
        input.readFully(d0Var.d(), 0, length);
        return g(d0Var);
    }

    private static q i(i input) throws IOException {
        byte[] bArr = new byte[38];
        input.readFully(bArr, 0, 38);
        return new q(bArr, 4);
    }

    public static void j(i input) throws IOException {
        d0 d0Var = new d0(4);
        input.readFully(d0Var.d(), 0, 4);
        if (d0Var.F() != 1716281667) {
            throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
        }
    }

    private static List<String> k(i input, int length) throws IOException {
        d0 d0Var = new d0(length);
        input.readFully(d0Var.d(), 0, length);
        d0Var.Q(4);
        return Arrays.asList(a0.i(d0Var, false, false).f80475b);
    }
}
