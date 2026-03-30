package m4;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* JADX INFO: compiled from: QRCode.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Mode f82501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ErrorCorrectionLevel f82502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l4.a f82503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82504d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f82505e;

    public static boolean b(int i11) {
        return i11 >= 0 && i11 < 8;
    }

    public a a() {
        return this.f82505e;
    }

    public void c(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f82502b = errorCorrectionLevel;
    }

    public void d(int i11) {
        this.f82504d = i11;
    }

    public void e(a aVar) {
        this.f82505e = aVar;
    }

    public void f(Mode mode) {
        this.f82501a = mode;
    }

    public void g(l4.a aVar) {
        this.f82503c = aVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f82501a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f82502b);
        sb2.append("\n version: ");
        sb2.append(this.f82503c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f82504d);
        if (this.f82505e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f82505e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
