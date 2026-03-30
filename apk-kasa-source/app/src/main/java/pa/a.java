package pa;

import androidx.annotation.WorkerThread;
import com.tplink.hellotp.features.cloudlocalesetting.model.CloudLocaleList;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: compiled from: CloudLocaleDownloadHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends jo.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f86362d = "a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f86363c;

    public a(jo.a aVar) {
        super(aVar);
    }

    @Override // jo.b
    public String d() {
        return "https://assets.tplinkra.com/datasets/locales.json";
    }

    @Override // jo.b
    public String e() {
        return "https://assets.tplinkra.com/datasets/locales.md5";
    }

    @Override // jo.b
    public void f(String str, String str2) {
        int version;
        CloudLocaleList cloudLocaleList = (CloudLocaleList) Utils.C(str, CloudLocaleList.class);
        if (cloudLocaleList == null || (version = cloudLocaleList.getVersion()) <= this.f86363c.c() || cloudLocaleList.getSupportedLocaleList() == null) {
            return;
        }
        r.a(f86362d, "Download cloud locale file succeed.");
        this.f86363c.k(version, cloudLocaleList.getSupportedLocaleList(), str2);
    }

    @WorkerThread
    public void h(b bVar) {
        this.f86363c = bVar;
        a();
    }
}
