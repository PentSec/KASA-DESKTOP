package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityLightAdjustBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.LightFrequencyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.LightFrequencyMode;

/* JADX INFO: loaded from: classes5.dex */
public class LightFrequencyActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityLightAdjustBinding f53418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LightFrequencyViewModel f53419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LightFrequencyMode f53420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.b f53421d;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f53422a;

        static {
            int[] iArr = new int[LightFrequencyMode.values().length];
            f53422a = iArr;
            try {
                iArr[LightFrequencyMode.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53422a[LightFrequencyMode.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53422a[LightFrequencyMode.FREQUENCY_50_HZ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f53422a[LightFrequencyMode.FREQUENCY_60_HZ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void initData() {
        LightFrequencyMode lightFrequencyMode = this.f53419b.f60094g.u0().getLightFrequencyMode();
        this.f53420c = lightFrequencyMode;
        if (lightFrequencyMode != null) {
            int i11 = a.f53422a[lightFrequencyMode.ordinal()];
            if (i11 == 1) {
                this.f53418a.f28009a.setClickable(false);
                this.f53418a.f28013e.check(R.id.auto);
            } else if (i11 == 3) {
                this.f53418a.f28010b.setClickable(false);
                this.f53418a.f28013e.check(R.id.hz_50);
            } else {
                if (i11 != 4) {
                    return;
                }
                this.f53418a.f28011c.setClickable(false);
                this.f53418a.f28013e.check(R.id.hz_60);
            }
        }
    }

    private void kh() {
        this.f53418a.f28009a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.b6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54097a.lh(view);
            }
        });
        this.f53418a.f28010b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.c6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54160a.mh(view);
            }
        });
        this.f53418a.f28011c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.d6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54174a.nh(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(View view) {
        sh(LightFrequencyMode.AUTO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(View view) {
        sh(LightFrequencyMode.FREQUENCY_50_HZ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(View view) {
        sh(LightFrequencyMode.FREQUENCY_60_HZ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(LightFrequencyMode lightFrequencyMode, Boolean bool) throws Exception {
        this.f53419b.f60089b.set(false);
        this.f53419b.f60094g.u0().setLightFrequencyMode(lightFrequencyMode);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(Throwable th2) throws Exception {
        rh();
        this.f53419b.f60089b.set(false);
        TSnackbar.x(this, R.string.general_failed, -1).O();
    }

    private void rh() {
        LightFrequencyMode lightFrequencyMode = this.f53420c;
        if (lightFrequencyMode != null) {
            int i11 = a.f53422a[lightFrequencyMode.ordinal()];
            if (i11 == 1) {
                this.f53418a.f28013e.check(R.id.auto);
            } else if (i11 == 3) {
                this.f53418a.f28013e.check(R.id.hz_50);
            } else {
                if (i11 != 4) {
                    return;
                }
                this.f53418a.f28013e.check(R.id.hz_60);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53418a = (ActivityLightAdjustBinding) DataBindingUtil.setContentView(this, R.layout.activity_light_adjust);
        this.f53419b = (LightFrequencyViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(LightFrequencyViewModel.class);
        this.f53418a.f28014f.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.a6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53803a.oh(view);
            }
        });
        this.f53418a.d(this.f53419b);
        initData();
        kh();
        th();
        this.f53419b.s();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.b bVar = this.f53421d;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void sh(final LightFrequencyMode lightFrequencyMode) {
        this.f53419b.f60089b.set(true);
        this.f53421d = this.f53419b.f60094g.L1(lightFrequencyMode.getRaw()).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.e6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54195a.ph(lightFrequencyMode, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.f6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54210a.qh((Throwable) obj);
            }
        });
    }

    private void th() {
    }
}
