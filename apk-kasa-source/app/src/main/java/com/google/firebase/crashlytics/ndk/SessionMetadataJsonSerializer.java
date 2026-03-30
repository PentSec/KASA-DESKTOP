package com.google.firebase.crashlytics.ndk;

import androidx.annotation.Nullable;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class SessionMetadataJsonSerializer {
    private SessionMetadataJsonSerializer() {
    }

    private static String emptyIfNull(@Nullable String str) {
        return str == null ? "" : str;
    }

    static String serializeBeginSession(String str, String str2, long j11) {
        HashMap map = new HashMap();
        map.put("session_id", str);
        map.put("generator", str2);
        map.put("started_at_seconds", Long.valueOf(j11));
        return new org.json.b((Map) map).toString();
    }

    static String serializeSessionApp(String str, String str2, String str3, String str4, int i11, @Nullable String str5, @Nullable String str6) {
        HashMap map = new HashMap();
        map.put("app_identifier", str);
        map.put("version_code", str2);
        map.put("version_name", str3);
        map.put("install_uuid", str4);
        map.put("delivery_mechanism", Integer.valueOf(i11));
        map.put("development_platform", emptyIfNull(str5));
        map.put("development_platform_version", emptyIfNull(str6));
        return new org.json.b((Map) map).toString();
    }

    static String serializeSessionDevice(int i11, String str, int i12, long j11, long j12, boolean z11, int i13, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("arch", Integer.valueOf(i11));
        map.put("build_model", str);
        map.put("available_processors", Integer.valueOf(i12));
        map.put("total_ram", Long.valueOf(j11));
        map.put("disk_space", Long.valueOf(j12));
        map.put("is_emulator", Boolean.valueOf(z11));
        map.put(DefaultStatesBean.KEY_STATE, Integer.valueOf(i13));
        map.put("build_manufacturer", str2);
        map.put("build_product", str3);
        return new org.json.b((Map) map).toString();
    }

    static String serializeSessionOs(String str, String str2, boolean z11) {
        HashMap map = new HashMap();
        map.put(LocalDBAbstractLightingEffect.VERSION, str);
        map.put("build_version", str2);
        map.put("is_rooted", Boolean.valueOf(z11));
        return new org.json.b((Map) map).toString();
    }
}
