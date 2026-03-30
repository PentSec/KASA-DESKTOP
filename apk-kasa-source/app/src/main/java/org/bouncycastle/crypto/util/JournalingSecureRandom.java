package org.bouncycastle.crypto.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public class JournalingSecureRandom extends SecureRandom {
    private static byte[] EMPTY_TRANSCRIPT = new byte[0];
    private final SecureRandom base;
    private int index;
    private b tOut;
    private final byte[] transcript;

    private class b extends ByteArrayOutputStream {
        private b() {
        }

        public void clear() {
            org.bouncycastle.util.a.u(((ByteArrayOutputStream) this).buf, (byte) 0);
        }
    }

    public JournalingSecureRandom(SecureRandom secureRandom) {
        this.tOut = new b();
        this.index = 0;
        this.base = secureRandom;
        this.transcript = EMPTY_TRANSCRIPT;
    }

    public void clear() {
        org.bouncycastle.util.a.u(this.transcript, (byte) 0);
        this.tOut.clear();
    }

    public byte[] getTranscript() {
        return this.tOut.toByteArray();
    }

    @Override // java.security.SecureRandom, java.util.Random
    public final void nextBytes(byte[] bArr) {
        if (this.index >= this.transcript.length) {
            this.base.nextBytes(bArr);
        } else {
            int i11 = 0;
            while (i11 != bArr.length) {
                int i12 = this.index;
                byte[] bArr2 = this.transcript;
                if (i12 >= bArr2.length) {
                    break;
                }
                this.index = i12 + 1;
                bArr[i11] = bArr2[i12];
                i11++;
            }
            if (i11 != bArr.length) {
                int length = bArr.length - i11;
                byte[] bArr3 = new byte[length];
                this.base.nextBytes(bArr3);
                System.arraycopy(bArr3, 0, bArr, i11, length);
            }
        }
        try {
            this.tOut.write(bArr);
        } catch (IOException e11) {
            throw new IllegalStateException("unable to record transcript: " + e11.getMessage());
        }
    }

    public JournalingSecureRandom(byte[] bArr, SecureRandom secureRandom) {
        this.tOut = new b();
        this.index = 0;
        this.base = secureRandom;
        this.transcript = org.bouncycastle.util.a.g(bArr);
    }
}
