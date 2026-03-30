package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class MultiByteArrayInputStream extends InputStream {
    private byte[] bytesA;
    private byte[] bytesB;
    private int lengthA;
    private int lengthB;
    private int offsetA;
    private int offsetB;
    private int pos = 0;

    public MultiByteArrayInputStream(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, int i14) {
        this.bytesA = (byte[]) bArr.clone();
        this.bytesB = (byte[]) bArr2.clone();
        this.offsetA = i11;
        this.offsetB = i13;
        this.lengthA = i12;
        this.lengthB = i14;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i11;
        int i12 = this.pos;
        int i13 = this.lengthA;
        if (i12 < i13) {
            i11 = this.bytesA[this.offsetA + i12];
        } else {
            if (i12 >= this.lengthB + i13) {
                return -1;
            }
            i11 = this.bytesB[(this.offsetB + i12) - i13];
        }
        if (i11 < 0) {
            i11 += 256;
        }
        this.pos = i12 + 1;
        return i11;
    }
}
