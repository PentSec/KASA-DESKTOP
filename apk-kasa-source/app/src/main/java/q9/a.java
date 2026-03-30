package q9;

import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.StringSetFilter;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: VideoClassificationPickerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f87036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f87037b = new HashSet();

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c
    public void a(z9.a aVar) {
        for (Filter filter : aVar.a()) {
            if ("event.cameraEventData.video.classifications.classification".equalsIgnoreCase(filter.getKey())) {
                this.f87037b = ((StringSetFilter) filter).getIn();
            } else if ("event.name".equalsIgnoreCase(filter.getKey())) {
                this.f87036a = true;
            }
        }
    }

    public Set<String> b() {
        return this.f87037b;
    }

    public boolean c() {
        return this.f87036a;
    }

    public void d(boolean z11) {
        this.f87036a = z11;
    }
}
