package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfy {
    int zzsu;
    int zzsv;
    private int zzsw;
    zzgd zzsx;
    private boolean zzsy;

    private zzfy() {
        this.zzsv = 100;
        this.zzsw = Integer.MAX_VALUE;
        this.zzsy = false;
    }

    static zzfy zza(byte[] bArr, int i11, int i12, boolean z11) {
        zzga zzgaVar = new zzga(bArr, 0, i12, false);
        try {
            zzgaVar.zzat(i12);
            return zzgaVar;
        } catch (zzhh e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public static int zzav(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    public static long zzr(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    public abstract double readDouble() throws IOException;

    public abstract float readFloat() throws IOException;

    public abstract String readString() throws IOException;

    public abstract void zzar(int i11) throws zzhh;

    public abstract boolean zzas(int i11) throws IOException;

    public abstract int zzat(int i11) throws zzhh;

    public abstract void zzau(int i11);

    public abstract boolean zzdu() throws IOException;

    public abstract long zzdx() throws IOException;

    public abstract long zzdy() throws IOException;

    public abstract int zzdz() throws IOException;

    public abstract long zzea() throws IOException;

    public abstract int zzeb() throws IOException;

    public abstract boolean zzec() throws IOException;

    public abstract String zzed() throws IOException;

    public abstract zzfm zzee() throws IOException;

    public abstract int zzef() throws IOException;

    public abstract int zzeg() throws IOException;

    public abstract int zzeh() throws IOException;

    public abstract long zzei() throws IOException;

    public abstract int zzej() throws IOException;

    public abstract long zzek() throws IOException;

    public abstract int zzey() throws IOException;

    abstract long zzez() throws IOException;

    public abstract int zzfa();
}
