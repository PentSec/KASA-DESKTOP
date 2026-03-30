package ma;

import android.text.TextUtils;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRClientItemViewModel;
import com.tplinkra.iot.devices.router.impl.Client;
import ka.b;

/* JADX INFO: compiled from: SRBlockedClientItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f82629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f82630b;

    public static a a(SRClientItemViewModel sRClientItemViewModel) {
        a aVar = new a();
        aVar.f(TextUtils.isEmpty(sRClientItemViewModel.f()) ? sRClientItemViewModel.c() : sRClientItemViewModel.f());
        aVar.e(sRClientItemViewModel.b());
        return aVar;
    }

    public static a b(Client client) {
        a aVar = new a();
        aVar.f(TextUtils.isEmpty(client.getNickname()) ? client.getHostname() : client.getNickname());
        aVar.e(client.getMacAddress());
        return aVar;
    }

    public String c() {
        return this.f82630b;
    }

    public String d() {
        return this.f82629a;
    }

    public void e(String str) {
        this.f82630b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.f82630b;
        String str2 = ((a) obj).f82630b;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public void f(String str) {
        this.f82629a = str;
    }

    public int hashCode() {
        String str = this.f82630b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
