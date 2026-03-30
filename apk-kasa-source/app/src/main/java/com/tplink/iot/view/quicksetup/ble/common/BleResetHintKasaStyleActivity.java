package com.tplink.iot.view.quicksetup.ble.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.softap.OBChooseCorrectVersionFragment;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityBleResetHintKasaStyleBinding;
import com.tplink.iot.view.quicksetup.base.ble.d;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.iot.view.quicksetup.ble.BleAllowActivity;
import com.tplink.iot.view.quicksetup.ble.LocationAllowActivity;
import com.tplink.iot.view.quicksetup.ble.kasa.BleConnectPlugKasaActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import z70.b;

/* JADX INFO: compiled from: BleResetHintKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\"\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/tplink/iot/view/quicksetup/ble/common/BleResetHintKasaStyleActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "hh", "ih", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "fh", "eh", "gh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/databinding/ActivityBleResetHintKasaStyleBinding;", "a", "Lcom/tplink/iot/databinding/ActivityBleResetHintKasaStyleBinding;", "binding", "", "b", "Ljava/lang/String;", Device.DEVICE_MODEL, "", "c", "J", "obStartTime", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BleResetHintKasaStyleActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityBleResetHintKasaStyleBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long obStartTime;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f55781d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.ble.common.BleResetHintKasaStyleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BleResetHintKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/quicksetup/ble/common/BleResetHintKasaStyleActivity$a;", "", "Landroid/content/Context;", "context", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "", "REQUEST_BLE", "I", "REQUEST_LOCATION", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context context, String str) {
            j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) BleResetHintKasaStyleActivity.class);
            intent.putExtra("device_model", str);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void eh() {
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

    private final AddDeviceViewType fh() {
        String str = this.deviceModel;
        if (str != null && StringsKt__StringsKt.F(str, DeviceRegistry.SmartPlug.HS200, false, 2, null)) {
            return AddDeviceViewType.DEVICE_SMART_SWITCH_HS200;
        }
        String str2 = this.deviceModel;
        if (str2 != null && StringsKt__StringsKt.F(str2, DeviceRegistry.SmartPlug.HS220, false, 2, null)) {
            return AddDeviceViewType.DEVICE_SMART_DIMMER_HS220;
        }
        return null;
    }

    private final void gh() {
        BleConnectPlugKasaActivity.Ih(this, this.deviceModel, this.obStartTime);
    }

    private final void hh() {
        ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding = null;
        if (l.o(this.deviceModel)) {
            ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding2 = this.binding;
            if (activityBleResetHintKasaStyleBinding2 == null) {
                j.y("binding");
                activityBleResetHintKasaStyleBinding2 = null;
            }
            activityBleResetHintKasaStyleBinding2.f25998g.setText(getString(R.string.hs220_qig_reset_dimmer));
            ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding3 = this.binding;
            if (activityBleResetHintKasaStyleBinding3 == null) {
                j.y("binding");
                activityBleResetHintKasaStyleBinding3 = null;
            }
            l.q(this, activityBleResetHintKasaStyleBinding3.f25997f);
        } else if (l.p(this.deviceModel)) {
            ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding4 = this.binding;
            if (activityBleResetHintKasaStyleBinding4 == null) {
                j.y("binding");
                activityBleResetHintKasaStyleBinding4 = null;
            }
            activityBleResetHintKasaStyleBinding4.f25998g.setText(getString(R.string.smart_switch_qig_reset_smart_switch_title));
            ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding5 = this.binding;
            if (activityBleResetHintKasaStyleBinding5 == null) {
                j.y("binding");
                activityBleResetHintKasaStyleBinding5 = null;
            }
            l.q(this, activityBleResetHintKasaStyleBinding5.f25997f);
        }
        ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding6 = this.binding;
        if (activityBleResetHintKasaStyleBinding6 == null) {
            j.y("binding");
            activityBleResetHintKasaStyleBinding6 = null;
        }
        activityBleResetHintKasaStyleBinding6.f25992a.setAnimation(l.j(this.deviceModel));
        ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding7 = this.binding;
        if (activityBleResetHintKasaStyleBinding7 == null) {
            j.y("binding");
            activityBleResetHintKasaStyleBinding7 = null;
        }
        activityBleResetHintKasaStyleBinding7.f25992a.setVisibility(0);
        ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding8 = this.binding;
        if (activityBleResetHintKasaStyleBinding8 == null) {
            j.y("binding");
            activityBleResetHintKasaStyleBinding8 = null;
        }
        activityBleResetHintKasaStyleBinding8.f25992a.q();
        ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding9 = this.binding;
        if (activityBleResetHintKasaStyleBinding9 == null) {
            j.y("binding");
            activityBleResetHintKasaStyleBinding9 = null;
        }
        activityBleResetHintKasaStyleBinding9.f25993b.setText(getString(R.string.common_next));
        if (!com.tplink.iot.view.quicksetup.base.d.B(this.deviceModel)) {
            ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding10 = this.binding;
            if (activityBleResetHintKasaStyleBinding10 == null) {
                j.y("binding");
            } else {
                activityBleResetHintKasaStyleBinding = activityBleResetHintKasaStyleBinding10;
            }
            TextViewPlus textViewPlus = activityBleResetHintKasaStyleBinding.f25996e;
            j.g(textViewPlus, "binding.tvBottomTip");
            textViewPlus.setVisibility(8);
            return;
        }
        ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding11 = this.binding;
        if (activityBleResetHintKasaStyleBinding11 == null) {
            j.y("binding");
            activityBleResetHintKasaStyleBinding11 = null;
        }
        TextViewPlus textViewPlus2 = activityBleResetHintKasaStyleBinding11.f25996e;
        j.g(textViewPlus2, "binding.tvBottomTip");
        textViewPlus2.setVisibility(0);
        ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding12 = this.binding;
        if (activityBleResetHintKasaStyleBinding12 == null) {
            j.y("binding");
        } else {
            activityBleResetHintKasaStyleBinding = activityBleResetHintKasaStyleBinding12;
        }
        activityBleResetHintKasaStyleBinding.f25996e.setText(getString(R.string.quicksetup_led_not_blinking_orange_and_green));
    }

    private final void ih() {
        AddDeviceViewType addDeviceViewTypeFh = fh();
        if (addDeviceViewTypeFh == null) {
            return;
        }
        OBChooseCorrectVersionFragment.INSTANCE.a(addDeviceViewTypeFh).show(getSupportFragmentManager(), OBChooseCorrectVersionFragment.f19574g);
    }

    private final void initData() {
        Intent intent = getIntent();
        ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding = null;
        this.deviceModel = intent != null ? intent.getStringExtra("device_model") : null;
        ActivityBleResetHintKasaStyleBinding activityBleResetHintKasaStyleBinding2 = this.binding;
        if (activityBleResetHintKasaStyleBinding2 == null) {
            j.y("binding");
        } else {
            activityBleResetHintKasaStyleBinding = activityBleResetHintKasaStyleBinding2;
        }
        activityBleResetHintKasaStyleBinding.d(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 != 500) {
            if (i11 == 501 && i12 == -1) {
                eh();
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
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_primary) {
            eh();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_bottom_tip) {
            ih();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_ble_reset_hint_kasa_style);
        j.g(contentView, "setContentView(this, R.l…le_reset_hint_kasa_style)");
        this.binding = (ActivityBleResetHintKasaStyleBinding) contentView;
        initData();
        hh();
        this.obStartTime = System.currentTimeMillis();
    }
}
