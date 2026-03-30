package ak;

import android.content.res.Resources;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.List;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: ViewModelResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f627a;

    public b(Resources resources) {
        this.f627a = resources;
    }

    private List<ti.b> a() {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc_obd_positioning_tip1_title)).c0(this.f627a.getString(p.kc_obd_positioning_tip1_message)).F("lottie/physicalinstallation/camera/COP_2_1.json").E());
        int i11 = j.fragment_common_page_with_animation_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc_obd_positioning_tip2_title)).c0(this.f627a.getString(p.kc_obd_positioning_tip2_message)).F("lottie/physicalinstallation/camera/COP_2_2.json").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc_obd_positioning_tip3_title)).c0(this.f627a.getString(p.kc_obd_positioning_tip3_message)).F("lottie/physicalinstallation/camera/COP_2_3.json").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc_obd_positioning_tip4_title)).c0(this.f627a.getString(p.kc_obd_positioning_tip4_message)).F("lottie/physicalinstallation/camera/COP_2_4.json").E()).g(Integer.valueOf(i11)).e());
        return arrayList;
    }

    private List<ti.b> b(DeviceContext deviceContext, boolean z11) {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_avoid_direct_sunlight_title)).c0(this.f627a.getString(p.kc200_wall_mount_avoid_direct_sunlight_detail)).W("svg/physicalinstallation/camera/outdoorcamera/cop_2_1.svg").E());
        int i11 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_be_mindful_wifi_strength_title)).c0(this.f627a.getString(p.kc200_wall_mount_be_mindful_wifi_strength_detail)).W("svg/physicalinstallation/camera/outdoorcamera/cop_2_2.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_consider_surroundings_title)).c0(this.f627a.getString(p.kc200_wall_mount_consider_surroundings_detail)).W("svg/physicalinstallation/camera/outdoorcamera/cop_2_3.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_just_out_of_reach_title)).c0(this.f627a.getString(p.kc200_wall_mount_just_out_of_reach_detail)).W("svg/physicalinstallation/camera/outdoorcamera/cop_2_4.svg").E()).g(Integer.valueOf(i11)).e());
        if ("KC200(EU)".equals(deviceContext.getDeviceModel()) && z11) {
            arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_weatherproof_your_power_title)).c0(this.f627a.getString(p.kc200_eu_wall_mount_weatherproof_your_power_detail)).W("svg/physicalinstallation/camera/outdoorcamera/cop_2_5_eu.svg").E()).g(Integer.valueOf(i11)).e());
        } else {
            arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_weatherproof_your_power_title)).c0(this.f627a.getString(p.kc200_wall_mount_weatherproof_your_power_detail)).W("svg/physicalinstallation/camera/outdoorcamera/cop_2_5.svg").E()).g(Integer.valueOf(i11)).e());
        }
        return arrayList;
    }

    private List<ti.b> c() {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_consider_surroundings_title)).c0(this.f627a.getString(p.kc300_wall_mount_consider_surrounding_message)).W("svg/placementtutorial/camera/camerahub/consider_surroundings.svg").E());
        int i11 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_avoid_direct_sunlight_title)).c0(this.f627a.getString(p.kc200_wall_mount_avoid_direct_sunlight_detail)).W("svg/placementtutorial/camera/camerahub/avoid_direct_sunlight.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc300_wall_mount_avoid_infrared_reflection)).c0(this.f627a.getString(p.kc300_wall_mount_avoid_infrared_reflection_detail)).W("svg/placementtutorial/camera/camerahub/avoid_infrared_reflection.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc300_wall_mount_maximize_battery_life_title)).c0(this.f627a.getString(p.kc300_wall_mount_maximize_battery_life_message)).W("svg/placementtutorial/camera/camerahub/maximize_battery_life.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_just_out_of_reach_title)).c0(this.f627a.getString(p.kc300_wall_mount_just_out_of_reach_message)).W("svg/placementtutorial/camera/camerahub/just_out_reach.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_be_mindful_wifi_strength_title)).c0(this.f627a.getString(p.kc300_wall_mount_wifi_strength_message)).W("svg/placementtutorial/camera/camerahub/mindful_of_strength.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_weatherproof_your_power_title)).c0(this.f627a.getString(p.kc300_wall_mount_weather_proof_power_message)).W("svg/placementtutorial/camera/camerahub/weatherproof_your_power.svg").E()).g(Integer.valueOf(i11)).e());
        return arrayList;
    }

    private List<ti.b> d() {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_consider_surroundings_title)).c0(this.f627a.getString(p.kc310_wall_mount_consider_surrounding_message)).W("svg/placementtutorial/camera/camerahubchildlite/consider_surroundings.svg").E());
        int i11 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_avoid_direct_sunlight_title)).c0(this.f627a.getString(p.kc310_wall_mount_avoid_direct_sunlight_detail)).W("svg/placementtutorial/camera/camerahubchildlite/avoid_driect_sunglight.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc300_wall_mount_maximize_battery_life_title)).c0(this.f627a.getString(p.kc310_wall_mount_maximize_battery_life_message)).W("svg/placementtutorial/camera/camerahub/maximize_battery_life.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_just_out_of_reach_title)).c0(this.f627a.getString(p.kc310_wall_mount_just_out_of_reach_message)).W("svg/placementtutorial/camera/camerahubchildlite/just_out_of_reach.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc310_wall_mount_signal_strength_title)).c0(this.f627a.getString(p.kc310_wall_mount_wifi_strength_message)).W("svg/placementtutorial/camera/camerahubchildlite/wifi_strength.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_weatherproof_your_power_title)).c0(this.f627a.getString(p.kc310_wall_mount_weather_proof_power_message)).W("svg/placementtutorial/camera/camerahub/weatherproof_your_power.svg").E()).g(Integer.valueOf(i11)).e());
        return arrayList;
    }

    private List<ti.b> e(DeviceContext deviceContext) {
        ArrayList arrayList = new ArrayList();
        c.b bVarI = new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_avoid_direct_sunlight_title)).c0(this.f627a.getString(p.kc200_wall_mount_avoid_direct_sunlight_detail)).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cop_2_1.svg").E());
        int i11 = j.fragment_common_page_with_svg_template;
        arrayList.add(bVarI.g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_be_mindful_wifi_strength_title)).c0(this.f627a.getString(p.kc200_wall_mount_be_mindful_wifi_strength_detail)).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cop_2_2.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_consider_surroundings_title)).c0(this.f627a.getString(p.kc420_wall_mount_consider_surroundings_detail)).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cop_2_3.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_just_out_of_reach_title)).c0(this.f627a.getString(p.kc200_wall_mount_just_out_of_reach_detail)).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cop_2_4.svg").E()).g(Integer.valueOf(i11)).e());
        arrayList.add(new c.b().i(new b.C0802b().f0(this.f627a.getString(p.kc200_wall_mount_weatherproof_your_power_title)).c0(this.f627a.getString(p.kc200_wall_mount_weatherproof_your_power_detail)).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cop_2_5.svg").E()).g(Integer.valueOf(i11)).e());
        return arrayList;
    }

    public List<ti.b> f(DeviceContext deviceContext, boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (DeviceRegistry.IPCamera.KC200.equals(deviceContext.getModel())) {
            arrayList.addAll(b(deviceContext, z11));
        } else if (DeviceRegistry.IPCamera.KC420WS.equals(deviceContext.getModel())) {
            arrayList.addAll(e(deviceContext));
        } else if ("KC300".equalsIgnoreCase(deviceContext.getModel())) {
            arrayList.addAll(c());
        } else if (DeviceRegistry.IPCamera.KC310.equalsIgnoreCase(deviceContext.getModel())) {
            arrayList.addAll(d());
        } else {
            arrayList.addAll(a());
        }
        return arrayList;
    }
}
