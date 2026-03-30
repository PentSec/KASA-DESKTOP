package io.netty.handler.codec.http2;

/* JADX INFO: loaded from: classes7.dex */
public interface StreamByteDistributor {

    public interface StreamState {
        boolean hasFrame();

        long pendingBytes();

        Http2Stream stream();

        int windowSize();
    }

    public interface Writer {
        void write(Http2Stream http2Stream, int i11);
    }

    boolean distribute(int i11, Writer writer) throws Http2Exception;

    void updateDependencyTree(int i11, int i12, short s11, boolean z11);

    void updateStreamableBytes(StreamState streamState);
}
