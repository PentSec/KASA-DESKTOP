package com.tplink.iot.viewmodel.home;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.kasahome.dialog.KasaGroupOfflineDeviceActionSheet;
import com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet;
import com.tplink.iot.kasahome.view.dialog.TapoDeviceRemoveKasaPromptFragment;
import com.tplink.iot.view.home.DeviceOfflineTroubleshootingActivity;
import com.tplink.iot.view.home.dialog.GroupOfflineDeviceActionSheet;
import com.tplink.iot.view.home.dialog.HomeItemRemoveFragment;
import com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet;
import com.tplink.iot.view.ipcamera.play.CameraUpdatingDialogFragment;
import com.tplink.iot.view.ipcamera.play.ForcedUpdateFwDialog;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.widget.ListContentDialog;
import com.tplink.iot.widget.ListContentLongDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.firmware.FirmwareUpdateLevel;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: HomeDialogUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference<CameraUpdatingDialogFragment> f58508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WeakReference<ForcedUpdateFwDialog> f58509b;

    /* JADX INFO: compiled from: HomeDialogUtils.java */
    class b implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f58512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f58513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f58514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f58515d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f58516e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f58517f;

        b(TPMaterialDialogV2 tPMaterialDialogV2, Activity activity, String str, String str2, String str3, String str4) {
            this.f58512a = tPMaterialDialogV2;
            this.f58513b = activity;
            this.f58514c = str;
            this.f58515d = str2;
            this.f58516e = str3;
            this.f58517f = str4;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            TPMaterialDialogV2 tPMaterialDialogV2 = this.f58512a;
            if (tPMaterialDialogV2 != null) {
                tPMaterialDialogV2.dismiss();
            }
            DeviceOfflineTroubleshootingActivity.Ih(this.f58513b, this.f58514c, this.f58515d, this.f58516e, this.f58517f);
        }
    }

    public static void A(Activity activity, List<BaseALIoTDevice> list, String str, String str2, ListContentDialog.e eVar) {
        if (activity == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            arrayList.add(com.tplink.iot.Utils.iot.q.h(activity, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
        }
        ListContentDialog listContentDialogCreate = new ListContentDialog.Builder(activity).setTitle(str).b(str2).e(activity.getString(R.string.share_device_share_device_got_it)).h(activity.getString(R.string.share_device_share_device_need_help)).d(arrayList).g(eVar).create();
        listContentDialogCreate.setCancelable(false);
        listContentDialogCreate.show();
    }

    public static void B(Activity activity, List<BaseALIoTDevice> list, ListContentLongDialog.e eVar) {
        if (activity == null) {
            return;
        }
        D(activity, list, activity.getString(R.string.share_device_share_device_share_fail), eVar);
    }

    public static void C(Activity activity, String str, TPLongMaterialDialogV2.c cVar) {
        E(activity, str, R.string.share_device_share_device_share_fail, cVar);
    }

    private static void D(Activity activity, List<BaseALIoTDevice> list, String str, ListContentLongDialog.e eVar) {
        if (activity == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            arrayList.add(com.tplink.iot.Utils.iot.q.h(activity, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
        }
        new ListContentLongDialog.Builder(activity).setTitle(str).b(dv.a.b(activity, list)).e(activity.getString(R.string.common_cancel)).g(activity.getString(R.string.share_device_share_device_manage_share)).d(arrayList).f(eVar).create().show();
    }

    private static void E(Activity activity, String str, int i11, TPLongMaterialDialogV2.c cVar) {
        if (activity == null) {
            return;
        }
        String strA = dv.a.a(activity, str);
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
        builder.setTitle(i11);
        builder.g(strA);
        builder.c(false);
        builder.setCancelable(false);
        builder.l(R.string.share_device_share_device_manage_share, R.color.common_iot_main_blue, cVar);
        builder.i(R.string.common_cancel, R.color.common_iot_light_black, null);
        builder.d(8, 8);
        builder.create().show();
    }

    public static void F(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        builder.j(str);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.share_device_share_device_got_it, R.color.common_iot_main_blue, null);
        builder.g(8, 8);
        builder.create().show();
    }

    public static void G(Activity activity, String str, TPLongMaterialDialogV2.c cVar) {
        E(activity, str, R.string.share_device_share_device_unable_share, cVar);
    }

    public static void H(Activity activity, String str, String str2) {
        if (activity == null) {
            return;
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        builder.t(str);
        builder.j(str2);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.share_device_share_device_got_it, R.color.common_iot_light_black, null);
        builder.g(8, 8);
        builder.create().show();
    }

    public static void I(Activity activity, String str, String str2, TPMaterialDialogV2.d dVar) {
        if (activity == null) {
            return;
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        builder.t(str);
        builder.j(str2);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.share_device_share_device_need_help, R.color.common_iot_main_blue, dVar);
        builder.l(R.string.share_device_share_device_got_it, R.color.common_iot_light_black, null);
        builder.g(8, 8);
        builder.create().show();
    }

    public static boolean J(Activity activity, String str, FragmentManager fragmentManager) {
        g20.m mVarY = ((FirmwareManager) s7.b.a(u10.a.g(), FirmwareManager.class)).y(str);
        if (mVarY == null) {
            return false;
        }
        if (!mVarY.f()) {
            y(fragmentManager);
            return true;
        }
        if (mVarY.b() != FirmwareUpdateLevel.LEVEL4) {
            return false;
        }
        t(activity, str, fragmentManager);
        return true;
    }

    private static void e(Activity activity, boolean z11, boolean z12) {
        if (activity == null) {
            return;
        }
        String string = activity.getString(R.string.device_home_unfavorite_in_all);
        if (z12 && z11) {
            string = activity.getString(R.string.device_home_unfavorite_in_all_groups_device);
        } else if (z11) {
            string = activity.getString(R.string.device_home_unfavorite_in_all_groups);
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        builder.t(activity.getString(R.string.favorite_cancel));
        builder.j(string);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.share_device_share_device_got_it, R.color.common_iot_main_blue, null);
        builder.g(8, 8);
        builder.create().show();
    }

    public static void f(Activity activity, List<BaseALIoTDevice> list, String str, String str2) {
        j(activity, list, str, str2);
    }

    public static void g(Activity activity, String str) {
        h(activity, str, null);
    }

    public static void h(Activity activity, String str, TPMaterialDialogV2.d dVar) {
        if (activity == null) {
            return;
        }
        String string = TextUtils.isEmpty(str) ? activity.getString(R.string.act_locked_tip_content) : String.format(activity.getString(R.string.act_locked_tip_content2), ac0.a.a(str));
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        builder.t(activity.getString(R.string.act_locked_tip_title));
        builder.j(string);
        builder.c(false);
        builder.setCancelable(false);
        builder.q(activity.getString(R.string.act_locked_tip_confirm), R.color.common_iot_main_blue, dVar);
        builder.g(8, 8);
        tPMaterialDialogV2Create.show();
    }

    public static void i(Activity activity, TPMaterialDialogV2.d dVar) {
        if (activity == null) {
            return;
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        builder.setMessage(R.string.camera_share_tip_permission_restricted_version_general);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.share_device_share_device_got_it, R.color.common_iot_main_blue, dVar);
        builder.g(8, 8);
        builder.create().show();
    }

    public static void j(Activity activity, List<BaseALIoTDevice> list, String str, String str2) {
        if (activity == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            arrayList.add(com.tplink.iot.Utils.iot.q.h(activity, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
        }
        ListContentDialog listContentDialogCreate = new ListContentDialog.Builder(activity).setTitle(str).b(str2).h(activity.getString(R.string.share_device_share_device_got_it)).d(arrayList).create();
        listContentDialogCreate.setCancelable(false);
        listContentDialogCreate.show();
    }

    public static void k(@Nullable FragmentActivity fragmentActivity, @NonNull String str) {
        l(fragmentActivity, str, null, null);
    }

    public static void l(@Nullable FragmentActivity fragmentActivity, @NonNull final String str, @Nullable HomeOfflineDeviceActionSheet.a aVar, @Nullable DialogInterface.OnDismissListener onDismissListener) {
        if (fragmentActivity == null) {
            return;
        }
        HomeOfflineDeviceActionSheet homeOfflineDeviceActionSheetRd = HomeOfflineDeviceActionSheet.rd(ac0.a.h(str));
        if (aVar == null) {
            aVar = new HomeOfflineDeviceActionSheet.a() { // from class: com.tplink.iot.viewmodel.home.k
                @Override // com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet.a
                public final void a() {
                    HomeItemRemoveFragment.jd(str, false);
                }
            };
        }
        homeOfflineDeviceActionSheetRd.sd(aVar);
        if (onDismissListener != null) {
            homeOfflineDeviceActionSheetRd.td(onDismissListener);
        }
        homeOfflineDeviceActionSheetRd.showSingle(fragmentActivity.getSupportFragmentManager());
    }

    public static void m(Activity activity, String str, String str2, String str3, String str4) {
        n(activity, str, str2, str3, str4, null);
    }

    public static void n(Activity activity, String str, String str2, String str3, String str4, @Nullable DialogInterface.OnDismissListener onDismissListener) {
        if (activity == null) {
            return;
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        builder.setTitle(R.string.device_unreachable);
        builder.setMessage(R.string.device_offline_desc);
        builder.c(false);
        builder.setCancelable(false);
        builder.l(R.string.common_cancel, R.color.common_iot_light_black, null);
        builder.o(R.string.common_details, R.color.common_iot_main_blue, new b(tPMaterialDialogV2Create, activity, str, str2, str3, str4));
        builder.g(8, 8);
        tPMaterialDialogV2Create.setOnDismissListener(onDismissListener);
        tPMaterialDialogV2Create.show();
    }

    public static void o(Activity activity, int i11, long j11, List<String> list, TPMaterialDialogV2.d dVar) {
        p(activity, true, i11, j11, list, dVar);
    }

    private static void p(Activity activity, boolean z11, int i11, long j11, List<String> list, TPMaterialDialogV2.d dVar) {
        String str;
        String string;
        if (activity == null) {
            return;
        }
        if (z11) {
            if (list == null || list.size() != 1) {
                str = list != null ? String.format(activity.getString(R.string.tapo_care_downgrade_handled_tip), Integer.valueOf(i11), nb0.a.a(j11), Integer.valueOf(list.size())) : String.format(activity.getString(R.string.tapo_care_downgrade_handled_tip), Integer.valueOf(i11), nb0.a.a(j11), 0);
            } else {
                ALCameraDevice cameraDevice = TPIoTClientManager.Y0(ac0.a.h(list.get(0))).getCameraDevice();
                str = String.format(activity.getString(R.string.tapo_care_downgrade_handled_tip2), Integer.valueOf(i11), nb0.a.a(j11), cameraDevice != null ? cameraDevice.getDeviceName() : "");
            }
            string = activity.getString(R.string.share_device_share_device_got_it);
        } else {
            str = String.format(activity.getString(R.string.tapo_care_downgrade_to_handle_tip), Integer.valueOf(i11));
            string = activity.getString(R.string.select_camera);
        }
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        builder.j(str);
        builder.c(false);
        builder.setCancelable(false);
        builder.q(string, R.color.common_iot_main_blue, dVar);
        builder.g(8, 8);
        tPMaterialDialogV2Create.show();
    }

    public static void q(Activity activity, int i11, TPMaterialDialogV2.d dVar) {
        p(activity, false, i11, -1L, null, dVar);
    }

    public static void r(Activity activity, String str, boolean z11, boolean z12) {
        if (r10.d.H0().D0(str)) {
            return;
        }
        r10.d.H0().a2(str, true);
        e(activity, z11, z12);
    }

    public static void s(Activity activity, String str) {
        r(activity, str, false, true);
    }

    private static void t(Activity activity, String str, FragmentManager fragmentManager) {
        WeakReference<ForcedUpdateFwDialog> weakReference = f58509b;
        ForcedUpdateFwDialog forcedUpdateFwDialog = weakReference == null ? null : weakReference.get();
        if (forcedUpdateFwDialog == null) {
            forcedUpdateFwDialog = new ForcedUpdateFwDialog();
            f58509b = new WeakReference<>(forcedUpdateFwDialog);
        }
        if (forcedUpdateFwDialog.isAdded()) {
            return;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        int i11 = baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isCameraHub() ? R.string.camera_hub_firmware_update_tip : R.string.firmware_update_tip;
        g20.m mVarY = ((FirmwareManager) s7.b.a(u10.a.g(), FirmwareManager.class)).y(str);
        forcedUpdateFwDialog.Jc(mVarY != null ? mVarY.a() : "");
        forcedUpdateFwDialog.Lc(i11);
        forcedUpdateFwDialog.Pc(new a(activity, str));
        forcedUpdateFwDialog.show(fragmentManager, "ForcedUpdateFwDialog");
    }

    public static void u(@Nullable FragmentActivity fragmentActivity, @NonNull String str) {
        if (fragmentActivity == null) {
            return;
        }
        GroupOfflineDeviceActionSheet.Sd(ac0.a.h(str)).showSingle(fragmentActivity.getSupportFragmentManager());
    }

    public static void v(@Nullable FragmentActivity fragmentActivity, @NonNull final String str, @Nullable KasaHomeOfflineDeviceActionSheet.a aVar, @Nullable DialogInterface.OnDismissListener onDismissListener) {
        if (fragmentActivity == null) {
            return;
        }
        KasaHomeOfflineDeviceActionSheet kasaHomeOfflineDeviceActionSheetQd = KasaHomeOfflineDeviceActionSheet.qd(ac0.a.h(str));
        if (aVar == null) {
            aVar = new KasaHomeOfflineDeviceActionSheet.a() { // from class: com.tplink.iot.viewmodel.home.l
                @Override // com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet.a
                public final void a() {
                    TapoDeviceRemoveKasaPromptFragment.sd(str);
                }
            };
        }
        kasaHomeOfflineDeviceActionSheetQd.rd(aVar);
        if (onDismissListener != null) {
            kasaHomeOfflineDeviceActionSheetQd.sd(onDismissListener);
        }
        kasaHomeOfflineDeviceActionSheetQd.showSingle(fragmentActivity.getSupportFragmentManager());
    }

    public static void w(@Nullable FragmentActivity fragmentActivity, @NonNull String str) {
        if (fragmentActivity == null) {
            return;
        }
        KasaGroupOfflineDeviceActionSheet.Od(ac0.a.h(str)).showSingle(fragmentActivity.getSupportFragmentManager());
    }

    public static void x(Activity activity, List<BaseALIoTDevice> list, ListContentLongDialog.e eVar) {
        if (activity == null) {
            return;
        }
        D(activity, list, activity.getString(R.string.share_device_share_device_unable_share), eVar);
    }

    public static void y(FragmentManager fragmentManager) {
        WeakReference<CameraUpdatingDialogFragment> weakReference = f58508a;
        CameraUpdatingDialogFragment cameraUpdatingDialogFragment = weakReference == null ? null : weakReference.get();
        if (cameraUpdatingDialogFragment == null) {
            cameraUpdatingDialogFragment = new CameraUpdatingDialogFragment();
            f58508a = new WeakReference<>(cameraUpdatingDialogFragment);
        }
        if (cameraUpdatingDialogFragment.isAdded()) {
            return;
        }
        cameraUpdatingDialogFragment.show(fragmentManager, "UpdatingDialog");
    }

    public static void z(Activity activity, List<BaseALIoTDevice> list, String str, String str2) {
        if (activity == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            arrayList.add(com.tplink.iot.Utils.iot.q.h(activity, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
        }
        ListContentDialog listContentDialogCreate = new ListContentDialog.Builder(activity).setTitle(str).b(str2).h(activity.getString(R.string.share_device_share_device_got_it)).d(arrayList).create();
        listContentDialogCreate.setCancelable(false);
        listContentDialogCreate.show();
    }

    /* JADX INFO: compiled from: HomeDialogUtils.java */
    class a implements ForcedUpdateFwDialog.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f58510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f58511b;

        a(Activity activity, String str) {
            this.f58510a = activity;
            this.f58511b = str;
        }

        @Override // com.tplink.iot.view.ipcamera.play.ForcedUpdateFwDialog.a
        public void b() {
            FirmwareUpdateNewIpcActivity.ih(this.f58510a, this.f58511b, false);
        }

        @Override // com.tplink.iot.view.ipcamera.play.ForcedUpdateFwDialog.a
        public void c() {
            FirmwareUpdateNewIpcActivity.ih(this.f58510a, this.f58511b, true);
        }

        @Override // com.tplink.iot.view.ipcamera.play.ForcedUpdateFwDialog.a
        public void a() {
        }
    }
}
