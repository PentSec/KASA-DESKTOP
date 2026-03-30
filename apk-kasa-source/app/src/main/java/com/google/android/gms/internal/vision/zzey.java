package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzey;
import com.google.android.gms.internal.vision.zzfb;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzey<MessageType extends zzey<MessageType, BuilderType>, BuilderType extends zzfb<MessageType, BuilderType>> implements zzih {
    protected int zzrx = 0;

    protected static <T> void zza(Iterable<T> iterable, List<? super T> list) {
        zzgy.checkNotNull(iterable);
        if (iterable instanceof zzho) {
            List<?> listZzgy = ((zzho) iterable).zzgy();
            zzho zzhoVar = (zzho) list;
            int size = list.size();
            for (Object obj : listZzgy) {
                if (obj == null) {
                    int size2 = zzhoVar.size() - size;
                    StringBuilder sb2 = new StringBuilder(37);
                    sb2.append("Element at index ");
                    sb2.append(size2);
                    sb2.append(" is null.");
                    String string = sb2.toString();
                    for (int size3 = zzhoVar.size() - 1; size3 >= size; size3--) {
                        zzhoVar.remove(size3);
                    }
                    throw new NullPointerException(string);
                }
                if (obj instanceof zzfm) {
                    zzhoVar.zzc((zzfm) obj);
                } else {
                    zzhoVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzit) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size4 = list.size();
        for (T t11 : iterable) {
            if (t11 == null) {
                int size5 = list.size() - size4;
                StringBuilder sb3 = new StringBuilder(37);
                sb3.append("Element at index ");
                sb3.append(size5);
                sb3.append(" is null.");
                String string2 = sb3.toString();
                for (int size6 = list.size() - 1; size6 >= size4; size6--) {
                    list.remove(size6);
                }
                throw new NullPointerException(string2);
            }
            list.add(t11);
        }
    }

    public final byte[] toByteArray() {
        try {
            byte[] bArr = new byte[zzgg()];
            zzgf zzgfVarZze = zzgf.zze(bArr);
            zzb(zzgfVarZze);
            zzgfVarZze.zzfi();
            return bArr;
        } catch (IOException e11) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 62 + "byte array".length());
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a ");
            sb2.append("byte array");
            sb2.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e11);
        }
    }

    void zzae(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.vision.zzih
    public final zzfm zzdl() {
        try {
            zzfu zzfuVarZzaq = zzfm.zzaq(zzgg());
            zzb(zzfuVarZzaq.zzex());
            return zzfuVarZzaq.zzew();
        } catch (IOException e11) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 62 + "ByteString".length());
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a ");
            sb2.append("ByteString");
            sb2.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e11);
        }
    }

    int zzdm() {
        throw new UnsupportedOperationException();
    }
}
