package uo;

import androidx.annotation.Nullable;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import f00.EventValuePair;

/* JADX INFO: compiled from: PlugSettingFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class t {
    public static void a(@Nullable String str, @Nullable Boolean bool, @Nullable Integer num) {
        f00.c.g("auto_off", "auto_off_config", str, new EventValuePair(PreviewAudio.AUDIO_ENABLE, bool), new EventValuePair("delay_min", num));
    }

    public static void b(String str, String str2, Boolean bool) {
        f00.c.g(LocalDBAbstractLightingEffect.SETTINGS, "default_state", str, new EventValuePair("type", str2), new EventValuePair("on", bool));
    }
}
