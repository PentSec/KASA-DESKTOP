package s9;

import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.media.Media;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.events.EventType;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: ClipTypeSearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends r9.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f88811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f88812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f88813c;

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public boolean a() {
        return true;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public String b() {
        return "Clip_Type_Filter";
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public z9.a build() {
        boolean zO = Utils.O(this.f88811a, false);
        boolean zO2 = Utils.O(this.f88812b, false);
        boolean zO3 = Utils.O(this.f88813c, false);
        if (!zO2 && !zO3 && !zO) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (zO2 || zO3) {
            StringSetFilter stringSetFilter = new StringSetFilter();
            HashSet hashSet = new HashSet();
            if (zO2) {
                hashSet.add(Media.Status.ready.name());
            }
            if (zO3) {
                hashSet.add(Media.Status.expired.name());
            }
            stringSetFilter.setKey("event.cameraEventData.video.status");
            stringSetFilter.setIn(hashSet);
            arrayList.add(stringSetFilter);
        }
        if (zO) {
            StringSetFilter stringSetFilter2 = new StringSetFilter();
            HashSet hashSet2 = new HashSet();
            hashSet2.add(EventType.DEVICE_MANUAL_RECORDING.getName());
            stringSetFilter2.setKey("event.name");
            stringSetFilter2.setIn(hashSet2);
            arrayList.add(stringSetFilter2);
        }
        return new z9.b(arrayList, "Clip_Type_Filter");
    }

    public boolean d() {
        return Utils.O(this.f88811a, false) || Utils.O(this.f88813c, false) || Utils.O(this.f88812b, false);
    }

    public void e(Boolean bool) {
        this.f88813c = bool;
    }

    public void f(Boolean bool) {
        this.f88811a = bool;
    }

    public void g(Boolean bool) {
        this.f88812b = bool;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(a aVar) {
        this.f88811a = Boolean.valueOf(Utils.O(Boolean.valueOf(aVar.d()), false));
        this.f88813c = Boolean.valueOf(Utils.O(Boolean.valueOf(aVar.c()), false));
        this.f88812b = Boolean.valueOf(Utils.O(Boolean.valueOf(aVar.e()), false));
    }
}
