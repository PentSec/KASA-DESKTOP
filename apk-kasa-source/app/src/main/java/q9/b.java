package q9;

import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.iot.events.EventType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: VideoClassificationSearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends j9.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f87038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f87039b = new HashSet();

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public boolean a() {
        return true;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public String b() {
        return "Video_Classification_Filter";
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public z9.a build() {
        ArrayList arrayList = new ArrayList();
        if (!this.f87039b.isEmpty()) {
            StringSetFilter stringSetFilter = new StringSetFilter();
            stringSetFilter.setKey("event.cameraEventData.video.classifications.classification");
            stringSetFilter.setIn(this.f87039b);
            arrayList.add(stringSetFilter);
        }
        if (this.f87038a) {
            StringSetFilter stringSetFilter2 = new StringSetFilter();
            stringSetFilter2.setKey("event.name");
            HashSet hashSet = new HashSet();
            hashSet.add(EventType.DEVICE_MOTION_TRIGGERED.getName());
            hashSet.add(EventType.DEVICE_SOUND_TRIGGERED.getName());
            stringSetFilter2.setIn(hashSet);
            arrayList.add(stringSetFilter2);
        }
        return new z9.b(arrayList, "Video_Classification_Filter");
    }

    public boolean d() {
        return this.f87038a || !this.f87039b.isEmpty();
    }

    public void e(Set<String> set) {
        this.f87039b = set;
    }

    public void f(boolean z11) {
        this.f87038a = z11;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(a aVar) {
        this.f87038a = aVar.c();
        this.f87039b = aVar.b();
    }
}
