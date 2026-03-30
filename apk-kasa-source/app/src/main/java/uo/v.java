package uo;

import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import f00.EventValuePair;
import kotlin.Metadata;

/* JADX INFO: compiled from: SettingsFireBaseUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u0018\u0010\b\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0000\u001a\u0010\u0010\t\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\n\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u000b\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020\f\u001a\u0010\u0010\u000f\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u001a\u0017\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0082\u0004¨\u0006\u0017"}, d2 = {"", "deviceIdMD5", "Lpf0/j;", "f", "", "status", "c", "minLight", "i", "e", "d", "g", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "fadeOnOff", "a", "h", "Lcom/google/gson/e;", "presetList", "b", "", "value", "Lf00/d;", "j", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class v {
    public static final void a(String str, OnOffGraduallyInfoResult fadeOnOff) {
        kotlin.jvm.internal.j.h(fadeOnOff, "fadeOnOff");
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "change_fade_on_off", str, j("fade_on_off", fadeOnOff));
    }

    public static final void b(String str, com.google.gson.e eVar) {
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "change_preset", str, new EventValuePair(EnumAutoLightControlType.TYPE_PRESET, eVar));
    }

    public static final void c(String str, int i11) {
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "dimming_compatibility", str, j("result_status", Integer.valueOf(i11)));
    }

    public static final void d(String str) {
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "dimming_finish", str, new EventValuePair[0]);
    }

    public static final void e(String str) {
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "dimming_success", str, new EventValuePair[0]);
    }

    public static final void f(String str) {
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "dimming_test_start", str, new EventValuePair[0]);
    }

    public static final void g(String str) {
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "enter_fade_on_off_page", str, new EventValuePair[0]);
    }

    public static final void h(String str) {
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "enter_preset_page", str, new EventValuePair[0]);
    }

    public static final void i(String str, String minLight) {
        kotlin.jvm.internal.j.h(minLight, "minLight");
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "min_light_config", str, j("min_light", minLight));
    }

    private static final EventValuePair j(String str, Object obj) {
        return new EventValuePair(str, obj);
    }
}
