package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public interface GSSContext {
    void create(String str, String str2) throws JSchException;

    void dispose();

    byte[] getMIC(byte[] bArr, int i11, int i12);

    byte[] init(byte[] bArr, int i11, int i12) throws JSchException;

    boolean isEstablished();
}
