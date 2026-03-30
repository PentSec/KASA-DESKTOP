package pb;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import u7.e;
import u7.h;

/* JADX INFO: compiled from: CustomizeIconImageResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J%\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004J$\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0007H\u0007R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0019"}, d2 = {"Lpb/a;", "", "Landroid/content/Context;", "context", "", "baseResName", "suffix", "", "e", "a", "resId", "g", "(Landroid/content/Context;Ljava/lang/Integer;)Ljava/lang/String;", "drawableName", "f", "iconKey", "Landroid/graphics/drawable/StateListDrawable;", "b", "drawableState", "c", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "kasaUserFormFactors", "<init>", "(Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f86401c = a.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashMap<String, Integer> f86402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f86403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f86404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<String> f86405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<String> f86406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final HashMap<Integer, List<String>> f86407i;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final KasaUserFormFactors kasaUserFormFactors;

    static {
        int i11 = h.icon_kp400;
        f86402d = i0.g(pf0.h.a("icon_sp", Integer.valueOf(h.icon_sp)), pf0.h.a("icon_lb", Integer.valueOf(h.icon_lb)), pf0.h.a("icon_sw", Integer.valueOf(h.icon_sw)), pf0.h.a("icon_generic_sensor_big", Integer.valueOf(h.icon_generic_sensor_big)), pf0.h.a("icon_hs107", Integer.valueOf(h.icon_hs107)), pf0.h.a("icon_hs300", Integer.valueOf(h.icon_hs300)), pf0.h.a("icon_kp303", Integer.valueOf(h.icon_kp303)), pf0.h.a("icon_kc", Integer.valueOf(h.icon_kc)), pf0.h.a("icon_kp200", Integer.valueOf(h.icon_kp200)), pf0.h.a("icon_kp400", Integer.valueOf(i11)), pf0.h.a("icon_kp401", Integer.valueOf(i11)), pf0.h.a("icon_kp401", Integer.valueOf(i11)), pf0.h.a("icon_ep40", Integer.valueOf(i11)), pf0.h.a("icon_ep40a", Integer.valueOf(h.icon_ep40a)), pf0.h.a("icon_lb_200_series", Integer.valueOf(h.icon_lb_200_series)), pf0.h.a("icon_ms_100", Integer.valueOf(h.icon_ms_100)), pf0.h.a("icon_outdoor_camera", Integer.valueOf(h.icon_outdoor_camera)), pf0.h.a("icon_battery_camera", Integer.valueOf(h.icon_battery_camera)), pf0.h.a("icon_battery_camera_lite", Integer.valueOf(h.icon_battery_camera_lite)), pf0.h.a("icon_spot_camera", Integer.valueOf(h.icon_spot_camera)), pf0.h.a("icon_pan_tilt_camera", Integer.valueOf(h.icon_pan_tilt_camera)), pf0.h.a("icon_camera_hub", Integer.valueOf(h.icon_hub)), pf0.h.a("icon_camera_hub_lite", Integer.valueOf(h.icon_hub_lite)), pf0.h.a("icon_outdoor_camera_420ws", Integer.valueOf(h.icon_outdoor_camera_420ws)), pf0.h.a("icon_doorbell_camera", Integer.valueOf(h.icon_doorbell_camera)), pf0.h.a("icon_re", Integer.valueOf(h.icon_re)), pf0.h.a("icon_sd", Integer.valueOf(h.icon_sd)), pf0.h.a("icon_ks220m", Integer.valueOf(h.icon_ks220m)), pf0.h.a("icon_ks200m", Integer.valueOf(h.icon_ks200m)), pf0.h.a("icon_ks200", Integer.valueOf(h.icon_ks200)), pf0.h.a("icon_ks220", Integer.valueOf(h.icon_ks220)), pf0.h.a("icon_sp_mini", Integer.valueOf(h.icon_sp_mini)), pf0.h.a("icon_sr", Integer.valueOf(h.icon_sr)), pf0.h.a("icon_tws", Integer.valueOf(h.icon_tws)), pf0.h.a("re270", Integer.valueOf(h.icon_re270)), pf0.h.a("icon_zdevice_lb", Integer.valueOf(h.icon_zdevice_lb)), pf0.h.a("icon_door_lock", Integer.valueOf(h.icon_door_lock)), pf0.h.a("icon_motion_sensor", Integer.valueOf(h.icon_motion_sensor)), pf0.h.a("icon_generic_sensor", Integer.valueOf(h.icon_generic_sensor)), pf0.h.a("icon_bulb", Integer.valueOf(h.icon_bulb)), pf0.h.a("icon_cfl", Integer.valueOf(h.icon_cfl)), pf0.h.a("icon_fllamp", Integer.valueOf(h.icon_fllamp)), pf0.h.a("icon_lamp", Integer.valueOf(h.icon_lamp)), pf0.h.a("icon_heater", Integer.valueOf(h.icon_heater)), pf0.h.a("icon_radiator", Integer.valueOf(h.icon_radiator)), pf0.h.a("icon_humidifier", Integer.valueOf(h.icon_humidifier)), pf0.h.a("icon_ac", Integer.valueOf(h.icon_ac)), pf0.h.a("icon_fan", Integer.valueOf(h.icon_fan)), pf0.h.a("icon_boxfan", Integer.valueOf(h.icon_boxfan)), pf0.h.a("icon_powercord", Integer.valueOf(h.icon_powercord)), pf0.h.a("icon_kettle", Integer.valueOf(h.icon_kettle)), pf0.h.a("icon_cooker", Integer.valueOf(h.icon_cooker)), pf0.h.a("icon_fishtank", Integer.valueOf(h.icon_fishtank)), pf0.h.a("icon_radio", Integer.valueOf(h.icon_radio)), pf0.h.a("icon_curlingiron", Integer.valueOf(h.icon_curlingiron)), pf0.h.a("icon_xmastree", Integer.valueOf(h.icon_xmastree)), pf0.h.a("icon_xmaslites", Integer.valueOf(h.icon_xmaslites)), pf0.h.a("icon_xmasgnome", Integer.valueOf(h.icon_xmasgnome)), pf0.h.a("icon_lamp_modern", Integer.valueOf(h.icon_lamp_modern)), pf0.h.a("icon_lamp_traditional", Integer.valueOf(h.icon_lamp_traditional)), pf0.h.a("icon_desklamp", Integer.valueOf(h.icon_desklamp)), pf0.h.a("icon_desklamp_modern", Integer.valueOf(h.icon_desk_lamp_modern)), pf0.h.a("icon_fllamp_modern_1", Integer.valueOf(h.icon_floor_lamp_modern_1)), pf0.h.a("icon_fllamp_modern_2", Integer.valueOf(h.icon_floor_lamp_modern_2)), pf0.h.a("icon_pendant_light", Integer.valueOf(h.icon_pendant_light)), pf0.h.a("icon_track_light", Integer.valueOf(h.icon_track_light)), pf0.h.a("icon_pendant_light_triplet", Integer.valueOf(h.icon_pendant_light_triplet)), pf0.h.a("fixture", Integer.valueOf(h.icon_fixture)), pf0.h.a("icon_ceiling_fan", Integer.valueOf(h.icon_ceiling_fan)), pf0.h.a("icon_ceiling_fan_modern", Integer.valueOf(h.icon_ceiling_fan_modern)), pf0.h.a("icon_flourescent_ballast", Integer.valueOf(h.icon_flourescent_ballast)), pf0.h.a("icon_bollard_light", Integer.valueOf(h.icon_bollard_light)), pf0.h.a("icon_pathway_light", Integer.valueOf(h.icon_pathway_light)), pf0.h.a("icon_fountain", Integer.valueOf(h.icon_fountain)), pf0.h.a("icon_snowman", Integer.valueOf(h.icon_snowman)), pf0.h.a("icon_garage_door", Integer.valueOf(h.icon_garage_door)), pf0.h.a("icon_sliding_door", Integer.valueOf(h.icon_sliding_door)), pf0.h.a("icon_slab_door", Integer.valueOf(h.icon_slab_door)), pf0.h.a("icon_shaker_door", Integer.valueOf(h.icon_shaker_door)), pf0.h.a("icon_paneled_door", Integer.valueOf(h.icon_paneled_door)), pf0.h.a("icon_sash_window", Integer.valueOf(h.icon_sash_window)), pf0.h.a("icon_casement_window", Integer.valueOf(h.icon_casement_window)), pf0.h.a("icon_sliding_window", Integer.valueOf(h.icon_sliding_window)), pf0.h.a("icon_gate", Integer.valueOf(h.icon_gate)), pf0.h.a("icon_cupboard", Integer.valueOf(h.icon_cupboard)), pf0.h.a("icon_safe", Integer.valueOf(h.icon_safe)), pf0.h.a("icon_light_strip", Integer.valueOf(h.icon_light_strip)), pf0.h.a("icon_wall_cabinet", Integer.valueOf(h.icon_wall_cabinet)), pf0.h.a("icon_hallway", Integer.valueOf(h.icon_hallway)), pf0.h.a("icon_wall_mirror", Integer.valueOf(h.icon_wall_mirror)), pf0.h.a("icon_television", Integer.valueOf(h.icon_television)), pf0.h.a("icon_staircase", Integer.valueOf(h.icon_staircase)), pf0.h.a("icon_steps", Integer.valueOf(h.icon_steps)), pf0.h.a("icon_mini_bar", Integer.valueOf(h.icon_mini_bar)), pf0.h.a("icon_couch", Integer.valueOf(h.icon_couch)), pf0.h.a("icon_aquarium", Integer.valueOf(h.icon_aquarium)));
        List<String> listL = r.l("on", "blue");
        f86403e = listL;
        List<String> listL2 = r.l("off", "gray");
        f86404f = listL2;
        List<String> listD = q.d("triggered");
        f86405g = listD;
        List<String> listD2 = q.d("jammed");
        f86406h = listD2;
        f86407i = i0.g(pf0.h.a(Integer.valueOf(R.attr.state_activated), listL), pf0.h.a(-16843518, listL2), pf0.h.a(Integer.valueOf(e.state_triggered), listD), pf0.h.a(Integer.valueOf(e.state_error), listD2));
    }

    public a(KasaUserFormFactors kasaUserFormFactors) {
        j.h(kasaUserFormFactors, "kasaUserFormFactors");
        this.kasaUserFormFactors = kasaUserFormFactors;
    }

    private final String a(String baseResName, String suffix) {
        p pVar = p.f81172a;
        String str = String.format(baseResName + "_%1s", Arrays.copyOf(new Object[]{suffix}, 1));
        j.g(str, "format(format, *args)");
        return str;
    }

    public static /* synthetic */ int d(a aVar, Context context, String str, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return aVar.c(context, str, i11);
    }

    private final int e(Context context, String baseResName, String suffix) {
        return f(context, a(baseResName, suffix));
    }

    private final int f(Context context, String drawableName) {
        try {
            return context.getResources().getIdentifier(drawableName, "drawable", context.getPackageName());
        } catch (Resources.NotFoundException e11) {
            com.tplink.hellotp.util.r.g(f86401c, com.tplink.hellotp.util.r.d(e11));
            return 0;
        }
    }

    private final String g(Context context, @DrawableRes Integer resId) {
        if ((resId == null || resId.intValue() != 0) && resId != null) {
            resId.intValue();
            try {
                return context.getResources().getResourceEntryName(resId.intValue());
            } catch (Resources.NotFoundException e11) {
                com.tplink.hellotp.util.r.g(f86401c, com.tplink.hellotp.util.r.d(e11));
            }
        }
        return "";
    }

    public final StateListDrawable b(Context context, String iconKey) {
        j.h(context, "context");
        int iD = d(this, context, iconKey, 0, 4, null);
        if (iD == 0) {
            return null;
        }
        try {
            Drawable drawable = ContextCompat.getDrawable(context, iD);
            if (drawable instanceof StateListDrawable) {
                return (StateListDrawable) drawable;
            }
            return null;
        } catch (Resources.NotFoundException e11) {
            com.tplink.hellotp.util.r.g(f86401c, com.tplink.hellotp.util.r.d(e11));
            return null;
        }
    }

    @DrawableRes
    public final int c(Context context, String iconKey, int drawableState) {
        j.h(context, "context");
        if (TextUtils.isEmpty(iconKey)) {
            return 0;
        }
        Integer num = f86402d.get(iconKey);
        int iIntValue = num != null ? num.intValue() : 0;
        if (drawableState == 0) {
            return this.kasaUserFormFactors.getImageResourceId(iIntValue, context);
        }
        String strG = g(context, Integer.valueOf(iIntValue));
        if (TextUtils.isEmpty(strG)) {
            return iIntValue;
        }
        List<String> list = f86407i.get(Integer.valueOf(drawableState));
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                iIntValue = e(context, strG == null ? "" : strG, it.next());
                if (iIntValue != 0) {
                    break;
                }
            }
        }
        return this.kasaUserFormFactors.getImageResourceId(iIntValue, context);
    }
}
