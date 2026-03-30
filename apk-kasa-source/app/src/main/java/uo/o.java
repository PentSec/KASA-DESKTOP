package uo;

import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import f00.EventValuePair;
import kotlin.Metadata;

/* JADX INFO: compiled from: HubFireBaseUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0082\u0004\u001a\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u001a\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u001a\u0010\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u001a\u0018\u0010\u0013\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0000\u001a\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¨\u0006\u0017"}, d2 = {"", "", "value", "Lf00/d;", "l", "deviceIdMD5", "Lpf0/j;", "a", "b", "i", "j", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "alarmConfigure", "k", "c", "f", "g", "d", "filterType", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/LedInfoBean;", "ledInfo", "h", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class o {
    public static final void a(String str) {
        f00.c.g("hub_card", "hub_card_manually_ring", str, new EventValuePair[0]);
    }

    public static final void b(String str) {
        f00.c.g("hub_card", "hub_card_mute_ring", str, new EventValuePair[0]);
    }

    public static final void c(String str) {
        f00.c.g("hub_detail", "hub_detail_connect_device", str, new EventValuePair[0]);
    }

    public static final void d(String str) {
        f00.c.g("hub_detail", "hub_detail_history", str, new EventValuePair[0]);
    }

    public static final void e(String str, String filterType) {
        kotlin.jvm.internal.j.h(filterType, "filterType");
        f00.c.g("hub_detail", "hub_detail_history_filter", str, l("filter_type", filterType));
    }

    public static final void f(String str) {
        f00.c.g("hub_detail", "hub_detail_connect_device_add", str, new EventValuePair[0]);
    }

    public static final void g(String str) {
        f00.c.g("hub_detail", "hub_detail_connect_device_control", str, new EventValuePair[0]);
    }

    public static final void h(String str, LedInfoBean ledInfoBean) {
        f00.c.g("hub_detail", "hub_detail_led_control", str, l("led_info", ledInfoBean));
    }

    public static final void i(String str) {
        f00.c.g("hub_detail", "hub_detail_manually_ring", str, new EventValuePair[0]);
    }

    public static final void j(String str) {
        f00.c.g("hub_detail", "hub_detail_mute_ring", str, new EventValuePair[0]);
    }

    public static final void k(String str, AlarmConfigure alarmConfigure) {
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("alarm_type", alarmConfigure != null ? alarmConfigure.getType() : null);
        jVar.r("volume", alarmConfigure != null ? alarmConfigure.getVolume() : null);
        f00.c.g("hub_detail", "hub_detail_ring_configure", str, l("alarm_info", jVar));
    }

    private static final EventValuePair l(String str, Object obj) {
        return new EventValuePair(str, obj);
    }
}
