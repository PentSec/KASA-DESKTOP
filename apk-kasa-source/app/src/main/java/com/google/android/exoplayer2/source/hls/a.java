package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Aes128DataSource.java */
/* JADX INFO: loaded from: classes.dex */
class a implements com.google.android.exoplayer2.upstream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f5392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f5394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private CipherInputStream f5395d;

    public a(com.google.android.exoplayer2.upstream.a upstream, byte[] encryptionKey, byte[] encryptionIv) {
        this.f5392a = upstream;
        this.f5393b = encryptionKey;
        this.f5394c = encryptionIv;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public final long a(com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        try {
            Cipher cipherN = n();
            try {
                cipherN.init(2, new SecretKeySpec(this.f5393b, "AES"), new IvParameterSpec(this.f5394c));
                s3.i iVar = new s3.i(this.f5392a, dataSpec);
                this.f5395d = new CipherInputStream(iVar, cipherN);
                iVar.b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e11) {
                throw new RuntimeException(e11);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e12) {
            throw new RuntimeException(e12);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public final Map<String, List<String>> b() {
        return this.f5392a.b();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws IOException {
        if (this.f5395d != null) {
            this.f5395d = null;
            this.f5392a.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public final void f(s3.r transferListener) {
        com.google.android.exoplayer2.util.a.e(transferListener);
        this.f5392a.f(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public final Uri getUri() {
        return this.f5392a.getUri();
    }

    protected Cipher n() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // s3.f
    public final int read(byte[] buffer, int offset, int length) throws IOException {
        com.google.android.exoplayer2.util.a.e(this.f5395d);
        int i11 = this.f5395d.read(buffer, offset, length);
        if (i11 < 0) {
            return -1;
        }
        return i11;
    }
}
