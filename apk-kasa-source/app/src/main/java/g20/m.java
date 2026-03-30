package g20;

import android.text.TextUtils;
import com.tplink.libtapocameraapi.firmware.FirmwareUpdateLevel;

/* JADX INFO: compiled from: FirmwareInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f76296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f76297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f76298c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f76299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FirmwareUpdateLevel f76300e;

    private int c(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public String a() {
        return this.f76297b;
    }

    public FirmwareUpdateLevel b() {
        return this.f76300e;
    }

    public String d() {
        return this.f76296a;
    }

    public boolean e() {
        return (this.f76296a == null || this.f76297b == null) ? false : true;
    }

    public boolean f() {
        return this.f76298c;
    }

    public void g(String str) {
        this.f76297b = str;
    }

    public void h(String str) {
        this.f76300e = FirmwareUpdateLevel.makeFirmwareUpdateLevel(c(str));
    }

    public void i(String str) {
        this.f76296a = str;
    }

    public void j(boolean z11) {
        this.f76298c = z11;
    }

    public void k(boolean z11) {
        this.f76299d = z11;
    }
}
