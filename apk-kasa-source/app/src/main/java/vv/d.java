package vv;

import android.net.Uri;
import android.text.TextUtils;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.h;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: IPCPrivacyPreviewImgUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!("preview_url_privacy_mode".equals(str) || str.startsWith("android.resource://"))) {
            return str;
        }
        return Uri.parse("android.resource://" + h.b().a() + MqttTopic.TOPIC_LEVEL_SEPARATOR + R.mipmap.preview_privacy_mode_on).toString();
    }
}
