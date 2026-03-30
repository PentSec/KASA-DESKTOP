package f00;

import com.google.gson.h;
import com.google.gson.j;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommonFireBaseUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a'\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\u000b\u001a?\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u000f\u001a?\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0011\u0010\u000f\u001a?\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0016\u0010\u000b\u001aC\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001aC\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u001a5\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0000\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001f\u0010\u000b\u001a\u000e\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0019¨\u0006\""}, d2 = {"", "Lf00/d;", "eventValuePairs", "Lcom/google/gson/j;", "a", "([Lf00/d;)Lcom/google/gson/j;", "", "category", "action", "Lpf0/j;", "i", "(Ljava/lang/String;Ljava/lang/String;[Lf00/d;)V", "j", "deviceIdMD5", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lf00/d;)V", "h", "e", "Lcom/tplink/libtdp/bean/TDPCameraDevice;", "baseALIoTDevice", "d", "(Ljava/lang/String;Ljava/lang/String;Lcom/tplink/libtdp/bean/TDPCameraDevice;[Lf00/d;)V", "f", "Lcom/google/gson/h;", "deviceInfo", "", "withTimestamp", "k", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/h;[Lf00/d;Z)V", "m", "b", "l", "on", "c", "libbaseui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class c {
    public static final j a(EventValuePair... eventValuePairs) {
        String key;
        kotlin.jvm.internal.j.h(eventValuePairs, "eventValuePairs");
        j jVar = new j();
        for (EventValuePair eventValuePair : eventValuePairs) {
            if (eventValuePair != null && (key = eventValuePair.getKey()) != null) {
                Object value = eventValuePair.getValue();
                if (value instanceof Number) {
                    jVar.q(key, (Number) value);
                } else if (value instanceof String) {
                    jVar.r(key, (String) value);
                } else if (value instanceof Boolean) {
                    jVar.p(key, (Boolean) value);
                } else if (value instanceof h) {
                    jVar.o(key, (h) value);
                } else if (value != null) {
                    jVar.r(key, xc0.b.g(value));
                }
            }
        }
        return jVar;
    }

    public static final j b(String str) {
        BaseALIoTDevice baseALIoTDeviceW0;
        if (str == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(str)) == null) {
            return null;
        }
        String deviceType = baseALIoTDeviceW0.getDeviceType();
        if (deviceType == null) {
            deviceType = "Unknown";
        }
        String deviceModel = baseALIoTDeviceW0.getDeviceModel();
        if (deviceModel == null) {
            deviceModel = "Unknown";
        }
        String deviceFwVer = baseALIoTDeviceW0.getDeviceFwVer();
        String str2 = deviceFwVer != null ? deviceFwVer : "Unknown";
        j jVar = new j();
        jVar.r("type", deviceType);
        jVar.r("model", deviceModel);
        jVar.r("device_id", str);
        jVar.r("fw_ver", str2);
        return jVar;
    }

    public static final String c(boolean z11) {
        return org.apache.commons.lang.b.d(Boolean.valueOf(z11)) ? "on" : "off";
    }

    public static final void d(String category, String action, TDPCameraDevice tDPCameraDevice, EventValuePair... eventValuePairs) {
        kotlin.jvm.internal.j.h(category, "category");
        kotlin.jvm.internal.j.h(action, "action");
        kotlin.jvm.internal.j.h(eventValuePairs, "eventValuePairs");
        k(category, action, b.b(tDPCameraDevice), eventValuePairs, false);
    }

    public static final void e(String category, String action, String str, EventValuePair... eventValuePairs) {
        kotlin.jvm.internal.j.h(category, "category");
        kotlin.jvm.internal.j.h(action, "action");
        kotlin.jvm.internal.j.h(eventValuePairs, "eventValuePairs");
        k(category, action, b.c(str), eventValuePairs, false);
    }

    public static final void f(String category, String action, EventValuePair... eventValuePairs) {
        kotlin.jvm.internal.j.h(category, "category");
        kotlin.jvm.internal.j.h(action, "action");
        kotlin.jvm.internal.j.h(eventValuePairs, "eventValuePairs");
        k(category, action, null, eventValuePairs, false);
    }

    public static final void g(String category, String action, String str, EventValuePair... eventValuePairs) {
        kotlin.jvm.internal.j.h(category, "category");
        kotlin.jvm.internal.j.h(action, "action");
        kotlin.jvm.internal.j.h(eventValuePairs, "eventValuePairs");
        k(category, action, b(str), eventValuePairs, false);
    }

    public static final void h(String category, String action, String str, EventValuePair... eventValuePairs) {
        kotlin.jvm.internal.j.h(category, "category");
        kotlin.jvm.internal.j.h(action, "action");
        kotlin.jvm.internal.j.h(eventValuePairs, "eventValuePairs");
        k(category, action, b(str), eventValuePairs, true);
    }

    public static final void i(String category, String action, EventValuePair... eventValuePairs) {
        kotlin.jvm.internal.j.h(category, "category");
        kotlin.jvm.internal.j.h(action, "action");
        kotlin.jvm.internal.j.h(eventValuePairs, "eventValuePairs");
        k(category, action, null, eventValuePairs, false);
    }

    public static final void j(String category, String action, EventValuePair... eventValuePairs) {
        kotlin.jvm.internal.j.h(category, "category");
        kotlin.jvm.internal.j.h(action, "action");
        kotlin.jvm.internal.j.h(eventValuePairs, "eventValuePairs");
        k(category, action, null, eventValuePairs, true);
    }

    private static final void k(String str, String str2, h hVar, EventValuePair[] eventValuePairArr, boolean z11) {
        m(str, str2, hVar, eventValuePairArr, z11);
    }

    public static final void l(String category, String action, EventValuePair... eventValuePairs) {
        String key;
        kotlin.jvm.internal.j.h(category, "category");
        kotlin.jvm.internal.j.h(action, "action");
        kotlin.jvm.internal.j.h(eventValuePairs, "eventValuePairs");
        j jVar = new j();
        for (EventValuePair eventValuePair : eventValuePairs) {
            if (eventValuePair != null && (key = eventValuePair.getKey()) != null) {
                Object value = eventValuePair.getValue();
                if (value instanceof Number) {
                    jVar.q(key, (Number) value);
                } else if (value instanceof String) {
                    jVar.r(key, (String) value);
                } else if (value instanceof Boolean) {
                    jVar.p(key, (Boolean) value);
                } else if (value instanceof h) {
                    jVar.o(key, (h) value);
                } else if (value != null) {
                    jVar.r(key, xc0.b.g(value));
                }
            }
        }
        String strG = xc0.b.g(jVar);
        qb0.a.d("CommonFireBaseUtil", "category:" + category + "\naction:" + action + "\nevent_value:" + strG);
        e.a().e(category, action, strG);
    }

    private static final void m(String str, String str2, h hVar, EventValuePair[] eventValuePairArr, boolean z11) {
        String key;
        h jVar;
        j jVar2 = new j();
        for (EventValuePair eventValuePair : eventValuePairArr) {
            if (eventValuePair != null && (key = eventValuePair.getKey()) != null) {
                Object value = eventValuePair.getValue();
                if (value instanceof Number) {
                    jVar2.q(key, (Number) value);
                } else if (value instanceof String) {
                    jVar2.r(key, (String) value);
                } else if (value instanceof Boolean) {
                    jVar2.p(key, (Boolean) value);
                } else if (value instanceof h) {
                    jVar2.o(key, (h) value);
                } else if (value != null) {
                    try {
                        jVar = xc0.b.j(value);
                        kotlin.jvm.internal.j.g(jVar, "{\n                      …                        }");
                    } catch (Exception unused) {
                        jVar = new j();
                    }
                    jVar2.o(key, jVar);
                }
            }
        }
        if (hVar != null) {
            jVar2.o("device_info", hVar);
        }
        String strM = u10.a.m();
        if (strM == null) {
            strM = "";
        }
        jVar2.r("user_email", strM);
        if (org.apache.commons.lang.b.d(Boolean.valueOf(z11))) {
            jVar2.q("time_stamp", Long.valueOf(System.currentTimeMillis()));
        }
        String strG = xc0.b.g(jVar2);
        qb0.a.d("CommonFireBaseUtil", "category:" + str + "\naction:" + str2 + "\nevent_value:" + strG);
        e.a().e(str, str2, strG);
    }
}
