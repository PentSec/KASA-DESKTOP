package com.tplink.hellotp.features.device;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.device.deviceportrait.DevicePortraitRepository;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import u7.h;
import x7.i;
import yd0.a;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceImageResolver implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f12538f = "DeviceImageResolver";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f12539g = h.icon_powercord;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f12540h = h.icon_powercord_on;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f12541i = h.icon_powercord_off;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<a, String> f12542j = new LinkedHashMap<a, String>() { // from class: com.tplink.hellotp.features.device.DeviceImageResolver.1
        {
            put(new a(DeviceType.UNKNOWN.getValue(), null), "icon_powercord");
            DeviceType deviceType = DeviceType.SMART_PLUG;
            put(new a(deviceType.getValue(), null), "icon_sp");
            DeviceType deviceType2 = DeviceType.SMART_PLUG_MINI;
            put(new a(deviceType2.getValue(), null), "icon_sp_mini");
            put(new a(deviceType2.getValue(), DeviceRegistry.SmartPlug.KP125), "icon_sp_mini");
            put(new a(deviceType2.getValue(), DeviceRegistry.SmartPlug.EP25), "icon_sp_mini");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS107), "icon_hs107");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), "icon_hs300");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP200), "icon_kp200");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP303), "icon_kp303");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP400), "icon_kp400");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40A), "icon_ep40a");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40), "icon_ep40");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP405), "icon_kp401");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP401), "icon_kp401");
            DeviceType deviceType3 = DeviceType.SMART_SWITCH;
            put(new a(deviceType3.getValue(), null), "icon_sw");
            put(new a(deviceType3.getValue(), DeviceRegistry.SmartPlug.HS200), "icon_sw");
            put(new a(deviceType3.getValue(), DeviceRegistry.SmartPlug.KS200M), "icon_ks200m");
            put(new a(deviceType3.getValue(), DeviceRegistry.SmartPlug.HS210), "icon_tws");
            put(new a(deviceType3.getValue(), DeviceRegistry.SmartPlug.ES10), "icon_sw");
            put(new a(deviceType3.getValue(), DeviceRegistry.SmartPlug.KS200), "icon_ks200");
            DeviceType deviceType4 = DeviceType.SMART_DIMMER;
            put(new a(deviceType4.getValue(), null), "icon_sd");
            put(new a(deviceType4.getValue(), DeviceRegistry.SmartPlug.KS220M), "icon_ks220m");
            put(new a(deviceType4.getValue(), DeviceRegistry.SmartPlug.ES20M), "icon_ks220m");
            put(new a(deviceType4.getValue(), DeviceRegistry.SmartPlug.KS230), "icon_sd");
            put(new a(deviceType4.getValue(), DeviceRegistry.SmartPlug.KS220), "icon_ks220");
            DeviceType deviceType5 = DeviceType.SMART_BULB;
            put(new a(deviceType5.getValue(), null), "icon_lb");
            put(new a(deviceType5.getValue(), DeviceRegistry.Light.KL430), "icon_light_strip");
            put(new a(deviceType5.getValue(), DeviceRegistry.Light.KL400L5), "icon_light_strip");
            put(new a(deviceType5.getValue(), DeviceRegistry.Light.KL400L10), "icon_light_strip");
            put(new a(deviceType5.getValue(), DeviceRegistry.Light.KL420L5), "icon_light_strip");
            put(new a(deviceType5.getValue(), DeviceRegistry.Light.LB200), "icon_lb_200_series");
            put(new a(deviceType5.getValue(), DeviceRegistry.Light.LB230), "icon_lb_200_series");
            DeviceType deviceType6 = DeviceType.IP_CAMERA;
            put(new a(deviceType6.getValue(), null), "icon_kc");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC100), "icon_spot_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC105), "icon_spot_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC400), "icon_spot_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC401), "icon_spot_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.EC60), "icon_spot_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC110), "icon_pan_tilt_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC115), "icon_pan_tilt_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KD110), "icon_doorbell_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC410S), "icon_pan_tilt_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC411S), "icon_pan_tilt_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.EC70), "icon_pan_tilt_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.EC71), "icon_pan_tilt_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC200), "icon_outdoor_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC420WS), "icon_outdoor_camera_420ws");
            put(new a(deviceType6.getValue(), "KC300"), "icon_battery_camera");
            put(new a(deviceType6.getValue(), DeviceRegistry.IPCamera.KC310), "icon_battery_camera_lite");
            DeviceType deviceType7 = DeviceType.HUB;
            put(new a(deviceType7.getValue(), null), "icon_camera_hub");
            put(new a(deviceType7.getValue(), DeviceRegistry.Hub.KH310), "icon_camera_hub_lite");
            put(new a(DeviceType.RANGE_EXTENDER.getValue(), null), "icon_re");
            put(new a(DeviceType.EXTENDER_SMART_PLUG.getValue(), null), "re270");
            put(new a(DeviceType.SMART_ROUTER.getValue(), null), "icon_sr");
            put(new a(DeviceType.IOT_ROUTER_SMART_BULB.getValue(), null), "icon_zdevice_lb");
            DeviceType deviceType8 = DeviceType.CONTACT_SENSOR;
            put(new a(deviceType8.getValue(), null), "icon_generic_sensor_big");
            DeviceType deviceType9 = DeviceType.MOTION_SENSOR;
            put(new a(deviceType9.getValue(), null), "icon_motion_sensor");
            put(new a(deviceType8.getValue(), DeviceRegistry.Sensor.CS100), "icon_generic_sensor_big");
            put(new a(deviceType9.getValue(), DeviceRegistry.Sensor.MS100), "icon_ms_100");
            put(new a(DeviceType.DOOR_LOCK.getValue(), null), "icon_door_lock");
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set<String> f12543k = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.DeviceImageResolver.2
        {
            add(DeviceRegistry.SmartPlug.HS107);
            add(DeviceRegistry.SmartPlug.HS210);
            add(DeviceRegistry.SmartPlug.HS300);
            add(DeviceRegistry.SmartPlug.KP200);
            add(DeviceRegistry.SmartPlug.KP303);
            add(DeviceRegistry.SmartPlug.KP400);
            add(DeviceRegistry.SmartPlug.EP40A);
            add(DeviceRegistry.SmartPlug.EP40);
            add(DeviceRegistry.SmartPlug.ES10);
            add(DeviceRegistry.SmartPlug.KP401);
            add(DeviceRegistry.SmartPlug.KP405);
            add(DeviceRegistry.SmartPlug.KS220M);
            add(DeviceRegistry.SmartPlug.ES20M);
            add(DeviceRegistry.SmartPlug.KS200M);
            add(DeviceRegistry.SmartPlug.KS220);
            add(DeviceRegistry.Light.KL430);
            add(DeviceRegistry.Light.KL400L5);
            add(DeviceRegistry.Light.KL400L10);
            add(DeviceRegistry.Light.KL420L5);
            add(DeviceRegistry.Light.LB200);
            add(DeviceRegistry.Light.LB230);
            add(DeviceRegistry.IPCamera.KC100);
            add(DeviceRegistry.IPCamera.KC105);
            add(DeviceRegistry.IPCamera.KC400);
            add(DeviceRegistry.IPCamera.KC401);
            add(DeviceRegistry.IPCamera.EC60);
            add(DeviceRegistry.IPCamera.KC110);
            add(DeviceRegistry.IPCamera.KC200);
            add(DeviceRegistry.IPCamera.KC420WS);
            add("KC300");
            add(DeviceRegistry.IPCamera.KC310);
            add(DeviceRegistry.IPCamera.KC115);
            add(DeviceRegistry.IPCamera.KD110);
            add(DeviceRegistry.IPCamera.KC410S);
            add(DeviceRegistry.IPCamera.KC411S);
            add(DeviceRegistry.IPCamera.EC70);
            add(DeviceRegistry.IPCamera.EC71);
            add(DeviceRegistry.Hub.KH310);
            add(DeviceRegistry.Sensor.CS100);
            add(DeviceRegistry.Sensor.MS100);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PortraitManager f12544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f12545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f12546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DevicePortraitRepository f12547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final pb.a f12548e = (pb.a) i.u().h().get(pb.a.class);

    public DeviceImageResolver(PortraitManager portraitManager, Resources resources, Context context) {
        this.f12544a = portraitManager;
        this.f12545b = resources;
        this.f12546c = context;
        this.f12547d = new DevicePortraitRepository(context);
    }

    private void b(StateListDrawable stateListDrawable, @NonNull nn.a aVar) {
        int iB;
        int iB2 = aVar.b(R.attr.state_activated);
        if (iB2 == 0 || (iB = aVar.b(-16843518)) == 0) {
            return;
        }
        stateListDrawable.addState(new int[]{R.attr.state_activated}, this.f12545b.getDrawable(iB2));
        stateListDrawable.addState(new int[]{-16843518}, this.f12545b.getDrawable(iB));
    }

    private void c(StateListDrawable stateListDrawable, Integer num) {
        if (num == null || num.intValue() <= -1) {
            return;
        }
        stateListDrawable.addState(new int[]{u7.e.state_triggered}, this.f12545b.getDrawable(num.intValue()));
    }

    private StateListDrawable d(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_activated}, drawable);
        stateListDrawable.addState(new int[]{-16843518}, drawable2);
        return stateListDrawable;
    }

    private static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strT = td0.c.t(str);
        if (f12543k.contains(strT)) {
            return strT;
        }
        return null;
    }

    @NonNull
    private StateListDrawable f() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_activated}, this.f12545b.getDrawable(f12540h));
        stateListDrawable.addState(new int[]{-16843518}, this.f12545b.getDrawable(f12541i));
        return stateListDrawable;
    }

    @NonNull
    private nn.a g() {
        nn.a aVar = new nn.a();
        aVar.c(R.attr.state_activated, f12540h);
        aVar.c(-16843518, f12541i);
        return aVar;
    }

    private StateListDrawable i(DeviceContext deviceContext) {
        return h(DeviceType.getDeviceTypeFrom(deviceContext, DeviceType.Query.getDefault()), deviceContext != null ? !TextUtils.isEmpty(deviceContext.getModel()) ? e(deviceContext.getModel()) : e(deviceContext.getDeviceModel()) : null);
    }

    private nn.a k(DeviceContext deviceContext) {
        return j(DeviceType.getDeviceTypeFrom(deviceContext, DeviceType.Query.getDefault()), deviceContext != null ? !TextUtils.isEmpty(deviceContext.getModel()) ? e(deviceContext.getModel()) : e(deviceContext.getDeviceModel()) : null);
    }

    @Nullable
    private StateListDrawable l(DeviceContext deviceContext) {
        com.tplink.hellotp.features.device.deviceportrait.a aVarE = this.f12547d.e(deviceContext);
        if (aVarE != null) {
            return t(aVarE);
        }
        return null;
    }

    @Nullable
    private StateListDrawable m(DeviceContext deviceContext) {
        a.b bVarU = this.f12544a.u(p(deviceContext.getDeviceAddress()));
        if (bVarU != null) {
            return u(deviceContext, bVarU);
        }
        return null;
    }

    @DrawableRes
    private int n(DeviceContext deviceContext) {
        int iC = this.f12548e.c(this.f12546c, f12542j.get(new a(DeviceType.getDeviceTypeFrom(deviceContext, DeviceType.Query.getDefault()).getValue(), deviceContext != null ? !TextUtils.isEmpty(deviceContext.getModel()) ? e(deviceContext.getModel()) : e(deviceContext.getDeviceModel()) : null)), 0);
        return iC == 0 ? f12539g : iC;
    }

    private String p(String str) {
        return !TextUtils.isEmpty(str) ? str.replaceAll(SSLClient.COLON, "").toLowerCase() : "";
    }

    private StateListDrawable s(a.b bVar) {
        return q(bVar.f93272a);
    }

    @Nullable
    private StateListDrawable t(com.tplink.hellotp.features.device.deviceportrait.a aVar) {
        return !aVar.e() ? v(aVar) : q(aVar.c());
    }

    @Nullable
    private StateListDrawable u(DeviceContext deviceContext, a.b bVar) {
        return bVar.f93273b ? w(deviceContext, bVar) : s(bVar);
    }

    @Nullable
    private StateListDrawable v(com.tplink.hellotp.features.device.deviceportrait.a aVar) {
        StateListDrawable stateListDrawableB = this.f12548e.b(this.f12546c, aVar.d());
        if (stateListDrawableB != null) {
            return stateListDrawableB;
        }
        nn.a aVarX = x(aVar);
        if (aVarX == null) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        b(stateListDrawable, aVarX);
        return stateListDrawable;
    }

    @Nullable
    private StateListDrawable w(DeviceContext deviceContext, a.b bVar) {
        int iB;
        StateListDrawable stateListDrawable = new StateListDrawable();
        nn.a aVarY = y(deviceContext, bVar);
        if (aVarY == null) {
            return null;
        }
        int i11 = u7.e.state_triggered;
        if (aVarY.a(i11) && (iB = aVarY.b(i11)) != 0) {
            c(stateListDrawable, Integer.valueOf(iB));
        }
        b(stateListDrawable, aVarY);
        return stateListDrawable;
    }

    @Nullable
    private nn.a x(com.tplink.hellotp.features.device.deviceportrait.a aVar) {
        int iC = this.f12548e.c(this.f12546c, aVar.d(), R.attr.state_activated);
        int iC2 = this.f12548e.c(this.f12546c, aVar.d(), -16843518);
        if (iC == 0 || iC2 == 0) {
            return null;
        }
        nn.a aVar2 = new nn.a();
        aVar2.c(R.attr.state_activated, iC);
        aVar2.c(-16843518, iC2);
        return aVar2;
    }

    @Nullable
    private nn.a y(DeviceContext deviceContext, a.b bVar) {
        nn.a aVar = new nn.a();
        int iC = this.f12548e.c(this.f12546c, bVar.f93272a, R.attr.state_activated);
        int iC2 = this.f12548e.c(this.f12546c, bVar.f93272a, -16843518);
        if (iC == 0 || iC2 == 0) {
            return null;
        }
        aVar.c(R.attr.state_activated, iC);
        aVar.c(-16843518, iC2);
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (deviceTypeFrom == DeviceType.CONTACT_SENSOR || deviceTypeFrom == DeviceType.MOTION_SENSOR || deviceTypeFrom == DeviceType.DOOR_LOCK) {
            pb.a aVar2 = this.f12548e;
            Context context = this.f12546c;
            String str = bVar.f93272a;
            int i11 = u7.e.state_triggered;
            aVar.c(i11, aVar2.c(context, str, i11));
        }
        return aVar;
    }

    public boolean A(DeviceContext deviceContext) {
        com.tplink.hellotp.features.device.deviceportrait.a aVarE = this.f12547d.e(deviceContext);
        if (aVarE != null && aVarE.e()) {
            return true;
        }
        a.b bVarU = this.f12544a.u(p(deviceContext.getDeviceAddress()));
        return (bVarU == null || bVarU.f93273b) ? false : true;
    }

    @Override // com.tplink.hellotp.features.device.c
    @Nullable
    public StateListDrawable a(DeviceContext deviceContext) {
        StateListDrawable stateListDrawableL = l(deviceContext);
        if (stateListDrawableL != null) {
            return stateListDrawableL;
        }
        StateListDrawable stateListDrawableM = m(deviceContext);
        return stateListDrawableM != null ? stateListDrawableM : i(deviceContext);
    }

    public StateListDrawable h(DeviceType deviceType, @Nullable String str) {
        int iC = this.f12548e.c(this.f12546c, f12542j.get(new a(deviceType.getValue(), str)), 0);
        if (iC == 0) {
            iC = f12539g;
        }
        try {
            return (StateListDrawable) ContextCompat.getDrawable(this.f12546c, iC);
        } catch (Resources.NotFoundException | ClassCastException e11) {
            r.g(f12538f, r.d(e11));
            return f();
        }
    }

    @NonNull
    public nn.a j(DeviceType deviceType, @Nullable String str) {
        String str2 = f12542j.get(new a(deviceType.getValue(), !TextUtils.isEmpty(str) ? e(str) : null));
        int iC = this.f12548e.c(this.f12546c, str2, R.attr.state_activated);
        int iC2 = this.f12548e.c(this.f12546c, str2, -16843518);
        if (iC == 0 || iC2 == 0) {
            return g();
        }
        nn.a aVar = new nn.a();
        aVar.c(R.attr.state_activated, iC);
        aVar.c(-16843518, iC2);
        if (deviceType == DeviceType.CONTACT_SENSOR || deviceType == DeviceType.MOTION_SENSOR || deviceType == DeviceType.DOOR_LOCK) {
            pb.a aVar2 = this.f12548e;
            Context context = this.f12546c;
            int i11 = u7.e.state_triggered;
            aVar.c(i11, aVar2.c(context, str2, i11));
        }
        return aVar;
    }

    @NonNull
    @DrawableRes
    public int o(DeviceContext deviceContext) {
        com.tplink.hellotp.features.device.deviceportrait.a aVarE = this.f12547d.e(deviceContext);
        int iC = (aVarE == null || aVarE.e()) ? 0 : this.f12548e.c(this.f12546c, aVarE.d(), 0);
        if (iC != 0) {
            return iC;
        }
        a.b bVarU = this.f12544a.u(p(deviceContext.getDeviceAddress()));
        if (bVarU != null && bVarU.f93273b) {
            iC = this.f12548e.c(this.f12546c, bVarU.f93272a, 0);
        }
        return iC != 0 ? iC : n(deviceContext);
    }

    public StateListDrawable q(String str) throws Throwable {
        Bitmap bitmapC = com.tplink.common.e.c(str);
        if (bitmapC == null) {
            return null;
        }
        return d(new BitmapDrawable(this.f12545b, bitmapC), new BitmapDrawable(this.f12545b, com.tplink.common.e.d(bitmapC)));
    }

    @Nullable
    public String r(DeviceContext deviceContext) {
        com.tplink.hellotp.features.device.deviceportrait.a aVarE = this.f12547d.e(deviceContext);
        if (aVarE != null && aVarE.e()) {
            return aVarE.c();
        }
        a.b bVarU = this.f12544a.u(p(deviceContext.getDeviceAddress()));
        if (bVarU == null || bVarU.f93273b) {
            return null;
        }
        return bVarU.f93272a;
    }

    @NonNull
    public nn.a z(DeviceContext deviceContext) {
        nn.a aVarY;
        nn.a aVarX;
        com.tplink.hellotp.features.device.deviceportrait.a aVarE = this.f12547d.e(deviceContext);
        if (aVarE != null && !aVarE.e() && (aVarX = x(aVarE)) != null) {
            return aVarX;
        }
        a.b bVarU = this.f12544a.u(p(deviceContext.getDeviceAddress()));
        return (bVarU == null || !bVarU.f93273b || (aVarY = y(deviceContext, bVarU)) == null) ? k(deviceContext) : aVarY;
    }
}
