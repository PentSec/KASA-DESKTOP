package k2;

import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;

/* JADX INFO: compiled from: FlacFrameReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: compiled from: FlacFrameReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f80526a;
    }

    private static boolean a(d0 data, q flacStreamMetadata, int blockSizeKey) {
        int iJ = j(data, blockSizeKey);
        return iJ != -1 && iJ <= flacStreamMetadata.f80531b;
    }

    private static boolean b(d0 data, int frameStartPosition) {
        return data.D() == s0.u(data.d(), frameStartPosition, data.e() - 1, 0);
    }

    private static boolean c(d0 data, q flacStreamMetadata, boolean isBlockSizeVariable, a sampleNumberHolder) {
        try {
            long jK = data.K();
            if (!isBlockSizeVariable) {
                jK *= (long) flacStreamMetadata.f80531b;
            }
            sampleNumberHolder.f80526a = jK;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(d0 data, q flacStreamMetadata, int frameStartMarker, a sampleNumberHolder) {
        int iE = data.e();
        long jF = data.F();
        long j11 = jF >>> 16;
        if (j11 != frameStartMarker) {
            return false;
        }
        return g((int) ((jF >> 4) & 15), flacStreamMetadata) && f((int) ((jF >> 1) & 7), flacStreamMetadata) && !(((jF & 1) > 1L ? 1 : ((jF & 1) == 1L ? 0 : -1)) == 0) && c(data, flacStreamMetadata, ((j11 & 1) > 1L ? 1 : ((j11 & 1) == 1L ? 0 : -1)) == 0, sampleNumberHolder) && a(data, flacStreamMetadata, (int) ((jF >> 12) & 15)) && e(data, flacStreamMetadata, (int) ((jF >> 8) & 15)) && b(data, iE);
    }

    private static boolean e(d0 data, q flacStreamMetadata, int sampleRateKey) {
        int i11 = flacStreamMetadata.f80534e;
        if (sampleRateKey == 0) {
            return true;
        }
        if (sampleRateKey <= 11) {
            return sampleRateKey == flacStreamMetadata.f80535f;
        }
        if (sampleRateKey == 12) {
            return data.D() * 1000 == i11;
        }
        if (sampleRateKey > 14) {
            return false;
        }
        int iJ = data.J();
        if (sampleRateKey == 14) {
            iJ *= 10;
        }
        return iJ == i11;
    }

    private static boolean f(int bitsPerSampleKey, q flacStreamMetadata) {
        return bitsPerSampleKey == 0 || bitsPerSampleKey == flacStreamMetadata.f80538i;
    }

    private static boolean g(int channelAssignmentKey, q flacStreamMetadata) {
        return channelAssignmentKey <= 7 ? channelAssignmentKey == flacStreamMetadata.f80536g - 1 : channelAssignmentKey <= 10 && flacStreamMetadata.f80536g == 2;
    }

    public static boolean h(i input, q flacStreamMetadata, int frameStartMarker, a sampleNumberHolder) throws IOException {
        long j11 = input.j();
        byte[] bArr = new byte[2];
        input.g(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != frameStartMarker) {
            input.i();
            input.k((int) (j11 - input.getPosition()));
            return false;
        }
        d0 d0Var = new d0(16);
        System.arraycopy(bArr, 0, d0Var.d(), 0, 2);
        d0Var.O(k.c(input, d0Var.d(), 2, 14));
        input.i();
        input.k((int) (j11 - input.getPosition()));
        return d(d0Var, flacStreamMetadata, frameStartMarker, sampleNumberHolder);
    }

    public static long i(i input, q flacStreamMetadata) throws IOException {
        input.i();
        input.k(1);
        byte[] bArr = new byte[1];
        input.g(bArr, 0, 1);
        boolean z11 = (bArr[0] & 1) == 1;
        input.k(2);
        int i11 = z11 ? 7 : 6;
        d0 d0Var = new d0(i11);
        d0Var.O(k.c(input, d0Var.d(), 0, i11));
        input.i();
        a aVar = new a();
        if (c(d0Var, flacStreamMetadata, z11, aVar)) {
            return aVar.f80526a;
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static int j(d0 data, int blockSizeKey) {
        switch (blockSizeKey) {
            case 1:
                return BR.speedTagValue;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (blockSizeKey - 2);
            case 6:
                return data.D() + 1;
            case 7:
                return data.J() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (blockSizeKey - 8);
            default:
                return -1;
        }
    }
}
