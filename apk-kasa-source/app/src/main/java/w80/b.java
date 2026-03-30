package w80;

import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponentBean;
import java.util.List;
import z3.c;

/* JADX INFO: compiled from: RobotDeviceFeatureCache.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c("firmware_version")
    private String f92040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c("component_list")
    private List<RobotComponentBean> f92041b;

    public b(String str, List<RobotComponentBean> list) {
        this.f92040a = str;
        this.f92041b = list;
    }
}
