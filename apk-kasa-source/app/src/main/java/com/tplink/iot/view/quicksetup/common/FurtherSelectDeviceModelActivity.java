package com.tplink.iot.view.quicksetup.common;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.NotificationCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.databinding.ActivityFurtherSelectDeviceModelBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.kasa.KasaDeviceOnboardingType;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: FurtherSelectDeviceModelActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/ob/furtherselectmodel")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0019B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\u0010\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u0012\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/view/quicksetup/common/FurtherSelectDeviceModelActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityFurtherSelectDeviceModelBinding;", "Landroid/view/View$OnClickListener;", "", "eh", "fh", Device.DEVICE_MODEL, "", "ih", "gh", "hh", "", "getLayoutId", "Lpf0/j;", "initData", "onStart", "onStop", "Lcom/tplink/hellotp/features/onboarding/a;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "initView", "Landroid/view/View;", "v", "onClick", "a", "Ljava/lang/String;", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FurtherSelectDeviceModelActivity extends IoTMVVMBaseActivity<ActivityFurtherSelectDeviceModelBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f56183b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceModel = "";

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.common.FurtherSelectDeviceModelActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FurtherSelectDeviceModelActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/quicksetup/common/FurtherSelectDeviceModelActivity$a;", "", "Landroid/content/Context;", "context", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "Landroid/content/Intent;", "b", "SELECT_DEVICE_MODEL", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceModel) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
            context.startActivity(b(context, deviceModel));
        }

        public final Intent b(Context context, String deviceModel) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
            Intent intent = new Intent(context, (Class<?>) FurtherSelectDeviceModelActivity.class);
            intent.putExtra("EXTRA_SELECT_DEVICE_MODEL", deviceModel);
            return intent;
        }

        private Companion() {
        }
    }

    private final String eh() {
        return ih(this.deviceModel) ? DeviceRegistry.SmartPlug.EP25 : gh(this.deviceModel) ? DeviceRegistry.SmartPlug.HS200 : hh(this.deviceModel) ? DeviceRegistry.SmartPlug.HS220 : "";
    }

    private final String fh() {
        if (ih(this.deviceModel)) {
            String value = KasaDeviceOnboardingType.DEVICE_SMART_PLUG_MINI_KP125.getValue();
            kotlin.jvm.internal.j.g(value, "{\n                KasaDe…KP125.value\n            }");
            return value;
        }
        if (gh(this.deviceModel)) {
            String value2 = KasaDeviceOnboardingType.DEVICE_SMART_SWITCH_HS200.getValue();
            kotlin.jvm.internal.j.g(value2, "{\n                KasaDe…HS200.value\n            }");
            return value2;
        }
        if (!hh(this.deviceModel)) {
            return "";
        }
        String value3 = KasaDeviceOnboardingType.DEVICE_SMART_DIMMER_HS220.getValue();
        kotlin.jvm.internal.j.g(value3, "{\n                KasaDe…HS220.value\n            }");
        return value3;
    }

    private final boolean gh(String deviceModel) {
        return StringsKt__StringsKt.F(deviceModel, DeviceRegistry.SmartPlug.HS200, false, 2, null);
    }

    private final boolean hh(String deviceModel) {
        return StringsKt__StringsKt.F(deviceModel, DeviceRegistry.SmartPlug.HS220, false, 2, null);
    }

    private final boolean ih(String deviceModel) {
        return StringsKt__StringsKt.F(deviceModel, DeviceRegistry.SmartPlug.KP125, false, 2, null) || StringsKt__StringsKt.F(deviceModel, DeviceRegistry.SmartPlug.EP25, false, 2, null);
    }

    public static final void jh(Context context, String str) {
        INSTANCE.a(context, str);
    }

    public static final Intent kh(Context context, String str) {
        return INSTANCE.b(context, str);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f56183b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f56183b;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_further_select_device_model;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("EXTRA_SELECT_DEVICE_MODEL") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceModel = stringExtra;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.ob_opt_choose_device_version);
        getMBinding().f26908c.setOnClickListener(this);
        getMBinding().f26909d.setOnClickListener(this);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(getMBinding().f26906a);
        constraintSet.setDimensionRatio(getMBinding().f26907b.getId(), "334:190");
        constraintSet.applyTo(getMBinding().f26906a);
        getMBinding().f26907b.setImageResource(R.drawable.ic_kasa_ob_opt_find_bluetooth);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = getMBinding().f26908c.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            com.tplink.iot.view.quicksetup.base.d.r(this, eh());
            return;
        }
        int id3 = getMBinding().f26909d.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            com.tplink.iot.view.quicksetup.base.d.r(this, fh());
        }
    }

    public final void onEventMainThread(com.tplink.hellotp.features.onboarding.a aVar) {
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ve0.c.b().n(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ve0.c.b().s(this);
    }
}
