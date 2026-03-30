package s3;

import java.io.IOException;

/* JADX INFO: compiled from: DataSink.java */
/* JADX INFO: loaded from: classes.dex */
public interface h {
    void a(com.google.android.exoplayer2.upstream.b dataSpec) throws IOException;

    void close() throws IOException;

    void write(byte[] buffer, int offset, int length) throws IOException;
}
