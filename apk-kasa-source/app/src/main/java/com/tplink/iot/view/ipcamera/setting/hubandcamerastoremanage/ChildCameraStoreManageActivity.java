package com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.databinding.ActivityChildCamRecordManageBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity;
import com.tplink.iot.view.ipcamera.setting.DetectionCloseDialog;
import com.tplink.iot.view.ipcamera.setting.detection.DetectionSettingActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.g;
import g80.i;

/* JADX INFO: loaded from: classes5.dex */
public class ChildCameraStoreManageActivity extends IoTMVVMBaseActivity<ActivityChildCamRecordManageBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StoreManageViewModel f54387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UniversalDialog f54388b;

    class a implements Observer<String> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (str != null) {
                ((ActivityChildCamRecordManageBinding) ((IoTMVVMBaseActivity) ChildCameraStoreManageActivity.this).mBinding).f26205f.setText(str);
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool != null) {
                ((ActivityChildCamRecordManageBinding) ((IoTMVVMBaseActivity) ChildCameraStoreManageActivity.this).mBinding).f26203d.setChecked(bool.booleanValue());
            }
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            ((ActivityChildCamRecordManageBinding) ((IoTMVVMBaseActivity) ChildCameraStoreManageActivity.this).mBinding).f26202c.setAlpha(org.apache.commons.lang.b.d(bool) ? 0.5f : 1.0f);
        }
    }

    class d implements DetectionCloseDialog.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DetectionCloseDialog f54392a;

        d(DetectionCloseDialog detectionCloseDialog) {
            this.f54392a = detectionCloseDialog;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Boolean bool) throws Exception {
            ChildCameraStoreManageActivity.this.f54387a.f60284a.set(false);
            ((ActivityChildCamRecordManageBinding) ((IoTMVVMBaseActivity) ChildCameraStoreManageActivity.this).mBinding).f26203d.setChecked(false);
        }

        @Override // com.tplink.iot.view.ipcamera.setting.DetectionCloseDialog.a
        public void a() {
            ChildCameraStoreManageActivity.this.f54387a.f60284a.set(true);
            ChildCameraStoreManageActivity.this.f54387a.Q().M0(new g() { // from class: com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f54408a.d((Boolean) obj);
                }
            });
            this.f54392a.dismiss();
        }

        @Override // com.tplink.iot.view.ipcamera.setting.DetectionCloseDialog.a
        public void b() {
            this.f54392a.dismiss();
            ChildCameraStoreManageActivity childCameraStoreManageActivity = ChildCameraStoreManageActivity.this;
            DetectionSettingActivity.th(childCameraStoreManageActivity, childCameraStoreManageActivity.getMDeviceIdMD5());
        }
    }

    private void qh() {
        this.f54387a.b0(getMDeviceIdMD5()).observe(this, new a());
        this.f54387a.Y(getMDeviceIdMD5()).observe(this, new b());
        this.f54387a.Q.observe(this, new c());
        i.d(this.f54387a.P, this, new h80.b() { // from class: jw.r
            @Override // h80.b
            public final void a(Object obj) {
                this.f80329a.rh((String) obj);
            }
        });
        this.f54387a.M.observe(this, new Observer() { // from class: jw.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f80330a.th((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh() {
        DetectionSettingActivity.sh(this, getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th(p20.a aVar) {
        if (aVar == null) {
            return;
        }
        String str = (String) aVar.a();
        if ("empty".equals(str)) {
            qb0.a.f("ChildCameraStoreManageActivity", "record schedule is empty!!!");
            this.f54387a.L0();
            return;
        }
        if ("both".equals(str) && !this.f54387a.c0()) {
            qb0.a.f("ChildCameraStoreManageActivity", "record schedule has both detect and record!!!");
            new UniversalDialog.a().r(getString(R.string.device_setting_detetion_close_msg_v2)).v(getString(R.string.video_control_detection_enable)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: jw.w
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f80334a.sh();
                }
            }).m().show(getSupportFragmentManager(), "");
        } else {
            if (!"detect".equals(str) || this.f54387a.c0()) {
                return;
            }
            qb0.a.f("ChildCameraStoreManageActivity", "record schedule has detect only!!!");
            DetectionCloseDialog detectionCloseDialog = new DetectionCloseDialog();
            detectionCloseDialog.Tc(new d(detectionCloseDialog));
            detectionCloseDialog.show(getSupportFragmentManager(), "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(View view) {
        if (!i.j(this.f54387a.Q)) {
            this.f54387a.K0(((ActivityChildCamRecordManageBinding) this.mBinding).f26203d.isChecked());
        } else {
            ((ActivityChildCamRecordManageBinding) this.mBinding).f26203d.setChecked(false);
            TSnackbar.y(this, getString(R.string.playback_full_sd_card), -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(Boolean bool) throws Exception {
        this.f54387a.f60284a.set(false);
        ((ActivityChildCamRecordManageBinding) this.mBinding).f26203d.setChecked(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh() {
        this.f54387a.P(m.o(getMDeviceIdMD5()));
    }

    @SuppressLint({"CheckResult"})
    private void xh() {
        if (this.f54388b == null) {
            this.f54388b = new UniversalDialog.a().r(getString(R.string.clear_camera_recording_dialog_content)).t(getString(R.string.action_cancel)).w(getResources().getColor(R.color.common_iot_red)).v(getString(R.string.common_clear_all)).u(new UniversalDialog.d() { // from class: jw.v
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f80333a.wh();
                }
            }).m();
        }
        this.f54388b.show(getSupportFragmentManager(), "");
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_child_cam_record_manage;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        if (getMDeviceIdMD5() != null) {
            setToolbarTitle(q.f(this, TPIoTClientManager.W0(getMDeviceIdMD5())));
        }
        ((ActivityChildCamRecordManageBinding) this.mBinding).f26203d.setOnClickListener(new View.OnClickListener() { // from class: jw.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80332a.uh(view);
            }
        });
        ((ActivityChildCamRecordManageBinding) this.mBinding).f26204e.getPaint().setFlags(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 != 12580 || this.f54387a.c0()) {
            return;
        }
        this.f54387a.f60284a.set(true);
        this.f54387a.Q().M0(new g() { // from class: jw.t
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80331a.vh((Boolean) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.item_playback) {
            PlaybackAndMemoriesActivity.Ih(this, getMDeviceIdMD5());
        } else {
            if (id2 != R.id.tv_clear_store) {
                return;
            }
            xh();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityChildCamRecordManageBinding) this.mBinding).d(this);
        StoreManageViewModel storeManageViewModel = (StoreManageViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(StoreManageViewModel.class);
        this.f54387a = storeManageViewModel;
        ((ActivityChildCamRecordManageBinding) this.mBinding).e(storeManageViewModel);
        this.f54387a.g0();
        qh();
    }
}
