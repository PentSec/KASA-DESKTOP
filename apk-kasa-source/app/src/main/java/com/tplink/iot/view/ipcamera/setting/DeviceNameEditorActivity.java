package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityDeviceNameEditorBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.DeviceNameEditorViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.net.CameraException;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceNameEditorActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityDeviceNameEditorBinding f53338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceNameEditorViewModel f53339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f53340c = 32;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f53342e;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(String str, Boolean bool) throws Exception {
        if (!bool.booleanValue()) {
            this.f53339b.f59910a.set(false);
            TSnackbar.x(this, R.string.general_failed, -1).O();
        } else {
            this.f53339b.r(str);
            this.f53339b.f59910a.set(false);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Throwable th2) throws Exception {
        this.f53339b.f59910a.set(false);
        if (((CameraException) th2).getErrorCode() != -63103) {
            TSnackbar.x(this, R.string.general_failed, -1).O();
        } else {
            qb0.a.d("setDeviceName", "Incorrect alias format");
            TSnackbar.x(this, R.string.device_setting_camera_name_len_error, -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(View view) {
        finish();
    }

    private void oh() {
        uo.h.f(this.f53339b.f59912c);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.save) {
            return;
        }
        oh();
        final String strTrim = this.f53338a.f26446e.getText().toString().trim();
        this.f53339b.f59910a.set(true);
        this.f53339b.q(strTrim).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.s3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54678a.lh(strTrim, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.t3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54695a.mh((Throwable) obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53338a = (ActivityDeviceNameEditorBinding) DataBindingUtil.setContentView(this, R.layout.activity_device_name_editor);
        DeviceNameEditorViewModel deviceNameEditorViewModel = (DeviceNameEditorViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(DeviceNameEditorViewModel.class);
        this.f53339b = deviceNameEditorViewModel;
        deviceNameEditorViewModel.p();
        this.f53338a.e(this.f53339b);
        this.f53338a.d(this);
        this.f53338a.f26448g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.r3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54627a.nh(view);
            }
        });
        com.tplink.iot.Utils.iot.q.r(this.f53338a.f26446e, this.f53339b.f59911b.get(), 32);
        this.f53341d = this.f53339b.f59911b.get();
        this.f53338a.f26446e.f(new a());
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean zEquals = true;
            if (DeviceNameEditorActivity.this.f53342e.toString().getBytes().length > 32) {
                editable.delete(DeviceNameEditorActivity.this.f53342e.length() - 1, DeviceNameEditorActivity.this.f53342e.length());
                DeviceNameEditorActivity.this.f53338a.f26446e.setText(editable);
                DeviceNameEditorActivity.this.f53338a.f26446e.setSelection(editable.length());
            }
            if (DeviceNameEditorActivity.this.f53338a.f26447f != null) {
                if (TextUtils.isEmpty(editable.toString())) {
                    zEquals = false;
                } else if (!TextUtils.isEmpty(DeviceNameEditorActivity.this.f53341d)) {
                    zEquals = true ^ DeviceNameEditorActivity.this.f53341d.equals(editable.toString());
                }
                DeviceNameEditorActivity.this.f53338a.f26447f.setEnabled(zEquals);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            DeviceNameEditorActivity.this.f53342e = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
