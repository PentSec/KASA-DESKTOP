package mt;

import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libiotcloud.bean.familymanager.DeviceBean;
import java.util.List;

/* JADX INFO: compiled from: GroupDeviceListBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<DeviceBean> f83003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<GroupInfo> f83004b;

    public a() {
    }

    public int a() {
        List<DeviceBean> list = this.f83003a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<DeviceBean> b() {
        return this.f83003a;
    }

    public List<GroupInfo> c() {
        return this.f83004b;
    }

    public int d() {
        List<GroupInfo> list = this.f83004b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int e() {
        return a() + d();
    }

    public a(List<DeviceBean> list, List<GroupInfo> list2) {
        this.f83003a = list;
        this.f83004b = list2;
    }
}
