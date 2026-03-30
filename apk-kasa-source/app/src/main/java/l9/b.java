package l9;

import com.tplinkra.common.listing.StringSetFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: DeviceSearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends j9.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<String> f81763a = new HashSet();

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public boolean a() {
        return true;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public String b() {
        return "Device_filter";
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public z9.a build() {
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("device.deviceId");
        stringSetFilter.setIn(this.f81763a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(stringSetFilter);
        return new z9.b(arrayList, "Device_filter");
    }

    public void d(String str) {
        this.f81763a.add(str);
    }

    public boolean e() {
        return !this.f81763a.isEmpty();
    }

    public void f(String str) {
        this.f81763a.remove(str);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(a aVar) {
        this.f81763a.clear();
        for (String str : aVar.b()) {
            if (aVar.c(str)) {
                this.f81763a.add(str);
            }
        }
    }
}
