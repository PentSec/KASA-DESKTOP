package u3;

import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.e0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HevcConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final List<byte[]> f90508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f90509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f90510c;

    private e(@Nullable List<byte[]> initializationData, int nalUnitLengthFieldLength, @Nullable String codecs) {
        this.f90508a = initializationData;
        this.f90509b = nalUnitLengthFieldLength;
        this.f90510c = codecs;
    }

    public static e a(d0 data) throws ParserException {
        try {
            data.Q(21);
            int iD = data.D() & 3;
            int iD2 = data.D();
            int iE = data.e();
            int i11 = 0;
            for (int i12 = 0; i12 < iD2; i12++) {
                data.Q(1);
                int iJ = data.J();
                for (int i13 = 0; i13 < iJ; i13++) {
                    int iJ2 = data.J();
                    i11 += iJ2 + 4;
                    data.Q(iJ2);
                }
            }
            data.P(iE);
            byte[] bArr = new byte[i11];
            int i14 = 0;
            String strC = null;
            for (int i15 = 0; i15 < iD2; i15++) {
                int iD3 = data.D() & BR.liveTagVisible;
                int iJ3 = data.J();
                for (int i16 = 0; i16 < iJ3; i16++) {
                    int iJ4 = data.J();
                    byte[] bArr2 = com.google.android.exoplayer2.util.x.f6693a;
                    System.arraycopy(bArr2, 0, bArr, i14, bArr2.length);
                    int length = i14 + bArr2.length;
                    System.arraycopy(data.d(), data.e(), bArr, length, iJ4);
                    if (iD3 == 33 && i16 == 0) {
                        strC = com.google.android.exoplayer2.util.d.c(new e0(bArr, length, length + iJ4));
                    }
                    i14 = length + iJ4;
                    data.Q(iJ4);
                }
            }
            return new e(i11 == 0 ? null : Collections.singletonList(bArr), iD + 1, strC);
        } catch (ArrayIndexOutOfBoundsException e11) {
            throw ParserException.createForMalformedContainer("Error parsing HEVC config", e11);
        }
    }
}
