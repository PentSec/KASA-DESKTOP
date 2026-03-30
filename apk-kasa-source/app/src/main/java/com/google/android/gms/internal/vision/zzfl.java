package com.google.android.gms.internal.vision;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfl extends zzfj {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private int tag;
    private final boolean zzsj;
    private final int zzsk;
    private int zzsl;

    public zzfl(ByteBuffer byteBuffer, boolean z11) {
        super(null);
        this.zzsj = true;
        this.buffer = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        this.pos = iArrayOffset;
        this.zzsk = iArrayOffset;
        this.limit = byteBuffer.arrayOffset() + byteBuffer.limit();
    }

    private final byte readByte() throws IOException {
        int i11 = this.pos;
        if (i11 == this.limit) {
            throw zzhh.zzgn();
        }
        byte[] bArr = this.buffer;
        this.pos = i11 + 1;
        return bArr[i11];
    }

    private final void zzai(int i11) throws IOException {
        zzaj(i11);
        this.pos += i11;
    }

    private final void zzaj(int i11) throws IOException {
        if (i11 < 0 || i11 > this.limit - this.pos) {
            throw zzhh.zzgn();
        }
    }

    private final void zzak(int i11) throws IOException {
        if ((this.tag & 7) != i11) {
            throw zzhh.zzgs();
        }
    }

    private final void zzal(int i11) throws IOException {
        zzaj(i11);
        if ((i11 & 7) != 0) {
            throw zzhh.zzgt();
        }
    }

    private final void zzam(int i11) throws IOException {
        zzaj(i11);
        if ((i11 & 3) != 0) {
            throw zzhh.zzgt();
        }
    }

    private final void zzan(int i11) throws IOException {
        if (this.pos != i11) {
            throw zzhh.zzgn();
        }
    }

    private final <T> T zzb(zziw<T> zziwVar, zzgi zzgiVar) throws IOException {
        int iZzel = zzel();
        zzaj(iZzel);
        int i11 = this.limit;
        int i12 = this.pos + iZzel;
        this.limit = i12;
        try {
            T tNewInstance = zziwVar.newInstance();
            zziwVar.zza(tNewInstance, this, zzgiVar);
            zziwVar.zzh(tNewInstance);
            if (this.pos == i12) {
                return tNewInstance;
            }
            throw zzhh.zzgt();
        } finally {
            this.limit = i11;
        }
    }

    private final <T> T zzd(zziw<T> zziwVar, zzgi zzgiVar) throws IOException {
        int i11 = this.zzsl;
        this.zzsl = ((this.tag >>> 3) << 3) | 4;
        try {
            T tNewInstance = zziwVar.newInstance();
            zziwVar.zza(tNewInstance, this, zzgiVar);
            zziwVar.zzh(tNewInstance);
            if (this.tag == this.zzsl) {
                return tNewInstance;
            }
            throw zzhh.zzgt();
        } finally {
            this.zzsl = i11;
        }
    }

    private final boolean zzdu() {
        return this.pos == this.limit;
    }

    private final int zzel() throws IOException {
        int i11;
        int i12 = this.pos;
        int i13 = this.limit;
        if (i13 == i12) {
            throw zzhh.zzgn();
        }
        byte[] bArr = this.buffer;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            this.pos = i14;
            return b11;
        }
        if (i13 - i14 < 9) {
            return (int) zzen();
        }
        int i15 = i14 + 1;
        int i16 = b11 ^ (bArr[i14] << 7);
        if (i16 < 0) {
            i11 = i16 ^ (-128);
        } else {
            int i17 = i15 + 1;
            int i18 = i16 ^ (bArr[i15] << 14);
            if (i18 >= 0) {
                i11 = i18 ^ 16256;
            } else {
                i15 = i17 + 1;
                int i19 = i18 ^ (bArr[i17] << BinaryMemcacheOpcodes.INCREMENTQ);
                if (i19 < 0) {
                    i11 = i19 ^ (-2080896);
                } else {
                    i17 = i15 + 1;
                    byte b12 = bArr[i15];
                    i11 = (i19 ^ (b12 << BinaryMemcacheOpcodes.TOUCH)) ^ 266354560;
                    if (b12 < 0) {
                        i15 = i17 + 1;
                        if (bArr[i17] < 0) {
                            i17 = i15 + 1;
                            if (bArr[i15] < 0) {
                                i15 = i17 + 1;
                                if (bArr[i17] < 0) {
                                    i17 = i15 + 1;
                                    if (bArr[i15] < 0) {
                                        i15 = i17 + 1;
                                        if (bArr[i17] < 0) {
                                            throw zzhh.zzgp();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i15 = i17;
        }
        this.pos = i15;
        return i11;
    }

    private final long zzem() throws IOException {
        long j11;
        long j12;
        long j13;
        int i11;
        int i12 = this.pos;
        int i13 = this.limit;
        if (i13 == i12) {
            throw zzhh.zzgn();
        }
        byte[] bArr = this.buffer;
        int i14 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            this.pos = i14;
            return b11;
        }
        if (i13 - i14 < 9) {
            return zzen();
        }
        int i15 = i14 + 1;
        int i16 = b11 ^ (bArr[i14] << 7);
        if (i16 >= 0) {
            int i17 = i15 + 1;
            int i18 = i16 ^ (bArr[i15] << 14);
            if (i18 >= 0) {
                i15 = i17;
                j11 = i18 ^ 16256;
            } else {
                i15 = i17 + 1;
                int i19 = i18 ^ (bArr[i17] << BinaryMemcacheOpcodes.INCREMENTQ);
                if (i19 < 0) {
                    i11 = i19 ^ (-2080896);
                } else {
                    long j14 = i19;
                    int i21 = i15 + 1;
                    long j15 = j14 ^ (((long) bArr[i15]) << 28);
                    if (j15 >= 0) {
                        j13 = 266354560;
                    } else {
                        i15 = i21 + 1;
                        long j16 = j15 ^ (((long) bArr[i21]) << 35);
                        if (j16 < 0) {
                            j12 = -34093383808L;
                        } else {
                            i21 = i15 + 1;
                            j15 = j16 ^ (((long) bArr[i15]) << 42);
                            if (j15 >= 0) {
                                j13 = 4363953127296L;
                            } else {
                                i15 = i21 + 1;
                                j16 = j15 ^ (((long) bArr[i21]) << 49);
                                if (j16 < 0) {
                                    j12 = -558586000294016L;
                                } else {
                                    int i22 = i15 + 1;
                                    long j17 = (j16 ^ (((long) bArr[i15]) << 56)) ^ 71499008037633920L;
                                    if (j17 < 0) {
                                        i15 = i22 + 1;
                                        if (bArr[i22] < 0) {
                                            throw zzhh.zzgp();
                                        }
                                    } else {
                                        i15 = i22;
                                    }
                                    j11 = j17;
                                }
                            }
                        }
                        j11 = j16 ^ j12;
                    }
                    j11 = j15 ^ j13;
                    i15 = i21;
                }
            }
            this.pos = i15;
            return j11;
        }
        i11 = i16 ^ (-128);
        j11 = i11;
        this.pos = i15;
        return j11;
    }

    private final long zzen() throws IOException {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            byte b11 = readByte();
            j11 |= ((long) (b11 & 127)) << i11;
            if ((b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
                return j11;
            }
        }
        throw zzhh.zzgp();
    }

    private final int zzeo() throws IOException {
        zzaj(4);
        return zzeq();
    }

    private final long zzep() throws IOException {
        zzaj(8);
        return zzer();
    }

    private final int zzeq() {
        int i11 = this.pos;
        byte[] bArr = this.buffer;
        this.pos = i11 + 4;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    private final long zzer() {
        int i11 = this.pos;
        byte[] bArr = this.buffer;
        this.pos = i11 + 8;
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    private final String zzj(boolean z11) throws IOException {
        zzak(2);
        int iZzel = zzel();
        if (iZzel == 0) {
            return "";
        }
        zzaj(iZzel);
        if (z11) {
            byte[] bArr = this.buffer;
            int i11 = this.pos;
            if (!zzjx.zzf(bArr, i11, i11 + iZzel)) {
                throw zzhh.zzgu();
            }
        }
        String str = new String(this.buffer, this.pos, iZzel, zzgy.UTF_8);
        this.pos += iZzel;
        return str;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final int getTag() {
        return this.tag;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final double readDouble() throws IOException {
        zzak(1);
        return Double.longBitsToDouble(zzep());
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final float readFloat() throws IOException {
        zzak(5);
        return Float.intBitsToFloat(zzeo());
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final String readString() throws IOException {
        return zzj(false);
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void readStringList(List<String> list) throws IOException {
        zza(list, false);
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final <T> T zza(Class<T> cls, zzgi zzgiVar) throws IOException {
        zzak(2);
        return (T) zzb(zzis.zzhp().zzf(cls), zzgiVar);
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final <T> T zzc(zziw<T> zziwVar, zzgi zzgiVar) throws IOException {
        zzak(3);
        return (T) zzd(zziwVar, zzgiVar);
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final int zzdv() throws IOException {
        if (zzdu()) {
            return Integer.MAX_VALUE;
        }
        int iZzel = zzel();
        this.tag = iZzel;
        if (iZzel == this.zzsl) {
            return Integer.MAX_VALUE;
        }
        return iZzel >>> 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    @Override // com.google.android.gms.internal.vision.zzix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzdw() throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r7.zzdu()
            r1 = 0
            if (r0 != 0) goto L85
            int r0 = r7.tag
            int r2 = r7.zzsl
            if (r0 != r2) goto Lf
            goto L85
        Lf:
            r3 = r0 & 7
            r4 = 1
            if (r3 == 0) goto L59
            if (r3 == r4) goto L53
            r1 = 2
            if (r3 == r1) goto L4b
            r1 = 4
            r5 = 3
            if (r3 == r5) goto L29
            r0 = 5
            if (r3 != r0) goto L24
            r7.zzai(r1)
            return r4
        L24:
            com.google.android.gms.internal.vision.zzhg r0 = com.google.android.gms.internal.vision.zzhh.zzgs()
            throw r0
        L29:
            int r0 = r0 >>> r5
            int r0 = r0 << r5
            r0 = r0 | r1
            r7.zzsl = r0
        L2e:
            int r0 = r7.zzdv()
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L3d
            boolean r0 = r7.zzdw()
            if (r0 != 0) goto L2e
        L3d:
            int r0 = r7.tag
            int r1 = r7.zzsl
            if (r0 != r1) goto L46
            r7.zzsl = r2
            return r4
        L46:
            com.google.android.gms.internal.vision.zzhh r0 = com.google.android.gms.internal.vision.zzhh.zzgt()
            throw r0
        L4b:
            int r0 = r7.zzel()
            r7.zzai(r0)
            return r4
        L53:
            r0 = 8
            r7.zzai(r0)
            return r4
        L59:
            int r0 = r7.limit
            int r2 = r7.pos
            int r0 = r0 - r2
            r3 = 10
            if (r0 < r3) goto L74
            byte[] r0 = r7.buffer
            r5 = r1
        L65:
            if (r5 >= r3) goto L74
            int r6 = r2 + 1
            r2 = r0[r2]
            if (r2 < 0) goto L70
            r7.pos = r6
            goto L7f
        L70:
            int r5 = r5 + 1
            r2 = r6
            goto L65
        L74:
            if (r1 >= r3) goto L80
            byte r0 = r7.readByte()
            if (r0 >= 0) goto L7f
            int r1 = r1 + 1
            goto L74
        L7f:
            return r4
        L80:
            com.google.android.gms.internal.vision.zzhh r0 = com.google.android.gms.internal.vision.zzhh.zzgp()
            throw r0
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzfl.zzdw():boolean");
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final long zzdx() throws IOException {
        zzak(0);
        return zzem();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final long zzdy() throws IOException {
        zzak(0);
        return zzem();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final int zzdz() throws IOException {
        zzak(0);
        return zzel();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zze(List<Integer> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzgz)) {
            int i13 = this.tag & 7;
            if (i13 == 0) {
                do {
                    list.add(Integer.valueOf(zzdz()));
                    if (zzdu()) {
                        return;
                    } else {
                        i11 = this.pos;
                    }
                } while (zzel() == this.tag);
                this.pos = i11;
                return;
            }
            if (i13 != 2) {
                throw zzhh.zzgs();
            }
            int iZzel = this.pos + zzel();
            while (this.pos < iZzel) {
                list.add(Integer.valueOf(zzel()));
            }
            zzan(iZzel);
            return;
        }
        zzgz zzgzVar = (zzgz) list;
        int i14 = this.tag & 7;
        if (i14 == 0) {
            do {
                zzgzVar.zzbm(zzdz());
                if (zzdu()) {
                    return;
                } else {
                    i12 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i12;
            return;
        }
        if (i14 != 2) {
            throw zzhh.zzgs();
        }
        int iZzel2 = this.pos + zzel();
        while (this.pos < iZzel2) {
            zzgzVar.zzbm(zzel());
        }
        zzan(iZzel2);
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final long zzea() throws IOException {
        zzak(1);
        return zzep();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final int zzeb() throws IOException {
        zzak(5);
        return zzeo();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final boolean zzec() throws IOException {
        zzak(0);
        return zzel() != 0;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final String zzed() throws IOException {
        return zzj(true);
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final zzfm zzee() throws IOException {
        zzak(2);
        int iZzel = zzel();
        if (iZzel == 0) {
            return zzfm.zzsm;
        }
        zzaj(iZzel);
        zzfm zzfmVarZzb = this.zzsj ? zzfm.zzb(this.buffer, this.pos, iZzel) : zzfm.zza(this.buffer, this.pos, iZzel);
        this.pos += iZzel;
        return zzfmVarZzb;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final int zzef() throws IOException {
        zzak(0);
        return zzel();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final int zzeg() throws IOException {
        zzak(0);
        return zzel();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final int zzeh() throws IOException {
        zzak(5);
        return zzeo();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final long zzei() throws IOException {
        zzak(1);
        return zzep();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final int zzej() throws IOException {
        zzak(0);
        return zzfy.zzav(zzel());
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final long zzek() throws IOException {
        zzak(0);
        return zzfy.zzr(zzem());
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzf(List<Long> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzhv)) {
            int i13 = this.tag & 7;
            if (i13 == 1) {
                do {
                    list.add(Long.valueOf(zzea()));
                    if (zzdu()) {
                        return;
                    } else {
                        i11 = this.pos;
                    }
                } while (zzel() == this.tag);
                this.pos = i11;
                return;
            }
            if (i13 != 2) {
                throw zzhh.zzgs();
            }
            int iZzel = zzel();
            zzal(iZzel);
            int i14 = this.pos + iZzel;
            while (this.pos < i14) {
                list.add(Long.valueOf(zzer()));
            }
            return;
        }
        zzhv zzhvVar = (zzhv) list;
        int i15 = this.tag & 7;
        if (i15 == 1) {
            do {
                zzhvVar.zzac(zzea());
                if (zzdu()) {
                    return;
                } else {
                    i12 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i12;
            return;
        }
        if (i15 != 2) {
            throw zzhh.zzgs();
        }
        int iZzel2 = zzel();
        zzal(iZzel2);
        int i16 = this.pos + iZzel2;
        while (this.pos < i16) {
            zzhvVar.zzac(zzer());
        }
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzg(List<Integer> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzgz)) {
            int i13 = this.tag & 7;
            if (i13 == 2) {
                int iZzel = zzel();
                zzam(iZzel);
                int i14 = this.pos + iZzel;
                while (this.pos < i14) {
                    list.add(Integer.valueOf(zzeq()));
                }
                return;
            }
            if (i13 != 5) {
                throw zzhh.zzgs();
            }
            do {
                list.add(Integer.valueOf(zzeb()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        zzgz zzgzVar = (zzgz) list;
        int i15 = this.tag & 7;
        if (i15 == 2) {
            int iZzel2 = zzel();
            zzam(iZzel2);
            int i16 = this.pos + iZzel2;
            while (this.pos < i16) {
                zzgzVar.zzbm(zzeq());
            }
            return;
        }
        if (i15 != 5) {
            throw zzhh.zzgs();
        }
        do {
            zzgzVar.zzbm(zzeb());
            if (zzdu()) {
                return;
            } else {
                i12 = this.pos;
            }
        } while (zzel() == this.tag);
        this.pos = i12;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzh(List<Boolean> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzfk)) {
            int i13 = this.tag & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw zzhh.zzgs();
                }
                int iZzel = this.pos + zzel();
                while (this.pos < iZzel) {
                    list.add(Boolean.valueOf(zzel() != 0));
                }
                zzan(iZzel);
                return;
            }
            do {
                list.add(Boolean.valueOf(zzec()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        zzfk zzfkVar = (zzfk) list;
        int i14 = this.tag & 7;
        if (i14 != 0) {
            if (i14 != 2) {
                throw zzhh.zzgs();
            }
            int iZzel2 = this.pos + zzel();
            while (this.pos < iZzel2) {
                zzfkVar.addBoolean(zzel() != 0);
            }
            zzan(iZzel2);
            return;
        }
        do {
            zzfkVar.addBoolean(zzec());
            if (zzdu()) {
                return;
            } else {
                i12 = this.pos;
            }
        } while (zzel() == this.tag);
        this.pos = i12;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzi(List<String> list) throws IOException {
        zza(list, true);
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzk(List<Integer> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzgz)) {
            int i13 = this.tag & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw zzhh.zzgs();
                }
                int iZzel = this.pos + zzel();
                while (this.pos < iZzel) {
                    list.add(Integer.valueOf(zzel()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzef()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        zzgz zzgzVar = (zzgz) list;
        int i14 = this.tag & 7;
        if (i14 != 0) {
            if (i14 != 2) {
                throw zzhh.zzgs();
            }
            int iZzel2 = this.pos + zzel();
            while (this.pos < iZzel2) {
                zzgzVar.zzbm(zzel());
            }
            return;
        }
        do {
            zzgzVar.zzbm(zzef());
            if (zzdu()) {
                return;
            } else {
                i12 = this.pos;
            }
        } while (zzel() == this.tag);
        this.pos = i12;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzl(List<Integer> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzgz)) {
            int i13 = this.tag & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw zzhh.zzgs();
                }
                int iZzel = this.pos + zzel();
                while (this.pos < iZzel) {
                    list.add(Integer.valueOf(zzel()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzeg()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        zzgz zzgzVar = (zzgz) list;
        int i14 = this.tag & 7;
        if (i14 != 0) {
            if (i14 != 2) {
                throw zzhh.zzgs();
            }
            int iZzel2 = this.pos + zzel();
            while (this.pos < iZzel2) {
                zzgzVar.zzbm(zzel());
            }
            return;
        }
        do {
            zzgzVar.zzbm(zzeg());
            if (zzdu()) {
                return;
            } else {
                i12 = this.pos;
            }
        } while (zzel() == this.tag);
        this.pos = i12;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzm(List<Integer> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzgz)) {
            int i13 = this.tag & 7;
            if (i13 == 2) {
                int iZzel = zzel();
                zzam(iZzel);
                int i14 = this.pos + iZzel;
                while (this.pos < i14) {
                    list.add(Integer.valueOf(zzeq()));
                }
                return;
            }
            if (i13 != 5) {
                throw zzhh.zzgs();
            }
            do {
                list.add(Integer.valueOf(zzeh()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        zzgz zzgzVar = (zzgz) list;
        int i15 = this.tag & 7;
        if (i15 == 2) {
            int iZzel2 = zzel();
            zzam(iZzel2);
            int i16 = this.pos + iZzel2;
            while (this.pos < i16) {
                zzgzVar.zzbm(zzeq());
            }
            return;
        }
        if (i15 != 5) {
            throw zzhh.zzgs();
        }
        do {
            zzgzVar.zzbm(zzeh());
            if (zzdu()) {
                return;
            } else {
                i12 = this.pos;
            }
        } while (zzel() == this.tag);
        this.pos = i12;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzn(List<Long> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzhv)) {
            int i13 = this.tag & 7;
            if (i13 == 1) {
                do {
                    list.add(Long.valueOf(zzei()));
                    if (zzdu()) {
                        return;
                    } else {
                        i11 = this.pos;
                    }
                } while (zzel() == this.tag);
                this.pos = i11;
                return;
            }
            if (i13 != 2) {
                throw zzhh.zzgs();
            }
            int iZzel = zzel();
            zzal(iZzel);
            int i14 = this.pos + iZzel;
            while (this.pos < i14) {
                list.add(Long.valueOf(zzer()));
            }
            return;
        }
        zzhv zzhvVar = (zzhv) list;
        int i15 = this.tag & 7;
        if (i15 == 1) {
            do {
                zzhvVar.zzac(zzei());
                if (zzdu()) {
                    return;
                } else {
                    i12 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i12;
            return;
        }
        if (i15 != 2) {
            throw zzhh.zzgs();
        }
        int iZzel2 = zzel();
        zzal(iZzel2);
        int i16 = this.pos + iZzel2;
        while (this.pos < i16) {
            zzhvVar.zzac(zzer());
        }
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzo(List<Integer> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzgz)) {
            int i13 = this.tag & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw zzhh.zzgs();
                }
                int iZzel = this.pos + zzel();
                while (this.pos < iZzel) {
                    list.add(Integer.valueOf(zzfy.zzav(zzel())));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzej()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        zzgz zzgzVar = (zzgz) list;
        int i14 = this.tag & 7;
        if (i14 != 0) {
            if (i14 != 2) {
                throw zzhh.zzgs();
            }
            int iZzel2 = this.pos + zzel();
            while (this.pos < iZzel2) {
                zzgzVar.zzbm(zzfy.zzav(zzel()));
            }
            return;
        }
        do {
            zzgzVar.zzbm(zzej());
            if (zzdu()) {
                return;
            } else {
                i12 = this.pos;
            }
        } while (zzel() == this.tag);
        this.pos = i12;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzp(List<Long> list) throws IOException {
        int i11;
        int i12;
        if (!(list instanceof zzhv)) {
            int i13 = this.tag & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw zzhh.zzgs();
                }
                int iZzel = this.pos + zzel();
                while (this.pos < iZzel) {
                    list.add(Long.valueOf(zzfy.zzr(zzem())));
                }
                return;
            }
            do {
                list.add(Long.valueOf(zzek()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        zzhv zzhvVar = (zzhv) list;
        int i14 = this.tag & 7;
        if (i14 != 0) {
            if (i14 != 2) {
                throw zzhh.zzgs();
            }
            int iZzel2 = this.pos + zzel();
            while (this.pos < iZzel2) {
                zzhvVar.zzac(zzfy.zzr(zzem()));
            }
            return;
        }
        do {
            zzhvVar.zzac(zzek());
            if (zzdu()) {
                return;
            } else {
                i12 = this.pos;
            }
        } while (zzel() == this.tag);
        this.pos = i12;
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final <T> T zza(zziw<T> zziwVar, zzgi zzgiVar) throws IOException {
        zzak(2);
        return (T) zzb(zziwVar, zzgiVar);
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzc(List<Long> list) throws IOException {
        int i11;
        int i12;
        if (list instanceof zzhv) {
            zzhv zzhvVar = (zzhv) list;
            int i13 = this.tag & 7;
            if (i13 == 0) {
                do {
                    zzhvVar.zzac(zzdx());
                    if (zzdu()) {
                        return;
                    } else {
                        i12 = this.pos;
                    }
                } while (zzel() == this.tag);
                this.pos = i12;
                return;
            }
            if (i13 == 2) {
                int iZzel = this.pos + zzel();
                while (this.pos < iZzel) {
                    zzhvVar.zzac(zzem());
                }
                zzan(iZzel);
                return;
            }
            throw zzhh.zzgs();
        }
        int i14 = this.tag & 7;
        if (i14 == 0) {
            do {
                list.add(Long.valueOf(zzdx()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        if (i14 == 2) {
            int iZzel2 = this.pos + zzel();
            while (this.pos < iZzel2) {
                list.add(Long.valueOf(zzem()));
            }
            zzan(iZzel2);
            return;
        }
        throw zzhh.zzgs();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zza(List<Double> list) throws IOException {
        int i11;
        int i12;
        if (list instanceof zzgg) {
            zzgg zzggVar = (zzgg) list;
            int i13 = this.tag & 7;
            if (i13 == 1) {
                do {
                    zzggVar.zzc(readDouble());
                    if (zzdu()) {
                        return;
                    } else {
                        i12 = this.pos;
                    }
                } while (zzel() == this.tag);
                this.pos = i12;
                return;
            }
            if (i13 == 2) {
                int iZzel = zzel();
                zzal(iZzel);
                int i14 = this.pos + iZzel;
                while (this.pos < i14) {
                    zzggVar.zzc(Double.longBitsToDouble(zzer()));
                }
                return;
            }
            throw zzhh.zzgs();
        }
        int i15 = this.tag & 7;
        if (i15 == 1) {
            do {
                list.add(Double.valueOf(readDouble()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        if (i15 == 2) {
            int iZzel2 = zzel();
            zzal(iZzel2);
            int i16 = this.pos + iZzel2;
            while (this.pos < i16) {
                list.add(Double.valueOf(Double.longBitsToDouble(zzer())));
            }
            return;
        }
        throw zzhh.zzgs();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzj(List<zzfm> list) throws IOException {
        int i11;
        if ((this.tag & 7) == 2) {
            do {
                list.add(zzee());
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        throw zzhh.zzgs();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzd(List<Long> list) throws IOException {
        int i11;
        int i12;
        if (list instanceof zzhv) {
            zzhv zzhvVar = (zzhv) list;
            int i13 = this.tag & 7;
            if (i13 == 0) {
                do {
                    zzhvVar.zzac(zzdy());
                    if (zzdu()) {
                        return;
                    } else {
                        i12 = this.pos;
                    }
                } while (zzel() == this.tag);
                this.pos = i12;
                return;
            }
            if (i13 == 2) {
                int iZzel = this.pos + zzel();
                while (this.pos < iZzel) {
                    zzhvVar.zzac(zzem());
                }
                zzan(iZzel);
                return;
            }
            throw zzhh.zzgs();
        }
        int i14 = this.tag & 7;
        if (i14 == 0) {
            do {
                list.add(Long.valueOf(zzdy()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        if (i14 == 2) {
            int iZzel2 = this.pos + zzel();
            while (this.pos < iZzel2) {
                list.add(Long.valueOf(zzem()));
            }
            zzan(iZzel2);
            return;
        }
        throw zzhh.zzgs();
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final <T> T zzb(Class<T> cls, zzgi zzgiVar) throws IOException {
        zzak(3);
        return (T) zzd(zzis.zzhp().zzf(cls), zzgiVar);
    }

    @Override // com.google.android.gms.internal.vision.zzix
    public final void zzb(List<Float> list) throws IOException {
        int i11;
        int i12;
        if (list instanceof zzgt) {
            zzgt zzgtVar = (zzgt) list;
            int i13 = this.tag & 7;
            if (i13 == 2) {
                int iZzel = zzel();
                zzam(iZzel);
                int i14 = this.pos + iZzel;
                while (this.pos < i14) {
                    zzgtVar.zzu(Float.intBitsToFloat(zzeq()));
                }
                return;
            }
            if (i13 == 5) {
                do {
                    zzgtVar.zzu(readFloat());
                    if (zzdu()) {
                        return;
                    } else {
                        i12 = this.pos;
                    }
                } while (zzel() == this.tag);
                this.pos = i12;
                return;
            }
            throw zzhh.zzgs();
        }
        int i15 = this.tag & 7;
        if (i15 == 2) {
            int iZzel2 = zzel();
            zzam(iZzel2);
            int i16 = this.pos + iZzel2;
            while (this.pos < i16) {
                list.add(Float.valueOf(Float.intBitsToFloat(zzeq())));
            }
            return;
        }
        if (i15 == 5) {
            do {
                list.add(Float.valueOf(readFloat()));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        throw zzhh.zzgs();
    }

    private final void zza(List<String> list, boolean z11) throws IOException {
        int i11;
        int i12;
        if ((this.tag & 7) == 2) {
            if ((list instanceof zzho) && !z11) {
                zzho zzhoVar = (zzho) list;
                do {
                    zzhoVar.zzc(zzee());
                    if (zzdu()) {
                        return;
                    } else {
                        i12 = this.pos;
                    }
                } while (zzel() == this.tag);
                this.pos = i12;
                return;
            }
            do {
                list.add(zzj(z11));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == this.tag);
            this.pos = i11;
            return;
        }
        throw zzhh.zzgs();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzix
    public final <T> void zzb(List<T> list, zziw<T> zziwVar, zzgi zzgiVar) throws IOException {
        int i11;
        int i12 = this.tag;
        if ((i12 & 7) == 3) {
            do {
                list.add(zzd(zziwVar, zzgiVar));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == i12);
            this.pos = i11;
            return;
        }
        throw zzhh.zzgs();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzix
    public final <T> void zza(List<T> list, zziw<T> zziwVar, zzgi zzgiVar) throws IOException {
        int i11;
        int i12 = this.tag;
        if ((i12 & 7) == 2) {
            do {
                list.add(zzb(zziwVar, zzgiVar));
                if (zzdu()) {
                    return;
                } else {
                    i11 = this.pos;
                }
            } while (zzel() == i12);
            this.pos = i11;
            return;
        }
        throw zzhh.zzgs();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzix
    public final <K, V> void zza(Map<K, V> map, zzhy<K, V> zzhyVar, zzgi zzgiVar) throws IOException {
        zzak(2);
        int iZzel = zzel();
        zzaj(iZzel);
        int i11 = this.limit;
        this.limit = this.pos + iZzel;
        try {
            Object objZza = zzhyVar.zzzc;
            Object objZza2 = zzhyVar.zzgl;
            while (true) {
                int iZzdv = zzdv();
                if (iZzdv == Integer.MAX_VALUE) {
                    map.put(objZza, objZza2);
                    return;
                }
                if (iZzdv == 1) {
                    objZza = zza(zzhyVar.zzzb, (Class<?>) null, (zzgi) null);
                } else if (iZzdv != 2) {
                    try {
                        if (!zzdw()) {
                            throw new zzhh("Unable to parse map entry.");
                        }
                    } catch (zzhg unused) {
                        if (!zzdw()) {
                            throw new zzhh("Unable to parse map entry.");
                        }
                    }
                } else {
                    objZza2 = zza(zzhyVar.zzzd, zzhyVar.zzgl.getClass(), zzgiVar);
                }
            }
        } finally {
            this.limit = i11;
        }
    }

    private final Object zza(zzkf zzkfVar, Class<?> cls, zzgi zzgiVar) throws IOException {
        switch (zzfi.zzsg[zzkfVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(zzec());
            case 2:
                return zzee();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(zzeg());
            case 5:
                return Integer.valueOf(zzeb());
            case 6:
                return Long.valueOf(zzea());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(zzdz());
            case 9:
                return Long.valueOf(zzdy());
            case 10:
                return zza(cls, zzgiVar);
            case 11:
                return Integer.valueOf(zzeh());
            case 12:
                return Long.valueOf(zzei());
            case 13:
                return Integer.valueOf(zzej());
            case 14:
                return Long.valueOf(zzek());
            case 15:
                return zzj(true);
            case 16:
                return Integer.valueOf(zzef());
            case 17:
                return Long.valueOf(zzdx());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }
}
