package pa;

import com.tplink.hellotp.features.cloudlocalesetting.model.CloudLocaleModel;

/* JADX INFO: compiled from: CloudLocaleUIHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f86369a;

    public d(b bVar) {
        this.f86369a = bVar;
    }

    private String a(String str) {
        return str.split("-")[0];
    }

    public String b(String str) {
        if (str == null) {
            return "";
        }
        String strA = a(str);
        CloudLocaleModel cloudLocaleModelD = this.f86369a.j(str) ? this.f86369a.d(str) : this.f86369a.i(strA) ? this.f86369a.f(strA) : null;
        return cloudLocaleModelD == null ? "" : cloudLocaleModelD.getDisplayName();
    }
}
