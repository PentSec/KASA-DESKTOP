package bl;

import com.tplink.hellotp.features.onboarding.wifisetup.networklist.NetworkListAdapter;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: NetworkItemFooterViewImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements d {
    @Override // bl.d
    public int a() {
        return h.icon_add_black;
    }

    @Override // bl.d
    public int b() {
        return NetworkListAdapter.f19896g;
    }

    @Override // bl.d
    public int d() {
        return h.icon_arrow_right;
    }

    @Override // bl.d
    public int e() {
        return 0;
    }

    @Override // bl.d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Integer c() {
        return Integer.valueOf(p.choose_network_join_other_network);
    }

    @Override // bl.d
    public Object getData() {
        return null;
    }
}
