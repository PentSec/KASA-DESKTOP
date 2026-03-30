package n9;

import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;

/* JADX INFO: compiled from: IntelligenceClipTypeSearchContextBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016R$\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011R$\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R$\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011¨\u0006\""}, d2 = {"Ln9/l;", "Lj9/a;", "Ln9/a;", "", "b", "Lz9/a;", "build", "", "a", "viewModel", "Lpf0/j;", "j", "d", "Ljava/lang/Boolean;", "getShowPersonDetectedClips", "()Ljava/lang/Boolean;", "h", "(Ljava/lang/Boolean;)V", "showPersonDetectedClips", "getShowMotionDetectedClips", "g", "showMotionDetectedClips", "c", "getShowBabyCryDetectedClips", "e", "showBabyCryDetectedClips", "getShowSoundDetectedClips", "i", "showSoundDetectedClips", "getShowDoorbellPressDetectedClips", "f", "showDoorbellPressDetectedClips", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class l extends j9.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Boolean showPersonDetectedClips;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Boolean showMotionDetectedClips;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Boolean showBabyCryDetectedClips;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Boolean showSoundDetectedClips;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Boolean showDoorbellPressDetectedClips;

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public boolean a() {
        return true;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public String b() {
        return "Intelligence_Classification_Filter";
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public z9.a build() {
        Boolean bool = this.showPersonDetectedClips;
        Boolean bool2 = this.showMotionDetectedClips;
        Boolean bool3 = this.showBabyCryDetectedClips;
        Boolean bool4 = this.showSoundDetectedClips;
        Boolean bool5 = this.showDoorbellPressDetectedClips;
        if (bool != null && bool2 != null && bool3 != null && bool4 != null && bool5 != null) {
            bool5.booleanValue();
            bool4.booleanValue();
            bool3.booleanValue();
            bool2.booleanValue();
            bool.booleanValue();
        }
        StringSetFilter stringSetFilter = new StringSetFilter();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Boolean bool6 = this.showPersonDetectedClips;
        Boolean bool7 = Boolean.TRUE;
        if (kotlin.jvm.internal.j.c(bool6, bool7)) {
            linkedHashSet.add(EventConstants.Device.NAME_PERSON_DETECTED);
        }
        if (kotlin.jvm.internal.j.c(this.showMotionDetectedClips, bool7)) {
            linkedHashSet.add(EventConstants.Device.NAME_MOTION_TRIGGERED);
        }
        if (kotlin.jvm.internal.j.c(this.showBabyCryDetectedClips, bool7)) {
            linkedHashSet.add(EventConstants.Device.NAME_BABY_CRY_DETECTED);
        }
        if (kotlin.jvm.internal.j.c(this.showSoundDetectedClips, bool7)) {
            linkedHashSet.add(EventConstants.Device.NAME_SOUND_TRIGGERED);
        }
        if (kotlin.jvm.internal.j.c(this.showDoorbellPressDetectedClips, bool7)) {
            linkedHashSet.add(EventConstants.Device.NAME_RING);
        }
        stringSetFilter.setKey("searchTags");
        stringSetFilter.setIn(linkedHashSet);
        ArrayList arrayList = new ArrayList();
        arrayList.add(stringSetFilter);
        return new z9.b(arrayList, "Intelligence_Classification_Filter");
    }

    public boolean d() {
        Boolean bool = this.showPersonDetectedClips;
        if (!(bool != null ? bool.booleanValue() : false)) {
            Boolean bool2 = this.showMotionDetectedClips;
            if (!(bool2 != null ? bool2.booleanValue() : false)) {
                Boolean bool3 = this.showBabyCryDetectedClips;
                if (!(bool3 != null ? bool3.booleanValue() : false)) {
                    Boolean bool4 = this.showSoundDetectedClips;
                    if (!(bool4 != null ? bool4.booleanValue() : false)) {
                        Boolean bool5 = this.showDoorbellPressDetectedClips;
                        if (!(bool5 != null ? bool5.booleanValue() : false)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public final void e(Boolean bool) {
        this.showBabyCryDetectedClips = bool;
    }

    public final void f(Boolean bool) {
        this.showDoorbellPressDetectedClips = bool;
    }

    public final void g(Boolean bool) {
        this.showMotionDetectedClips = bool;
    }

    public final void h(Boolean bool) {
        this.showPersonDetectedClips = bool;
    }

    public final void i(Boolean bool) {
        this.showSoundDetectedClips = bool;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void c(a viewModel) {
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        this.showPersonDetectedClips = Boolean.valueOf(viewModel.getShowPersonDetectedClips());
        this.showMotionDetectedClips = Boolean.valueOf(viewModel.getShowMotionDetectedClips());
        this.showBabyCryDetectedClips = Boolean.valueOf(viewModel.getShowBabyCryDetectedClips());
        this.showSoundDetectedClips = Boolean.valueOf(viewModel.getShowSoundDetectedClips());
        this.showDoorbellPressDetectedClips = Boolean.valueOf(viewModel.getShowDoorbellPressDetectedClips());
    }
}
