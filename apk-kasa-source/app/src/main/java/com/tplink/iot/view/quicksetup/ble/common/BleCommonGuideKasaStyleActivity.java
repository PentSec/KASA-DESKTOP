package com.tplink.iot.view.quicksetup.ble.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivitySoftApCommonGuideKasaStyleBinding;
import com.tplink.iot.view.quicksetup.base.ble.d;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.iot.view.quicksetup.ble.BleAllowActivity;
import com.tplink.iot.view.quicksetup.ble.BleConnectPlugActivity;
import com.tplink.iot.view.quicksetup.ble.LocationAllowActivity;
import com.tplink.iot.view.quicksetup.ble.common.BleCommonGuideKasaStyleActivity;
import com.tplink.iot.view.quicksetup.ble.kasa.BleConnectPlugKasaActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z70.b;

/* JADX INFO: compiled from: BleCommonGuideKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b*\u0010+J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u0003H\u0014J\b\u0010\u0013\u001a\u00020\u0003H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\"\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001d\u001a\u00020\u0003H\u0014R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/tplink/iot/view/quicksetup/ble/common/BleCommonGuideKasaStyleActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "jh", "hh", "lh", "", AbstractAuthentication.cancel, "nh", "ih", "mh", "fh", "gh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "onStop", "Landroid/view/View;", "v", "onClick", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "onDestroy", "", "a", "Ljava/lang/String;", Device.DEVICE_MODEL, "Lcom/tplink/iot/databinding/ActivitySoftApCommonGuideKasaStyleBinding;", "b", "Lcom/tplink/iot/databinding/ActivitySoftApCommonGuideKasaStyleBinding;", "binding", "", "c", "J", "obStartTime", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BleCommonGuideKasaStyleActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivitySoftApCommonGuideKasaStyleBinding binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long obStartTime;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f55770d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.ble.common.BleCommonGuideKasaStyleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BleCommonGuideKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/quicksetup/ble/common/BleCommonGuideKasaStyleActivity$a;", "", "Landroid/content/Context;", "activity", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "", "REQUEST_BLE", "I", "REQUEST_LOCATION", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context activity, String str) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) BleCommonGuideKasaStyleActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("device_model", str);
            intent.putExtras(bundle);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void fh() {
        if (!d.f(this)) {
            startActivityForResult(new Intent(this, (Class<?>) BleAllowActivity.class), 501);
            return;
        }
        if (!b.d()) {
            if (d.b(this)) {
                gh();
                return;
            } else {
                startActivityForResult(new Intent(this, (Class<?>) LocationAllowActivity.class), 500);
                return;
            }
        }
        if (r10.d.H0().c("has_refused_location_permission", false)) {
            gh();
        } else if (d.c(this) && d.h(this)) {
            gh();
        } else {
            startActivityForResult(new Intent(this, (Class<?>) LocationAllowActivity.class), 500);
        }
    }

    private final void gh() {
        if (m.i()) {
            BleConnectPlugKasaActivity.Ih(this, this.deviceModel, this.obStartTime);
        } else {
            BleConnectPlugActivity.hi(this, this.deviceModel, this.obStartTime);
        }
    }

    private final void hh() {
        BleResetHintKasaStyleActivity.INSTANCE.a(this, this.deviceModel);
    }

    private final void ih() {
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding = null;
        }
        activitySoftApCommonGuideKasaStyleBinding.f29829a.q();
    }

    private final void initData() {
        this.deviceModel = getIntent().getStringExtra("device_model");
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding = null;
        }
        activitySoftApCommonGuideKasaStyleBinding.d(this);
    }

    private final void jh() {
        String string = getString(ix.b.a(this.deviceModel));
        j.g(string, "getString(SoftApOnboardi…ttomTipText(deviceModel))");
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding = this.binding;
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding2 = null;
        if (activitySoftApCommonGuideKasaStyleBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding = null;
        }
        w0.o(activitySoftApCommonGuideKasaStyleBinding.f29833e, string, ContextCompat.getColor(this, R.color.common_iot_main_blue), new w0.i() { // from class: ex.b
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                BleCommonGuideKasaStyleActivity.kh(this.f75447a);
            }
        });
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding3 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding3 == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding3 = null;
        }
        activitySoftApCommonGuideKasaStyleBinding3.f29831c.setOnClickListener(this);
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding4 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding4 == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding4 = null;
        }
        activitySoftApCommonGuideKasaStyleBinding4.f29835g.setText(ix.b.i(this.deviceModel));
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding5 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding5 == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding5 = null;
        }
        activitySoftApCommonGuideKasaStyleBinding5.f29834f.setText(ix.b.d(this.deviceModel));
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding6 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding6 == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding6 = null;
        }
        activitySoftApCommonGuideKasaStyleBinding6.f29830b.setText(getString(ix.b.b(this.deviceModel)));
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding7 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding7 == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding7 = null;
        }
        activitySoftApCommonGuideKasaStyleBinding7.f29830b.setOnClickListener(this);
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding8 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding8 == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding8 = null;
        }
        activitySoftApCommonGuideKasaStyleBinding8.f29829a.setVisibility(0);
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding9 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding9 == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding9 = null;
        }
        activitySoftApCommonGuideKasaStyleBinding9.f29829a.setAnimation(l.b(this.deviceModel));
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding10 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding10 == null) {
            j.y("binding");
        } else {
            activitySoftApCommonGuideKasaStyleBinding2 = activitySoftApCommonGuideKasaStyleBinding10;
        }
        activitySoftApCommonGuideKasaStyleBinding2.f29829a.q();
        if (com.tplink.iot.view.quicksetup.base.j.a0(this)) {
            lh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(BleCommonGuideKasaStyleActivity this$0) {
        j.h(this$0, "this$0");
        this$0.hh();
    }

    private final void lh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.quicksetup_save_mode_off)).o(R.string.common_ok, R.color.common_iot_main_blue, null).c(false).setCancelable(false).g(8, 8).show();
    }

    private final void mh() {
        nh(false);
    }

    private final void nh(boolean z11) {
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding = null;
        if (z11) {
            ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding2 = this.binding;
            if (activitySoftApCommonGuideKasaStyleBinding2 == null) {
                j.y("binding");
            } else {
                activitySoftApCommonGuideKasaStyleBinding = activitySoftApCommonGuideKasaStyleBinding2;
            }
            activitySoftApCommonGuideKasaStyleBinding.f29829a.h();
            return;
        }
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding3 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding3 == null) {
            j.y("binding");
        } else {
            activitySoftApCommonGuideKasaStyleBinding = activitySoftApCommonGuideKasaStyleBinding3;
        }
        activitySoftApCommonGuideKasaStyleBinding.f29829a.p();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 != 500) {
            if (i11 == 501 && i12 == -1) {
                fh();
                return;
            }
        } else if (i12 == -1) {
            gh();
            return;
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            onBackPressed();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.button_primary) {
            fh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_soft_ap_common_guide_kasa_style);
        j.g(contentView, "setContentView(this, R.l…_common_guide_kasa_style)");
        this.binding = (ActivitySoftApCommonGuideKasaStyleBinding) contentView;
        initData();
        jh();
        this.obStartTime = System.currentTimeMillis();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (k.a() == 0) {
            return;
        }
        nh(true);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ih();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        mh();
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding = this.binding;
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding2 = null;
        if (activitySoftApCommonGuideKasaStyleBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideKasaStyleBinding = null;
        }
        activitySoftApCommonGuideKasaStyleBinding.f29833e.setEnabled(true);
        ActivitySoftApCommonGuideKasaStyleBinding activitySoftApCommonGuideKasaStyleBinding3 = this.binding;
        if (activitySoftApCommonGuideKasaStyleBinding3 == null) {
            j.y("binding");
        } else {
            activitySoftApCommonGuideKasaStyleBinding2 = activitySoftApCommonGuideKasaStyleBinding3;
        }
        activitySoftApCommonGuideKasaStyleBinding2.f29833e.setAlpha(1.0f);
        super.onStop();
    }
}
