package com.tplinkra.camera.network;

/* JADX INFO: loaded from: classes7.dex */
public interface TPStreamingClient {
    MediaStreamResponse a(byte[] bArr);

    MediaStreamResponse b();

    void close();

    MediaStreamResponse connect();

    MediaStreamResponse getData();

    TPStreamingContext getStreamingContext();
}
