package t9;

import com.tplinkra.common.listing.StringSetFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: DeviceSearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends r9.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<String> f90020a = new HashSet();

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public boolean a() {
        return true;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public String b() {
        return "Device_filter";
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public z9.a build() {
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("device.deviceId");
        stringSetFilter.setIn(this.f90020a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(stringSetFilter);
        return new z9.b(arrayList, "Device_filter");
    }

    public void d(String str) {
        this.f90020a.add(str);
    }

    public boolean e() {
        return !this.f90020a.isEmpty();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(a aVar) {
        this.f90020a.clear();
        for (String str : aVar.b()) {
            if (aVar.d(str)) {
                this.f90020a.add(str);
            }
        }
    }
}
