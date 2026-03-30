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

/* JADX INFO: compiled from: Aes128CtrDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
class b implements com.google.android.exoplayer2.upstream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f23272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f23273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f23274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private CipherInputStream f23275d;

    public b(com.google.android.exoplayer2.upstream.a aVar, byte[] bArr, byte[] bArr2) {
        this.f23272a = aVar;
        this.f23273b = bArr;
        this.f23274c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public final long a(com.google.android.exoplayer2.upstream.b bVar) throws IOException {
        try {
            Cipher cipherN = n();
            try {
                cipherN.init(2, new SecretKeySpec(this.f23273b, "AES"), new IvParameterSpec(this.f23274c));
                s3.i iVar = new s3.i(this.f23272a, bVar);
                this.f23275d = new CipherInputStream(iVar, cipherN);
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
        return this.f23272a.b();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws IOException {
        if (this.f23275d != null) {
            this.f23275d = null;
            this.f23272a.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public final void f(r rVar) {
        com.google.android.exoplayer2.util.a.e(rVar);
        this.f23272a.f(rVar);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public final Uri getUri() {
        return this.f23272a.getUri();
    }

    protected Cipher n() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CTR/NoPadding");
    }

    @Override // s3.f
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        com.google.android.exoplayer2.util.a.e(this.f23275d);
        int i13 = this.f23275d.read(bArr, i11, i12);
        if (i13 < 0) {
            return -1;
        }
        return i13;
    }
}
