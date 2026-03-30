package com.tplink.iot.view.quicksetup.ble.common;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivitySoftApCommonGuideBinding;
import com.tplink.iot.view.quicksetup.base.ble.d;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.iot.view.quicksetup.ble.BleAllowActivity;
import com.tplink.iot.view.quicksetup.ble.BleConnectPlugActivity;
import com.tplink.iot.view.quicksetup.ble.LocationAllowActivity;
import com.tplink.iot.view.quicksetup.ble.common.BleCommonGuideActivity;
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

/* JADX INFO: compiled from: BleCommonGuideActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0003H\u0014J\b\u0010\u0014\u001a\u00020\u0003H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\"\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001e\u001a\u00020\u0003H\u0014R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/tplink/iot/view/quicksetup/ble/common/BleCommonGuideActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "jh", "hh", "mh", "lh", "", AbstractAuthentication.cancel, "oh", "ih", "nh", "fh", "gh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "onStop", "Landroid/view/View;", "v", "onClick", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "onDestroy", "", "a", "Ljava/lang/String;", Device.DEVICE_MODEL, "Lcom/tplink/iot/databinding/ActivitySoftApCommonGuideBinding;", "b", "Lcom/tplink/iot/databinding/ActivitySoftApCommonGuideBinding;", "binding", "", "c", "J", "obStartTime", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BleCommonGuideActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivitySoftApCommonGuideBinding binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long obStartTime;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f55765d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.ble.common.BleCommonGuideActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BleCommonGuideActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/quicksetup/ble/common/BleCommonGuideActivity$a;", "", "Landroid/content/Context;", "activity", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "", "REQUEST_BLE", "I", "REQUEST_LOCATION", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context activity, String str) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) BleCommonGuideActivity.class);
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
        BleResetHintActivity.INSTANCE.a(this, this.deviceModel);
    }

    private final void ih() {
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        Drawable drawable = activitySoftApCommonGuideBinding.f29817d.getDrawable();
        j.g(drawable, "binding.imageCheckLed.drawable");
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
    }

    private final void initData() {
        this.deviceModel = getIntent().getStringExtra("device_model");
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        activitySoftApCommonGuideBinding.d(this);
    }

    private final void jh() {
        String string = getString(ix.b.a(this.deviceModel));
        j.g(string, "getString(SoftApOnboardi…ttomTipText(deviceModel))");
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding2 = null;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        w0.o(activitySoftApCommonGuideBinding.f29820g, string, ContextCompat.getColor(this, R.color.common_iot_main_blue), new w0.i() { // from class: ex.a
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                BleCommonGuideActivity.kh(this.f75446a);
            }
        });
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding3 = this.binding;
        if (activitySoftApCommonGuideBinding3 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding3 = null;
        }
        activitySoftApCommonGuideBinding3.f29823o.setText(ix.b.i(this.deviceModel));
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding4 = this.binding;
        if (activitySoftApCommonGuideBinding4 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding4 = null;
        }
        activitySoftApCommonGuideBinding4.f29821i.setText(ix.b.d(this.deviceModel));
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding5 = this.binding;
        if (activitySoftApCommonGuideBinding5 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding5 = null;
        }
        activitySoftApCommonGuideBinding5.f29822k.setText(ix.b.h(this.deviceModel));
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding6 = this.binding;
        if (activitySoftApCommonGuideBinding6 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding6 = null;
        }
        activitySoftApCommonGuideBinding6.f29815b.setText(getString(ix.b.b(this.deviceModel)));
        if (ix.b.z(this.deviceModel)) {
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding7 = this.binding;
            if (activitySoftApCommonGuideBinding7 == null) {
                j.y("binding");
                activitySoftApCommonGuideBinding7 = null;
            }
            activitySoftApCommonGuideBinding7.f29814a.setVisibility(0);
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding8 = this.binding;
            if (activitySoftApCommonGuideBinding8 == null) {
                j.y("binding");
                activitySoftApCommonGuideBinding8 = null;
            }
            activitySoftApCommonGuideBinding8.f29819f.setVisibility(8);
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding9 = this.binding;
            if (activitySoftApCommonGuideBinding9 == null) {
                j.y("binding");
                activitySoftApCommonGuideBinding9 = null;
            }
            activitySoftApCommonGuideBinding9.f29817d.setVisibility(8);
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding10 = this.binding;
            if (activitySoftApCommonGuideBinding10 == null) {
                j.y("binding");
            } else {
                activitySoftApCommonGuideBinding2 = activitySoftApCommonGuideBinding10;
            }
            activitySoftApCommonGuideBinding2.f29814a.setAnimation(l.a(this.deviceModel));
        } else {
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding11 = this.binding;
            if (activitySoftApCommonGuideBinding11 == null) {
                j.y("binding");
                activitySoftApCommonGuideBinding11 = null;
            }
            activitySoftApCommonGuideBinding11.f29814a.setVisibility(8);
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding12 = this.binding;
            if (activitySoftApCommonGuideBinding12 == null) {
                j.y("binding");
                activitySoftApCommonGuideBinding12 = null;
            }
            activitySoftApCommonGuideBinding12.f29819f.setVisibility(0);
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding13 = this.binding;
            if (activitySoftApCommonGuideBinding13 == null) {
                j.y("binding");
                activitySoftApCommonGuideBinding13 = null;
            }
            activitySoftApCommonGuideBinding13.f29817d.setVisibility(0);
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding14 = this.binding;
            if (activitySoftApCommonGuideBinding14 == null) {
                j.y("binding");
            } else {
                activitySoftApCommonGuideBinding2 = activitySoftApCommonGuideBinding14;
            }
            activitySoftApCommonGuideBinding2.f29817d.setImageResource(ix.b.c(this.deviceModel));
        }
        if (com.tplink.iot.view.quicksetup.base.j.a0(this)) {
            mh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(BleCommonGuideActivity this$0) {
        j.h(this$0, "this$0");
        this$0.hh();
    }

    private final void lh() {
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        LottieAnimationView it = activitySoftApCommonGuideBinding.f29819f;
        j.g(it, "it");
        if (!(it.getVisibility() == 0) || it.n()) {
            return;
        }
        it.u();
    }

    private final void mh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.quicksetup_save_mode_off)).o(R.string.common_ok, R.color.common_iot_main_blue, null).c(false).setCancelable(false).g(8, 8).show();
    }

    private final void nh() {
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        Drawable drawable = activitySoftApCommonGuideBinding.f29817d.getDrawable();
        j.g(drawable, "binding.imageCheckLed.drawable");
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
        oh(false);
    }

    private final void oh(boolean z11) {
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = null;
        if (z11) {
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding2 = this.binding;
            if (activitySoftApCommonGuideBinding2 == null) {
                j.y("binding");
            } else {
                activitySoftApCommonGuideBinding = activitySoftApCommonGuideBinding2;
            }
            activitySoftApCommonGuideBinding.f29819f.h();
            return;
        }
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding3 = this.binding;
        if (activitySoftApCommonGuideBinding3 == null) {
            j.y("binding");
        } else {
            activitySoftApCommonGuideBinding = activitySoftApCommonGuideBinding3;
        }
        activitySoftApCommonGuideBinding.f29819f.p();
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
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_refresh_next) {
            fh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_soft_ap_common_guide);
        j.g(contentView, "setContentView(this, R.l…ity_soft_ap_common_guide)");
        this.binding = (ActivitySoftApCommonGuideBinding) contentView;
        initData();
        jh();
        this.obStartTime = System.currentTimeMillis();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (k.a() == 0) {
            return;
        }
        oh(true);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ih();
        lh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        nh();
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding2 = null;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        activitySoftApCommonGuideBinding.f29815b.h();
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding3 = this.binding;
        if (activitySoftApCommonGuideBinding3 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding3 = null;
        }
        activitySoftApCommonGuideBinding3.f29820g.setEnabled(true);
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding4 = this.binding;
        if (activitySoftApCommonGuideBinding4 == null) {
            j.y("binding");
        } else {
            activitySoftApCommonGuideBinding2 = activitySoftApCommonGuideBinding4;
        }
        activitySoftApCommonGuideBinding2.f29820g.setAlpha(1.0f);
        super.onStop();
    }
}
