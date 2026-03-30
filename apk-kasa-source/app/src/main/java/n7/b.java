package n7;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.tplink.cloud.context.TCAccountBean;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p7.b;

/* JADX INFO: compiled from: TCAccountContext.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends b.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TCAccountBean f83211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n7.a f83212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l7.a f83213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<a> f83214e;

    /* JADX INFO: compiled from: TCAccountContext.java */
    public interface a {
        void a();
    }

    public b(TCAccountBean tCAccountBean, n7.a aVar) {
        super(new l7.a(new q7.a(aVar)));
        this.f83214e = new ArrayList();
        this.f83211b = tCAccountBean;
        this.f83212c = aVar;
        l7.a aVar2 = (l7.a) this.f86321a;
        this.f83213d = aVar2;
        aVar2.y1(tCAccountBean.getToken());
        if (this.f83211b.getAppServerUrl() == null) {
            this.f83211b.setAppServerUrl(aVar.k());
        }
        this.f83211b.setAppServerMap(aVar.h());
    }

    public void c(a aVar) {
        if (aVar == null) {
            return;
        }
        this.f83214e.add(aVar);
    }

    @Override // p7.b.c, p7.b.C0675b, p7.b.a
    @NonNull
    public <T extends p7.a> T create(@NonNull Class<T> cls) {
        if (!s7.a.class.isAssignableFrom(cls)) {
            return (T) super.create(cls);
        }
        try {
            return cls.getConstructor(b.class).newInstance(this);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        }
    }

    public void d() {
        Iterator it = new ArrayList(this.f83214e).iterator();
        while (it.hasNext()) {
            ((a) it.next()).a();
        }
        this.f83214e.clear();
        l7.a aVar = this.f83213d;
        if (aVar != null) {
            aVar.v1();
        }
    }

    public TCAccountBean e() {
        return this.f83211b;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof b) && this.f83211b != null) {
            b bVar = (b) obj;
            if (bVar.e() != null) {
                if (this == obj) {
                    return true;
                }
                if (!ac0.b.d(this.f83211b.getCloudUserName()) && !ac0.b.d(bVar.e().getCloudUserName())) {
                    return this.f83211b.getCloudUserName().equals(bVar.e().getCloudUserName());
                }
            }
        }
        return false;
    }

    public Map<String, Pair<String, Long>> f() {
        TCAccountBean tCAccountBean = this.f83211b;
        return tCAccountBean == null ? Collections.emptyMap() : tCAccountBean.getAppServerMap().isEmpty() ? this.f83212c.h() : this.f83211b.getAppServerMap();
    }

    public String g() {
        TCAccountBean tCAccountBean = this.f83211b;
        if (tCAccountBean == null) {
            return null;
        }
        return tCAccountBean.getAppServerUrl();
    }

    public String h() {
        TCAccountBean tCAccountBean = this.f83211b;
        return (tCAccountBean == null || tCAccountBean.getAppServerUrl() == null) ? this.f83212c.k() : this.f83211b.getAppServerUrl();
    }

    public l7.a i() {
        return this.f83213d;
    }

    public n7.a j() {
        return this.f83212c;
    }

    public void k(a aVar) {
        if (aVar == null) {
            return;
        }
        this.f83214e.remove(aVar);
    }

    public void l(TCAccountBean tCAccountBean) {
        this.f83211b = tCAccountBean;
        if (tCAccountBean != null) {
            this.f83213d.y1(tCAccountBean.getToken());
        }
    }

    public void m(String str) {
        TCAccountBean tCAccountBean = this.f83211b;
        if (tCAccountBean != null) {
            tCAccountBean.setAppServerUrl(str);
        }
    }
}
