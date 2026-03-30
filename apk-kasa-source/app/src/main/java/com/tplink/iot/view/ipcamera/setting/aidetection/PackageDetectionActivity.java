package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityPackageDetectionBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.PackageDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PackageDetectionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f53909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityPackageDetectionBinding f53912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PackageDetectionViewModel f53913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoViewModel f53914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Toolbar f53915g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CheckBox f53916i;

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            PackageDetectionActivity.this.f53914f.d1().removeObserver(this);
            if (PackageDetectionActivity.this.f53914f.X0(list)) {
                BillingDialogActivity.fh(PackageDetectionActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                PackageDetectionActivity packageDetectionActivity = PackageDetectionActivity.this;
                BillingDialogActivity.fh(packageDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(packageDetectionActivity.f53910b), com.tplink.iot.Utils.iot.m.r(PackageDetectionActivity.this.f53910b)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ah(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(Boolean bool) {
        this.f53913e.f60523g.postValue(bool);
    }

    public static void Dh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) PackageDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Eh() {
        this.f53914f.d1().observe(this, new a());
    }

    private void initData() {
        this.f53910b = getIntent().getStringExtra("device_id_md5");
        this.f53911c = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53910b;
        if (str == null) {
            str = "";
        }
        this.f53913e = (PackageDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(PackageDetectionViewModel.class);
        this.f53914f = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53913e.G(this.f53911c);
        this.f53909a = new io.reactivex.disposables.a();
    }

    private void initView() {
        ActivityPackageDetectionBinding activityPackageDetectionBinding = (ActivityPackageDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_package_detection);
        this.f53912d = activityPackageDetectionBinding;
        activityPackageDetectionBinding.e(this.f53913e);
        this.f53912d.d(this);
        this.f53916i = this.f53912d.f28638o;
        setSupportActionBar(this.f53915g);
        this.f53912d.f28635g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.y2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54083a.zh(view);
            }
        });
    }

    private void rh() {
        this.f53913e.f60522f.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.d3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53978a.sh((Boolean) obj);
            }
        });
        this.f53913e.f60523g.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.e3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53985a.th((Boolean) obj);
            }
        });
        this.f53913e.f60524i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.f3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53992a.uh((Boolean) obj);
            }
        });
        this.f53913e.f60519c.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.g3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53997a.vh((Boolean) obj);
            }
        }));
        this.f53913e.f60520d.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.h3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54006a.wh((Boolean) obj);
            }
        }));
        this.f53913e.f60521e.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.i3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54012a.xh((String) obj);
            }
        }));
        this.f53913e.f60526o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.z2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54088a.yh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(Boolean bool) {
        this.f53916i.setChecked(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this.f53910b), com.tplink.iot.Utils.iot.m.r(this.f53910b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(Boolean bool) {
        if (bool.booleanValue()) {
            Eh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(String str) {
        if (str != null) {
            TSnackbar.y(this, str, -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (bool.booleanValue() && this.f53911c == 3) {
            com.tplink.iot.Utils.iot.d.j(this, this.f53910b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(View view) {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            this.f53909a.c(com.tplink.iot.Utils.iot.m.z(this.f53910b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.a3
                @Override // h80.b
                public final void a(Object obj) {
                    this.f53964a.Bh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.b3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    PackageDetectionActivity.Ch((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.c3
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    PackageDetectionActivity.Ah((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.parcel_detection_switch) {
            return;
        }
        if (g80.i.j(this.f53913e.f60522f)) {
            this.f53913e.S();
        } else {
            this.f53916i.setChecked(false);
            this.f53913e.D();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        rh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53909a.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ch(Integer num) throws Exception {
    }
}
