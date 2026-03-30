package com.tplink.iot.Utils.iot;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.TPLongThreeMaterialDialog;
import com.tplink.iot.view.ipcamera.setting.DiagnoseSettingActivity;
import com.tplink.iot.view.ipcamera.setting.WhiteLampDurationConfigActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.NightVisionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.NightVisionModeType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Objects;

/* JADX INFO: compiled from: CameraDialogUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class a implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f23467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f23468b;

        a(TPMaterialDialogV2 tPMaterialDialogV2, k kVar) {
            this.f23467a = tPMaterialDialogV2;
            this.f23468b = kVar;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f23467a.dismiss();
            k kVar = this.f23468b;
            if (kVar != null) {
                kVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class b implements TPLongMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPLongMaterialDialogV2 f23469a;

        b(TPLongMaterialDialogV2 tPLongMaterialDialogV2) {
            this.f23469a = tPLongMaterialDialogV2;
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            this.f23469a.dismiss();
        }
    }

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class c implements TPLongThreeMaterialDialog.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ze0.r f23470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TPLongThreeMaterialDialog f23471b;

        c(ze0.r rVar, TPLongThreeMaterialDialog tPLongThreeMaterialDialog) {
            this.f23470a = rVar;
            this.f23471b = tPLongThreeMaterialDialog;
        }

        @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
        public void onClick(View view) {
            this.f23470a.onNext(Boolean.FALSE);
            this.f23471b.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.Utils.iot.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class C0362d implements TPLongThreeMaterialDialog.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f23472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ze0.r f23474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TPLongThreeMaterialDialog f23475d;

        C0362d(Activity activity, String str, ze0.r rVar, TPLongThreeMaterialDialog tPLongThreeMaterialDialog) {
            this.f23472a = activity;
            this.f23473b = str;
            this.f23474c = rVar;
            this.f23475d = tPLongThreeMaterialDialog;
        }

        @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
        public void onClick(View view) {
            Intent intent = new Intent(this.f23472a, (Class<?>) WhiteLampDurationConfigActivity.class);
            intent.putExtra("device_id_md5", this.f23473b);
            this.f23472a.startActivity(intent);
            this.f23474c.onNext(Boolean.FALSE);
            this.f23475d.dismiss();
        }
    }

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class e implements TPLongThreeMaterialDialog.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ze0.r f23477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TPLongThreeMaterialDialog f23478c;

        e(String str, ze0.r rVar, TPLongThreeMaterialDialog tPLongThreeMaterialDialog) {
            this.f23476a = str;
            this.f23477b = rVar;
            this.f23478c = tPLongThreeMaterialDialog;
        }

        @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
        public void onClick(View view) {
            ze0.q<Boolean> qVarP1 = ((NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f23476a, NightVisionRepository.class)).p1();
            ze0.r rVar = this.f23477b;
            Objects.requireNonNull(rVar);
            com.tplink.iot.Utils.iot.e eVar = new com.tplink.iot.Utils.iot.e(rVar);
            ze0.r rVar2 = this.f23477b;
            Objects.requireNonNull(rVar2);
            qVarP1.N0(eVar, new com.tplink.iot.Utils.iot.f(rVar2));
            this.f23478c.dismiss();
        }
    }

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class f implements TPLongMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPLongMaterialDialogV2 f23479a;

        f(TPLongMaterialDialogV2 tPLongMaterialDialogV2) {
            this.f23479a = tPLongMaterialDialogV2;
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            this.f23479a.dismiss();
        }
    }

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class g implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f23480a;

        g(TPMaterialDialogV2 tPMaterialDialogV2) {
            this.f23480a = tPMaterialDialogV2;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f23480a.dismiss();
        }
    }

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class h implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f23481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f23482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f23483c;

        h(TPMaterialDialogV2 tPMaterialDialogV2, Activity activity, String str) {
            this.f23481a = tPMaterialDialogV2;
            this.f23482b = activity;
            this.f23483c = str;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f23481a.dismiss();
            Intent intent = new Intent(this.f23482b, (Class<?>) DiagnoseSettingActivity.class);
            intent.putExtra("device_id_md5", this.f23483c);
            this.f23482b.startActivity(intent);
        }
    }

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class i implements TPLongMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPLongMaterialDialogV2 f23484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f23485b;

        i(TPLongMaterialDialogV2 tPLongMaterialDialogV2, k kVar) {
            this.f23484a = tPLongMaterialDialogV2;
            this.f23485b = kVar;
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            this.f23484a.dismiss();
            k kVar = this.f23485b;
            if (kVar != null) {
                kVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    class j implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f23486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f23487b;

        j(TPMaterialDialogV2 tPMaterialDialogV2, k kVar) {
            this.f23486a = tPMaterialDialogV2;
            this.f23487b = kVar;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f23486a.dismiss();
            k kVar = this.f23487b;
            if (kVar != null) {
                kVar.b();
            }
        }
    }

    /* JADX INFO: compiled from: CameraDialogUtils.java */
    public interface k {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(k kVar, View view) {
        if (kVar != null) {
            kVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(boolean z11, Activity activity, int i11, String str, ze0.r rVar) throws Exception {
        String string = z11 ? activity.getString(R.string.whitelamp_first_use_dialog_title_on) : activity.getString(R.string.whitelamp_first_use_dialog_title_off);
        String string2 = z11 ? activity.getString(R.string.whitelamp_first_open_dialog_content, Integer.valueOf(i11 / 60)) : activity.getString(R.string.whitelamp_first_close_dialog_content, Integer.valueOf(i11 / 60));
        String string3 = z11 ? activity.getString(R.string.whitelamp_first_open_dialog_option, Integer.valueOf(i11 / 60)) : activity.getString(R.string.whitelamp_first_close_dialog_option, Integer.valueOf(i11 / 60));
        if (activity == null) {
            rVar.onError(new Throwable("activity == null in Camerautils"));
        }
        TPLongThreeMaterialDialog.Builder builder = new TPLongThreeMaterialDialog.Builder(activity);
        TPLongThreeMaterialDialog tPLongThreeMaterialDialogCreate = builder.create();
        builder.t(string).g(string2).n(string3, R.color.common_iot_main_blue, new e(str, rVar, tPLongThreeMaterialDialogCreate)).o(R.string.whitelamp_first_use_dialog_setting_option, R.color.common_iot_main_blue, new C0362d(activity, str, rVar, tPLongThreeMaterialDialogCreate)).j(R.string.common_cancel, new c(rVar, tPLongThreeMaterialDialogCreate)).d(8, 0).setCancelable(false).c(false).create();
        tPLongThreeMaterialDialogCreate.show();
        if (z11) {
            w10.e.v(str, false);
        } else {
            w10.e.t(str, false);
        }
    }

    public static boolean e(String str) {
        ALCameraDevice cameraDevice;
        if (w10.e.m(str)) {
            return false;
        }
        TPCameraDeviceContext tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str);
        if (tPCameraDeviceContextY0 != null && (cameraDevice = tPCameraDeviceContextY0.getCameraDevice()) != null && cameraDevice.isUserRoleTypeDevice()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jD = w10.e.d(str);
        if (jD == -1 || jCurrentTimeMillis - jD < 604800000) {
            return false;
        }
        w10.e.A(str, true);
        return !(w10.e.a(str).booleanValue() && w10.e.k(str) && w10.e.l(str)) && yz.b.h(str);
    }

    public static void f(Activity activity, final k kVar) {
        new TPLongMaterialDialogV2.Builder(activity).setTitle(R.string.onboarding_sub_camera_exit_install_guide_dialog_title).setMessage(R.string.onboarding_sub_camera_exit_install_guide_dialog_message).i(R.string.common_cancel, R.color.common_iot_light_black, null).l(R.string.action_exit, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.Utils.iot.b
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                d.c(kVar, view);
            }
        }).show();
    }

    public static void g(Activity activity, String str) {
        if (activity == null || str == null) {
            return;
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        builder.j(activity.getApplicationContext().getString(R.string.sd_card_format_associate_diagnostics_mode)).o(R.string.go_to_diagnostics, R.color.common_iot_main_blue, new h(tPMaterialDialogV2Create, activity, str)).m(R.string.common_cancel, new g(tPMaterialDialogV2Create)).g(8, 0).setCancelable(true).c(true).create();
        if (tPMaterialDialogV2Create.isShowing()) {
            return;
        }
        tPMaterialDialogV2Create.show();
    }

    @SuppressLint({"CheckResult"})
    public static ze0.q<Boolean> h(final Activity activity, final String str, final boolean z11, final int i11) {
        return ze0.q.o(new ze0.s() { // from class: com.tplink.iot.Utils.iot.c
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                d.d(z11, activity, i11, str, rVar);
            }
        });
    }

    public static void i(Activity activity, k kVar) {
        if (activity == null) {
            return;
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        builder.j(activity.getApplicationContext().getString(R.string.tapo_care_ad_close_content, "30")).o(R.string.action_got_it, R.color.common_iot_main_blue, new a(tPMaterialDialogV2Create, kVar)).l(R.string.let_me_think, R.color.common_iot_main_blue, new j(tPMaterialDialogV2Create, kVar)).g(8, 0).setCancelable(true).c(true).create();
        if (tPMaterialDialogV2Create.isShowing()) {
            return;
        }
        tPMaterialDialogV2Create.show();
    }

    public static void j(Activity activity, String str) {
        ALCameraDevice cameraDevice;
        if (activity == null || (cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice()) == null || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().isSupportNightVision()) {
            return;
        }
        CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CameraSettingRepository.class);
        NightVisionRepository nightVisionRepository = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, NightVisionRepository.class);
        if (cameraSettingRepository.I0() || nightVisionRepository.getNightVisionMode() != NightVisionModeType.SMART) {
            return;
        }
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
        TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        builder.q(activity.getApplicationContext().getString(R.string.whitelamp_smart_night_vision_invalid_title)).g(activity.getApplicationContext().getString(R.string.whitelamp_smart_night_vision_invalid_content)).l(R.string.common_ok, R.color.common_iot_main_blue, new f(tPLongMaterialDialogV2Create)).d(8, 0).setCancelable(true).c(true).create();
        if (tPLongMaterialDialogV2Create.isShowing()) {
            return;
        }
        tPLongMaterialDialogV2Create.show();
    }

    public static void k(Activity activity, k kVar) {
        if (activity == null) {
            return;
        }
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
        TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        builder.g(activity.getApplicationContext().getString(R.string.tapo_care_ad_close_content, "30")).l(R.string.action_got_it, R.color.common_iot_main_blue, new i(tPLongMaterialDialogV2Create, kVar)).d(8, 0).setCancelable(true).c(true).create();
        if (tPLongMaterialDialogV2Create.isShowing()) {
            return;
        }
        tPLongMaterialDialogV2Create.show();
    }

    public static void l(Activity activity, String str) {
        boolean zHasComponent;
        boolean zIsSupportBabyCry;
        boolean zHasComponent2;
        String string;
        ALCameraDevice aLCameraDevice = (ALCameraDevice) TPIoTClientManager.W0(str);
        if (aLCameraDevice == null || aLCameraDevice.getCameraComponent() == null) {
            zHasComponent = false;
            zIsSupportBabyCry = false;
            zHasComponent2 = false;
        } else {
            zIsSupportBabyCry = aLCameraDevice.getCameraComponent().isSupportBabyCry();
            zHasComponent2 = aLCameraDevice.getCameraComponent().hasComponent(ComponentType.TARGET_TRACK);
            zHasComponent = aLCameraDevice.getCameraComponent().hasComponent(ComponentType.BLOCK_ZONE);
        }
        String string2 = activity.getString(R.string.ai_detection_baby_crying_detection);
        String string3 = activity.getString(R.string.target_track_title);
        String string4 = activity.getString(R.string.setting_privacy_mask);
        boolean z11 = zIsSupportBabyCry && !w10.e.a(str).booleanValue();
        boolean z12 = zHasComponent2 && !w10.e.k(str);
        boolean z13 = zHasComponent && !w10.e.l(str);
        if (z11) {
            if (!z12) {
                string = z13 ? activity.getApplicationContext().getString(R.string.tapo_care_advanced_feature_alarm_hint_over_one, string2, string4) : activity.getApplicationContext().getString(R.string.tapo_care_advanced_feature_alarm_hint_only_one, string2);
            } else if (z13) {
                string = activity.getApplicationContext().getString(R.string.tapo_care_advanced_feature_alarm_hint_over_one, string2 + SSLClient.COMMA + string3, string4);
            } else {
                string = activity.getApplicationContext().getString(R.string.tapo_care_advanced_feature_alarm_hint_over_one, string2, string3);
            }
        } else if (z12) {
            string = z13 ? activity.getApplicationContext().getString(R.string.tapo_care_advanced_feature_alarm_hint_over_one, string3, string4) : activity.getApplicationContext().getString(R.string.tapo_care_advanced_feature_alarm_hint_only_one, string3);
        } else if (!z13) {
            return;
        } else {
            string = activity.getApplicationContext().getString(R.string.tapo_care_advanced_feature_alarm_hint_only_one, string4);
        }
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
        TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        builder.g(string).l(R.string.share_device_share_device_got_it, R.color.common_iot_main_blue, new b(tPLongMaterialDialogV2Create)).d(8, 0).setCancelable(false).c(false).create();
        if (tPLongMaterialDialogV2Create.isShowing()) {
            return;
        }
        tPLongMaterialDialogV2Create.show();
        w10.e.A(str, true);
    }
}
