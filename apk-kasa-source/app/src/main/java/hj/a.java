package hj;

import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ChildSelectHubItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f77349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f77350b;

    public a(DeviceContext deviceContext) {
        this.f77349a = deviceContext;
        this.f77350b = deviceContext.getDeviceAlias();
    }

    public static List<a> a(List<DeviceContext> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(it.next()));
        }
        return arrayList;
    }

    public DeviceContext b() {
        return this.f77349a;
    }

    public String c() {
        return this.f77350b;
    }

    public boolean d() {
        return gj.a.a(this.f77349a);
    }
}
