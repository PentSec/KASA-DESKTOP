package com.tplink.iot.view.ipcamera.setting.aidetection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.databinding.ActivityVehicleDetectionBinding;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.VehicleDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.lifecycleutils.EventObserver;
import com.tplink.libtapocameranetwork.model.ComponentType;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class VehicleDetectionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.a f53949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityVehicleDetectionBinding f53952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VehicleDetectionViewModel f53953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoViewModel f53954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Toolbar f53955g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CheckBox f53956i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LinearLayout f53957k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f53958o;

    class a implements Observer<List<OrderInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<OrderInfo> list) {
            VehicleDetectionActivity.this.f53954f.d1().removeObserver(this);
            if (VehicleDetectionActivity.this.f53954f.X0(list)) {
                BillingDialogActivity.fh(VehicleDetectionActivity.this, com.tplink.libbaseui.base.utils.v.D());
            } else {
                VehicleDetectionActivity vehicleDetectionActivity = VehicleDetectionActivity.this;
                BillingDialogActivity.fh(vehicleDetectionActivity, com.tplink.libbaseui.base.utils.v.g(com.tplink.iot.Utils.iot.m.o(vehicleDetectionActivity.f53950b), com.tplink.iot.Utils.iot.m.r(VehicleDetectionActivity.this.f53950b)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(String str) {
        if (str != null) {
            TSnackbar.y(this, str, -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(Boolean bool) {
        if (bool.booleanValue() && this.f53951c == 3) {
            com.tplink.iot.Utils.iot.d.j(this, this.f53950b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(int i11) {
        uo.h.p(this.f53950b, ComponentType.VEHICLE_DETECTION.getComponentName(), g80.i.j(this.f53953e.f60555g), i11);
        this.f53953e.Y(i11 * 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Boolean bool) {
        this.f53953e.f60557k.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Gh(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    public static void Hh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) VehicleDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Ih() {
        this.f53954f.d1().observe(this, new a());
    }

    private void initData() {
        this.f53950b = getIntent().getStringExtra("device_id_md5");
        this.f53951c = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53950b;
        if (str == null) {
            str = "";
        }
        this.f53953e = (VehicleDetectionViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(VehicleDetectionViewModel.class);
        this.f53954f = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f53953e.J(this.f53951c);
        this.f53949a = new io.reactivex.disposables.a();
    }

    private void initView() {
        ActivityVehicleDetectionBinding activityVehicleDetectionBinding = (ActivityVehicleDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_vehicle_detection);
        this.f53952d = activityVehicleDetectionBinding;
        activityVehicleDetectionBinding.e(this.f53953e);
        this.f53952d.d(this);
        this.f53952d.f30462x.setOnStopTouchSeekbar(new TPSeekbar.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.y3
            @Override // com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar.b
            public final void a(int i11) {
                this.f54084a.Ch(i11);
            }
        });
        ActivityVehicleDetectionBinding activityVehicleDetectionBinding2 = this.f53952d;
        Toolbar toolbar = activityVehicleDetectionBinding2.f30460v;
        this.f53955g = toolbar;
        this.f53957k = activityVehicleDetectionBinding2.f30461w;
        this.f53956i = activityVehicleDetectionBinding2.f30456p;
        this.f53958o = activityVehicleDetectionBinding2.f30451f;
        setSupportActionBar(toolbar);
        this.f53955g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.z3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54089a.Dh(view);
            }
        });
    }

    private void th() {
        this.f53953e.f60555g.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.c4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53973a.uh((Boolean) obj);
            }
        });
        this.f53953e.f60557k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.d4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53979a.vh((Boolean) obj);
            }
        });
        this.f53953e.f60558o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.e4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53986a.wh((Boolean) obj);
            }
        });
        this.f53953e.f60556i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.f4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53993a.xh((Integer) obj);
            }
        });
        this.f53953e.f60552d.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.g4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53998a.yh((Boolean) obj);
            }
        }));
        this.f53953e.f60553e.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.h4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54007a.zh((Boolean) obj);
            }
        }));
        this.f53953e.f60554f.observe(this, new EventObserver(new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.i4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54013a.Ah((String) obj);
            }
        }));
        this.f53953e.f60561r.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.x3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54079a.Bh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(Boolean bool) {
        this.f53956i.setChecked(bool.booleanValue());
        this.f53957k.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(Integer num) {
        this.f53952d.f30462x.setmProgress(num.intValue() / 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (bool.booleanValue()) {
            TrialDialogActivity.gh(this, com.tplink.libbaseui.base.utils.v.h(com.tplink.iot.Utils.iot.m.o(this.f53950b), com.tplink.iot.Utils.iot.m.r(this.f53950b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(Boolean bool) {
        if (bool.booleanValue()) {
            Ih();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            this.f53949a.c(com.tplink.iot.Utils.iot.m.z(this.f53950b, false, new h80.b() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.w3
                @Override // h80.b
                public final void a(Object obj) {
                    this.f54074a.Eh((Boolean) obj);
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.a4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    VehicleDetectionActivity.Fh((Integer) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.aidetection.b4
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    VehicleDetectionActivity.Gh((Throwable) obj);
                }
            }));
            com.tplink.libbaseui.base.utils.r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.vehicle_detection_switch) {
            return;
        }
        uo.h.p(this.f53950b, ComponentType.VEHICLE_DETECTION.getComponentName(), !g80.i.j(this.f53953e.f60555g), ((Integer) g80.i.f(this.f53953e.f60556i, 10)).intValue() / 10);
        if (g80.i.j(this.f53953e.f60555g)) {
            this.f53953e.X();
        } else {
            this.f53956i.setChecked(false);
            this.f53953e.G();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        th();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53949a.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Fh(Integer num) throws Exception {
    }
}
