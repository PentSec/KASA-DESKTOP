package bk;

import android.content.res.Resources;
import android.view.View;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.LegacyPhysicalInstallationActivity;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: ViewModelResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f1314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f1315b;

    public a(Resources resources, View.OnClickListener onClickListener) {
        this.f1314a = resources;
        this.f1315b = onClickListener;
    }

    private b a(com.tplink.hellotp.features.device.a aVar) {
        b.C0802b c0802b = new b.C0802b();
        c0802b.f0(b(p.kc200_wall_mount_other_helpful_items_title)).S(h.close).R(this.f1315b);
        if (new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC200).equals(aVar)) {
            c0802b.I(j.view_other_helpful_items);
        } else if (new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC420WS).equals(aVar)) {
            c0802b.I(j.view_other_helpful_items_kc420ws);
        } else {
            c0802b.I(j.view_other_helpful_items_kc120);
        }
        return c0802b.E();
    }

    private String b(int i11) {
        return this.f1314a.getString(i11);
    }

    public b c(com.tplink.hellotp.features.device.a aVar, String str) {
        if (str.equals(LegacyPhysicalInstallationActivity.I)) {
            return a(aVar);
        }
        if (str.equals(LegacyPhysicalInstallationActivity.L)) {
            return new b.C0802b().f0(b(p.nav_help)).I(j.view_camera_preview_help).S(h.close).R(this.f1315b).E();
        }
        if (str.equals(LegacyPhysicalInstallationActivity.M)) {
            return new b.C0802b().f0(b(p.kc200_wall_mount_alternate_mounting_angles_title)).c0(b(p.kc200_wall_mount_alternate_mounting_angles_detail)).L(b(p.button_done)).J(this.f1315b).F("lottie/physicalinstallation/outdoorcamera/COP6.1.json").M(true).E();
        }
        return null;
    }
}
