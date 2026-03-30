package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjk {
    static String zzd(zzfm zzfmVar) {
        zzjn zzjnVar = new zzjn(zzfmVar);
        StringBuilder sb2 = new StringBuilder(zzjnVar.size());
        for (int i11 = 0; i11 < zzjnVar.size(); i11++) {
            byte bZzao = zzjnVar.zzao(i11);
            if (bZzao == 34) {
                sb2.append("\\\"");
            } else if (bZzao == 39) {
                sb2.append("\\'");
            } else if (bZzao != 92) {
                switch (bZzao) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bZzao < 32 || bZzao > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bZzao >>> 6) & 3) + 48));
                            sb2.append((char) (((bZzao >>> 3) & 7) + 48));
                            sb2.append((char) ((bZzao & 7) + 48));
                        } else {
                            sb2.append((char) bZzao);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }
}
