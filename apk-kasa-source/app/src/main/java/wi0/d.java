package wi0;

import androidx.databinding.library.baseAdapters.BR;
import java.util.Hashtable;
import org.bouncycastle.crypto.g;
import org.bouncycastle.crypto.j;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes8.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Hashtable f92174a;

    static {
        Hashtable hashtable = new Hashtable();
        f92174a = hashtable;
        hashtable.put("SHA-1", org.bouncycastle.util.d.b(128));
        hashtable.put("SHA-224", org.bouncycastle.util.d.b(BR.speedTagValue));
        hashtable.put("SHA-256", org.bouncycastle.util.d.b(256));
        hashtable.put("SHA-384", org.bouncycastle.util.d.b(256));
        hashtable.put("SHA-512", org.bouncycastle.util.d.b(256));
        hashtable.put("SHA-512/224", org.bouncycastle.util.d.b(BR.speedTagValue));
        hashtable.put("SHA-512/256", org.bouncycastle.util.d.b(256));
    }

    static int a(g gVar) {
        return ((Integer) f92174a.get(gVar.b())).intValue();
    }

    static int b(j jVar) {
        String strB = jVar.b();
        return ((Integer) f92174a.get(strB.substring(0, strB.indexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR)))).intValue();
    }

    static byte[] c(g gVar, byte[] bArr, int i11) {
        int i12 = (i11 + 7) / 8;
        byte[] bArr2 = new byte[i12];
        int iG = i12 / gVar.g();
        int iG2 = gVar.g();
        byte[] bArr3 = new byte[iG2];
        int i13 = 1;
        int i14 = 0;
        for (int i15 = 0; i15 <= iG; i15++) {
            gVar.c((byte) i13);
            gVar.c((byte) (i11 >> 24));
            gVar.c((byte) (i11 >> 16));
            gVar.c((byte) (i11 >> 8));
            gVar.c((byte) i11);
            gVar.update(bArr, 0, bArr.length);
            gVar.doFinal(bArr3, 0);
            int i16 = i15 * iG2;
            int i17 = i12 - i16;
            if (i17 > iG2) {
                i17 = iG2;
            }
            System.arraycopy(bArr3, 0, bArr2, i16, i17);
            i13++;
        }
        int i18 = i11 % 8;
        if (i18 != 0) {
            int i19 = 8 - i18;
            int i21 = 0;
            while (i14 != i12) {
                int i22 = bArr2[i14] & 255;
                bArr2[i14] = (byte) ((i21 << (8 - i19)) | (i22 >>> i19));
                i14++;
                i21 = i22;
            }
        }
        return bArr2;
    }
}
