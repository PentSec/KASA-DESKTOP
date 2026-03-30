package oa;

import com.tplinkra.iot.devices.rangeextender.model.AccessControlInfo;

/* JADX INFO: compiled from: BlockViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f84011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f84012b;

    public static a a(AccessControlInfo accessControlInfo) {
        a aVar = new a();
        aVar.e(accessControlInfo.getName());
        aVar.d(accessControlInfo.getMacAddress());
        return aVar;
    }

    public String b() {
        return this.f84012b;
    }

    public String c() {
        return this.f84011a;
    }

    public void d(String str) {
        this.f84012b = str;
    }

    public void e(String str) {
        this.f84011a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.f84012b;
        String str2 = ((a) obj).f84012b;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        String str = this.f84012b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
