package k2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.d0;
import java.io.EOFException;
import java.io.IOException;
import z2.b;

/* JADX INFO: compiled from: Id3Peeker.java */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f80548a = new d0(10);

    @Nullable
    public Metadata a(i input, @Nullable b.a id3FramePredicate) throws IOException {
        Metadata metadataE = null;
        int i11 = 0;
        while (true) {
            try {
                input.g(this.f80548a.d(), 0, 10);
                this.f80548a.P(0);
                if (this.f80548a.G() != 4801587) {
                    break;
                }
                this.f80548a.Q(3);
                int iC = this.f80548a.C();
                int i12 = iC + 10;
                if (metadataE == null) {
                    byte[] bArr = new byte[i12];
                    System.arraycopy(this.f80548a.d(), 0, bArr, 0, 10);
                    input.g(bArr, 10, iC);
                    metadataE = new z2.b(id3FramePredicate).e(bArr, i12);
                } else {
                    input.k(iC);
                }
                i11 += i12;
            } catch (EOFException unused) {
            }
        }
        input.i();
        input.k(i11);
        return metadataE;
    }
}
