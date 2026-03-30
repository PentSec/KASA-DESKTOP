package l40;

import com.tplink.libtpappcommonmedia.bean.TPMediaAccountInfo;
import com.tplink.libtpappcommonmedia.cloud.c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TPMediaCloudContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f81723d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, c> f81724a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f81725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f81726c;

    private a() {
    }

    private c a() {
        return this.f81725b;
    }

    public static c b() {
        a aVar = f81723d;
        return aVar.a() != null ? aVar.a() : aVar.f81726c;
    }

    public static void c() {
        f81723d.f81726c = new c(new TPMediaAccountInfo("default_account_id"));
    }
}
