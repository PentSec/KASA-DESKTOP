package n20;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapocameranetwork.model.TamperDetectConfig;

/* JADX INFO: compiled from: TamperSetting.java */
/* JADX INFO: loaded from: classes6.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f83168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f83169c;

    public x a() {
        x xVar = new x();
        xVar.f83169c = this.f83169c;
        xVar.f83167a = this.f83167a;
        xVar.f83168b = this.f83168b;
        return xVar;
    }

    public String b() {
        return this.f83168b;
    }

    public boolean c() {
        return this.f83167a;
    }

    public void d(String str) {
        this.f83169c = str;
    }

    public void e(boolean z11) {
        this.f83167a = z11;
    }

    public void f(String str) {
        this.f83168b = str;
    }

    public TamperDetectConfig g() {
        Integer.valueOf(ExifInterface.GPS_MEASUREMENT_2D).intValue();
        return new TamperDetectConfig(this.f83169c, this.f83167a ? "on" : "off", this.f83168b);
    }

    public String toString() {
        return "TamperSetting{enabled=" + this.f83167a + ", sensitivity='" + this.f83168b + "', digitalSensitivity=" + this.f83169c + '}';
    }
}
