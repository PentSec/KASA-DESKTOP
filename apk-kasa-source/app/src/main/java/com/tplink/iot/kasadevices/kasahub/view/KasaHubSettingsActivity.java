package com.tplink.iot.kasadevices.kasahub.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.ActivityKasaHubSettingsBinding;
import com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity;
import com.tplink.iot.devicefeature.matter.utils.MatterUiUtilsKt;
import com.tplink.iot.devicefeature.matter.view.MatterSetupCodeActivity;
import com.tplink.iot.devices.iothub.viewmodel.HubSettingsViewModel;
import com.tplink.iot.kasadevices.common.feature.KasaLedStatusFeature;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubSettingsActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTDeviceInfoCommonActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTSettingAvatarActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTSettingLocationSelectActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTSettingNameActivity;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: KasaHubSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\u0016\u0010\u000e\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\u0012\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0014R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R$\u0010,\u001a\u0004\u0018\u00010%8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00104\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u00106\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u0010/R\u0016\u00108\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u0010/¨\u0006;"}, d2 = {"Lcom/tplink/iot/kasadevices/kasahub/view/KasaHubSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/base/DataBindingBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaHubSettingsBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "subscribeToViewModel", "loadData", "xh", "zh", "yh", "lh", "Hh", "Lzy/n;", "dataWrapper", "vh", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "setupDataBinding", "initView", "Landroid/view/View;", "v", "onClick", "onResume", "", "c", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devices/iothub/viewmodel/HubSettingsViewModel;", "d", "Lpf0/f;", "uh", "()Lcom/tplink/iot/devices/iothub/viewmodel/HubSettingsViewModel;", "mViewModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "e", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getMBaseALIoTDevice", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "wh", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "mBaseALIoTDevice", "Lgh/a;", "f", "Lgh/a;", "mItemNameControlView", "g", "mItemLocationControlView", "i", "mItemUserManualControlView", "k", "mItemUserDeviceInfoControlView", "o", "mItemBindToMatterControlView", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaHubSettingsActivity extends DataBindingBaseActivity<ActivityKasaHubSettingsBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private gh.a mItemNameControlView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private gh.a mItemLocationControlView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private gh.a mItemUserManualControlView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private gh.a mItemUserDeviceInfoControlView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private gh.a mItemBindToMatterControlView;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f42547p = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<HubSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubSettingsActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final HubSettingsViewModel invoke() {
            KasaHubSettingsActivity kasaHubSettingsActivity = this.this$0;
            return (HubSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaHubSettingsActivity, new IoTViewModelFactory(kasaHubSettingsActivity, kasaHubSettingsActivity.mDeviceIdMD5)).get(HubSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasahub.view.KasaHubSettingsActivity$loadData$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaHubSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.a<pf0.j> {
        AnonymousClass1() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(KasaHubSettingsActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            View view = KasaHubSettingsActivity.nh(this$0).f27320s;
            kotlin.jvm.internal.j.g(view, "mBinding.itemUserManual");
            view.setVisibility(0);
            View view2 = KasaHubSettingsActivity.nh(this$0).f27309c;
            kotlin.jvm.internal.j.g(view2, "mBinding.dividerUserManual");
            view2.setVisibility(0);
        }

        @Override // yf0.a
        public /* bridge */ /* synthetic */ pf0.j invoke() {
            invoke2();
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final KasaHubSettingsActivity kasaHubSettingsActivity = KasaHubSettingsActivity.this;
            kasaHubSettingsActivity.runOnUiThread(new Runnable() { // from class: com.tplink.iot.kasadevices.kasahub.view.h0
                @Override // java.lang.Runnable
                public final void run() {
                    KasaHubSettingsActivity.AnonymousClass1.b(kasaHubSettingsActivity);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasahub.view.KasaHubSettingsActivity$subscribeToViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: KasaHubSettingsActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements yf0.l<zy.n<?>, pf0.j> {
        AnonymousClass4(Object obj) {
            super(1, obj, KasaHubSettingsActivity.class, "handleRemoveDeviceResult", "handleRemoveDeviceResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<?> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<?> nVar) {
            ((KasaHubSettingsActivity) this.receiver).vh(nVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasahub.view.KasaHubSettingsActivity$subscribeToViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: KasaHubSettingsActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements yf0.l<zy.n<?>, pf0.j> {
        AnonymousClass5(Object obj) {
            super(1, obj, KasaHubSettingsActivity.class, "handleRemoveDeviceResult", "handleRemoveDeviceResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<?> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<?> nVar) {
            ((KasaHubSettingsActivity) this.receiver).vh(nVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(KasaHubSettingsActivity this$0, ThingFirmware thingFirmware) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ItemSettingLayout itemSettingLayout = this$0.getMBinding().f27314i;
        boolean z11 = false;
        if (thingFirmware != null && thingFirmware.isNeedToUpgrade()) {
            z11 = true;
        }
        itemSettingLayout.setNotificationVisible(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Hh() {
        com.tplink.libbaseui.base.utils.f0.w(this);
        uh().p0(this.mDeviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lh() {
        com.tplink.libbaseui.base.utils.f0.w(this);
        uh().B(this.mDeviceIdMD5);
    }

    private final void loadData() {
        uh().P();
        uh().x0();
        uh().B0();
        tq.b.b(uh().getUserManualUrl(), new AnonymousClass1());
    }

    public static final /* synthetic */ ActivityKasaHubSettingsBinding nh(KasaHubSettingsActivity kasaHubSettingsActivity) {
        return kasaHubSettingsActivity.getMBinding();
    }

    private final void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataJ = uh().J();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubSettingsActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                KasaHubSettingsActivity.this.wh(baseALIoTDevice);
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubSettingsActivity.Dh(lVar, obj);
            }
        });
        LiveData<String> liveDataZ = uh().Z();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubSettingsActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                gh.a aVar = KasaHubSettingsActivity.this.mItemNameControlView;
                if (aVar == null) {
                    kotlin.jvm.internal.j.y("mItemNameControlView");
                    aVar = null;
                }
                yr.b.d(aVar, str);
            }
        };
        liveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubSettingsActivity.Eh(lVar2, obj);
            }
        });
        LiveData<String> liveDataA0 = uh().a0();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubSettingsActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                gh.a aVar = KasaHubSettingsActivity.this.mItemLocationControlView;
                if (aVar == null) {
                    kotlin.jvm.internal.j.y("mItemLocationControlView");
                    aVar = null;
                }
                yr.b.d(aVar, str);
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubSettingsActivity.Fh(lVar3, obj);
            }
        });
        LiveData<zy.n<CloudResult<Void>>> liveDataI = uh().I();
        final AnonymousClass4 anonymousClass4 = new AnonymousClass4(this);
        liveDataI.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubSettingsActivity.Gh(anonymousClass4, obj);
            }
        });
        LiveData<zy.n<pf0.j>> liveDataB0 = uh().b0();
        final AnonymousClass5 anonymousClass5 = new AnonymousClass5(this);
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubSettingsActivity.Ah(anonymousClass5, obj);
            }
        });
        LiveData<String> liveDataW0 = uh().w0();
        final yf0.l<String, pf0.j> lVar4 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.KasaHubSettingsActivity.subscribeToViewModel.6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                gh.a aVar = KasaHubSettingsActivity.this.mItemBindToMatterControlView;
                if (aVar == null) {
                    kotlin.jvm.internal.j.y("mItemBindToMatterControlView");
                    aVar = null;
                }
                yr.b.e(aVar, str);
            }
        };
        liveDataW0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubSettingsActivity.Bh(lVar4, obj);
            }
        });
        uh().Q().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubSettingsActivity.Ch(this.f42596a, (ThingFirmware) obj);
            }
        });
    }

    private final HubSettingsViewModel uh() {
        return (HubSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh(zy.n<?> nVar) {
        com.tplink.libbaseui.base.utils.f0.j();
        boolean z11 = false;
        if (nVar != null && nVar.b() == 0) {
            z11 = true;
        }
        if (z11) {
            gotoMainActivity();
        } else {
            com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
        }
    }

    private final void xh() {
        if (uh().getIsDeviceUser()) {
            zh();
        } else {
            yh();
        }
    }

    private final void yh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        ss.d.b(deviceId, supportFragmentManager, new KasaHubSettingsActivity$showRemoveOwnerDeviceDialog$1(this));
    }

    private final void zh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        String deviceId = baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        ss.d.b(deviceId, supportFragmentManager, new KasaHubSettingsActivity$showRemoveUserDeviceDialog$1(this));
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_hub_settings;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity
    public void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity
    public void initView() {
        StatusBarUtils.m(this, R.color.white);
        KasaLedStatusFeature.Companion companion = KasaLedStatusFeature.INSTANCE;
        String str = this.mDeviceIdMD5;
        View view = getMBinding().f27316o;
        kotlin.jvm.internal.j.g(view, "mBinding.itemLed");
        companion.a(this, str, view);
    }

    @Override // android.view.View.OnClickListener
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
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_firmware) {
            gotoActivityByDeviceIdMD5(KasaIoTFirmwareUpdateActivity.class, this.mDeviceIdMD5);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_remove) {
            xh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_user_manual) {
            AboutWebActivity.lh(this, uh().getUserManualUrl());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.icon_more) {
            com.tplink.iot.kasadevices.kasatrv.widget.c cVar = new com.tplink.iot.kasadevices.kasatrv.widget.c(this);
            cVar.a(getString(R.string.hub_load_high_level_tip));
            cVar.showAsDropDown(getMBinding().f27325z, 0, 0);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_bind_to_matter) {
            MatterSetupCodeActivity.INSTANCE.a(this, this.mDeviceIdMD5, MatterSetupCodeActivity.PageType.BIND_TO_MATTER);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        subscribeToViewModel();
        loadData();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        uh().m0();
        uh().O();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseActivity
    public void setupDataBinding() {
        ActivityKasaHubSettingsBinding mBinding = getMBinding();
        mBinding.e(uh());
        mBinding.d(this);
        View view = getMBinding().f27319r;
        kotlin.jvm.internal.j.g(view, "mBinding.itemName");
        gh.a aVarA = yr.b.a(view);
        yr.b.b(aVarA, R.string.setting_device_name);
        this.mItemNameControlView = aVarA;
        View view2 = getMBinding().f27317p;
        kotlin.jvm.internal.j.g(view2, "mBinding.itemLocation");
        gh.a aVarA2 = yr.b.a(view2);
        yr.b.b(aVarA2, R.string.setting_location);
        this.mItemLocationControlView = aVarA2;
        View view3 = getMBinding().f27320s;
        kotlin.jvm.internal.j.g(view3, "mBinding.itemUserManual");
        gh.a aVarA3 = yr.b.a(view3);
        yr.b.b(aVarA3, R.string.common_user_manual);
        this.mItemUserManualControlView = aVarA3;
        View view4 = getMBinding().f27313g;
        kotlin.jvm.internal.j.g(view4, "mBinding.itemDeviceInfo");
        gh.a aVarA4 = yr.b.a(view4);
        yr.b.b(aVarA4, R.string.device_info);
        this.mItemUserDeviceInfoControlView = aVarA4;
        View view5 = getMBinding().f27312f;
        kotlin.jvm.internal.j.g(view5, "mBinding.itemBindToMatter");
        gh.a aVarA5 = yr.b.a(view5);
        yr.b.c(aVarA5, MatterUiUtilsKt.h(this));
        this.mItemBindToMatterControlView = aVarA5;
    }

    protected final void wh(BaseALIoTDevice baseALIoTDevice) {
        this.mBaseALIoTDevice = baseALIoTDevice;
    }
}
