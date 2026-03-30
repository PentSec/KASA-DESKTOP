package g80;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: PrintUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\f\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0004\u001a\f\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u0004\u001a\f\u0010\b\u001a\u00020\u0001*\u0004\u0018\u00010\u0007\u001a\f\u0010\n\u001a\u00020\u0001*\u0004\u0018\u00010\t\u001a\f\u0010\f\u001a\u00020\u0001*\u0004\u0018\u00010\u000b\u001a\f\u0010\u000e\u001a\u00020\u0001*\u0004\u0018\u00010\r\u001a\f\u0010\u0010\u001a\u00020\u0001*\u0004\u0018\u00010\u000f\u001a\f\u0010\u0012\u001a\u00020\u0001*\u0004\u0018\u00010\u0011\u001a\f\u0010\u0014\u001a\u00020\u0001*\u0004\u0018\u00010\u0013\u001a,\u0010\u0019\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0015*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\u0017\u001a\u001a\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0086\bø\u0001\u0000\u001a\f\u0010\u001f\u001a\u00020\u0001*\u0004\u0018\u00010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "", "m", "g", "", "k", "h", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "d", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "c", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "f", "Lcom/tplink/libtapoiotnetwork/bean/plug/IoTPlugDevice;", "e", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "n", "Landroid/webkit/WebResourceRequest;", "j", "Landroid/webkit/WebResourceError;", "i", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlin/Function1;", "mapper", "l", "Lkotlin/Function0;", NotificationCompat.CATEGORY_MESSAGE, "Lpf0/j;", "b", "", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class l {
    public static final String a(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        kotlin.jvm.internal.j.g(string, "sw.toString()");
        return string;
    }

    public static final void b(yf0.a<String> msg) {
        kotlin.jvm.internal.j.h(msg, "msg");
    }

    public static final String c(IoTLightStripDevice ioTLightStripDevice) {
        LightingEffectData lightingEffectData;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n        {\n            \"on\": ");
        String strD = null;
        sb2.append(ioTLightStripDevice != null ? Boolean.valueOf(ioTLightStripDevice.isDeviceOn()) : null);
        sb2.append(",\n            \"hue\": ");
        sb2.append(ioTLightStripDevice != null ? Integer.valueOf(ioTLightStripDevice.getHue()) : null);
        sb2.append(",\n            \"saturation\": ");
        sb2.append(ioTLightStripDevice != null ? Integer.valueOf(ioTLightStripDevice.getSaturation()) : null);
        sb2.append(",\n            \"brightness\": ");
        sb2.append(ioTLightStripDevice != null ? Integer.valueOf(ioTLightStripDevice.getBrightness()) : null);
        sb2.append(",\n            \"colorTemp\": ");
        sb2.append(ioTLightStripDevice != null ? Integer.valueOf(ioTLightStripDevice.getColorTemp()) : null);
        sb2.append(",\n            \"lighting_effect\": ");
        if (ioTLightStripDevice != null && (lightingEffectData = ioTLightStripDevice.getLightingEffectData()) != null) {
            strD = d(lightingEffectData);
        }
        sb2.append(strD);
        sb2.append("\n        }\n    ");
        return StringsKt__IndentKt.f(sb2.toString());
    }

    public static final String d(LightingEffectData lightingEffectData) {
        Integer[][] numArr;
        Integer[][] numArr2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n        {\n            \"id\": ");
        String strH = null;
        sb2.append(lightingEffectData != null ? lightingEffectData.f67957id : null);
        sb2.append(",\n            \"type\": ");
        sb2.append(lightingEffectData != null ? lightingEffectData.type : null);
        sb2.append(",\n            \"name\": ");
        sb2.append(lightingEffectData != null ? lightingEffectData.name : null);
        sb2.append(",\n            \"custom\": ");
        sb2.append(lightingEffectData != null ? lightingEffectData.custom : null);
        sb2.append(",\n            \"enable\": ");
        sb2.append(lightingEffectData != null ? lightingEffectData.enable : null);
        sb2.append(",\n            \"brightness\": ");
        sb2.append(lightingEffectData != null ? lightingEffectData.brightness : null);
        sb2.append(",\n            \"bAdjusted\": ");
        sb2.append(lightingEffectData != null ? lightingEffectData.bAdjusted : null);
        sb2.append(",\n            \"display_colors\": ");
        sb2.append((lightingEffectData == null || (numArr2 = lightingEffectData.display_colors) == null) ? null : h(numArr2));
        sb2.append(",\n            \"sequence\": ");
        if (lightingEffectData != null && (numArr = lightingEffectData.sequence) != null) {
            strH = h(numArr);
        }
        sb2.append(strH);
        sb2.append("\n        }\n    ");
        return StringsKt__IndentKt.f(sb2.toString());
    }

    public static final String e(IoTPlugDevice ioTPlugDevice) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n        {\n            \"on\": ");
        sb2.append(ioTPlugDevice != null ? Boolean.valueOf(ioTPlugDevice.isDeviceOn()) : null);
        sb2.append(",\n            \"brightness\": ");
        sb2.append(ioTPlugDevice != null ? Integer.valueOf(ioTPlugDevice.getBrightness()) : null);
        sb2.append("\n        }\n    ");
        return StringsKt__IndentKt.f(sb2.toString());
    }

    public static final String f(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n        {\n            \"on\": ");
        sb2.append(ioTWiFiSwitchDevice != null ? Boolean.valueOf(ioTWiFiSwitchDevice.isDeviceOn()) : null);
        sb2.append(",\n            \"brightness\": ");
        sb2.append(ioTWiFiSwitchDevice != null ? Integer.valueOf(ioTWiFiSwitchDevice.getBrightness()) : null);
        sb2.append("\n        }\n    ");
        return StringsKt__IndentKt.f(sb2.toString());
    }

    public static final String g(LocalIoTBaseDevice localIoTBaseDevice) {
        String strK = xc0.b.k(localIoTBaseDevice);
        kotlin.jvm.internal.j.g(strK, "toPrettyJson(this)");
        return strK;
    }

    public static final String h(Object obj) {
        String strG = xc0.b.g(obj);
        kotlin.jvm.internal.j.g(strG, "toJson(this)");
        return strG;
    }

    public static final String i(WebResourceError webResourceError) {
        if (webResourceError == null) {
            return "null WebResourceError";
        }
        return StringsKt__IndentKt.f("\n        {\n            \"errorCode\": " + webResourceError.getErrorCode() + ",\n            \"description\": " + ((Object) webResourceError.getDescription()) + "\n        }\n    ");
    }

    public static final String j(WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null) {
            return "null WebResourceRequest";
        }
        return StringsKt__IndentKt.f("\n        {\n            \"url\": " + webResourceRequest.getUrl() + ",\n            \"method\": " + webResourceRequest.getMethod() + ",\n            \"headers\": " + h(webResourceRequest.getRequestHeaders()) + "\n        }\n    ");
    }

    public static final String k(Object obj) {
        String strK = xc0.b.k(obj);
        kotlin.jvm.internal.j.g(strK, "toPrettyJson(this)");
        return strK;
    }

    public static final <T> String l(List<? extends T> list, yf0.l<? super T, String> mapper) {
        kotlin.jvm.internal.j.h(mapper, "mapper");
        if (list == null) {
            return "Null list";
        }
        if (list.isEmpty()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder("[");
        int i11 = 0;
        for (T t11 : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            if (i11 == kotlin.collections.r.k(list)) {
                sb2.append(mapper.invoke(t11));
            } else {
                sb2.append(mapper.invoke(t11));
                sb2.append(", ");
            }
            i11 = i12;
        }
        sb2.append("]");
        String string = sb2.toString();
        kotlin.jvm.internal.j.g(string, "{\n            val sb = S…\"]\").toString()\n        }");
        return string;
    }

    public static final String m(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice == null) {
            return "Null LocalIoTBaseDevice";
        }
        return localIoTBaseDevice.getClass().getSimpleName() + "{name=" + localIoTBaseDevice.getNickname() + " icon=" + localIoTBaseDevice.getAvatar() + " location=" + localIoTBaseDevice.getLocation() + '}';
    }

    public static final String n(IoTSubDevice ioTSubDevice) {
        if (ioTSubDevice == null) {
            return "null trv";
        }
        return StringsKt__IndentKt.f("\n        {\n            \"device_id\": " + ioTSubDevice.getDeviceId() + "\n            \"trv_states\": " + h(ioTSubDevice.getTrvStates()) + ",\n            \"temp_offset\": " + ioTSubDevice.getTempOffset() + ",\n            \"current_temp\": " + ioTSubDevice.getCurrentTemp() + ",\n            \"max_control_temp\": " + ioTSubDevice.getMaxControlTemp() + ",\n            \"min_control_temp\": " + ioTSubDevice.getMinControlTemp() + ",\n            \"target_temp\": " + ioTSubDevice.getTargetTemp() + ",\n            \"frost_protection_on\": " + ioTSubDevice.isFrostProtectionOn() + ",\n            \"temp_unit\": " + ioTSubDevice.getTempUnit() + "\n        }\n    ");
    }
}
