package k9;

import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.media.Media;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: ClipTypeSearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends j9.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f80707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f80708b;

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public boolean a() {
        return true;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public String b() {
        return "Clip_Type_Filter";
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public z9.a build() {
        boolean zO = Utils.O(this.f80707a, false);
        boolean zO2 = Utils.O(this.f80708b, false);
        if (!zO && !zO2) {
            return null;
        }
        StringSetFilter stringSetFilter = new StringSetFilter();
        HashSet hashSet = new HashSet();
        if (zO) {
            hashSet.add(Media.Status.ready.name());
        }
        if (zO2) {
            hashSet.add(Media.Status.deleted.name());
        }
        stringSetFilter.setKey("event.cameraEventData.video.status");
        stringSetFilter.setIn(hashSet);
        ArrayList arrayList = new ArrayList();
        arrayList.add(stringSetFilter);
        return new z9.b(arrayList, "Clip_Type_Filter");
    }

    public boolean d() {
        return Utils.O(this.f80708b, false) || Utils.O(this.f80707a, false);
    }

    public void e(Boolean bool) {
        this.f80708b = bool;
    }

    public void f(Boolean bool) {
        this.f80707a = bool;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(a aVar) {
        this.f80708b = Boolean.valueOf(Utils.O(Boolean.valueOf(aVar.b()), false));
        this.f80707a = Boolean.valueOf(Utils.O(Boolean.valueOf(aVar.c()), false));
    }
}
