package com.google.android.gms.internal.vision;

import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzga extends zzfy {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private final boolean zzsz;
    private int zzta;
    private int zztb;
    private int zztc;
    private int zztd;

    private zzga(byte[] bArr, int i11, int i12, boolean z11) {
        super();
        this.zztd = Integer.MAX_VALUE;
        this.buffer = bArr;
        this.limit = i12 + i11;
        this.pos = i11;
        this.zztb = i11;
        this.zzsz = z11;
    }

    private final void zzaw(int i11) throws IOException {
        if (i11 >= 0) {
            int i12 = this.limit;
            int i13 = this.pos;
            if (i11 <= i12 - i13) {
                this.pos = i13 + i11;
                return;
            }
        }
        if (i11 >= 0) {
            throw zzhh.zzgn();
        }
        throw zzhh.zzgo();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        if (r2[r3] >= 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zzfb() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.pos
            int r1 = r5.limit
            if (r1 == r0) goto L6b
            byte[] r2 = r5.buffer
            int r3 = r0 + 1
            r0 = r2[r0]
            if (r0 < 0) goto L11
            r5.pos = r3
            return r0
        L11:
            int r1 = r1 - r3
            r4 = 9
            if (r1 < r4) goto L6b
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            if (r0 >= 0) goto L22
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L68
        L22:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L2f
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L2d:
            r1 = r3
            goto L68
        L2f:
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 21
            r0 = r0 ^ r3
            if (r0 >= 0) goto L3d
            r2 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L68
        L3d:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            r4 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r4
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L68
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L68
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r2 = r2[r3]
            if (r2 < 0) goto L6b
        L68:
            r5.pos = r1
            return r0
        L6b:
            long r0 = r5.zzez()
            int r0 = (int) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzga.zzfb():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        if (r2[r0] >= 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final long zzfc() throws java.io.IOException {
        /*
            r11 = this;
            int r0 = r11.pos
            int r1 = r11.limit
            if (r1 == r0) goto Lb8
            byte[] r2 = r11.buffer
            int r3 = r0 + 1
            r0 = r2[r0]
            if (r0 < 0) goto L12
            r11.pos = r3
            long r0 = (long) r0
            return r0
        L12:
            int r1 = r1 - r3
            r4 = 9
            if (r1 < r4) goto Lb8
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            if (r0 >= 0) goto L25
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
        L22:
            long r2 = (long) r0
            goto Lb5
        L25:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L36
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            long r0 = (long) r0
            r9 = r0
            r1 = r3
            r2 = r9
            goto Lb5
        L36:
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 21
            r0 = r0 ^ r3
            if (r0 >= 0) goto L44
            r2 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L22
        L44:
            long r3 = (long) r0
            int r0 = r1 + 1
            r1 = r2[r1]
            long r5 = (long) r1
            r1 = 28
            long r5 = r5 << r1
            long r3 = r3 ^ r5
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L5b
            r1 = 266354560(0xfe03f80, double:1.315966377E-315)
        L57:
            long r2 = r3 ^ r1
            r1 = r0
            goto Lb5
        L5b:
            int r1 = r0 + 1
            r0 = r2[r0]
            long r7 = (long) r0
            r0 = 35
            long r7 = r7 << r0
            long r3 = r3 ^ r7
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L70
            r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
        L6d:
            long r2 = r3 ^ r5
            goto Lb5
        L70:
            int r0 = r1 + 1
            r1 = r2[r1]
            long r7 = (long) r1
            r1 = 42
            long r7 = r7 << r1
            long r3 = r3 ^ r7
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L83
            r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L57
        L83:
            int r1 = r0 + 1
            r0 = r2[r0]
            long r7 = (long) r0
            r0 = 49
            long r7 = r7 << r0
            long r3 = r3 ^ r7
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L96
            r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L6d
        L96:
            int r0 = r1 + 1
            r1 = r2[r1]
            long r7 = (long) r1
            r1 = 56
            long r7 = r7 << r1
            long r3 = r3 ^ r7
            r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r3 = r3 ^ r7
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto Lb3
            int r1 = r0 + 1
            r0 = r2[r0]
            long r7 = (long) r0
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 < 0) goto Lb8
            goto Lb4
        Lb3:
            r1 = r0
        Lb4:
            r2 = r3
        Lb5:
            r11.pos = r1
            return r2
        Lb8:
            long r0 = r11.zzez()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzga.zzfc():long");
    }

    private final int zzfd() throws IOException {
        int i11 = this.pos;
        if (this.limit - i11 < 4) {
            throw zzhh.zzgn();
        }
        byte[] bArr = this.buffer;
        this.pos = i11 + 4;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    private final long zzfe() throws IOException {
        int i11 = this.pos;
        if (this.limit - i11 < 8) {
            throw zzhh.zzgn();
        }
        byte[] bArr = this.buffer;
        this.pos = i11 + 8;
        return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
    }

    private final void zzff() {
        int i11 = this.limit + this.zzta;
        this.limit = i11;
        int i12 = i11 - this.zztb;
        int i13 = this.zztd;
        if (i12 <= i13) {
            this.zzta = 0;
            return;
        }
        int i14 = i12 - i13;
        this.zzta = i14;
        this.limit = i11 - i14;
    }

    private final byte zzfg() throws IOException {
        int i11 = this.pos;
        if (i11 == this.limit) {
            throw zzhh.zzgn();
        }
        byte[] bArr = this.buffer;
        this.pos = i11 + 1;
        return bArr[i11];
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final double readDouble() throws IOException {
        return Double.longBitsToDouble(zzfe());
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final float readFloat() throws IOException {
        return Float.intBitsToFloat(zzfd());
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final String readString() throws IOException {
        int iZzfb = zzfb();
        if (iZzfb > 0) {
            int i11 = this.limit;
            int i12 = this.pos;
            if (iZzfb <= i11 - i12) {
                String str = new String(this.buffer, i12, iZzfb, zzgy.UTF_8);
                this.pos += iZzfb;
                return str;
            }
        }
        if (iZzfb == 0) {
            return "";
        }
        if (iZzfb < 0) {
            throw zzhh.zzgo();
        }
        throw zzhh.zzgn();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final void zzar(int i11) throws zzhh {
        if (this.zztc != i11) {
            throw zzhh.zzgr();
        }
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final boolean zzas(int i11) throws IOException {
        int iZzey;
        int i12 = i11 & 7;
        int i13 = 0;
        if (i12 == 0) {
            if (this.limit - this.pos < 10) {
                while (i13 < 10) {
                    if (zzfg() < 0) {
                        i13++;
                    }
                }
                throw zzhh.zzgp();
            }
            while (i13 < 10) {
                byte[] bArr = this.buffer;
                int i14 = this.pos;
                this.pos = i14 + 1;
                if (bArr[i14] < 0) {
                    i13++;
                }
            }
            throw zzhh.zzgp();
            return true;
        }
        if (i12 == 1) {
            zzaw(8);
            return true;
        }
        if (i12 == 2) {
            zzaw(zzfb());
            return true;
        }
        if (i12 != 3) {
            if (i12 == 4) {
                return false;
            }
            if (i12 != 5) {
                throw zzhh.zzgs();
            }
            zzaw(4);
            return true;
        }
        do {
            iZzey = zzey();
            if (iZzey == 0) {
                break;
            }
        } while (zzas(iZzey));
        zzar(((i11 >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final int zzat(int i11) throws zzhh {
        if (i11 < 0) {
            throw zzhh.zzgo();
        }
        int iZzfa = i11 + zzfa();
        int i12 = this.zztd;
        if (iZzfa > i12) {
            throw zzhh.zzgn();
        }
        this.zztd = iZzfa;
        zzff();
        return i12;
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final void zzau(int i11) {
        this.zztd = i11;
        zzff();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final boolean zzdu() throws IOException {
        return this.pos == this.limit;
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final long zzdx() throws IOException {
        return zzfc();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final long zzdy() throws IOException {
        return zzfc();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final int zzdz() throws IOException {
        return zzfb();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final long zzea() throws IOException {
        return zzfe();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final int zzeb() throws IOException {
        return zzfd();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final boolean zzec() throws IOException {
        return zzfc() != 0;
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final String zzed() throws IOException {
        int iZzfb = zzfb();
        if (iZzfb > 0) {
            int i11 = this.limit;
            int i12 = this.pos;
            if (iZzfb <= i11 - i12) {
                String strZzh = zzjx.zzh(this.buffer, i12, iZzfb);
                this.pos += iZzfb;
                return strZzh;
            }
        }
        if (iZzfb == 0) {
            return "";
        }
        if (iZzfb <= 0) {
            throw zzhh.zzgo();
        }
        throw zzhh.zzgn();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // com.google.android.gms.internal.vision.zzfy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.vision.zzfm zzee() throws java.io.IOException {
        /*
            r3 = this;
            int r0 = r3.zzfb()
            if (r0 <= 0) goto L19
            int r1 = r3.limit
            int r2 = r3.pos
            int r1 = r1 - r2
            if (r0 > r1) goto L19
            byte[] r1 = r3.buffer
            com.google.android.gms.internal.vision.zzfm r1 = com.google.android.gms.internal.vision.zzfm.zza(r1, r2, r0)
            int r2 = r3.pos
            int r2 = r2 + r0
            r3.pos = r2
            return r1
        L19:
            if (r0 != 0) goto L1e
            com.google.android.gms.internal.vision.zzfm r0 = com.google.android.gms.internal.vision.zzfm.zzsm
            return r0
        L1e:
            if (r0 <= 0) goto L31
            int r1 = r3.limit
            int r2 = r3.pos
            int r1 = r1 - r2
            if (r0 > r1) goto L31
            int r0 = r0 + r2
            r3.pos = r0
            byte[] r1 = r3.buffer
            byte[] r0 = java.util.Arrays.copyOfRange(r1, r2, r0)
            goto L37
        L31:
            if (r0 > 0) goto L41
            if (r0 != 0) goto L3c
            byte[] r0 = com.google.android.gms.internal.vision.zzgy.zzxr
        L37:
            com.google.android.gms.internal.vision.zzfm r0 = com.google.android.gms.internal.vision.zzfm.zzd(r0)
            return r0
        L3c:
            com.google.android.gms.internal.vision.zzhh r0 = com.google.android.gms.internal.vision.zzhh.zzgo()
            throw r0
        L41:
            com.google.android.gms.internal.vision.zzhh r0 = com.google.android.gms.internal.vision.zzhh.zzgn()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzga.zzee():com.google.android.gms.internal.vision.zzfm");
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final int zzef() throws IOException {
        return zzfb();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final int zzeg() throws IOException {
        return zzfb();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final int zzeh() throws IOException {
        return zzfd();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final long zzei() throws IOException {
        return zzfe();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final int zzej() throws IOException {
        return zzfy.zzav(zzfb());
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final long zzek() throws IOException {
        return zzfy.zzr(zzfc());
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final int zzey() throws IOException {
        if (zzdu()) {
            this.zztc = 0;
            return 0;
        }
        int iZzfb = zzfb();
        this.zztc = iZzfb;
        if ((iZzfb >>> 3) != 0) {
            return iZzfb;
        }
        throw zzhh.zzgq();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    final long zzez() throws IOException {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            byte bZzfg = zzfg();
            j11 |= ((long) (bZzfg & 127)) << i11;
            if ((bZzfg & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
                return j11;
            }
        }
        throw zzhh.zzgp();
    }

    @Override // com.google.android.gms.internal.vision.zzfy
    public final int zzfa() {
        return this.pos - this.zztb;
    }
}
