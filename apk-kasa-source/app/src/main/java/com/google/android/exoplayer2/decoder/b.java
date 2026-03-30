package com.google.android.exoplayer2.decoder;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: CryptoInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public byte[] f4389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public byte[] f4390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public int[] f4392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public int[] f4393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f4397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private final C0075b f4398j;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.decoder.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CryptoInfo.java */
    @RequiresApi(24)
    private static final class C0075b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f4399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f4400b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int encryptedBlocks, int clearBlocks) {
            this.f4400b.set(encryptedBlocks, clearBlocks);
            this.f4399a.setPattern(this.f4400b);
        }

        private C0075b(MediaCodec.CryptoInfo frameworkCryptoInfo) {
            this.f4399a = frameworkCryptoInfo;
            this.f4400b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    public b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f4397i = cryptoInfo;
        this.f4398j = s0.f6669a >= 24 ? new C0075b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo a() {
        return this.f4397i;
    }

    public void b(int count) {
        if (count == 0) {
            return;
        }
        if (this.f4392d == null) {
            int[] iArr = new int[1];
            this.f4392d = iArr;
            this.f4397i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f4392d;
        iArr2[0] = iArr2[0] + count;
    }

    public void c(int numSubSamples, int[] numBytesOfClearData, int[] numBytesOfEncryptedData, byte[] key, byte[] iv2, int mode, int encryptedBlocks, int clearBlocks) {
        this.f4394f = numSubSamples;
        this.f4392d = numBytesOfClearData;
        this.f4393e = numBytesOfEncryptedData;
        this.f4390b = key;
        this.f4389a = iv2;
        this.f4391c = mode;
        this.f4395g = encryptedBlocks;
        this.f4396h = clearBlocks;
        MediaCodec.CryptoInfo cryptoInfo = this.f4397i;
        cryptoInfo.numSubSamples = numSubSamples;
        cryptoInfo.numBytesOfClearData = numBytesOfClearData;
        cryptoInfo.numBytesOfEncryptedData = numBytesOfEncryptedData;
        cryptoInfo.key = key;
        cryptoInfo.iv = iv2;
        cryptoInfo.mode = mode;
        if (s0.f6669a >= 24) {
            ((C0075b) com.google.android.exoplayer2.util.a.e(this.f4398j)).b(encryptedBlocks, clearBlocks);
        }
    }
}
