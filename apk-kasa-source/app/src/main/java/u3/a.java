package u3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AvcConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f90465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f90466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f90467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f90468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f90469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f90470f;

    private a(List<byte[]> initializationData, int nalUnitLengthFieldLength, int width, int height, float pixelWidthAspectRatio, @Nullable String codecs) {
        this.f90465a = initializationData;
        this.f90466b = nalUnitLengthFieldLength;
        this.f90467c = width;
        this.f90468d = height;
        this.f90469e = pixelWidthAspectRatio;
        this.f90470f = codecs;
    }

    private static byte[] a(d0 data) {
        int iJ = data.J();
        int iE = data.e();
        data.Q(iJ);
        return com.google.android.exoplayer2.util.d.d(data.d(), iE, iJ);
    }

    public static a b(d0 data) throws ParserException {
        int i11;
        int i12;
        float f11;
        String strA;
        try {
            data.Q(4);
            int iD = (data.D() & 3) + 1;
            if (iD == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iD2 = data.D() & 31;
            for (int i13 = 0; i13 < iD2; i13++) {
                arrayList.add(a(data));
            }
            int iD3 = data.D();
            for (int i14 = 0; i14 < iD3; i14++) {
                arrayList.add(a(data));
            }
            if (iD2 > 0) {
                x.b bVarI = com.google.android.exoplayer2.util.x.i((byte[]) arrayList.get(0), iD, ((byte[]) arrayList.get(0)).length);
                int i15 = bVarI.f6704e;
                int i16 = bVarI.f6705f;
                float f12 = bVarI.f6706g;
                strA = com.google.android.exoplayer2.util.d.a(bVarI.f6700a, bVarI.f6701b, bVarI.f6702c);
                i11 = i15;
                i12 = i16;
                f11 = f12;
            } else {
                i11 = -1;
                i12 = -1;
                f11 = 1.0f;
                strA = null;
            }
            return new a(arrayList, iD, i11, i12, f11, strA);
        } catch (ArrayIndexOutOfBoundsException e11) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e11);
        }
    }
}
