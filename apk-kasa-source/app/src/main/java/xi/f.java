package xi;

import android.content.res.Resources;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: KasaCareWelcomeViewModelResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0005B\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u0011"}, d2 = {"Lxi/f;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/a;", "a", "deviceDisplayCriteria", "", "d", "c", "Lxk/b;", "b", "Landroid/content/res/Resources;", "Landroid/content/res/Resources;", "resources", "<init>", "(Landroid/content/res/Resources;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, String> f92768c = i0.i(pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC100), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_smart_spot.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC105), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_smart_spot.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC400), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_smart_spot.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC401), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_smart_spot.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC60), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_smart_spot.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC110), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam_pan_tilt.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC115), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam_pan_tilt.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KD110), "svg/featuretutorial/camera/doorbell/welcome_to_kasa_cam_doorbell.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC410S), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam_pan_tilt.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC411S), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam_pan_tilt.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC70), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam_pan_tilt.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC71), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam_pan_tilt.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC120), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC125), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC200), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_outdoor_cam.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC420WS), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_outdoor_cam_kc420ws.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, "KC300"), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam_hub_child.svg"), pf0.h.a(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC310), "svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam_hub_child_lite.svg"));

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Resources resources;

    public f(Resources resources) {
        kotlin.jvm.internal.j.h(resources, "resources");
        this.resources = resources;
    }

    private final com.tplink.hellotp.features.device.a a(DeviceContext deviceContext) {
        return new com.tplink.hellotp.features.device.a(deviceContext.getDeviceType(), deviceContext.getModel());
    }

    private final String c(com.tplink.hellotp.features.device.a deviceDisplayCriteria) {
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC100))) {
            String string = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_message);
            kotlin.jvm.internal.j.g(string, "resources.getString(R.st…_kasa_smart_spot_message)");
            return string;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC105))) {
            String string2 = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_message);
            kotlin.jvm.internal.j.g(string2, "resources.getString(R.st…_kasa_smart_spot_message)");
            return string2;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC400))) {
            String string3 = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_message);
            kotlin.jvm.internal.j.g(string3, "resources.getString(R.st…_kasa_smart_spot_message)");
            return string3;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC401))) {
            String string4 = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_message);
            kotlin.jvm.internal.j.g(string4, "resources.getString(R.st…_kasa_smart_spot_message)");
            return string4;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC60))) {
            String string5 = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_message);
            kotlin.jvm.internal.j.g(string5, "resources.getString(R.st…_kasa_smart_spot_message)");
            return string5;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC110))) {
            String string6 = this.resources.getString(p.kc110_ftt_welcome_to_desc);
            kotlin.jvm.internal.j.g(string6, "resources.getString(R.st…c110_ftt_welcome_to_desc)");
            return string6;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC115))) {
            String string7 = this.resources.getString(p.kc110_ftt_welcome_to_desc);
            kotlin.jvm.internal.j.g(string7, "resources.getString(R.st…c110_ftt_welcome_to_desc)");
            return string7;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KD110))) {
            String string8 = this.resources.getString(p.kd110_ftt_welcome_to_kasa_smart_doorbell_message);
            kotlin.jvm.internal.j.g(string8, "resources.getString(R.st…a_smart_doorbell_message)");
            return string8;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC410S))) {
            String string9 = this.resources.getString(p.kc110_ftt_welcome_to_desc);
            kotlin.jvm.internal.j.g(string9, "resources.getString(R.st…c110_ftt_welcome_to_desc)");
            return string9;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC411S))) {
            String string10 = this.resources.getString(p.kc110_ftt_welcome_to_desc);
            kotlin.jvm.internal.j.g(string10, "resources.getString(R.st…c110_ftt_welcome_to_desc)");
            return string10;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC70))) {
            String string11 = this.resources.getString(p.kc110_ftt_welcome_to_desc);
            kotlin.jvm.internal.j.g(string11, "resources.getString(R.st…c110_ftt_welcome_to_desc)");
            return string11;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC71))) {
            String string12 = this.resources.getString(p.kc110_ftt_welcome_to_desc);
            kotlin.jvm.internal.j.g(string12, "resources.getString(R.st…c110_ftt_welcome_to_desc)");
            return string12;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, "KC300"))) {
            String string13 = this.resources.getString(p.kc300_first_time_tutorial_welcome_to_kasa_cam_battery_detail);
            kotlin.jvm.internal.j.g(string13, "resources.getString(R.st…_kasa_cam_battery_detail)");
            return string13;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC310))) {
            String string14 = this.resources.getString(p.kc310_first_time_tutorial_welcome_to_kasa_cam_battery_detail);
            kotlin.jvm.internal.j.g(string14, "resources.getString(R.st…_kasa_cam_battery_detail)");
            return string14;
        }
        String string15 = this.resources.getString(p.KC120_first_time_tutorial_welcome_to_kasa_cam_detail);
        kotlin.jvm.internal.j.g(string15, "resources.getString(R.st…lcome_to_kasa_cam_detail)");
        return string15;
    }

    private final String d(com.tplink.hellotp.features.device.a deviceDisplayCriteria) {
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC100))) {
            String string = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_title);
            kotlin.jvm.internal.j.g(string, "resources.getString(R.st…to_kasa_smart_spot_title)");
            return string;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC105))) {
            String string2 = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_title);
            kotlin.jvm.internal.j.g(string2, "resources.getString(R.st…to_kasa_smart_spot_title)");
            return string2;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC400))) {
            String string3 = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_title);
            kotlin.jvm.internal.j.g(string3, "resources.getString(R.st…to_kasa_smart_spot_title)");
            return string3;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC401))) {
            String string4 = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_title);
            kotlin.jvm.internal.j.g(string4, "resources.getString(R.st…to_kasa_smart_spot_title)");
            return string4;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC60))) {
            String string5 = this.resources.getString(p.kc100_ftt_welcome_to_kasa_smart_spot_title);
            kotlin.jvm.internal.j.g(string5, "resources.getString(R.st…to_kasa_smart_spot_title)");
            return string5;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC110))) {
            String string6 = this.resources.getString(p.kc110_ftt_welcome_to_title);
            kotlin.jvm.internal.j.g(string6, "resources.getString(R.st…110_ftt_welcome_to_title)");
            return string6;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC115))) {
            String string7 = this.resources.getString(p.kc110_ftt_welcome_to_title);
            kotlin.jvm.internal.j.g(string7, "resources.getString(R.st…110_ftt_welcome_to_title)");
            return string7;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KD110))) {
            String string8 = this.resources.getString(p.kd110_ftt_welcome_to_kasa_smart_doorbell_title);
            kotlin.jvm.internal.j.g(string8, "resources.getString(R.st…asa_smart_doorbell_title)");
            return string8;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC410S))) {
            String string9 = this.resources.getString(p.kc110_ftt_welcome_to_title);
            kotlin.jvm.internal.j.g(string9, "resources.getString(R.st…110_ftt_welcome_to_title)");
            return string9;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC411S))) {
            String string10 = this.resources.getString(p.kc110_ftt_welcome_to_title);
            kotlin.jvm.internal.j.g(string10, "resources.getString(R.st…110_ftt_welcome_to_title)");
            return string10;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC70))) {
            String string11 = this.resources.getString(p.kc110_ftt_welcome_to_title);
            kotlin.jvm.internal.j.g(string11, "resources.getString(R.st…110_ftt_welcome_to_title)");
            return string11;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.EC71))) {
            String string12 = this.resources.getString(p.kc110_ftt_welcome_to_title);
            kotlin.jvm.internal.j.g(string12, "resources.getString(R.st…110_ftt_welcome_to_title)");
            return string12;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, "KC300"))) {
            String string13 = this.resources.getString(p.kc300_first_time_tutorial_welcome_to_kasa_cam_battery_title);
            kotlin.jvm.internal.j.g(string13, "resources.getString(R.st…o_kasa_cam_battery_title)");
            return string13;
        }
        if (kotlin.jvm.internal.j.c(deviceDisplayCriteria, new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC310))) {
            String string14 = this.resources.getString(p.kc310_first_time_tutorial_welcome_to_kasa_cam_battery_title);
            kotlin.jvm.internal.j.g(string14, "resources.getString(R.st…o_kasa_cam_battery_title)");
            return string14;
        }
        String string15 = this.resources.getString(p.KC120_first_time_tutorial_welcome_to_kasa_cam_title);
        kotlin.jvm.internal.j.g(string15, "resources.getString(R.st…elcome_to_kasa_cam_title)");
        return string15;
    }

    public final xk.b b(DeviceContext deviceContext) {
        if (deviceContext != null) {
            com.tplink.hellotp.features.device.a aVarA = a(deviceContext);
            String str = f92768c.get(aVarA);
            String strD = d(aVarA);
            xk.b bVarE = new b.C0802b().f0(strD).c0(c(aVarA)).W(str).E();
            kotlin.jvm.internal.j.g(bVarE, "Builder()\n              …                 .build()");
            return bVarE;
        }
        String string = this.resources.getString(p.KC120_first_time_tutorial_welcome_to_kasa_cam_title);
        kotlin.jvm.internal.j.g(string, "resources.getString(R.st…elcome_to_kasa_cam_title)");
        String string2 = this.resources.getString(p.KC120_first_time_tutorial_welcome_to_kasa_cam_detail);
        kotlin.jvm.internal.j.g(string2, "resources.getString(R.st…lcome_to_kasa_cam_detail)");
        xk.b bVarE2 = new b.C0802b().f0(string).c0(string2).W("svg/featuretutorial/camera/kasacare/welcome_to_kasa_cam.svg").E();
        kotlin.jvm.internal.j.g(bVarE2, "Builder()\n              …                 .build()");
        return bVarE2;
    }
}
