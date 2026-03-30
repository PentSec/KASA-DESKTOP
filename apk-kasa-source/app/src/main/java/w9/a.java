package w9;

import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.StringSetFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: VideoClassificationPickerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<String> f92042a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f92043b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<x9.a> f92044c = new ArrayList();

    private int e() {
        Iterator<x9.a> it = this.f92044c.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getModel().getIsAvailableToUser()) {
                i11++;
            }
        }
        return i11;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e
    public void a(z9.a aVar) {
        for (Filter filter : aVar.a()) {
            if ("event.cameraEventData.video.classifications.classification".equalsIgnoreCase(filter.getKey())) {
                this.f92043b = ((StringSetFilter) filter).getIn();
            } else if ("event.name".equalsIgnoreCase(filter.getKey())) {
                this.f92042a = ((StringSetFilter) filter).getIn();
            }
        }
    }

    public boolean b() {
        return d() == 0 || d() == e();
    }

    public Set<String> c() {
        return this.f92042a;
    }

    public int d() {
        Set<String> set = this.f92043b;
        int size = set == null ? 0 : set.size();
        Set<String> set2 = this.f92042a;
        return size + (set2 != null ? set2.size() : 0);
    }

    public List<x9.a> f() {
        return this.f92044c;
    }

    public Set<String> g() {
        return this.f92043b;
    }

    public void h(List<x9.a> list) {
        this.f92044c = list;
    }
}
