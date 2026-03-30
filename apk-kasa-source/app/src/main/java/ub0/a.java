package ub0;

import android.util.Base64;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import xb0.c;

/* JADX INFO: compiled from: LogEncryptBlockBean.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile xb0.a f90709e = new xb0.a("AES/ECB/PKCS7Padding");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final xb0.c f90710f = new c.b().b(PlainEncryptKeyDelegate.e()).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f90711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f90712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f90713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f90714d;

    public a(String str, String str2, int i11, byte[] bArr) {
        this.f90711a = str;
        this.f90712b = str2;
        this.f90713c = i11;
        this.f90714d = bArr;
    }

    private static int a(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        return (bArr[3] & 255) | ((bArr[0] << 32) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[1] << 16) & 16711680) | ((bArr[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
    }

    private byte[] b(byte[] bArr) throws Exception {
        if (f90709e == null) {
            return null;
        }
        f90709e.i(f90709e.e());
        return f90709e.d(bArr);
    }

    private String c(byte[] bArr) throws Exception {
        xb0.c cVar = f90710f;
        return cVar != null ? new String(Base64.encode(cVar.e(bArr), 2), "UTF-8") : "";
    }

    public static a d(File file) {
        FileInputStream fileInputStream;
        byte[] bArr;
        byte[] bArr2;
        int i11;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                bArr = new byte[(int) file.length()];
                bArr2 = new byte[1024];
                i11 = 0;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
        while (true) {
            int i12 = fileInputStream.read(bArr2);
            if (i12 == -1) {
                fileInputStream.close();
                byte[] bArr3 = new byte[4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                int iA = a(bArr3);
                byte[] bArr4 = new byte[iA];
                System.arraycopy(bArr, 4, bArr4, 0, iA);
                String str = new String(bArr4, "UTF-8");
                int length = (int) ((file.length() - ((long) iA)) - 4);
                byte[] bArr5 = new byte[length];
                System.arraycopy(bArr, iA + 4, bArr5, 0, length);
                a aVar = new a(file.getName(), str, length, bArr5);
                fileInputStream.close();
                return aVar;
            }
            System.arraycopy(bArr2, 0, bArr, i11, i12);
            i11 += i12;
            return null;
        }
    }

    private static byte[] i(int i11) {
        return new byte[]{(byte) ((i11 >> 32) & 255), (byte) ((i11 >> 16) & 255), (byte) ((i11 >> 8) & 255), (byte) (i11 & 255)};
    }

    public String e() {
        return this.f90712b;
    }

    public String f() {
        return this.f90711a;
    }

    public int g() {
        return this.f90713c;
    }

    public byte[] h() {
        return this.f90714d;
    }

    public void j(String str) {
        ob0.b.e(str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str, this.f90711a));
            try {
                byte[] bytes = this.f90712b.getBytes("UTF-8");
                int length = bytes.length;
                int length2 = this.f90714d.length;
                int i11 = length + 4;
                byte[] bArr = new byte[i11 + length2];
                System.arraycopy(i(length), 0, bArr, 0, 4);
                System.arraycopy(bytes, 0, bArr, 4, length);
                System.arraycopy(this.f90714d, 0, bArr, i11, length2);
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                fileOutputStream.close();
            } finally {
            }
        } catch (Exception unused) {
        }
    }

    public a(String str) throws Exception {
        this.f90714d = b(ac0.a.e(str.getBytes("UTF-8")));
        this.f90712b = c(f90709e.f());
        byte[] bArr = this.f90714d;
        if (bArr != null) {
            this.f90713c = bArr.length;
        }
        this.f90711a = "block_" + System.currentTimeMillis() + ".dat";
    }
}
