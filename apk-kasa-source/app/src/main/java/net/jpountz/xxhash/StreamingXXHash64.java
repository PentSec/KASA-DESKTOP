package net.jpountz.xxhash;

import java.io.Closeable;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes8.dex */
public abstract class StreamingXXHash64 implements Closeable {
    final long seed;

    interface Factory {
        StreamingXXHash64 newStreamingHash(long j11);
    }

    StreamingXXHash64(long j11) {
        this.seed = j11;
    }

    public final Checksum asChecksum() {
        return new Checksum() { // from class: net.jpountz.xxhash.StreamingXXHash64.1
            @Override // java.util.zip.Checksum
            public long getValue() {
                return StreamingXXHash64.this.getValue();
            }

            @Override // java.util.zip.Checksum
            public void reset() {
                StreamingXXHash64.this.reset();
            }

            public String toString() {
                return StreamingXXHash64.this.toString();
            }

            @Override // java.util.zip.Checksum
            public void update(int i11) {
                StreamingXXHash64.this.update(new byte[]{(byte) i11}, 0, 1);
            }

            @Override // java.util.zip.Checksum
            public void update(byte[] bArr, int i11, int i12) {
                StreamingXXHash64.this.update(bArr, i11, i12);
            }
        };
    }

    public abstract long getValue();

    public abstract void reset();

    public String toString() {
        return getClass().getSimpleName() + "(seed=" + this.seed + ")";
    }

    public abstract void update(byte[] bArr, int i11, int i12);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
