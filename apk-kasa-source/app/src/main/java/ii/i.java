package ii;

import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NalUnitReader.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f78356a;

    /* JADX INFO: compiled from: NalUnitReader.java */
    public interface a {
        void b(byte[] bArr, String str, long j11);
    }

    public i() {
    }

    public void a(byte[] bArr, String str, long j11) {
        if (bArr == null || bArr.length < 5) {
            return;
        }
        try {
            for (byte[] bArr2 : b(bArr)) {
                a aVar = this.f78356a;
                if (aVar != null) {
                    aVar.b(bArr2, str, j11);
                }
            }
        } catch (Exception e11) {
            r.b("NalU", "" + e11.toString());
        }
    }

    public List<byte[]> b(byte[] bArr) {
        int i11;
        ArrayList<byte[]> arrayList = new ArrayList();
        if (bArr != null) {
            int i12 = 5;
            if (bArr.length >= 5) {
                int length = bArr.length;
                if (bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 1) {
                    i12 = 4;
                }
                int i13 = i12;
                int i14 = 0;
                int i15 = 0;
                while (i13 < length - 4) {
                    byte b11 = bArr[i13];
                    if (b11 == 0 && bArr[i13 + 1] == 0 && bArr[i13 + 2] == 0 && bArr[i13 + 3] == 1) {
                        int i16 = i13 - i15;
                        byte[] bArr2 = new byte[i16];
                        System.arraycopy(bArr, i15, bArr2, 0, i16);
                        arrayList.add(bArr2);
                        i11 = i13 + 5;
                    } else if (b11 == 0 && bArr[i13 + 1] == 0 && bArr[i13 + 2] == 1) {
                        int i17 = i13 - i15;
                        byte[] bArr3 = new byte[i17];
                        System.arraycopy(bArr, i15, bArr3, 0, i17);
                        arrayList.add(bArr3);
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
                    byte[] bArr4 = new byte[i18];
                    System.arraycopy(bArr, i14, bArr4, 0, i18);
                    arrayList.add(bArr4);
                }
                ArrayList arrayList2 = new ArrayList();
                for (byte[] bArr5 : arrayList) {
                    if (bArr5[0] == 0 && bArr5[1] == 0 && bArr5[2] == 1) {
                        byte[] bArr6 = new byte[bArr5.length + 1];
                        bArr6[0] = 0;
                        System.arraycopy(bArr5, 0, bArr6, 1, bArr5.length);
                        arrayList2.add(bArr6);
                    } else {
                        arrayList2.add(bArr5);
                    }
                }
                return arrayList2;
            }
        }
        return arrayList;
    }

    public i(a aVar) {
        this.f78356a = aVar;
    }
}
