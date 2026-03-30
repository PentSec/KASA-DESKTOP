package x40;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NalUnitReader.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f92490a;

    /* JADX INFO: compiled from: NalUnitReader.java */
    public interface a {
        void b(byte[] data, String mime, long ptsUs);
    }

    public g() {
    }

    public void a(byte[] buffer, String mime, long ptsUs) {
        if (buffer == null || buffer.length < 5) {
            return;
        }
        try {
            for (byte[] bArr : b(buffer)) {
                a aVar = this.f92490a;
                if (aVar != null) {
                    aVar.b(bArr, mime, ptsUs);
                }
            }
        } catch (Exception e11) {
            v70.d.e("NalU", "" + e11.toString());
        }
    }

    public List<byte[]> b(byte[] buffer) {
        int i11;
        ArrayList<byte[]> arrayList = new ArrayList();
        if (buffer != null) {
            int i12 = 5;
            if (buffer.length >= 5) {
                int length = buffer.length;
                if (buffer[0] == 0 && buffer[1] == 0 && buffer[2] == 1) {
                    i12 = 4;
                }
                int i13 = i12;
                int i14 = 0;
                int i15 = 0;
                while (i13 < length - 4) {
                    byte b11 = buffer[i13];
                    if (b11 == 0 && buffer[i13 + 1] == 0 && buffer[i13 + 2] == 0 && buffer[i13 + 3] == 1) {
                        int i16 = i13 - i15;
                        byte[] bArr = new byte[i16];
                        System.arraycopy(buffer, i15, bArr, 0, i16);
                        arrayList.add(bArr);
                        i11 = i13 + 5;
                    } else if (b11 == 0 && buffer[i13 + 1] == 0 && buffer[i13 + 2] == 1) {
                        int i17 = i13 - i15;
                        byte[] bArr2 = new byte[i17];
                        System.arraycopy(buffer, i15, bArr2, 0, i17);
                        arrayList.add(bArr2);
                        i11 = i13 + 4;
                    } else {
                        i13++;
                    }
                    i15 = i13;
                    i13 = i11;
                    i14 = i15;
                    i13++;
                }
                int i18 = length - i14;
                if (i18 > i12) {
                    byte[] bArr3 = new byte[i18];
                    System.arraycopy(buffer, i14, bArr3, 0, i18);
                    arrayList.add(bArr3);
                }
                ArrayList arrayList2 = new ArrayList();
                for (byte[] bArr4 : arrayList) {
                    if (bArr4[0] == 0 && bArr4[1] == 0 && bArr4[2] == 1) {
                        byte[] bArr5 = new byte[bArr4.length + 1];
                        bArr5[0] = 0;
                        System.arraycopy(bArr4, 0, bArr5, 1, bArr4.length);
                        arrayList2.add(bArr5);
                    } else {
                        arrayList2.add(bArr4);
                    }
                }
                return arrayList2;
            }
        }
        return arrayList;
    }

    public g(a listener) {
        this.f92490a = listener;
    }
}
