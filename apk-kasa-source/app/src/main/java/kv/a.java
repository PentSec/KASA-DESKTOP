package kv;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BaseTipManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, b> f81608a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f81609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f81610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f81611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f81612e;

    private void d() {
        String strA;
        b bVar;
        if (this.f81609b) {
            return;
        }
        synchronized (this.f81608a) {
            if (this.f81608a.size() > 0 && (strA = c.a(this.f81608a)) != null && (bVar = this.f81608a.get(strA)) != null) {
                this.f81612e = strA;
                this.f81611d = bVar;
                this.f81610c = true;
                bVar.show();
            }
        }
    }

    public void a() {
        this.f81609b = true;
    }

    public boolean b() {
        return this.f81609b;
    }

    public void c() {
        this.f81610c = false;
        String str = this.f81612e;
        if (str != null) {
            this.f81608a.remove(str);
        }
        b bVar = this.f81611d;
        if (bVar != null) {
            bVar.clear();
            this.f81611d = null;
        }
        d();
    }

    protected void e(b bVar) {
        if (bVar == null || TextUtils.isEmpty(bVar.getFlag())) {
            return;
        }
        synchronized (this.f81608a) {
            this.f81608a.put(bVar.getFlag(), bVar);
        }
        if (this.f81609b) {
            return;
        }
        if (!this.f81610c) {
            d();
        } else if (bVar.getFlag().equals(this.f81612e)) {
            this.f81611d = bVar;
            bVar.show();
        }
    }

    public void f() {
        this.f81609b = false;
        c();
    }
}
