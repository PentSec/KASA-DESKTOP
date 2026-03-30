package k2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.d0;
import java.io.EOFException;
import java.io.IOException;
import k2.y;

/* JADX INFO: compiled from: DummyTrackOutput.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f80523a = new byte[4096];

    @Override // k2.y
    public int c(s3.f input, int length, boolean allowEndOfInput, int sampleDataPart) throws IOException {
        int i11 = input.read(this.f80523a, 0, Math.min(this.f80523a.length, length));
        if (i11 != -1) {
            return i11;
        }
        if (allowEndOfInput) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // k2.y
    public void f(d0 data, int length, int sampleDataPart) {
        data.Q(length);
    }

    @Override // k2.y
    public void d(Format format) {
    }

    @Override // k2.y
    public void a(long timeUs, int flags, int size, int offset, @Nullable y.a cryptoData) {
    }
}
