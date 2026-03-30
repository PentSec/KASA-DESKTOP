package n4;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: DataSource.java */
/* JADX INFO: loaded from: classes2.dex */
public interface a extends Closeable {
    long position() throws IOException;

    void position(long j11) throws IOException;

    int read(ByteBuffer byteBuffer) throws IOException;
}
