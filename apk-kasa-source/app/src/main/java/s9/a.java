package s9;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.media.Media;
import com.tplinkra.iot.events.EventType;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: ClipTypePickerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f88808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f88809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f88810c;

    public a(boolean z11, boolean z12, boolean z13) {
        this.f88808a = z11;
        this.f88809b = z12;
        this.f88810c = z13;
    }

    @Nullable
    private Filter b(List<Filter> list, String str) {
        if (list != null && !list.isEmpty()) {
            for (Filter filter : list) {
                if (str.equalsIgnoreCase(filter.getKey())) {
                    return filter;
                }
            }
        }
        return null;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e
    public void a(z9.a aVar) {
        Set<String> in2;
        Set<String> in3;
        Filter filterB = b(aVar.a(), "event.cameraEventData.video.status");
        if (filterB != null && (in3 = ((StringSetFilter) filterB).getIn()) != null) {
            for (String str : in3) {
                if (Media.Status.ready.name().equalsIgnoreCase(str)) {
                    this.f88809b = true;
                } else if (Media.Status.expired.name().equalsIgnoreCase(str)) {
                    this.f88810c = true;
                }
            }
        }
        Filter filterB2 = b(aVar.a(), "event.name");
        if (filterB2 == null || (in2 = ((StringSetFilter) filterB2).getIn()) == null) {
            return;
        }
        Iterator<String> it = in2.iterator();
        while (it.hasNext()) {
            if (EventType.DEVICE_MANUAL_RECORDING.getName().equalsIgnoreCase(it.next())) {
                this.f88808a = true;
            }
        }
    }

    public boolean c() {
        return this.f88810c;
    }

    public boolean d() {
        return this.f88808a;
    }

    public boolean e() {
        return this.f88809b;
    }

    public void f(boolean z11) {
        this.f88810c = z11;
    }

    public void g(boolean z11) {
        this.f88808a = z11;
    }

    public void h(boolean z11) {
        this.f88809b = z11;
    }
}
