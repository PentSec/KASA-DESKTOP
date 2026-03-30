package com.tplink.iot.view.ipcamera.setting.firmware;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import g20.m;
import s7.b;
import u10.a;

/* JADX INFO: loaded from: classes5.dex */
public class FirmwareUpdateNewIpcActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54233a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54235c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54234b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54236d = false;

    private boolean hh() {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f54233a);
        if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isCameraHub()) {
            LatestFirmwareInfo value = ((FirmwareRepository) d.e(this.f54233a, FirmwareRepository.class)).X().getValue();
            return value == null || !value.needToUpgrade();
        }
        m mVarY = ((FirmwareManager) b.a(a.g(), FirmwareManager.class)).y(this.f54233a);
        return mVarY == null || !mVarY.e();
    }

    public static void ih(Activity activity, String str, boolean z11) {
        jh(activity, str, z11, false);
    }

    public static void jh(Activity activity, String str, boolean z11, boolean z12) {
        Intent intent = new Intent(activity, (Class<?>) FirmwareUpdateNewIpcActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("upgrade", z11);
        intent.putExtra("Extra.FromSubGSetup", z12);
        activity.startActivity(intent);
    }

    public String eh() {
        return this.f54233a;
    }

    public boolean fh() {
        return this.f54235c;
    }

    public boolean gh() {
        return this.f54236d;
    }

    public void kh(boolean z11) {
        this.f54234b = z11;
    }

    public void lh(int i11) {
        getSupportFragmentManager().beginTransaction().replace(R.id.content, i11 == 0 ? new FirmwareCheckFragment() : i11 == 1 ? new FirmwareUpgradeFragment() : null, "f1").commit();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f54234b) {
            startActivity(new Intent(this, (Class<?>) MainActivity.class));
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_blank);
        if (getIntent() == null) {
            finish();
        }
        this.f54233a = getIntent().getStringExtra("device_id_md5");
        this.f54235c = getIntent().getBooleanExtra("upgrade", false);
        this.f54236d = getIntent().getBooleanExtra("Extra.FromSubGSetup", false);
        lh(!hh() ? 1 : 0);
    }
}
