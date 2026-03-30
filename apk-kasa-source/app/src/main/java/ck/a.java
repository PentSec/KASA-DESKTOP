package ck;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.LegacyPhysicalInstallationActivity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.h;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: ViewModelResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zj.b f2045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f2046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Resources f2047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f2048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f2049e = new ViewOnClickListenerC0052a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f2050f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f2051g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View.OnClickListener f2052h = new d();

    /* JADX INFO: renamed from: ck.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewModelResolver.java */
    class ViewOnClickListenerC0052a implements View.OnClickListener {
        ViewOnClickListenerC0052a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f2045a.K();
        }
    }

    /* JADX INFO: compiled from: ViewModelResolver.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f2045a.E4();
        }
    }

    /* JADX INFO: compiled from: ViewModelResolver.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f2045a.Da();
        }
    }

    /* JADX INFO: compiled from: ViewModelResolver.java */
    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f2045a.Ye();
        }
    }

    public a(zj.b bVar, View.OnClickListener onClickListener, Resources resources, Context context) {
        this.f2045a = bVar;
        this.f2046b = onClickListener;
        this.f2047c = resources;
        this.f2048d = context;
    }

    private xk.b b() {
        b.C0802b c0802b = new b.C0802b();
        c0802b.f0(this.f2047c.getString(p.kc_obd_wall_mount_tools_title)).c0(this.f2047c.getString(p.kc200_wall_mount_lets_get_started_message)).V(this.f2047c.getString(p.button_next)).L(this.f2047c.getString(p.kc200_wall_mount_lets_get_started_link_text)).T(this.f2049e).J(this.f2050f).R(this.f2046b).S(h.ic_arrow_back).W("svg/physicalinstallation/camera/outdoorcamera/cop_1.svg");
        return c0802b.E();
    }

    private xk.b c(DeviceContext deviceContext, boolean z11) {
        b.C0802b c0802bS = new b.C0802b().T(this.f2049e).J(this.f2050f).R(this.f2046b).S(h.ic_arrow_back);
        if ("KC200(EU)".equals(deviceContext.getDeviceModel()) && z11) {
            c0802bS.f0(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_title)).c0(this.f2047c.getString(p.kc200_eu_wall_mount_bring_your_camera_outside_detail)).V(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_button)).b0(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_link_text)).Z(this.f2050f).L(this.f2047c.getString(p.button_help)).J(this.f2051g).W("svg/physicalinstallation/camera/outdoorcamera/cop_2_eu.svg");
        } else if (DeviceRegistry.IPCamera.KC200.equals(deviceContext.getModel())) {
            c0802bS.f0(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_title)).c0(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_detail)).V(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_button)).L(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_link_text)).W("svg/physicalinstallation/camera/outdoorcamera/cop_2.svg");
        } else if (DeviceRegistry.IPCamera.KC420WS.equals(deviceContext.getModel())) {
            c0802bS.f0(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_title)).c0(this.f2047c.getString(p.kc420ws_bring_your_camera_outside_detail)).V(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_button)).L(this.f2047c.getString(p.kc200_wall_mount_bring_your_camera_outside_link_text)).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cop_2.svg");
        } else {
            c0802bS.f0(this.f2047c.getString(p.kc_obd_wall_mount_place_your_camera_title)).c0(this.f2047c.getString(p.kc120_wall_mount_place_your_camera_msg)).V(this.f2047c.getString(p.button_preview)).L(this.f2047c.getString(p.button_placement_tips)).W("svg/physicalinstallation/camera/place_your_camera.svg");
        }
        return c0802bS.E();
    }

    private xk.b d(DeviceContext deviceContext) {
        b.C0802b c0802b = new b.C0802b();
        if (DeviceRegistry.IPCamera.KC200.equals(deviceContext.getModel())) {
            c0802b.f0(this.f2047c.getString(p.kc200_wall_mount_camera_install_wall_plate_title)).c0(this.f2047c.getString(p.kc200_wall_mount_camera_install_wall_plate_detail)).V(this.f2047c.getString(p.button_next)).T(this.f2049e).R(this.f2046b).S(h.ic_arrow_back).W("svg/physicalinstallation/camera/outdoorcamera/cop_5.svg");
        } else if (DeviceRegistry.IPCamera.KC420WS.equals(deviceContext.getModel())) {
            c0802b.f0(this.f2047c.getString(p.kc420ws_stick_the_mounting_template_title)).c0(this.f2047c.getString(p.kc420ws_stick_the_mounting_template_detail)).V(this.f2047c.getString(p.button_next)).T(this.f2049e).R(this.f2046b).S(h.ic_arrow_back).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cop_5.svg");
        } else {
            c0802b.f0(this.f2047c.getString(p.kc120_wall_mount_affix_the_mounting_plate_title)).c0(this.f2047c.getString(p.kc120_wall_mount_affix_the_mounting_plate_msg)).V(this.f2047c.getString(p.button_next)).T(this.f2049e).R(this.f2046b).S(h.ic_arrow_back).W("svg/physicalinstallation/camera/affix_the_mounting_plate.svg");
        }
        return c0802b.E();
    }

    private xk.b e(DeviceContext deviceContext) {
        b.C0802b c0802b = new b.C0802b();
        if (DeviceRegistry.IPCamera.KC420WS.equals(deviceContext.getModel())) {
            c0802b.f0(this.f2047c.getString(p.kd_wire_guide_drill_pilot_holes_title)).c0(this.f2047c.getString(p.kc420ws_drill_pilot_holes_detail)).V(this.f2047c.getString(p.button_next)).T(this.f2049e).R(this.f2046b).S(h.ic_arrow_back).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cop_6.svg");
        } else {
            c0802b.f0(this.f2047c.getString(p.kc200_wall_mount_place_magnet_mount_title)).c0(this.f2047c.getString(p.kc200_wall_mount_place_magnet_mount_detail)).V(this.f2047c.getString(p.button_next)).L(this.f2047c.getString(p.nav_help)).T(this.f2049e).J(this.f2050f).R(this.f2046b).S(h.ic_arrow_back).F("lottie/physicalinstallation/outdoorcamera/COP6.json").M(true);
        }
        return c0802b.E();
    }

    private xk.b f(DeviceContext deviceContext) {
        b.C0802b c0802b = new b.C0802b();
        Resources resources = this.f2047c;
        int i11 = p.kc200_wall_mount_finish_up_title;
        c0802b.f0(resources.getString(i11));
        if (DeviceRegistry.IPCamera.KC200.equals(deviceContext.getModel())) {
            c0802b.f0(this.f2047c.getString(i11)).c0(this.f2047c.getString(p.kc200_wall_mount_finish_up_detail)).V(this.f2047c.getString(p.kc200_wall_mount_finish_up_button)).T(this.f2049e).R(this.f2046b).S(h.ic_arrow_back).W("svg/physicalinstallation/camera/outdoorcamera/cop_8.svg");
        } else if (DeviceRegistry.IPCamera.KC420WS.equals(deviceContext.getModel())) {
            b.C0802b c0802bF0 = c0802b.f0(this.f2047c.getString(p.kc200_wall_mount_attach_the_camera_title));
            Resources resources2 = this.f2047c;
            c0802bF0.c0(resources2.getString(p.kc420ws_attach_the_camera_subtitle_1, resources2.getString(p.kasa_camera))).V(this.f2047c.getString(p.button_next)).T(this.f2049e).R(this.f2046b).S(h.ic_arrow_back).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cop_8.svg");
        } else {
            c0802b.c0(this.f2047c.getString(p.kc120_wall_mount_finish_up_msg)).V(this.f2047c.getString(p.kc200_wall_mount_finish_up_button)).T(this.f2049e).R(this.f2046b).S(h.ic_arrow_back).W("svg/physicalinstallation/camera/finish_up.svg");
        }
        return c0802b.E();
    }

    private xk.b g(DeviceContext deviceContext) {
        b.C0802b c0802bS = new b.C0802b().f0(this.f2047c.getString(p.kc200_presetup_mount_your_camera_title)).V(this.f2047c.getString(p.button_get_started)).T(this.f2049e).J(this.f2052h).R(this.f2046b).S(h.ic_arrow_back);
        if (DeviceRegistry.IPCamera.KC200.equals(deviceContext.getModel())) {
            c0802bS.L(this.f2047c.getString(p.kc200_presetup_ill_do_it_later_link_text)).c0(this.f2047c.getString(p.kc200_presetup_mount_your_camera_msg)).W("svg/physicalinstallation/camera/outdoorcamera/cos_2.svg");
        } else if (DeviceRegistry.IPCamera.KC420WS.equals(deviceContext.getModel())) {
            c0802bS.L(this.f2047c.getString(p.kc200_presetup_ill_do_it_later_link_text)).c0(this.f2047c.getString(p.kc200_presetup_mount_your_camera_msg)).W("svg/physicalinstallation/camera/outdoorcamera/kc420ws/cos_2.svg");
        } else {
            c0802bS.L(this.f2047c.getString(p.text_no_thanks)).c0(this.f2047c.getString(p.kc120_mount_your_camera_msg)).W("svg/physicalinstallation/camera/mount_your_camera.svg");
        }
        return c0802bS.E();
    }

    @Nullable
    public xk.b h(DeviceContext deviceContext, String str, boolean z11) {
        if (deviceContext == null) {
            return null;
        }
        if (LegacyPhysicalInstallationActivity.f19205v.equals(str)) {
            return g(deviceContext);
        }
        if (LegacyPhysicalInstallationActivity.f19206w.equals(str)) {
            return b();
        }
        if (LegacyPhysicalInstallationActivity.f19207x.equals(str)) {
            return c(deviceContext, z11);
        }
        if (LegacyPhysicalInstallationActivity.f19209z.equals(str)) {
            return d(deviceContext);
        }
        if (LegacyPhysicalInstallationActivity.A.equals(str)) {
            return e(deviceContext);
        }
        if (LegacyPhysicalInstallationActivity.B.equals(str)) {
            return new b.C0802b().f0(this.f2047c.getString(p.kc200_wall_mount_attach_the_camera_title)).c0(this.f2047c.getString(p.kc200_wall_mount_attach_the_camera_detail)).V(this.f2047c.getString(p.button_next)).L(this.f2047c.getString(p.nav_help)).T(this.f2049e).J(this.f2050f).R(this.f2046b).S(h.ic_arrow_back).E();
        }
        if (LegacyPhysicalInstallationActivity.H.equals(str)) {
            return f(deviceContext);
        }
        return null;
    }
}
