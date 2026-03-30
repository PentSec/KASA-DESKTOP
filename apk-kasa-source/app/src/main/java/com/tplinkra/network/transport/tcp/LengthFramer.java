package com.tplinkra.network.transport.tcp;

import com.tplinkra.common.logging.SDKLogger;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class LengthFramer implements Framer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SDKLogger f73433a = SDKLogger.w(LengthFramer.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataInputStream f73434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73435c;

    public LengthFramer(String str, InputStream inputStream) {
        this.f73434b = new DataInputStream(inputStream);
        this.f73435c = str;
    }

    @Override // com.tplinkra.network.transport.tcp.Framer
    public byte[] a() throws IOException {
        try {
            int i11 = this.f73434b.readInt();
            if (i11 <= 0 || i11 >= 65535) {
                return null;
            }
            byte[] bArr = new byte[i11];
            this.f73434b.readFully(bArr);
            return bArr;
        } catch (EOFException e11) {
            this.f73433a.d(this.f73435c, e11);
            return null;
        }
    }

    @Override // com.tplinkra.network.transport.tcp.Framer
    public void b(byte[] bArr, OutputStream outputStream) throws IOException {
        if (bArr.length > 65535) {
            throw new IOException("Message length cannot be greater than 65535");
        }
        int length = bArr.length;
        int i11 = length + 4;
        byte[] bArr2 = new byte[i11];
        bArr2[0] = (byte) ((length >> 24) & 255);
        bArr2[1] = (byte) ((length >> 16) & 255);
        bArr2[2] = (byte) ((length >> 8) & 255);
        bArr2[3] = (byte) (length & 255);
        for (int i12 = 4; i12 < i11; i12++) {
            bArr2[i12] = bArr[i12 - 4];
        }
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.write(bArr2);
        dataOutputStream.flush();
    }
}
