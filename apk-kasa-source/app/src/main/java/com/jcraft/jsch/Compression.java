package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public interface Compression {
    public static final int DEFLATER = 1;
    public static final int INFLATER = 0;

    byte[] compress(byte[] bArr, int i11, int[] iArr);

    void init(int i11, int i12);

    byte[] uncompress(byte[] bArr, int i11, int[] iArr);
}
