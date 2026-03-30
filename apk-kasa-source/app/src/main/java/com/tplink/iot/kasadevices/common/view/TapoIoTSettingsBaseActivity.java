package com.tplink.iot.kasadevices.common.view;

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
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsKasaStyleBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity;
import com.tplink.iot.kasadevices.kasaswitch.view.TapoIoTDeviceInfoCommonKasaStyleActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.view.group.device.DeviceShowGroupListActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TapoIoTSettingsBaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u00032\u00020\u0004B\u0015\u0012\f\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000G¢\u0006\u0004\bI\u0010JJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0015J\b\u0010\u0015\u001a\u00020\u0005H\u0015J\b\u0010\u0016\u001a\u00020\u0005H\u0017J\b\u0010\u0017\u001a\u00020\u0005H\u0017J\b\u0010\u0018\u001a\u00020\u0005H\u0017J\b\u0010\u0019\u001a\u00020\u0005H\u0017J\u0012\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0017J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0004J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0016J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020 H\u0016J\b\u0010%\u001a\u00020\u0005H\u0016R\"\u0010-\u001a\u00020&8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001b\u0010:\u001a\u00028\u00008DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R$\u0010B\u001a\u0004\u0018\u00010;8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006K"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/TapoIoTSettingsBaseActivity;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "VM", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initDataBinding", "rh", "Lzy/n;", "dataWrapper", "th", "uh", "yh", "Ah", "zh", "jh", "Fh", "vh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "initData", "initView", "subscribeToViewModel", "loadData", "Landroid/view/View;", "v", "onClick", "Landroidx/databinding/ViewDataBinding;", "binding", "xh", "Landroid/widget/FrameLayout;", "flTopTipContextExt", "nh", "flFeatureExt", "mh", "sh", "Lcom/tplink/iot/databinding/ActivityBaseIotDeviceSettingsKasaStyleBinding;", "a", "Lcom/tplink/iot/databinding/ActivityBaseIotDeviceSettingsKasaStyleBinding;", "ph", "()Lcom/tplink/iot/databinding/ActivityBaseIotDeviceSettingsKasaStyleBinding;", "wh", "(Lcom/tplink/iot/databinding/ActivityBaseIotDeviceSettingsKasaStyleBinding;)V", "mBinding", "", "b", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "c", "Lpf0/f;", "qh", "()Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "mViewModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "oh", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "setMBaseALIoTDevice", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "", "e", "Z", "mIsFirstIn", "Ljava/lang/Class;", "vmClz", "<init>", "(Ljava/lang/Class;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class TapoIoTSettingsBaseActivity<VM extends IoTSettingsBaseViewModel> extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected ActivityBaseIotDeviceSettingsKasaStyleBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFirstIn;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f42448f;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity$loadData$1, reason: invalid class name */
    /* JADX INFO: compiled from: TapoIoTSettingsBaseActivity.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "VM", "Lpf0/j;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.a<pf0.j> {
        final /* synthetic */ TapoIoTSettingsBaseActivity<VM> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(TapoIoTSettingsBaseActivity<? extends VM> tapoIoTSettingsBaseActivity) {
            super(0);
            this.this$0 = tapoIoTSettingsBaseActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(TapoIoTSettingsBaseActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.ph().f25813p.setVisibility(0);
        }

        @Override // yf0.a
        public /* bridge */ /* synthetic */ pf0.j invoke() {
            invoke2();
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final TapoIoTSettingsBaseActivity<VM> tapoIoTSettingsBaseActivity = this.this$0;
            tapoIoTSettingsBaseActivity.runOnUiThread(new Runnable() { // from class: com.tplink.iot.kasadevices.common.view.b0
                @Override // java.lang.Runnable
                public final void run() {
                    TapoIoTSettingsBaseActivity.AnonymousClass1.b(tapoIoTSettingsBaseActivity);
                }
            });
        }
    }

    public TapoIoTSettingsBaseActivity(final Class<VM> vmClz) {
        kotlin.jvm.internal.j.h(vmClz, "vmClz");
        this.f42448f = new LinkedHashMap();
        this.mDeviceIdMD5 = "";
        this.mViewModel = kotlin.b.b(new yf0.a<VM>(this) { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity$mViewModel$2
            final /* synthetic */ TapoIoTSettingsBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVM; */
            @Override // yf0.a
            public final IoTSettingsBaseViewModel invoke() {
                TapoIoTSettingsBaseActivity<VM> tapoIoTSettingsBaseActivity = this.this$0;
                TapoIoTSettingsBaseActivity<VM> tapoIoTSettingsBaseActivity2 = this.this$0;
                IoTSettingsBaseViewModel ioTSettingsBaseViewModel = (IoTSettingsBaseViewModel) new ViewModelProvider(tapoIoTSettingsBaseActivity, new IoTViewModelFactory(tapoIoTSettingsBaseActivity2, tapoIoTSettingsBaseActivity2.getMDeviceIdMD5())).get(vmClz);
                ioTSettingsBaseViewModel.m0();
                return ioTSettingsBaseViewModel;
            }
        });
        this.mIsFirstIn = true;
    }

    private final void Ah() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        ss.d.b(deviceId, supportFragmentManager, new TapoIoTSettingsBaseActivity$showRemoveUserDeviceDialog$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(TapoIoTSettingsBaseActivity this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mBaseALIoTDevice = baseALIoTDevice;
        this$0.vh();
        this$0.ph().f25806d.setActivated(true);
        this$0.ph().f25811k.setRightAnnotationTv(com.tplink.iot.Utils.iot.q.o(baseALIoTDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Ch(com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity r3, com.tplink.iot.cloud.bean.thing.common.ThingFirmware r4) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.j.h(r3, r0)
            com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsKasaStyleBinding r0 = r3.ph()
            com.tplink.iot.widget.trv.ItemSettingLayout3 r0 = r0.f25809g
            r1 = 0
            if (r4 == 0) goto L16
            boolean r4 = r4.isNeedToUpgrade()
            r2 = 1
            if (r4 != r2) goto L16
            goto L17
        L16:
            r2 = r1
        L17:
            r0.setNotificationVisible(r2)
            com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel r4 = r3.qh()
            boolean r4 = r4.g0()
            if (r4 == 0) goto L2d
            com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsKasaStyleBinding r3 = r3.ph()
            com.tplink.iot.widget.trv.ItemSettingLayout3 r3 = r3.f25809g
            r3.setNotificationVisible(r1)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity.Ch(com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity, com.tplink.iot.cloud.bean.thing.common.ThingFirmware):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(TapoIoTSettingsBaseActivity this$0, zy.n nVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.th(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(TapoIoTSettingsBaseActivity this$0, zy.n nVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.th(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fh() {
        com.tplink.libbaseui.base.utils.f0.w(this);
        qh().p0(this.mDeviceIdMD5);
    }

    private final void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_base_iot_device_settings_kasa_style);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…vice_settings_kasa_style)");
        wh((ActivityBaseIotDeviceSettingsKasaStyleBinding) contentView);
        ActivityBaseIotDeviceSettingsKasaStyleBinding activityBaseIotDeviceSettingsKasaStyleBindingPh = ph();
        activityBaseIotDeviceSettingsKasaStyleBindingPh.e(qh());
        activityBaseIotDeviceSettingsKasaStyleBindingPh.d(this);
        activityBaseIotDeviceSettingsKasaStyleBindingPh.setLifecycleOwner(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jh() {
        com.tplink.libbaseui.base.utils.f0.w(this);
        qh().B(this.mDeviceIdMD5);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void th(zy.n<?> nVar) {
        com.tplink.libbaseui.base.utils.f0.j();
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
        com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.common_operation_failed));
    }

    private final void vh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice != null) {
            if (baseALIoTDevice.isSupportIoTCloud()) {
                ph().f25810i.setEnabled(true);
                ph().f25810i.setAlpha(1.0f);
            } else {
                ph().f25810i.setEnabled(false);
                ph().f25810i.setAlpha(0.5f);
            }
        }
    }

    private final void yh() {
        if (qh().getIsDeviceUser()) {
            Ah();
        } else {
            zh();
        }
    }

    private final void zh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        ss.d.b(deviceId, supportFragmentManager, new TapoIoTSettingsBaseActivity$showRemoveOwnerDeviceDialog$1(this));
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
        FrameLayout frameLayout = ph().f25805c;
        kotlin.jvm.internal.j.g(frameLayout, "mBinding.flTopTipExt");
        nh(frameLayout);
        FrameLayout frameLayout2 = ph().f25804b;
        kotlin.jvm.internal.j.g(frameLayout2, "mBinding.flFeatureExt");
        mh(frameLayout2);
    }

    @CallSuper
    public void loadData() {
        tq.b.b(qh().getUserManualUrl(), new AnonymousClass1(this));
    }

    public void mh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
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
        if (numValueOf != null && numValueOf.intValue() == R.id.item_avatar_name) {
            gotoActivityByDeviceIdMD5(TapoIoTSettingNameAvatarActivity.class, this.mDeviceIdMD5);
            uo.i.S();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_location) {
            BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
            if (baseALIoTDevice == null || (deviceId = baseALIoTDevice.getDeviceId()) == null) {
                return;
            }
            TapoIoTSettingLocationSelectActivity.mh(this, deviceId);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_device_info) {
            gotoActivityByDeviceIdMD5(TapoIoTDeviceInfoCommonKasaStyleActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_fw_version) {
            sh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_remove) {
            yh();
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

    protected final ActivityBaseIotDeviceSettingsKasaStyleBinding ph() {
        ActivityBaseIotDeviceSettingsKasaStyleBinding activityBaseIotDeviceSettingsKasaStyleBinding = this.mBinding;
        if (activityBaseIotDeviceSettingsKasaStyleBinding != null) {
            return activityBaseIotDeviceSettingsKasaStyleBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    protected final VM qh() {
        return (VM) this.mViewModel.getValue();
    }

    public void sh() {
        gotoActivityByDeviceIdMD5(KasaIoTFirmwareUpdateActivity.class, this.mDeviceIdMD5);
    }

    @CallSuper
    public void subscribeToViewModel() {
        qh().J().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoIoTSettingsBaseActivity.Bh(this.f42503a, (BaseALIoTDevice) obj);
            }
        });
        qh().Q().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoIoTSettingsBaseActivity.Ch(this.f42504a, (ThingFirmware) obj);
            }
        });
        qh().I().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoIoTSettingsBaseActivity.Dh(this.f42505a, (zy.n) obj);
            }
        });
        qh().b0().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoIoTSettingsBaseActivity.Eh(this.f42506a, (zy.n) obj);
            }
        });
        LiveData<Integer> liveDataN = qh().N();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>(this) { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTSettingsBaseActivity.subscribeToViewModel.5
            final /* synthetic */ TapoIoTSettingsBaseActivity<VM> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                this.this$0.ph().f25810i.setRightAnnotationTv(String.valueOf(num));
            }
        };
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoIoTSettingsBaseActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
    }

    protected final void wh(ActivityBaseIotDeviceSettingsKasaStyleBinding activityBaseIotDeviceSettingsKasaStyleBinding) {
        kotlin.jvm.internal.j.h(activityBaseIotDeviceSettingsKasaStyleBinding, "<set-?>");
        this.mBinding = activityBaseIotDeviceSettingsKasaStyleBinding;
    }

    protected final void xh(ViewDataBinding viewDataBinding) {
        if (viewDataBinding != null) {
            viewDataBinding.setVariable(BR.setting, qh());
            viewDataBinding.setVariable(BR.onClickListener, this);
            viewDataBinding.setLifecycleOwner(this);
        }
    }
}
