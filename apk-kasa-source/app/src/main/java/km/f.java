package km;

import android.content.res.Resources;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;

/* JADX INFO: compiled from: SmartActionsUIHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkm/f;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: km.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartActionsUIHelper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J!\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lkm/f$a;", "", "Landroid/content/res/Resources;", "resources", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "", "a", "", "mins", "b", "(Landroid/content/res/Resources;Ljava/lang/Integer;)Ljava/lang/String;", "fromSchedule", "toSchedule", "c", "DEFAULT_MAX_RULES_ENABLED", "I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: km.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SmartActionsUIHelper.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0584a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f81110a;

            static {
                int[] iArr = new int[Schedule.TimeOption.values().length];
                try {
                    iArr[Schedule.TimeOption.SUNRISE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Schedule.TimeOption.SUNSET.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f81110a = iArr;
            }
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final String a(Resources resources, Schedule schedule) {
            Schedule.TimeOption timeOption = schedule.getTimeOption();
            int i11 = timeOption == null ? -1 : C0584a.f81110a[timeOption.ordinal()];
            if (i11 == 1) {
                String string = resources.getString(p.event_sunrise);
                j.g(string, "resources.getString(R.string.event_sunrise)");
                return string;
            }
            if (i11 != 2) {
                return b(resources, schedule.getMin());
            }
            String string2 = resources.getString(p.event_sunset);
            j.g(string2, "resources.getString(R.string.event_sunset)");
            return string2;
        }

        private final String b(Resources resources, Integer mins) {
            TpTime tpTimeA = TpTime.a(mins != null ? mins.intValue() : 0L);
            String string = tpTimeA.f71900c == 2 ? resources.getString(p.device_list_time_pm_uppercase) : resources.getString(p.device_list_time_am_uppercase);
            j.g(string, "if (time.period == 2)\n  …e_list_time_am_uppercase)");
            return tpTimeA + string;
        }

        public final String c(Resources resources, Schedule fromSchedule, Schedule toSchedule) {
            j.h(resources, "resources");
            if (fromSchedule == null || toSchedule == null) {
                return "";
            }
            return a(resources, fromSchedule) + " - " + a(resources, toSchedule);
        }

        private Companion() {
        }
    }
}
