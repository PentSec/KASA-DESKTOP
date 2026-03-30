package com.tplink.iot.view.ipcamera.cloudconnect;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityCameraCloudConnectBinding;
import com.tplink.iot.viewmodel.cloudconnect.CameraCloudConnectViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraCloudConnectActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPRefreshableButton2 f51708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CameraCloudConnectViewModel f51710c;

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            Boolean boolA;
            if (aVar == null || (boolA = aVar.a()) == null) {
                return;
            }
            if (boolA.booleanValue()) {
                CameraCloudConnectActivity.this.hh();
            } else {
                CameraCloudConnectActivity.this.gh();
            }
        }
    }

    class b implements Observer<List<BaseALIoTDevice>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<BaseALIoTDevice> list) {
            qb0.a.q("CameraCloudConnect", "AllIoTDeviceListLiveData update");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gh() {
        this.f51708a.setText(getString(R.string.common_check));
        this.f51708a.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        gotoActivity(CameraCloudConnectSuccessActivity.class);
        finish();
    }

    private void ih() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f51709b = intent.getStringExtra("device_id_md5");
        }
    }

    private void initView() {
        TPRefreshableButton2 tPRefreshableButton2 = (TPRefreshableButton2) findViewById(R.id.btn_cloud_connect);
        this.f51708a = tPRefreshableButton2;
        tPRefreshableButton2.setOnClickListener(this);
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
    }

    public static void jh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) CameraCloudConnectActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    private void kh() {
        this.f51710c.z().observe(this, new a());
        this.f51710c.y().observe(this, new b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_cloud_connect) {
            this.f51710c.B();
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        ActivityCameraCloudConnectBinding activityCameraCloudConnectBinding = (ActivityCameraCloudConnectBinding) DataBindingUtil.setContentView(this, R.layout.activity_camera_cloud_connect);
        activityCameraCloudConnectBinding.setLifecycleOwner(this);
        ih();
        CameraCloudConnectViewModel cameraCloudConnectViewModel = (CameraCloudConnectViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f51709b)).get(CameraCloudConnectViewModel.class);
        this.f51710c = cameraCloudConnectViewModel;
        activityCameraCloudConnectBinding.d(cameraCloudConnectViewModel.A());
        initView();
        kh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        TPRefreshableButton2 tPRefreshableButton2 = this.f51708a;
        if (tPRefreshableButton2 != null) {
            tPRefreshableButton2.h();
        }
        CameraCloudConnectViewModel cameraCloudConnectViewModel = this.f51710c;
        if (cameraCloudConnectViewModel != null) {
            cameraCloudConnectViewModel.K();
        }
    }
}
