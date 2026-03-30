package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class CountingInputStream extends InputStream {
    private int counter = 0;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private InputStream f85496in;

    public CountingInputStream(InputStream inputStream) {
        this.f85496in = inputStream;
    }

    public int getCounter() {
        return this.counter;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i11 = this.f85496in.read();
        if (i11 != -1) {
            this.counter++;
        }
        return i11;
    }

    public void resetCounter() {
        this.counter = 0;
    }
}
