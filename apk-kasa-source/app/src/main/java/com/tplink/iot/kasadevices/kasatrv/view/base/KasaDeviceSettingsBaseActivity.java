package com.tplink.iot.kasadevices.kasatrv.view.base;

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
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.databinding.ActivityBaseKasaDeviceSettingsBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTSettingAvatarActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTSettingLocationSelectActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTSettingNameActivity;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.view.group.device.DeviceShowGroupListActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import f00.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import pf0.j;
import yf0.l;
import zy.n;

/* JADX INFO: compiled from: KasaDeviceSettingsBaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u00032\u00020\u0004B\u0015\u0012\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000O¢\u0006\u0004\bQ\u0010RJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u001a\u0010\n\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0016\u0010\u000e\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\fH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0002J\b\u0010\u0015\u001a\u00020\u0005H\u0002J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0015J\b\u0010\u0019\u001a\u00020\u0005H\u0015J\b\u0010\u001a\u001a\u00020\u0005H\u0017J\b\u0010\u001b\u001a\u00020\u0005H\u0017J\b\u0010\u001c\u001a\u00020\u0005H\u0017J\b\u0010\u001d\u001a\u00020\u0005H\u0017J\u0012\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017J\u0012\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0004J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0016J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020$H\u0016R\"\u00100\u001a\u00020)8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00103R\"\u0010=\u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001b\u0010B\u001a\u00028\u00008DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR$\u0010J\u001a\u0004\u0018\u00010C8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006S"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/base/KasaDeviceSettingsBaseActivity;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initDataBinding", "", "model", "type", "Ch", "wh", "Lzy/n;", "dataWrapper", "xh", "yh", "Eh", "Gh", "Fh", "jh", "Lh", "zh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "initData", "initView", "subscribeToViewModel", "loadData", "Landroid/view/View;", "v", "onClick", "Landroidx/databinding/ViewDataBinding;", "binding", "Dh", "Landroid/widget/FrameLayout;", "flFeatureExt", "rh", "flOtherExt", "sh", "Lcom/tplink/iot/databinding/ActivityBaseKasaDeviceSettingsBinding;", "a", "Lcom/tplink/iot/databinding/ActivityBaseKasaDeviceSettingsBinding;", "uh", "()Lcom/tplink/iot/databinding/ActivityBaseKasaDeviceSettingsBinding;", "Bh", "(Lcom/tplink/iot/databinding/ActivityBaseKasaDeviceSettingsBinding;)V", "mBinding", "Lgh/a;", "b", "Lgh/a;", "mItemNameControlView", "c", "mItemLocationControlView", "d", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "e", "Lpf0/f;", "vh", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "mViewModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "f", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "th", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Ah", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "", "g", "Z", "mIsFirstIn", "Ljava/lang/Class;", "vmClz", "<init>", "(Ljava/lang/Class;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class KasaDeviceSettingsBaseActivity<VM extends IoTSettingsBaseViewModel> extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected ActivityBaseKasaDeviceSettingsBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private gh.a mItemNameControlView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private gh.a mItemLocationControlView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFirstIn;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f43554i;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity$loadData$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaDeviceSettingsBaseActivity.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "VM", "Lpf0/j;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.a<j> {
        final /* synthetic */ KasaDeviceSettingsBaseActivity<VM> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(KasaDeviceSettingsBaseActivity<? extends VM> kasaDeviceSettingsBaseActivity) {
            super(0);
            this.this$0 = kasaDeviceSettingsBaseActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(KasaDeviceSettingsBaseActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.uh().f25831o.setVisibility(0);
        }

        @Override // yf0.a
        public /* bridge */ /* synthetic */ j invoke() {
            invoke2();
            return j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final KasaDeviceSettingsBaseActivity<VM> kasaDeviceSettingsBaseActivity = this.this$0;
            kasaDeviceSettingsBaseActivity.runOnUiThread(new Runnable() { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.f
                @Override // java.lang.Runnable
                public final void run() {
                    KasaDeviceSettingsBaseActivity.AnonymousClass1.b(kasaDeviceSettingsBaseActivity);
                }
            });
        }
    }

    public KasaDeviceSettingsBaseActivity(final Class<VM> vmClz) {
        kotlin.jvm.internal.j.h(vmClz, "vmClz");
        this.f43554i = new LinkedHashMap();
        this.mDeviceIdMD5 = "";
        this.mViewModel = kotlin.b.b(new yf0.a<VM>(this) { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity$mViewModel$2
            final /* synthetic */ KasaDeviceSettingsBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final IoTSettingsBaseViewModel invoke() {
                KasaDeviceSettingsBaseActivity<VM> kasaDeviceSettingsBaseActivity = this.this$0;
                KasaDeviceSettingsBaseActivity<VM> kasaDeviceSettingsBaseActivity2 = this.this$0;
                IoTSettingsBaseViewModel ioTSettingsBaseViewModel = (IoTSettingsBaseViewModel) new ViewModelProvider(kasaDeviceSettingsBaseActivity, new IoTViewModelFactory(kasaDeviceSettingsBaseActivity2, kasaDeviceSettingsBaseActivity2.getMDeviceIdMD5())).get(vmClz);
                ioTSettingsBaseViewModel.m0();
                return ioTSettingsBaseViewModel;
            }
        });
        this.mIsFirstIn = true;
    }

    private final void Eh() {
        if (vh().getIsDeviceUser()) {
            Gh();
        } else {
            Fh();
        }
    }

    private final void Fh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        ss.d.b(deviceId, supportFragmentManager, new KasaDeviceSettingsBaseActivity$showRemoveOwnerDeviceDialog$1(this));
    }

    private final void Gh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        ss.d.b(deviceId, supportFragmentManager, new KasaDeviceSettingsBaseActivity$showRemoveUserDeviceDialog$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lh() {
        f0.w(this);
        vh().p0(this.mDeviceIdMD5);
    }

    private final void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_base_kasa_device_settings);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ase_kasa_device_settings)");
        Bh((ActivityBaseKasaDeviceSettingsBinding) contentView);
        ActivityBaseKasaDeviceSettingsBinding activityBaseKasaDeviceSettingsBindingUh = uh();
        activityBaseKasaDeviceSettingsBindingUh.e(vh());
        activityBaseKasaDeviceSettingsBindingUh.d(this);
        activityBaseKasaDeviceSettingsBindingUh.setLifecycleOwner(this);
        View view = uh().f25830k;
        kotlin.jvm.internal.j.g(view, "mBinding.itemName");
        gh.a aVarA = yr.b.a(view);
        yr.b.b(aVarA, R.string.setting_device_name);
        this.mItemNameControlView = aVarA;
        View view2 = uh().f25829i;
        kotlin.jvm.internal.j.g(view2, "mBinding.itemLocation");
        gh.a aVarA2 = yr.b.a(view2);
        yr.b.b(aVarA2, R.string.setting_location);
        this.mItemLocationControlView = aVarA2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jh() {
        f0.w(this);
        vh().B(this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void wh() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void xh(n<?> nVar) {
        f0.j();
        boolean z11 = false;
        if (nVar != null && nVar.b() == 0) {
            z11 = true;
        }
        if (z11) {
            gotoMainActivity();
        } else {
            yh();
        }
    }

    private final void yh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    protected final void Ah(BaseALIoTDevice baseALIoTDevice) {
        this.mBaseALIoTDevice = baseALIoTDevice;
    }

    protected final void Bh(ActivityBaseKasaDeviceSettingsBinding activityBaseKasaDeviceSettingsBinding) {
        kotlin.jvm.internal.j.h(activityBaseKasaDeviceSettingsBinding, "<set-?>");
        this.mBinding = activityBaseKasaDeviceSettingsBinding;
    }

    protected final void Dh(ViewDataBinding viewDataBinding) {
        if (viewDataBinding != null) {
            viewDataBinding.setVariable(BR.setting, vh());
            viewDataBinding.setVariable(BR.onClickListener, this);
            viewDataBinding.setLifecycleOwner(this);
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
        FrameLayout frameLayout = uh().f25823b;
        kotlin.jvm.internal.j.g(frameLayout, "mBinding.flFeatureExt");
        rh(frameLayout);
        FrameLayout frameLayout2 = uh().f25824c;
        kotlin.jvm.internal.j.g(frameLayout2, "mBinding.flOtherExt");
        sh(frameLayout2);
    }

    @CallSuper
    public void loadData() {
        tq.b.b(vh().getUserManualUrl(), new AnonymousClass1(this));
    }

    @CallSuper
    public void onClick(View view) {
        String deviceId;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_avatar) {
            gotoActivityByDeviceIdMD5(KasaIoTSettingAvatarActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_name) {
            gotoActivityByDeviceIdMD5(KasaIoTSettingNameActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_location) {
            BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
            if (baseALIoTDevice == null || (deviceId = baseALIoTDevice.getDeviceId()) == null) {
                return;
            }
            KasaIoTSettingLocationSelectActivity.mh(this, deviceId);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_device_info) {
            gotoActivityByDeviceIdMD5(KasaIoTDeviceInfoCommonActivity.class, this.mDeviceIdMD5);
            g.f(this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_remove) {
            Eh();
            g.h(this.mDeviceIdMD5);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_user_manual) {
            AboutWebActivity.lh(this, vh().getUserManualUrl());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_group) {
            wh();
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
        vh().m0();
        vh().O();
        if (this.mIsFirstIn) {
            this.mIsFirstIn = false;
        }
    }

    public void rh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
    }

    public void sh(FrameLayout flOtherExt) {
        kotlin.jvm.internal.j.h(flOtherExt, "flOtherExt");
    }

    @CallSuper
    public void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataJ = vh().J();
        final l<BaseALIoTDevice, j> lVar = new l<BaseALIoTDevice, j>(this) { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity.subscribeToViewModel.1
            final /* synthetic */ KasaDeviceSettingsBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                this.this$0.Ah(baseALIoTDevice);
                this.this$0.zh();
                if (this.this$0.getMBaseALIoTDevice() instanceof ALIoTDevice) {
                    BaseALIoTDevice mBaseALIoTDevice = this.this$0.getMBaseALIoTDevice();
                    kotlin.jvm.internal.j.f(mBaseALIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.common.ALIoTDevice");
                    LocalIoTBaseDevice localIoTDevice = ((ALIoTDevice) mBaseALIoTDevice).getLocalIoTDevice();
                    if (localIoTDevice != null) {
                        KasaDeviceSettingsBaseActivity<VM> kasaDeviceSettingsBaseActivity = this.this$0;
                        String model = localIoTDevice.getModel();
                        String type = localIoTDevice.getType();
                        kotlin.jvm.internal.j.g(type, "device.type");
                        kasaDeviceSettingsBaseActivity.Ch(model, type);
                    }
                }
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaDeviceSettingsBaseActivity.Hh(lVar, obj);
            }
        });
        LiveData<String> liveDataZ = vh().Z();
        final l<String, j> lVar2 = new l<String, j>(this) { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity.subscribeToViewModel.2
            final /* synthetic */ KasaDeviceSettingsBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(String str) {
                invoke2(str);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                gh.a aVar = ((KasaDeviceSettingsBaseActivity) this.this$0).mItemNameControlView;
                if (aVar == null) {
                    kotlin.jvm.internal.j.y("mItemNameControlView");
                    aVar = null;
                }
                yr.b.d(aVar, str);
            }
        };
        liveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaDeviceSettingsBaseActivity.Ih(lVar2, obj);
            }
        });
        LiveData<String> liveDataA0 = vh().a0();
        final l<String, j> lVar3 = new l<String, j>(this) { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity.subscribeToViewModel.3
            final /* synthetic */ KasaDeviceSettingsBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(String str) {
                invoke2(str);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                gh.a aVar = ((KasaDeviceSettingsBaseActivity) this.this$0).mItemLocationControlView;
                if (aVar == null) {
                    kotlin.jvm.internal.j.y("mItemLocationControlView");
                    aVar = null;
                }
                yr.b.d(aVar, str);
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaDeviceSettingsBaseActivity.subscribeToViewModel$lambda$5(lVar3, obj);
            }
        });
        LiveData<n<CloudResult<Void>>> liveDataI = vh().I();
        final l<n<CloudResult<Void>>, j> lVar4 = new l<n<CloudResult<Void>>, j>(this) { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity.subscribeToViewModel.4
            final /* synthetic */ KasaDeviceSettingsBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(n<CloudResult<Void>> nVar) {
                invoke2(nVar);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(n<CloudResult<Void>> nVar) {
                this.this$0.xh(nVar);
            }
        };
        liveDataI.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaDeviceSettingsBaseActivity.Jh(lVar4, obj);
            }
        });
        LiveData<n<j>> liveDataB0 = vh().b0();
        final l<n<j>, j> lVar5 = new l<n<j>, j>(this) { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.KasaDeviceSettingsBaseActivity.subscribeToViewModel.5
            final /* synthetic */ KasaDeviceSettingsBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(n<j> nVar) {
                invoke2(nVar);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(n<j> nVar) {
                this.this$0.xh(nVar);
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.base.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaDeviceSettingsBaseActivity.Kh(lVar5, obj);
            }
        });
    }

    /* JADX INFO: renamed from: th, reason: from getter */
    protected final BaseALIoTDevice getMBaseALIoTDevice() {
        return this.mBaseALIoTDevice;
    }

    protected final ActivityBaseKasaDeviceSettingsBinding uh() {
        ActivityBaseKasaDeviceSettingsBinding activityBaseKasaDeviceSettingsBinding = this.mBinding;
        if (activityBaseKasaDeviceSettingsBinding != null) {
            return activityBaseKasaDeviceSettingsBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    protected final VM vh() {
        return (VM) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ch(String str, String str2) {
    }
}
