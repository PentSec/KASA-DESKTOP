package com.jcraft.jsch.jcraft;

import com.jcraft.jzlib.ZStream;

/* JADX INFO: loaded from: classes2.dex */
public class Compression implements com.jcraft.jsch.Compression {
    private static final int BUF_SIZE = 4096;
    private byte[] inflated_buf;
    private int type;
    private final int buffer_margin = 52;
    private byte[] tmpbuf = new byte[4096];
    private ZStream stream = new ZStream();

    @Override // com.jcraft.jsch.Compression
    public byte[] compress(byte[] bArr, int i11, int[] iArr) {
        this.stream.next_in = bArr;
        this.stream.next_in_index = i11;
        this.stream.avail_in = iArr[0] - i11;
        do {
            this.stream.next_out = this.tmpbuf;
            this.stream.next_out_index = 0;
            this.stream.avail_out = 4096;
            int iDeflate = this.stream.deflate(1);
            if (iDeflate != 0) {
                System.err.println("compress: deflate returnd " + iDeflate);
            } else {
                int i12 = 4096 - this.stream.avail_out;
                int i13 = i11 + i12;
                int i14 = i13 + 52;
                if (bArr.length < i14) {
                    byte[] bArr2 = new byte[i14 * 2];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    bArr = bArr2;
                }
                System.arraycopy(this.tmpbuf, 0, bArr, i11, i12);
                i11 = i13;
            }
        } while (this.stream.avail_out == 0);
        iArr[0] = i11;
        return bArr;
    }

    @Override // com.jcraft.jsch.Compression
    public void init(int i11, int i12) {
        if (i11 == 1) {
            this.stream.deflateInit(i12);
            this.type = 1;
        } else if (i11 == 0) {
            this.stream.inflateInit();
            this.inflated_buf = new byte[4096];
            this.type = 0;
        }
    }

    @Override // com.jcraft.jsch.Compression
    public byte[] uncompress(byte[] bArr, int i11, int[] iArr) {
        this.stream.next_in = bArr;
        this.stream.next_in_index = i11;
        this.stream.avail_in = iArr[0];
        int i12 = 0;
        while (true) {
            this.stream.next_out = this.tmpbuf;
            this.stream.next_out_index = 0;
            this.stream.avail_out = 4096;
            int iInflate = this.stream.inflate(1);
            if (iInflate == -5) {
                if (i12 > bArr.length - i11) {
                    byte[] bArr2 = new byte[i12 + i11];
                    System.arraycopy(bArr, 0, bArr2, 0, i11);
                    System.arraycopy(this.inflated_buf, 0, bArr2, i11, i12);
                    bArr = bArr2;
                } else {
                    System.arraycopy(this.inflated_buf, 0, bArr, i11, i12);
                }
                iArr[0] = i12;
                return bArr;
            }
            if (iInflate != 0) {
                System.err.println("uncompress: inflate returnd " + iInflate);
                return null;
            }
            int i13 = i12 + 4096;
            if (this.inflated_buf.length < i13 - this.stream.avail_out) {
                int length = this.inflated_buf.length * 2;
                if (length < i13 - this.stream.avail_out) {
                    length = i13 - this.stream.avail_out;
                }
                byte[] bArr3 = new byte[length];
                System.arraycopy(this.inflated_buf, 0, bArr3, 0, i12);
                this.inflated_buf = bArr3;
            }
            System.arraycopy(this.tmpbuf, 0, this.inflated_buf, i12, 4096 - this.stream.avail_out);
            i12 += 4096 - this.stream.avail_out;
            iArr[0] = i12;
        }
    }
}
