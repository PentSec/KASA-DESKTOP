package nt;

import com.tplink.iot.model.home.HomeCacheBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: HomeCacheListBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<HomeCacheBean> f83633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f83634b;

    public h(List<HomeCacheBean> list, boolean z11) {
        ArrayList arrayList = new ArrayList();
        this.f83633a = arrayList;
        arrayList.clear();
        this.f83633a.addAll(list);
        this.f83634b = z11;
    }

    public List<HomeCacheBean> a() {
        return this.f83633a;
    }

    public boolean b() {
        return this.f83634b;
    }
}
