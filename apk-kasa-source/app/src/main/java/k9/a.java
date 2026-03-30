package k9;

import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.media.Media;
import java.util.Set;

/* JADX INFO: compiled from: ClipTypePickerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f80705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f80706b;

    public a(boolean z11, boolean z12) {
        this.f80705a = z11;
        this.f80706b = z12;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c
    public void a(z9.a aVar) {
        Set<String> in2 = ((StringSetFilter) aVar.a().get(0)).getIn();
        if (in2 != null) {
            for (String str : in2) {
                if (Media.Status.ready.name().equalsIgnoreCase(str)) {
                    this.f80705a = true;
                } else if (Media.Status.deleted.name().equalsIgnoreCase(str)) {
                    this.f80706b = true;
                }
            }
        }
    }

    public boolean b() {
        return this.f80706b;
    }

    public boolean c() {
        return this.f80705a;
    }

    public void d(boolean z11) {
        this.f80706b = z11;
    }

    public void e(boolean z11) {
        this.f80705a = z11;
    }
}
