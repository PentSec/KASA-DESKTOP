package nt;

import com.tplink.iot.cloud.bean.cloudvideo.common.RemovedDevice;
import com.tplink.iot.cloud.bean.cloudvideo.result.DowngradeInfoResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DowngradeInfoBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f83629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f83631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f83632e;

    public static f a(DowngradeInfoResult downgradeInfoResult) {
        if (downgradeInfoResult == null) {
            return null;
        }
        if (downgradeInfoResult.getDowngradeHandled() == null) {
            if (downgradeInfoResult.getDowngradeToHandle() == null) {
                return null;
            }
            f fVar = new f();
            fVar.h(false);
            fVar.k(downgradeInfoResult.getDowngradeToHandle().getSubscriptionId());
            fVar.i(downgradeInfoResult.getDowngradeToHandle().getNewDeviceNum());
            return fVar;
        }
        f fVar2 = new f();
        fVar2.h(true);
        fVar2.k(downgradeInfoResult.getDowngradeHandled().getSubscriptionId());
        fVar2.i(downgradeInfoResult.getDowngradeHandled().getNewDeviceNum());
        fVar2.g(downgradeInfoResult.getDowngradeHandled().getDeviceRemovalTime());
        ArrayList arrayList = new ArrayList();
        if (downgradeInfoResult.getDowngradeHandled().getRemovedDeviceList() != null) {
            Iterator<RemovedDevice> it = downgradeInfoResult.getDowngradeHandled().getRemovedDeviceList().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getDeviceId());
            }
        }
        fVar2.j(arrayList);
        return fVar2;
    }

    public long b() {
        return this.f83631d;
    }

    public int c() {
        return this.f83630c;
    }

    public List<String> d() {
        return this.f83632e;
    }

    public String e() {
        return this.f83629b;
    }

    public boolean f() {
        return this.f83628a;
    }

    public void g(long j11) {
        this.f83631d = j11;
    }

    public void h(boolean z11) {
        this.f83628a = z11;
    }

    public void i(int i11) {
        this.f83630c = i11;
    }

    public void j(List<String> list) {
        this.f83632e = list;
    }

    public void k(String str) {
        this.f83629b = str;
    }
}
