package com.tplink.iot.base;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.viewmodel.common.LocationCameraViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.n;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseCameraLocationActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LocationCameraViewModel f24825a;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            if (num != null && num.intValue() == 0) {
                f0.j();
                BaseCameraLocationActivity.this.hh();
                return;
            }
            if (num != null && num.intValue() == -1012) {
                f0.j();
                n0.f();
            } else if (num == null || num.intValue() != 30) {
                f0.j();
                f0.A(BaseCameraLocationActivity.this, R.string.operation_failed_try_again);
            } else {
                f0.j();
                f0.F(BaseCameraLocationActivity.this, R.string.get_location_info_failed_tips);
            }
        }
    }

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BaseCameraLocationActivity.this.gh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gh() {
        if (m00.a.a(this)) {
            ih();
        } else {
            startActivityForResult(new Intent(this, (Class<?>) LocationPrepareActivity.class), 200);
        }
    }

    private void ih() {
        f0.w(this);
        this.f24825a.p();
    }

    private void kh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.set_sunrise_sunset_limit_same_network_tips)).setCancelable(false).c(false).l(R.string.action_no, R.color.common_iot_light_black, null).o(R.string.action_yes, R.color.common_iot_main_blue, new b()).g(8, 8).create().show();
    }

    private void lh() {
        LocationCameraViewModel locationCameraViewModel = this.f24825a;
        if (locationCameraViewModel != null) {
            locationCameraViewModel.q().observe(this, new a());
        }
    }

    public void fh(String str) {
        if (this.f24825a == null) {
            this.f24825a = (LocationCameraViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(LocationCameraViewModel.class);
            lh();
        }
        if (jh(str)) {
            hh();
        } else {
            kh();
            n.b(str);
        }
    }

    public abstract void hh();

    public boolean jh(String str) {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 200 && m00.a.a(this)) {
            ih();
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }
}
