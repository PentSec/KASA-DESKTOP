package yj;

import android.content.res.Resources;
import android.view.View;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.LegacyPhysicalInstallationActivity;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.h;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: ViewModelResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f93389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f93390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zj.b f93391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f93392d = new ViewOnClickListenerC0817a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f93393e = new b();

    /* JADX INFO: renamed from: yj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewModelResolver.java */
    class ViewOnClickListenerC0817a implements View.OnClickListener {
        ViewOnClickListenerC0817a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f93391c.K();
        }
    }

    /* JADX INFO: compiled from: ViewModelResolver.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f93391c.E4();
        }
    }

    public a(Resources resources, View.OnClickListener onClickListener, zj.b bVar) {
        this.f93389a = resources;
        this.f93390b = onClickListener;
        this.f93391c = bVar;
    }

    private xk.b b(com.tplink.hellotp.features.device.a aVar) {
        b.C0802b c0802b = new b.C0802b();
        c0802b.V(c(p.button_next)).T(this.f93392d).R(this.f93390b).S(h.ic_arrow_back);
        if (new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC200).equals(aVar)) {
            c0802b.f0(c(p.kc200_wall_mount_attach_the_camera_title)).c0(c(p.kc200_wall_mount_attach_the_camera_detail)).L(c(p.nav_help)).J(this.f93393e);
        } else if (new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC420WS).equals(aVar)) {
            c0802b.f0(c(p.kc200_wall_mount_attach_the_camera_title)).c0(c(p.kc420ws_attach_the_camera_subtitle_2)).V(c(p.button_done));
        } else {
            c0802b.f0(c(p.kc200_wall_mount_attach_the_camera_title)).c0(c(p.kc120_wall_mount_qttach_the_camera_msg));
        }
        return c0802b.E();
    }

    private String c(int i11) {
        return this.f93389a.getString(i11);
    }

    private String d(com.tplink.hellotp.features.device.a aVar) {
        return new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC420WS).equals(aVar) ? c(p.kc420ws_camera_preivew_subtitle) : c(p.kc200_wall_mount_camera_preview_detail);
    }

    public xk.b e(com.tplink.hellotp.features.device.a aVar, String str) {
        if (str.equals(LegacyPhysicalInstallationActivity.f19208y)) {
            return new b.C0802b().f0(c(p.kc200_wall_mount_camera_preview_title)).c0(d(aVar)).V(c(p.button_next)).L(c(p.nav_help)).T(this.f93392d).J(this.f93393e).R(this.f93390b).S(h.ic_arrow_back).E();
        }
        if (str.equals(LegacyPhysicalInstallationActivity.B)) {
            return b(aVar);
        }
        return null;
    }
}
