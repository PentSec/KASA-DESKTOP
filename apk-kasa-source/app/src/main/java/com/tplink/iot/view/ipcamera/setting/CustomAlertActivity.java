package com.tplink.iot.view.ipcamera.setting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityCustomAlertBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.CustomAlertViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.List;
import pub.devrel.easypermissions.EasyPermissions;

/* JADX INFO: loaded from: classes5.dex */
public class CustomAlertActivity extends BaseActivity implements View.OnClickListener, EasyPermissions.PermissionCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityCustomAlertBinding f53313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CustomAlertViewModel f53314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f53317e;

    class a extends Observable.OnPropertyChangedCallback {
        a() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            String str = CustomAlertActivity.this.f53314b.f59868b.get();
            if (CustomAlertActivity.this.f53314b.F()) {
                CustomAlertActivity.this.f53314b.f59867a.set(!TextUtils.isEmpty(str));
            } else {
                CustomAlertActivity.this.f53314b.f59867a.set((TextUtils.isEmpty(str) || CustomAlertActivity.this.f53314b.f59870d.get()) ? false : true);
            }
        }
    }

    class b extends Observable.OnPropertyChangedCallback {
        b() {
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable observable, int i11) {
            CustomAlertActivity.this.f53314b.f59867a.set((TextUtils.isEmpty(CustomAlertActivity.this.f53314b.f59868b.get()) || CustomAlertActivity.this.f53314b.f59870d.get()) ? false : true);
        }
    }

    private boolean ih() {
        return EasyPermissions.a(this, "android.permission.RECORD_AUDIO");
    }

    private void jh() {
        this.f53314b.f59868b.addOnPropertyChangedCallback(new a());
        this.f53314b.f59870d.addOnPropertyChangedCallback(new b());
        this.f53314b.f59871e.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.z2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54837a.kh((Boolean) obj);
            }
        });
        this.f53314b.f59872f.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.a3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53800a.lh((p20.a) obj);
            }
        });
        this.f53314b.f59874i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.b3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54094a.mh((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.j();
        } else {
            com.tplink.libbaseui.base.utils.f0.w(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(p20.a aVar) {
        String str = (String) aVar.a();
        if (str != null) {
            TSnackbar.y(this, str, -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(p20.a aVar) {
        if (org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            Intent intent = new Intent();
            intent.putExtra("refresh", true);
            setResult(11, intent);
            finish();
        }
    }

    public static void nh(Activity activity, String str) {
        oh(activity, str, null, null);
    }

    public static void oh(Activity activity, String str, String str2, String str3) {
        Intent intent = new Intent(activity, (Class<?>) CustomAlertActivity.class);
        intent.putExtra("device_id_md5", str);
        if (str2 != null) {
            intent.putExtra("AUDIO_ID", str2);
        }
        if (str3 != null) {
            intent.putExtra("AUDIO_NAME", str3);
        }
        activity.startActivityForResult(intent, 1);
    }

    private void ph() {
        EasyPermissions.f(this, getString(R.string.permission_mic_requested), 0, "android.permission.RECORD_AUDIO");
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void hg(int i11, List<String> list) {
        if (i11 == 0) {
            this.f53314b.G();
            this.f53314b.I();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f53314b.f59873g.get()) {
            Intent intent = new Intent();
            intent.putExtra("refresh", true);
            setResult(11, intent);
        }
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.action_save /* 2131361954 */:
                com.tplink.iot.view.quicksetup.base.j.O(this);
                if (!this.f53314b.s()) {
                    TSnackbar.y(this, getString(R.string.common_characters_limit, 1, 32), -1).O();
                } else if (this.f53314b.t()) {
                    TSnackbar.y(this, getString(R.string.alert_sound_custom_invalid), -1).O();
                } else if (!this.f53314b.F()) {
                    this.f53314b.K();
                    CustomAlertViewModel customAlertViewModel = this.f53314b;
                    customAlertViewModel.J(customAlertViewModel.f59868b.get());
                } else {
                    CustomAlertViewModel customAlertViewModel2 = this.f53314b;
                    customAlertViewModel2.E(customAlertViewModel2.f59868b.get());
                }
                break;
            case R.id.record_play_button /* 2131367424 */:
                if (!this.f53314b.f59885z.get()) {
                    this.f53314b.H();
                } else {
                    this.f53314b.K();
                }
                break;
            case R.id.record_talk_button /* 2131367427 */:
                com.tplink.iot.view.quicksetup.base.j.O(this);
                this.f53314b.K();
                this.f53314b.w();
                this.f53314b.G();
                this.f53314b.I();
                break;
            case R.id.talk_button /* 2131368450 */:
                com.tplink.iot.view.quicksetup.base.j.O(this);
                if (this.f53314b.f59884y.get()) {
                    this.f53314b.L();
                } else if (!ih()) {
                    ph();
                } else {
                    this.f53314b.G();
                    this.f53314b.I();
                }
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f53315c = getIntent().getStringExtra("device_id_md5");
        this.f53316d = getIntent().getStringExtra("AUDIO_ID");
        this.f53317e = getIntent().getStringExtra("AUDIO_NAME");
        this.f53313a = (ActivityCustomAlertBinding) DataBindingUtil.setContentView(this, R.layout.activity_custom_alert);
        CustomAlertViewModel customAlertViewModel = (CustomAlertViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f53315c)).get(CustomAlertViewModel.class);
        this.f53314b = customAlertViewModel;
        String str = this.f53317e;
        if (str != null) {
            customAlertViewModel.f59868b.set(str);
            this.f53314b.f59877p.set(this.f53317e);
        }
        if (this.f53316d != null) {
            this.f53314b.f59876o.set(true);
            this.f53314b.f59878q.set(this.f53316d);
        }
        this.f53313a.e(this.f53314b);
        this.f53313a.d(this);
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53314b.v();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void pa(int i11, List<String> list) {
    }
}
