package com.google.android.gms.internal.vision;

import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdq<K, V> extends zzdl<K, V> {
    private static final zzdl<Object, Object> zzmm = new zzdq(null, new Object[0], 0);
    private final transient int size;
    private final transient Object[] zzmk;
    private final transient Object zzmn;

    private zzdq(Object obj, Object[] objArr, int i11) {
        this.zzmn = obj;
        this.zzmk = objArr;
        this.size = i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        r0[r6] = (byte) r2;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
    
        r0[r6] = (short) r2;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d1, code lost:
    
        r0[r7] = r2;
        r3 = r3 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static <K, V> com.google.android.gms.internal.vision.zzdq<K, V> zza(int r10, java.lang.Object[] r11) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzdq.zza(int, java.lang.Object[]):com.google.android.gms.internal.vision.zzdq");
    }

    @Override // com.google.android.gms.internal.vision.zzdl, java.util.Map
    @NullableDecl
    public final V get(@NullableDecl Object obj) {
        Object obj2 = this.zzmn;
        Object[] objArr = this.zzmk;
        int i11 = this.size;
        if (obj == null) {
            return null;
        }
        if (i11 == 1) {
            if (objArr[0].equals(obj)) {
                return (V) objArr[1];
            }
            return null;
        }
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof byte[]) {
            byte[] bArr = (byte[]) obj2;
            int length = bArr.length - 1;
            int iZzs = zzdi.zzs(obj.hashCode());
            while (true) {
                int i12 = iZzs & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (objArr[i13].equals(obj)) {
                    return (V) objArr[i13 ^ 1];
                }
                iZzs = i12 + 1;
            }
        } else if (obj2 instanceof short[]) {
            short[] sArr = (short[]) obj2;
            int length2 = sArr.length - 1;
            int iZzs2 = zzdi.zzs(obj.hashCode());
            while (true) {
                int i14 = iZzs2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (objArr[i15].equals(obj)) {
                    return (V) objArr[i15 ^ 1];
                }
                iZzs2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj2;
            int length3 = iArr.length - 1;
            int iZzs3 = zzdi.zzs(obj.hashCode());
            while (true) {
                int i16 = iZzs3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (objArr[i17].equals(obj)) {
                    return (V) objArr[i17 ^ 1];
                }
                iZzs3 = i16 + 1;
            }
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.vision.zzdl
    final zzdo<Map.Entry<K, V>> zzcf() {
        return new zzdp(this, this.zzmk, 0, this.size);
    }

    @Override // com.google.android.gms.internal.vision.zzdl
    final zzdo<K> zzcg() {
        return new zzdr(this, new zzdu(this.zzmk, 0, this.size));
    }

    @Override // com.google.android.gms.internal.vision.zzdl
    final zzdh<V> zzch() {
        return new zzdu(this.zzmk, 1, this.size);
    }

    private static IllegalArgumentException zza(Object obj, Object obj2, Object[] objArr, int i11) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(objArr[i11]);
        String strValueOf4 = String.valueOf(objArr[i11 ^ 1]);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39 + strValueOf2.length() + strValueOf3.length() + strValueOf4.length());
        sb2.append("Multiple entries with same key: ");
        sb2.append(strValueOf);
        sb2.append("=");
        sb2.append(strValueOf2);
        sb2.append(" and ");
        sb2.append(strValueOf3);
        sb2.append("=");
        sb2.append(strValueOf4);
        return new IllegalArgumentException(sb2.toString());
    }
}
