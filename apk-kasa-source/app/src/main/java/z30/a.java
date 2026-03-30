package z30;

import android.os.Bundle;
import android.text.TextUtils;
import b40.f;
import com.tplink.libtpanalytics.bean.GAParams;
import com.tplink.libtpanalytics.core.define.TAException;
import java.util.ArrayList;
import java.util.List;
import w30.e;
import x30.b;

/* JADX INFO: compiled from: TAMGAEvent.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends s30.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f93544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f93545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f93546d;

    public a(e eVar, b bVar) {
        super(eVar);
        this.f93545c = new ArrayList();
        this.f93546d = true;
        this.f93544b = bVar;
    }

    public void b(String str, Bundle bundle) {
        String string = bundle.getString("event_action");
        String string2 = bundle.getString("event_label");
        String string3 = bundle.getString("event_value");
        if (TextUtils.isEmpty(str)) {
            throw new TAException("categoryName required");
        }
        if (TextUtils.isEmpty(string)) {
            throw new TAException("action required");
        }
        GAParams gAParams = new GAParams(str, string);
        if (!TextUtils.isEmpty(string2)) {
            gAParams.setLabel(string2);
        }
        if (!TextUtils.isEmpty(string3)) {
            gAParams.setValue(string3);
        }
        f40.b bVar = new f40.b("ga_event", this.f88681a);
        bVar.d(gAParams);
        d40.b bVarA = f40.a.a(bVar);
        if (bVarA != null) {
            this.f93544b.g(bVarA);
        }
        if (this.f93546d) {
            return;
        }
        f.m().d();
    }

    public void c(String str, Bundle bundle) {
        d(str, bundle, "V1");
    }

    public void d(String str, Bundle bundle, String str2) {
        if (this.f93545c.contains(str2)) {
            return;
        }
        b(str, bundle);
    }

    public void e() {
        this.f93546d = true;
    }

    public void f() {
        this.f93546d = false;
    }
}
