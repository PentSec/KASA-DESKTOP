package k2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackOutput.java */
/* JADX INFO: loaded from: classes.dex */
public interface y {

    /* JADX INFO: compiled from: TrackOutput.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f80561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f80562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f80563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f80564d;

        public a(int cryptoMode, byte[] encryptionKey, int encryptedBlocks, int clearBlocks) {
            this.f80561a = cryptoMode;
            this.f80562b = encryptionKey;
            this.f80563c = encryptedBlocks;
            this.f80564d = clearBlocks;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f80561a == aVar.f80561a && this.f80563c == aVar.f80563c && this.f80564d == aVar.f80564d && Arrays.equals(this.f80562b, aVar.f80562b);
        }

        public int hashCode() {
            return (((((this.f80561a * 31) + Arrays.hashCode(this.f80562b)) * 31) + this.f80563c) * 31) + this.f80564d;
        }
    }

    void a(long timeUs, int flags, int size, int offset, @Nullable a cryptoData);

    default void b(d0 data, int length) {
        f(data, length, 0);
    }

    int c(s3.f input, int length, boolean allowEndOfInput, int sampleDataPart) throws IOException;

    void d(Format format);

    default int e(s3.f input, int length, boolean allowEndOfInput) throws IOException {
        return c(input, length, allowEndOfInput, 0);
    }

    void f(d0 data, int length, int sampleDataPart);
}
