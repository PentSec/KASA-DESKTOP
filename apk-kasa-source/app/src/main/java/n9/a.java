package n9;

import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.iot.events.EventConstants;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: IntelligenceClipPickerViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\"\u0010\u0013\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u0012\u0010\u000bR\"\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u000bR\"\u0010\u0018\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0017\u0010\u000b¨\u0006\u001b"}, d2 = {"Ln9/a;", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpicker/pickers/c;", "Lz9/a;", "notificationSearchContext", "Lpf0/j;", "a", "", "Z", "e", "()Z", "j", "(Z)V", "showPersonDetectedClips", "b", "d", "i", "showMotionDetectedClips", "c", "g", "showBabyCryDetectedClips", "f", "k", "showSoundDetectedClips", "h", "showDoorbellPressDetectedClips", "<init>", "(ZZZZZ)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean showPersonDetectedClips;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean showMotionDetectedClips;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean showBabyCryDetectedClips;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean showSoundDetectedClips;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean showDoorbellPressDetectedClips;

    public a(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.showPersonDetectedClips = z11;
        this.showMotionDetectedClips = z12;
        this.showBabyCryDetectedClips = z13;
        this.showSoundDetectedClips = z14;
        this.showDoorbellPressDetectedClips = z15;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c
    public void a(z9.a notificationSearchContext) {
        kotlin.jvm.internal.j.h(notificationSearchContext, "notificationSearchContext");
        Filter filter = notificationSearchContext.a().get(0);
        kotlin.jvm.internal.j.f(filter, "null cannot be cast to non-null type com.tplinkra.common.listing.StringSetFilter");
        Set<String> in2 = ((StringSetFilter) filter).getIn();
        if (in2 != null) {
            for (String str : in2) {
                if (kotlin.jvm.internal.j.c(EventConstants.Device.NAME_PERSON_DETECTED, str)) {
                    this.showPersonDetectedClips = true;
                } else if (kotlin.jvm.internal.j.c(EventConstants.Device.NAME_MOTION_TRIGGERED, str)) {
                    this.showMotionDetectedClips = true;
                } else if (kotlin.jvm.internal.j.c(EventConstants.Device.NAME_BABY_CRY_DETECTED, str)) {
                    this.showBabyCryDetectedClips = true;
                } else if (kotlin.jvm.internal.j.c(EventConstants.Device.NAME_SOUND_TRIGGERED, str)) {
                    this.showSoundDetectedClips = true;
                } else if (kotlin.jvm.internal.j.c(EventConstants.Device.NAME_RING, str)) {
                    this.showDoorbellPressDetectedClips = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getShowBabyCryDetectedClips() {
        return this.showBabyCryDetectedClips;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getShowDoorbellPressDetectedClips() {
        return this.showDoorbellPressDetectedClips;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShowMotionDetectedClips() {
        return this.showMotionDetectedClips;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getShowPersonDetectedClips() {
        return this.showPersonDetectedClips;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShowSoundDetectedClips() {
        return this.showSoundDetectedClips;
    }

    public final void g(boolean z11) {
        this.showBabyCryDetectedClips = z11;
    }

    public final void h(boolean z11) {
        this.showDoorbellPressDetectedClips = z11;
    }

    public final void i(boolean z11) {
        this.showMotionDetectedClips = z11;
    }

    public final void j(boolean z11) {
        this.showPersonDetectedClips = z11;
    }

    public final void k(boolean z11) {
        this.showSoundDetectedClips = z11;
    }
}
