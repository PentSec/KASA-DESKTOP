package ub0;

import android.util.Base64;
import com.tplink.libtputility.log.tiny.bean.LogFactoryBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: LogFactoryPacket.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f90715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f90716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f90717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f90718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f90719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<byte[]> f90720f;

    public b(List<a> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f90715a = (byte) 1;
        this.f90716b = (byte) 0;
        byte[] jsonByte = new LogFactoryBean(list).toJsonByte();
        this.f90718d = jsonByte;
        if (jsonByte != null) {
            this.f90717c = jsonByte.length;
            this.f90720f = new ArrayList();
            for (a aVar : list) {
                if (aVar.h() != null && aVar.g() > 0) {
                    this.f90720f.add(aVar.h());
                    this.f90719e += aVar.g();
                }
            }
        }
    }

    public String a() {
        byte[] bArr = this.f90718d;
        if (bArr == null) {
            return "";
        }
        try {
            int i11 = this.f90717c;
            byte[] bArr2 = new byte[i11 + 4 + this.f90719e];
            bArr2[0] = this.f90715a;
            bArr2[1] = this.f90716b;
            bArr2[2] = (byte) ((i11 >> 8) & 255);
            bArr2[3] = (byte) (i11 & 255);
            System.arraycopy(bArr, 0, bArr2, 4, i11);
            int length = this.f90717c + 4;
            for (byte[] bArr3 : this.f90720f) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            return new String(Base64.encode(bArr2, 2), "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }
}
