package com.tplink.iot.devicecommon.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsBinding;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.view.group.device.DeviceShowGroupListActivity;
import com.tplink.iot.view.iotcommon.IoTFirmwareUpdateActivity;
import com.tplink.iot.view.iotcommon.IoTSettingAvatarActivity;
import com.tplink.iot.view.iotcommon.IoTSettingLocationSelectActivity;
import com.tplink.iot.view.iotcommon.IoTSettingNameActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: IoTSettingsBaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u00032\u00020\u0004B\u0015\u0012\f\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000L¢\u0006\u0004\bN\u0010OJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0015J\b\u0010\u0015\u001a\u00020\u0005H\u0015J\b\u0010\u0016\u001a\u00020\u0005H\u0017J\b\u0010\u0017\u001a\u00020\u0005H\u0017J\b\u0010\u0018\u001a\u00020\u0005H\u0017J\b\u0010\u0019\u001a\u00020\u0005H\u0017J\u0012\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0017J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0004J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0004J\u0012\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0004J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0016J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020$H\u0016J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020$H\u0016J\b\u0010+\u001a\u00020\u0005H\u0016R\"\u00103\u001a\u00020,8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001b\u0010@\u001a\u00028\u00008DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R$\u0010H\u001a\u0004\u0018\u00010A8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006P"}, d2 = {"Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initDataBinding", "rh", "Lzy/n;", "dataWrapper", "th", "uh", "Ah", "Ch", "Bh", "ih", "Hh", "vh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "initData", "initView", "subscribeToViewModel", "loadData", "Landroid/view/View;", "v", "onClick", "", "isVisible", "wh", "yh", "Landroidx/databinding/ViewDataBinding;", "binding", "zh", "Landroid/widget/FrameLayout;", "flTopTipContextExt", "nh", "flFeatureExt", "lh", "flOtherExt", "mh", "sh", "Lcom/tplink/iot/databinding/ActivityBaseIotDeviceSettingsBinding;", "a", "Lcom/tplink/iot/databinding/ActivityBaseIotDeviceSettingsBinding;", "ph", "()Lcom/tplink/iot/databinding/ActivityBaseIotDeviceSettingsBinding;", "xh", "(Lcom/tplink/iot/databinding/ActivityBaseIotDeviceSettingsBinding;)V", "mBinding", "", "b", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "c", "Lpf0/f;", "qh", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "mViewModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "oh", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "setMBaseALIoTDevice", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "e", "Z", "mIsFirstIn", "Ljava/lang/Class;", "vmClz", "<init>", "(Ljava/lang/Class;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class IoTSettingsBaseActivity<VM extends IoTSettingsBaseViewModel> extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected ActivityBaseIotDeviceSettingsBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFirstIn;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f39167f;

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity$loadData$1, reason: invalid class name */
    /* JADX INFO: compiled from: IoTSettingsBaseActivity.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "VM", "Lpf0/j;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.a<pf0.j> {
        final /* synthetic */ IoTSettingsBaseActivity<VM> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(IoTSettingsBaseActivity<? extends VM> ioTSettingsBaseActivity) {
            super(0);
            this.this$0 = ioTSettingsBaseActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(IoTSettingsBaseActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.ph().f25798v.setVisibility(0);
        }

        @Override // yf0.a
        public /* bridge */ /* synthetic */ pf0.j invoke() {
            invoke2();
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final IoTSettingsBaseActivity<VM> ioTSettingsBaseActivity = this.this$0;
            ioTSettingsBaseActivity.runOnUiThread(new Runnable() { // from class: com.tplink.iot.devicecommon.view.q
                @Override // java.lang.Runnable
                public final void run() {
                    IoTSettingsBaseActivity.AnonymousClass1.b(ioTSettingsBaseActivity);
                }
            });
        }
    }

    public IoTSettingsBaseActivity(final Class<VM> vmClz) {
        kotlin.jvm.internal.j.h(vmClz, "vmClz");
        this.f39167f = new LinkedHashMap();
        this.mDeviceIdMD5 = "";
        this.mViewModel = kotlin.b.b(new yf0.a<VM>(this) { // from class: com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity$mViewModel$2
            final /* synthetic */ IoTSettingsBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final IoTSettingsBaseViewModel invoke() {
                IoTSettingsBaseActivity<VM> ioTSettingsBaseActivity = this.this$0;
                IoTSettingsBaseActivity<VM> ioTSettingsBaseActivity2 = this.this$0;
                IoTSettingsBaseViewModel ioTSettingsBaseViewModel = (IoTSettingsBaseViewModel) new ViewModelProvider(ioTSettingsBaseActivity, new IoTViewModelFactory(ioTSettingsBaseActivity2, ioTSettingsBaseActivity2.getMDeviceIdMD5())).get(vmClz);
                ioTSettingsBaseViewModel.m0();
                return ioTSettingsBaseViewModel;
            }
        });
        this.mIsFirstIn = true;
    }

    private final void Ah() {
        if (qh().getIsDeviceUser()) {
            Ch();
        } else {
            Bh();
        }
    }

    private final void Bh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        com.tplink.iot.devicecommon.utils.c.b(deviceId, supportFragmentManager, new IoTSettingsBaseActivity$showRemoveOwnerDeviceDialog$1(this));
    }

    private final void Ch() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        com.tplink.iot.devicecommon.utils.c.b(deviceId, supportFragmentManager, new IoTSettingsBaseActivity$showRemoveUserDeviceDialog$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(IoTSettingsBaseActivity this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mBaseALIoTDevice = baseALIoTDevice;
        this$0.vh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(IoTSettingsBaseActivity this$0, ThingFirmware thingFirmware) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ItemSettingLayout itemSettingLayout = this$0.ph().f25792k;
        boolean z11 = false;
        if (thingFirmware != null && thingFirmware.isNeedToUpgrade()) {
            z11 = true;
        }
        itemSettingLayout.setNotificationVisible(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(IoTSettingsBaseActivity this$0, zy.n nVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.th(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(IoTSettingsBaseActivity this$0, zy.n nVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.th(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Hh() {
        f0.w(this);
        qh().p0(this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ih() {
        f0.w(this);
        qh().B(this.mDeviceIdMD5);
    }

    private final void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_base_iot_device_settings);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…base_iot_device_settings)");
        xh((ActivityBaseIotDeviceSettingsBinding) contentView);
        ActivityBaseIotDeviceSettingsBinding activityBaseIotDeviceSettingsBindingPh = ph();
        activityBaseIotDeviceSettingsBindingPh.e(qh());
        activityBaseIotDeviceSettingsBindingPh.d(this);
        activityBaseIotDeviceSettingsBindingPh.setLifecycleOwner(this);
    }

    private final void rh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice != null) {
            String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
            if (deviceId == null) {
                deviceId = "";
            }
            if (TextUtils.isEmpty(deviceId)) {
                return;
            }
            DeviceShowGroupListActivity.sh(this, deviceId);
        }
    }

    private final void th(zy.n<?> nVar) {
        f0.j();
        boolean z11 = false;
        if (nVar != null && nVar.b() == 0) {
            z11 = true;
        }
        if (z11) {
            gotoMainActivity();
        } else {
            uh();
        }
    }

    private final void uh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private final void vh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice != null) {
            if (baseALIoTDevice.isSupportIoTCloud()) {
                ph().f25793o.setEnabled(true);
                ph().f25793o.setAlpha(1.0f);
            } else {
                ph().f25793o.setEnabled(false);
                ph().f25793o.setAlpha(0.5f);
            }
        }
    }

    protected final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    @CallSuper
    public void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
    }

    @CallSuper
    public void initView() {
        setToolbarTitle(R.string.common_device_settings);
        FrameLayout frameLayout = ph().f25789f;
        kotlin.jvm.internal.j.g(frameLayout, "mBinding.flTopTipExt");
        nh(frameLayout);
        FrameLayout frameLayout2 = ph().f25787d;
        kotlin.jvm.internal.j.g(frameLayout2, "mBinding.flFeatureExt");
        lh(frameLayout2);
        FrameLayout frameLayout3 = ph().f25788e;
        kotlin.jvm.internal.j.g(frameLayout3, "mBinding.flOtherExt");
        mh(frameLayout3);
    }

    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
    }

    @CallSuper
    public void loadData() {
        tq.b.b(qh().getUserManualUrl(), new AnonymousClass1(this));
    }

    public void mh(FrameLayout flOtherExt) {
        kotlin.jvm.internal.j.h(flOtherExt, "flOtherExt");
    }

    public void nh(FrameLayout flTopTipContextExt) {
        kotlin.jvm.internal.j.h(flTopTipContextExt, "flTopTipContextExt");
    }

    /* JADX INFO: renamed from: oh, reason: from getter */
    protected final BaseALIoTDevice getMBaseALIoTDevice() {
        return this.mBaseALIoTDevice;
    }

    @Override // android.view.View.OnClickListener
    @CallSuper
    public void onClick(View view) {
        String deviceId;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_avatar) {
            gotoActivityByDeviceIdMD5(IoTSettingAvatarActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_name) {
            gotoActivityByDeviceIdMD5(IoTSettingNameActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_location) {
            BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
            if (baseALIoTDevice == null || (deviceId = baseALIoTDevice.getDeviceId()) == null) {
                return;
            }
            IoTSettingLocationSelectActivity.mh(this, deviceId);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_device_info) {
            gotoActivityByDeviceIdMD5(IoTDeviceInfoCommonActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_fw_version) {
            sh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_remove) {
            Ah();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_user_manual) {
            AboutWebActivity.lh(this, qh().getUserManualUrl());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_group) {
            rh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @CallSuper
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
        subscribeToViewModel();
        loadData();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    @CallSuper
    protected void onResume() {
        super.onResume();
        qh().m0();
        qh().O();
        if (this.mIsFirstIn) {
            this.mIsFirstIn = false;
            qh().P();
        }
    }

    protected final ActivityBaseIotDeviceSettingsBinding ph() {
        ActivityBaseIotDeviceSettingsBinding activityBaseIotDeviceSettingsBinding = this.mBinding;
        if (activityBaseIotDeviceSettingsBinding != null) {
            return activityBaseIotDeviceSettingsBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    protected final VM qh() {
        return (VM) this.mViewModel.getValue();
    }

    public void sh() {
        gotoActivityByDeviceIdMD5(IoTFirmwareUpdateActivity.class, this.mDeviceIdMD5);
    }

    @CallSuper
    public void subscribeToViewModel() {
        qh().J().observe(this, new Observer() { // from class: com.tplink.iot.devicecommon.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTSettingsBaseActivity.Dh(this.f39199a, (BaseALIoTDevice) obj);
            }
        });
        qh().Q().observe(this, new Observer() { // from class: com.tplink.iot.devicecommon.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTSettingsBaseActivity.Eh(this.f39200a, (ThingFirmware) obj);
            }
        });
        qh().I().observe(this, new Observer() { // from class: com.tplink.iot.devicecommon.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTSettingsBaseActivity.Fh(this.f39201a, (zy.n) obj);
            }
        });
        qh().b0().observe(this, new Observer() { // from class: com.tplink.iot.devicecommon.view.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IoTSettingsBaseActivity.Gh(this.f39202a, (zy.n) obj);
            }
        });
    }

    protected final void wh(boolean z11) {
        View view = ph().f25786c;
        kotlin.jvm.internal.j.g(view, "mBinding.featureExtDivider");
        view.setVisibility(z11 ? 0 : 8);
    }

    protected final void xh(ActivityBaseIotDeviceSettingsBinding activityBaseIotDeviceSettingsBinding) {
        kotlin.jvm.internal.j.h(activityBaseIotDeviceSettingsBinding, "<set-?>");
        this.mBinding = activityBaseIotDeviceSettingsBinding;
    }

    protected final void yh(boolean z11) {
        View view = ph().f25801y;
        kotlin.jvm.internal.j.g(view, "mBinding.otherExtDivider");
        view.setVisibility(z11 ? 0 : 8);
    }

    protected final void zh(ViewDataBinding viewDataBinding) {
        if (viewDataBinding != null) {
            viewDataBinding.setVariable(BR.setting, qh());
            viewDataBinding.setVariable(BR.onClickListener, this);
            viewDataBinding.setLifecycleOwner(this);
        }
    }
}
