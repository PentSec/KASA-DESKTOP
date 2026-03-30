package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class zzfw extends zzfx {
    protected final byte[] zzst;

    zzfw(byte[] bArr) {
        bArr.getClass();
        this.zzst = bArr;
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfm) || size() != ((zzfm) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof zzfw)) {
            return obj.equals(this);
        }
        zzfw zzfwVar = (zzfw) obj;
        int iZzeu = zzeu();
        int iZzeu2 = zzfwVar.zzeu();
        if (iZzeu == 0 || iZzeu2 == 0 || iZzeu == iZzeu2) {
            return zza(zzfwVar, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    public int size() {
        return this.zzst.length;
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    protected void zza(byte[] bArr, int i11, int i12, int i13) {
        System.arraycopy(this.zzst, 0, bArr, 0, i13);
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    public byte zzao(int i11) {
        return this.zzst[i11];
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    byte zzap(int i11) {
        return this.zzst[i11];
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    protected final int zzb(int i11, int i12, int i13) {
        return zzgy.zza(i11, this.zzst, zzev(), i13);
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    public final boolean zzet() {
        int iZzev = zzev();
        return zzjx.zzf(this.zzst, iZzev, size() + iZzev);
    }

    protected int zzev() {
        return 0;
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    public final zzfm zzg(int i11, int i12) {
        int iZzc = zzfm.zzc(0, i12, size());
        return iZzc == 0 ? zzfm.zzsm : new zzft(this.zzst, zzev(), iZzc);
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    final void zza(zzfn zzfnVar) throws IOException {
        zzfnVar.zzc(this.zzst, zzev(), size());
    }

    @Override // com.google.android.gms.internal.vision.zzfm
    protected final String zza(Charset charset) {
        return new String(this.zzst, zzev(), size(), charset);
    }

    @Override // com.google.android.gms.internal.vision.zzfx
    final boolean zza(zzfm zzfmVar, int i11, int i12) {
        if (i12 <= zzfmVar.size()) {
            if (i12 <= zzfmVar.size()) {
                if (zzfmVar instanceof zzfw) {
                    zzfw zzfwVar = (zzfw) zzfmVar;
                    byte[] bArr = this.zzst;
                    byte[] bArr2 = zzfwVar.zzst;
                    int iZzev = zzev() + i12;
                    int iZzev2 = zzev();
                    int iZzev3 = zzfwVar.zzev();
                    while (iZzev2 < iZzev) {
                        if (bArr[iZzev2] != bArr2[iZzev3]) {
                            return false;
                        }
                        iZzev2++;
                        iZzev3++;
                    }
                    return true;
                }
                return zzfmVar.zzg(0, i12).equals(zzg(0, i12));
            }
            int size = zzfmVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        }
        int size2 = size();
        StringBuilder sb3 = new StringBuilder(40);
        sb3.append("Length too large: ");
        sb3.append(i12);
        sb3.append(size2);
        throw new IllegalArgumentException(sb3.toString());
    }
}
