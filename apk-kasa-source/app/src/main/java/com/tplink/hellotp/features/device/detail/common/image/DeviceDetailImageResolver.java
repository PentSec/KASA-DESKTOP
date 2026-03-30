package com.tplink.hellotp.features.device.detail.common.image;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.PictureDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.caverock.androidsvg.SVG;
import com.caverock.androidsvg.SVGParseException;
import com.tplink.common.e;
import com.tplink.hellotp.features.device.a;
import com.tplink.hellotp.features.device.c;
import com.tplink.hellotp.features.device.deviceportrait.DevicePortraitRepository;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.dimmerslidingbar.DimmerSlidingBar;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceDetailImageResolver implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f13450d = "DeviceDetailImageResolver";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, DevicePortraitBackgroundItem> f13451e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, String> f13452f = new HashMap<String, String>() { // from class: com.tplink.hellotp.features.device.detail.common.image.DeviceDetailImageResolver.1
        {
            put("icon_sp_background_on", "svg/devicedetail/icon_sp_background_on.svg");
            put("icon_sp_background_off", "svg/devicedetail/icon_sp_background_off.svg");
            put("icon_hs300_background_on", "svg/devicedetail/icon_hs300_background_on.svg");
            put("icon_hs300_background_off", "svg/devicedetail/icon_hs300_background_off.svg");
            put("icon_kp303_background_on", "svg/devicedetail/icon_kp303_background_on.svg");
            put("icon_kp303_background_off", "svg/devicedetail/icon_kp303_background_off.svg");
            put("icon_hs107_background_on", "svg/devicedetail/icon_hs107_background_on.svg");
            put("icon_hs107_background_off", "svg/devicedetail/icon_hs107_background_off.svg");
            put("icon_hs105_background_on", "svg/devicedetail/icon_hs105_background_on.svg");
            put("icon_hs105_background_off", "svg/devicedetail/icon_hs105_background_off.svg");
            put("icon_sw_background_on", "svg/devicedetail/icon_sw_background_on.svg");
            put("icon_sw_background_off", "svg/devicedetail/icon_sw_background_off.svg");
            put("icon_bulb_background_on", "svg/devicedetail/icon_bulb_background_on.svg");
            put("icon_bulb_background_off", "svg/devicedetail/icon_bulb_background_off.svg");
            put("icon_cfl_background_on", "svg/devicedetail/icon_cfl_background_on.svg");
            put("icon_cfl_background_off", "svg/devicedetail/icon_cfl_background_off.svg");
            put("icon_fllamp_background_on", "svg/devicedetail/icon_fllamp_background_on.svg");
            put("icon_fllamp_background_off", "svg/devicedetail/icon_fllamp_background_off.svg");
            put("icon_desklamp_background_on", "svg/devicedetail/icon_desklamp_background_on.svg");
            put("icon_desklamp_background_off", "svg/devicedetail/icon_desklamp_background_off.svg");
            put("icon_lamp_background_on", "svg/devicedetail/icon_lamp_background_on.svg");
            put("icon_lamp_background_off", "svg/devicedetail/icon_lamp_background_off.svg");
            put("icon_heater_background_on", "svg/devicedetail/icon_heater_background_on.svg");
            put("icon_heater_background_off", "svg/devicedetail/icon_heater_background_off.svg");
            put("icon_radiator_background_on", "svg/devicedetail/icon_radiator_background_on.svg");
            put("icon_radiator_background_off", "svg/devicedetail/icon_radiator_background_off.svg");
            put("icon_humidifier_background_on", "svg/devicedetail/icon_humidifier_background_on.svg");
            put("icon_humidifier_background_off", "svg/devicedetail/icon_humidifier_background_off.svg");
            put("icon_ac_background_on", "svg/devicedetail/icon_ac_background_on.svg");
            put("icon_ac_background_off", "svg/devicedetail/icon_ac_background_off.svg");
            put("icon_fan_background_on", "svg/devicedetail/icon_fan_background_on.svg");
            put("icon_fan_background_off", "svg/devicedetail/icon_fan_background_off.svg");
            put("icon_boxfan_background_on", "svg/devicedetail/icon_boxfan_background_on.svg");
            put("icon_boxfan_background_off", "svg/devicedetail/icon_boxfan_background_off.svg");
            put("icon_powercord_background_on", "svg/devicedetail/icon_powercord_background_on.svg");
            put("icon_powercord_background_off", "svg/devicedetail/icon_powercord_background_off.svg");
            put("icon_kettle_background_on", "svg/devicedetail/icon_kettle_background_on.svg");
            put("icon_kettle_background_off", "svg/devicedetail/icon_kettle_background_off.svg");
            put("icon_cooker_background_on", "svg/devicedetail/icon_cooker_background_on.svg");
            put("icon_cooker_background_off", "svg/devicedetail/icon_cooker_background_off.svg");
            put("icon_fishtank_background_on", "svg/devicedetail/icon_fishtank_background_on.svg");
            put("icon_fishtank_background_off", "svg/devicedetail/icon_fishtank_background_off.svg");
            put("icon_radio_background_on", "svg/devicedetail/icon_radio_background_on.svg");
            put("icon_radio_background_off", "svg/devicedetail/icon_radio_background_off.svg");
            put("icon_curlingiron_background_on", "svg/devicedetail/icon_curlingiron_background_on.svg");
            put("icon_curlingiron_background_off", "svg/devicedetail/icon_curlingiron_background_off.svg");
            put("icon_xmastree_background_on", "svg/devicedetail/icon_xmastree_background_on.svg");
            put("icon_xmastree_background_off", "svg/devicedetail/icon_xmastree_background_off.svg");
            put("icon_xmaslites_background_on", "svg/devicedetail/icon_xmaslites_background_on.svg");
            put("icon_xmaslites_background_off", "svg/devicedetail/icon_xmaslites_background_off.svg");
            put("icon_xmasgnome_background_on", "svg/devicedetail/icon_xmasgnome_background_on.svg");
            put("icon_xmasgnome_background_off", "svg/devicedetail/icon_xmasgnome_background_off.svg");
            put("icon_kp200_background_on", "svg/devicedetail/icon_kp200_background_on.svg");
            put("icon_kp200_background_off", "svg/devicedetail/icon_kp200_background_off.svg");
            put("icon_kp400_background_on", "svg/devicedetail/icon_ep40m_background_on.svg");
            put("icon_kp400_background_off", "svg/devicedetail/icon_ep40m_background_off.svg");
            put("icon_kp401_background_on", "svg/devicedetail/icon_kp401_background_on.svg");
            put("icon_kp401_background_off", "svg/devicedetail/icon_kp401_background_off.svg");
            put("icon_camera_hub_background_on", "svg/devicedetail/icon_camera_hub_background_on.svg");
            put("icon_camera_hub_background_off", "svg/devicedetail/icon_camera_hub_background_on.svg");
            put("icon_camera_hub_lite_background_on", "svg/devicedetail/icon_camera_hub_lite_background_on.svg");
            put("icon_camera_hub_lite_background_off", "svg/devicedetail/icon_camera_hub_lite_background_on.svg");
            put("icon_bollard_background_on", "svg/devicedetail/icon_bollard_light_background_on.svg");
            put("icon_bollard_background_off", "svg/devicedetail/icon_bollard_light_background_off.svg");
            put("icon_pathway_light_background_on", "svg/devicedetail/icon_pathway_light_background_on.svg");
            put("icon_pathway_light_background_off", "svg/devicedetail/icon_pathway_light_background_off.svg");
            put("icon_fountain_background_on", "svg/devicedetail/icon_fountain_background_on.svg");
            put("icon_fountain_background_off", "svg/devicedetail/icon_fountain_background_off.svg");
            put("icon_snowman_background_on", "svg/devicedetail/icon_snowman_background_on.svg");
            put("icon_snowman_background_off", "svg/devicedetail/icon_snowman_background_off.svg");
            put("icon_lb_background_on", "svg/devicedetail/icon_lb_background_on.svg");
            put("icon_lb_background_off", "svg/devicedetail/icon_lb_background_off.svg");
            put("icon_zdevice_lb_background_on", "svg/devicedetail/icon_zdevice_lb_background_on.svg");
            put("icon_zdevice_lb_background_off", "svg/devicedetail/icon_zdevice_lb_background_off.svg");
            put("icon_lamp_modern_background_on", "svg/devicedetail/icon_lamp_modern_background_on.svg");
            put("icon_lamp_modern_background_off", "svg/devicedetail/icon_lamp_modern_background_off.svg");
            put("icon_lamp_traditional_background_on", "svg/devicedetail/icon_lamp_traditional_background_on.svg");
            put("icon_lamp_traditional_background_off", "svg/devicedetail/icon_lamp_traditional_background_off.svg");
            put("icon_desk_lamp_modern_background_on", "svg/devicedetail/icon_desk_lamp_modern_background_on.svg");
            put("icon_desk_lamp_modern_background_off", "svg/devicedetail/icon_desk_lamp_modern_background_off.svg");
            put("icon_floor_lamp_modern_1_background_on", "svg/devicedetail/icon_floor_lamp_modern_1_background_on.svg");
            put("icon_floor_lamp_modern_1_background_off", "svg/devicedetail/icon_floor_lamp_modern_1_background_off.svg");
            put("icon_floor_lamp_modern_2_background_on", "svg/devicedetail/icon_floor_lamp_modern_2_background_on.svg");
            put("icon_floor_lamp_modern_2_background_off", "svg/devicedetail/icon_floor_lamp_modern_2_background_off.svg");
            put("icon_pendant_light_background_on", "svg/devicedetail/icon_pendant_light_background_on.svg");
            put("icon_pendant_light_background_off", "svg/devicedetail/icon_pendant_light_background_off.svg");
            put("icon_track_light_background_on", "svg/devicedetail/icon_track_light_background_on.svg");
            put("icon_track_light_background_off", "svg/devicedetail/icon_track_light_background_off.svg");
            put("icon_pendant_light_triplet_background_on", "svg/devicedetail/icon_pendant_light_triplet_background_on.svg");
            put("icon_pendant_light_triplet_background_off", "svg/devicedetail/icon_pendant_light_triplet_background_off.svg");
            put("icon_fixture_background_on", "svg/devicedetail/icon_fixture_background_on.svg");
            put("icon_fixture_background_off", "svg/devicedetail/icon_fixture_background_off.svg");
            put("icon_lb200_series_background_on", "svg/devicedetail/icon_lb200_series_background_on.svg");
            put("icon_lb200_series_background_off", "svg/devicedetail/icon_lb200_series_background_off.svg");
            put("icon_flourescent_ballast_background_on", "svg/devicedetail/icon_flourescent_ballast_background_on.svg");
            put("icon_flourescent_ballast_background_off", "svg/devicedetail/icon_flourescent_ballast_background_off.svg");
            put("icon_ceiling_fan_background_on", "svg/devicedetail/icon_ceiling_fan_background_on.svg");
            put("icon_ceiling_fan_background_off", "svg/devicedetail/icon_ceiling_fan_background_off.svg");
            put("icon_ceiling_fan_modern_background_on", "svg/devicedetail/icon_ceiling_fan_modern_background_on.svg");
            put("icon_ceiling_fan_modern_background_off", "svg/devicedetail/icon_ceiling_fan_modern_background_off.svg");
            put("icon_ls_background_on", "svg/devicedetail/icon_ls_background_on.svg");
            put("icon_ls_background_off", "svg/devicedetail/icon_ls_background_off.svg");
            put("icon_sd_background_on", "svg/devicedetail/icon_sd_background_on.svg");
            put("icon_sd_background_off", "svg/devicedetail/icon_sd_background_off.svg");
            put("icon_ks200_background", "svg/devicedetail/icon_ks200_background.svg");
            put("icon_ks220m_background", "svg/devicedetail/icon_ks220m_background.svg");
            put("icon_ks200_background_on", "svg/devicedetail/icon_ks200_background_on.svg");
            put("icon_ks200_background_off", "svg/devicedetail/icon_ks200_background_off.svg");
            put("icon_ks220_background_on", "svg/devicedetail/icon_ks220_background_on.svg");
            put("icon_ks220_background_off", "svg/devicedetail/icon_ks220_background_off.svg");
            put("icon_ep40a_background", "svg/devicedetail/icon_ep40a_background.svg");
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<a, String> f13453g = new LinkedHashMap<a, String>() { // from class: com.tplink.hellotp.features.device.detail.common.image.DeviceDetailImageResolver.2
        {
            DeviceType deviceType = DeviceType.SMART_PLUG;
            put(new a(deviceType.getValue(), null), "icon_sp");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS107), "icon_hs107");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.HS300), "icon_hs300");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP303), "icon_kp303");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP200), "icon_kp200");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP400), "icon_kp400");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40A), "icon_ep40a");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP405), "icon_kp401");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.KP401), "icon_kp401");
            put(new a(deviceType.getValue(), DeviceRegistry.SmartPlug.EP40), "icon_ep40");
            DeviceType deviceType2 = DeviceType.SMART_BULB;
            put(new a(deviceType2.getValue(), null), "icon_lb");
            put(new a(deviceType2.getValue(), DeviceRegistry.Light.LB200), "icon_lb_200_series");
            put(new a(deviceType2.getValue(), DeviceRegistry.Light.LB230), "icon_lb_200_series");
            put(new a(deviceType2.getValue(), DeviceRegistry.Light.KL430), "icon_light_strip");
            put(new a(deviceType2.getValue(), DeviceRegistry.Light.KL400L5), "icon_light_strip");
            put(new a(deviceType2.getValue(), DeviceRegistry.Light.KL400L10), "icon_light_strip");
            put(new a(deviceType2.getValue(), DeviceRegistry.Light.KL420L5), "icon_light_strip");
            put(new a(DeviceType.SMART_PLUG_MINI.getValue(), null), "icon_sp_mini");
            DeviceType deviceType3 = DeviceType.SMART_SWITCH;
            put(new a(deviceType3.getValue(), null), "icon_sw");
            put(new a(deviceType3.getValue(), DeviceRegistry.SmartPlug.KS200M), "icon_ks200m");
            put(new a(deviceType3.getValue(), DeviceRegistry.SmartPlug.KS200), "icon_ks200");
            DeviceType deviceType4 = DeviceType.HUB;
            put(new a(deviceType4.getValue(), null), "icon_camera_hub");
            put(new a(deviceType4.getValue(), DeviceRegistry.Hub.KH310), "icon_camera_hub_lite");
            DeviceType deviceType5 = DeviceType.SMART_DIMMER;
            put(new a(deviceType5.getValue(), null), "icon_sd");
            put(new a(deviceType5.getValue(), DeviceRegistry.SmartPlug.KS220M), "icon_ks220m");
            put(new a(deviceType5.getValue(), DeviceRegistry.SmartPlug.ES20M), "icon_ks220m");
            put(new a(deviceType5.getValue(), DeviceRegistry.SmartPlug.KS220), "icon_ks220");
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set<String> f13454h = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.detail.common.image.DeviceDetailImageResolver.3
        {
            add(DeviceRegistry.SmartPlug.HS107);
            add(DeviceRegistry.SmartPlug.KP200);
            add(DeviceRegistry.SmartPlug.HS300);
            add(DeviceRegistry.SmartPlug.KP303);
            add(DeviceRegistry.SmartPlug.KP400);
            add(DeviceRegistry.SmartPlug.EP40);
            add(DeviceRegistry.SmartPlug.EP40A);
            add(DeviceRegistry.SmartPlug.KP401);
            add(DeviceRegistry.SmartPlug.KP405);
            add(DeviceRegistry.Light.LB200);
            add(DeviceRegistry.Light.LB230);
            add(DeviceRegistry.Light.KL430);
            add(DeviceRegistry.Light.KL400L5);
            add(DeviceRegistry.Light.KL400L10);
            add(DeviceRegistry.Light.KL420L5);
            add(DeviceRegistry.Hub.KH310);
            add(DeviceRegistry.SmartPlug.KS220M);
            add(DeviceRegistry.SmartPlug.ES20M);
            add(DeviceRegistry.SmartPlug.KS200M);
            add(DeviceRegistry.SmartPlug.KS200);
            add(DeviceRegistry.SmartPlug.KS220);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DevicePortraitRepository f13455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f13456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KasaUserFormFactors f13457c;

    public DeviceDetailImageResolver(Context context, DevicePortraitRepository devicePortraitRepository) {
        Context applicationContext = context.getApplicationContext();
        this.f13456b = applicationContext;
        this.f13455a = devicePortraitRepository;
        i(applicationContext.getResources());
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) i.u().h().get(KasaUserFormFactors.class);
        this.f13457c = kasaUserFormFactors;
        kasaUserFormFactors.init();
    }

    private void b(StateListDrawable stateListDrawable, String str, String str2) {
        try {
            String strC = c(str);
            String strC2 = c(str2);
            PictureDrawable pictureDrawable = new PictureDrawable(SVG.g(this.f13456b.getAssets(), strC).m());
            PictureDrawable pictureDrawable2 = new PictureDrawable(SVG.g(this.f13456b.getAssets(), strC2).m());
            stateListDrawable.addState(new int[]{R.attr.state_activated}, pictureDrawable);
            stateListDrawable.addState(new int[]{-16843518}, pictureDrawable2);
        } catch (SVGParseException e11) {
            r.b(f13450d, r.d(e11));
        } catch (IOException e12) {
            r.b(f13450d, r.d(e12));
        }
    }

    @Nullable
    private String c(String str) {
        Map<String, String> map = f13452f;
        String str2 = map.containsKey(str) ? map.get(str) : null;
        return str2 != null ? this.f13457c.getFileNameFromAssets(str2) : str2;
    }

    private String d(String str) {
        if (!TextUtils.isEmpty(str) && f13454h.contains(str)) {
            return str;
        }
        return null;
    }

    @Nullable
    private StateListDrawable e(com.tplink.hellotp.features.device.deviceportrait.a aVar, DeviceContext deviceContext) {
        Bitmap bitmapC;
        Context context = this.f13456b;
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(aVar.c()) || (bitmapC = e.c(new com.tplink.hellotp.features.device.deviceportrait.c(this.f13455a).h(deviceContext, this.f13456b))) == null) {
            return null;
        }
        Bitmap bitmapD = e.d(bitmapC);
        StateListDrawable stateListDrawable = new StateListDrawable();
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmapC);
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, bitmapD);
        stateListDrawable.addState(new int[]{R.attr.state_activated}, bitmapDrawable);
        stateListDrawable.addState(new int[]{-16843518}, bitmapDrawable2);
        return stateListDrawable;
    }

    @Nullable
    private StateListDrawable f(DeviceContext deviceContext) {
        com.tplink.hellotp.features.device.deviceportrait.a aVarE = this.f13455a.e(deviceContext);
        if (aVarE == null) {
            return null;
        }
        if (aVarE.e()) {
            return e(aVarE, deviceContext);
        }
        Map<String, DevicePortraitBackgroundItem> map = f13451e;
        DevicePortraitBackgroundItem devicePortraitBackgroundItem = map.containsKey(aVarE.d()) ? map.get(aVarE.d()) : null;
        if (devicePortraitBackgroundItem == null) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        b(stateListDrawable, devicePortraitBackgroundItem.getPortraitBackGroundOn(), devicePortraitBackgroundItem.getPortraitBackGroundOff());
        return stateListDrawable;
    }

    private StateListDrawable g(DeviceType deviceType, @Nullable String str) {
        String portraitBackGroundOff;
        String str2;
        StateListDrawable stateListDrawable = new StateListDrawable();
        DevicePortraitBackgroundItem devicePortraitBackgroundItem = f13451e.get(f13453g.get(new a(deviceType.getValue(), !TextUtils.isEmpty(str) ? d(str) : null)));
        if (devicePortraitBackgroundItem == null) {
            str2 = "icon_sp_background_on";
            portraitBackGroundOff = "icon_sp_background_off";
        } else {
            String portraitBackGroundOn = devicePortraitBackgroundItem.getPortraitBackGroundOn();
            portraitBackGroundOff = devicePortraitBackgroundItem.getPortraitBackGroundOff();
            str2 = portraitBackGroundOn;
        }
        b(stateListDrawable, str2, portraitBackGroundOff);
        return stateListDrawable;
    }

    private StateListDrawable h(DeviceContext deviceContext) {
        return g(DeviceType.getDeviceTypeFrom(deviceContext, DeviceType.Query.getDefault()), deviceContext != null ? !TextUtils.isEmpty(deviceContext.getModel()) ? d(deviceContext.getModel()) : d(deviceContext.getDeviceModel()) : null);
    }

    private void i(Resources resources) {
        DevicePortraitBackgroundItem[] devicePortraitBackgroundItemArr;
        if (!f13451e.isEmpty() || (devicePortraitBackgroundItemArr = (DevicePortraitBackgroundItem[]) JsonUtils.c(j(resources), DevicePortraitBackgroundItem[].class)) == null) {
            return;
        }
        for (DevicePortraitBackgroundItem devicePortraitBackgroundItem : devicePortraitBackgroundItemArr) {
            f13451e.put(devicePortraitBackgroundItem.getPortraitName(), devicePortraitBackgroundItem);
        }
    }

    private String j(Resources resources) {
        try {
            InputStream inputStreamOpen = resources.getAssets().open("deviceicons/backgroundmapping/device_background_mapping.json");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return new String(bArr, "UTF-8");
        } catch (IOException e11) {
            r.c(DimmerSlidingBar.class.getSimpleName(), e11.getMessage(), e11);
            return null;
        }
    }

    @Override // com.tplink.hellotp.features.device.c
    public StateListDrawable a(DeviceContext deviceContext) {
        StateListDrawable stateListDrawableF = f(deviceContext);
        return stateListDrawableF == null ? h(deviceContext) : stateListDrawableF;
    }
}
