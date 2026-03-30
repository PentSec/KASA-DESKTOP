package com.tplink.iot.Utils.hls.extension;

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
import s3.r;

/* JADX INFO: compiled from: Aes128CbcDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
class a implements com.google.android.exoplayer2.upstream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f23268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f23269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f23270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private CipherInputStream f23271d;

    public a(com.google.android.exoplayer2.upstream.a aVar, byte[] bArr, byte[] bArr2) {
        this.f23268a = aVar;
        this.f23269b = bArr;
        this.f23270c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public final long a(com.google.android.exoplayer2.upstream.b bVar) throws IOException {
        try {
            Cipher cipherN = n();
            try {
                cipherN.init(2, new SecretKeySpec(this.f23269b, "AES"), new IvParameterSpec(this.f23270c));
                s3.i iVar = new s3.i(this.f23268a, bVar);
                this.f23271d = new CipherInputStream(iVar, cipherN);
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
        return this.f23268a.b();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws IOException {
        if (this.f23271d != null) {
            this.f23271d = null;
            this.f23268a.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public final void f(r rVar) {
        com.google.android.exoplayer2.util.a.e(rVar);
        this.f23268a.f(rVar);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public final Uri getUri() {
        return this.f23268a.getUri();
    }

    protected Cipher n() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // s3.f
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        com.google.android.exoplayer2.util.a.e(this.f23271d);
        int i13 = this.f23271d.read(bArr, i11, i12);
        if (i13 < 0) {
            return -1;
        }
        return i13;
    }
}
