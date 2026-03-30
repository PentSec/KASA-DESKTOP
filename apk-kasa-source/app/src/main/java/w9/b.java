package w9;

import com.tplinkra.common.listing.StringSetFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: VideoClassificationSearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends r9.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<String> f92045a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f92046b = new HashSet();

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public boolean a() {
        return true;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public String b() {
        return "Video_Classification_Filter";
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public z9.a build() {
        ArrayList arrayList = new ArrayList();
        if (!this.f92046b.isEmpty()) {
            StringSetFilter stringSetFilter = new StringSetFilter();
            stringSetFilter.setKey("event.cameraEventData.video.classifications.classification");
            stringSetFilter.setIn(this.f92046b);
            arrayList.add(stringSetFilter);
        }
        if (!this.f92045a.isEmpty()) {
            StringSetFilter stringSetFilter2 = new StringSetFilter();
            stringSetFilter2.setKey("event.name");
            stringSetFilter2.setIn(this.f92045a);
            arrayList.add(stringSetFilter2);
        }
        return new z9.b(arrayList, "Video_Classification_Filter");
    }

    public boolean d() {
        return (this.f92045a.isEmpty() && this.f92046b.isEmpty()) ? false : true;
    }

    public void e(Set<String> set) {
        this.f92046b = set;
    }

    public void f(Set<String> set) {
        this.f92045a = set;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(a aVar) {
        this.f92045a = aVar.c();
        this.f92046b = aVar.g();
    }
}
