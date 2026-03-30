package com.tplink.iot.view.iotplug.energymonitor.bill;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillAllSetDoneFragment;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillTypeKasaStyleFragment;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.SyncFromPlugsKasaStyleFragment;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.o;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BillSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0006\u0010\u0011\u001a\u00020\u0003R\"\u0010\u0018\u001a\u00020\u00058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R$\u0010-\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00109\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u00102\"\u0004\b8\u00104¨\u0006<"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/view/ipcamera/onboardingv2/h2;", "Lpf0/j;", "nh", "", "tag", "Landroidx/fragment/app/Fragment;", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "bundle", "Od", "f8", "Le", "onBackPressed", "Bh", "a", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "setMDeviceIdMD5", "(Ljava/lang/String;)V", "mDeviceIdMD5", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingViewModel;", "b", "Lpf0/f;", "rh", "()Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingViewModel;", "mViewModel", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "c", "Ljava/util/List;", "oh", "()Ljava/util/List;", "configuredPlugList", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "getCachedPriceConfig", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "zh", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;)V", "cachedPriceConfig", "", "e", "Z", "getHasShownConfiguredFragment", "()Z", "setHasShownConfiguredFragment", "(Z)V", "hasShownConfiguredFragment", "f", "qh", "Ah", "hasShownInitFragment", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillSettingActivity extends BaseActivity implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public String mDeviceIdMD5;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ElectricityPriceConfig cachedPriceConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean hasShownConfiguredFragment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean hasShownInitFragment;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f51332g = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<BillSettingViewModel>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BillSettingViewModel invoke() {
            BillSettingActivity billSettingActivity = this.this$0;
            BillSettingActivity billSettingActivity2 = this.this$0;
            return (BillSettingViewModel) new ViewModelProvider(billSettingActivity, new IoTViewModelFactory(billSettingActivity2, billSettingActivity2.getMDeviceIdMD5())).get(BillSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> configuredPlugList = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(BillSettingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nh() {
        if ((!this.configuredPlugList.isEmpty()) && com.tplink.iot.Utils.iot.y.t(this.cachedPriceConfig) && !this.hasShownConfiguredFragment) {
            this.hasShownConfiguredFragment = true;
            if (com.tplink.libbaseui.base.core.m.i()) {
                SyncFromPlugsKasaStyleFragment syncFromPlugsKasaStyleFragment = new SyncFromPlugsKasaStyleFragment(getMDeviceIdMD5());
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
                syncFromPlugsKasaStyleFragment.showSingle(supportFragmentManager);
                return;
            }
            SyncFromPlugsFragment syncFromPlugsFragment = new SyncFromPlugsFragment(getMDeviceIdMD5());
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager2, "supportFragmentManager");
            syncFromPlugsFragment.showSingle(supportFragmentManager2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Fragment ph(String tag) {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(tag);
        if (fragmentFindFragmentByTag != null) {
            return fragmentFindFragmentByTag;
        }
        if (!com.tplink.libbaseui.base.core.m.i()) {
            int iHashCode = tag.hashCode();
            if (iHashCode != -1343252947) {
                if (iHashCode != -764222095) {
                    if (iHashCode == -136711783 && tag.equals("BillSettingFragment")) {
                        return new BillSettingFragment();
                    }
                } else if (tag.equals("BillTypeFragment")) {
                    return new BillTypeFragment();
                }
            } else if (tag.equals("BillCustomizePeriodFragment")) {
                return new BillCustomizePeriodFragment();
            }
            return new Fragment();
        }
        switch (tag.hashCode()) {
            case -2095209440:
                if (tag.equals("BillCustomizePeriodKasaStyleFragment")) {
                    return new BillCustomizePeriodKasaStyleFragment();
                }
                break;
            case -1398447564:
                if (tag.equals("BillSettingKasaStyleFragment")) {
                    return new BillSettingKasaStyleFragment();
                }
                break;
            case 291848540:
                if (tag.equals("BillTypeKasaStyleFragment")) {
                    return new BillTypeKasaStyleFragment();
                }
                break;
            case 1946433050:
                if (tag.equals("BillAllSetDoneFragment")) {
                    return new BillAllSetDoneFragment();
                }
                break;
        }
        return new Fragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(BillSettingActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Od("BillSettingKasaStyleFragment", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(BillSettingActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Od("BillSettingFragment", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void Ah(boolean z11) {
        this.hasShownInitFragment = z11;
    }

    public final void Bh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).j(getString(R.string.smart_action_quit_edit)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_leave, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.q
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                BillSettingActivity.Ch(this.f51399a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "Builder(this)\n          …se)\n            .create()");
        tPMaterialDialogV2Create.show();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String tag, Bundle bundle) {
        kotlin.jvm.internal.j.h(tag, "tag");
        Fragment fragmentPh = ph(tag);
        if (bundle != null) {
            fragmentPh.setArguments(bundle);
        }
        Bundle arguments = fragmentPh.getArguments();
        if (arguments != null) {
            arguments.putString("device_id_md5", getMDeviceIdMD5());
        }
        if (getSupportFragmentManager().isDestroyed()) {
            return;
        }
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).replace(R.id.fl_container, fragmentPh, tag).addToBackStack(null).commit();
    }

    public final String getMDeviceIdMD5() {
        String str = this.mDeviceIdMD5;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.j.y("mDeviceIdMD5");
        return null;
    }

    public final List<BaseALIoTDevice> oh() {
        return this.configuredPlugList;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (o.a.b(this)) {
            return;
        }
        if (rh().W()) {
            Bh();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setSoftInputMode(32);
        setContentView(R.layout.activity_bill_setting);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        setMDeviceIdMD5(stringExtra);
        if (com.tplink.libbaseui.base.core.m.i()) {
            new Handler(getMainLooper()).post(new Runnable() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.j
                @Override // java.lang.Runnable
                public final void run() {
                    BillSettingActivity.sh(this.f51386a);
                }
            });
        } else {
            new Handler(getMainLooper()).post(new Runnable() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.k
                @Override // java.lang.Runnable
                public final void run() {
                    BillSettingActivity.th(this.f51388a);
                }
            });
        }
        ze0.q<ElectricityPriceConfig> qVarO0 = rh().N().o0(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity.onCreate.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(BillSettingActivity.this, null, 1, null);
            }
        };
        ze0.q<ElectricityPriceConfig> qVarB = qVarO0.H(new df0.g() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.l
            @Override // df0.g
            public final void accept(Object obj) {
                BillSettingActivity.uh(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.m
            @Override // df0.a
            public final void run() {
                BillSettingActivity.vh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity.onCreate.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                final BillSettingActivity billSettingActivity = BillSettingActivity.this;
                com.tplink.iot.Utils.extension.l.k(billSettingActivity, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity.onCreate.5.1
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        billSettingActivity.finish();
                    }
                });
            }
        };
        qVarB.E(new df0.g() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.n
            @Override // df0.g
            public final void accept(Object obj) {
                BillSettingActivity.wh(lVar2, obj);
            }
        }).L0();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataQ = rh().Q();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar3 = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity.onCreate.6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                BillSettingActivity.this.oh().clear();
                if (list != null) {
                    BillSettingActivity.this.oh().addAll(list);
                }
                BillSettingActivity.this.nh();
            }
        };
        mediatorLiveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingActivity.xh(lVar3, obj);
            }
        });
        MediatorLiveData<ElectricityPriceConfig> mediatorLiveDataT = rh().T();
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar4 = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity.onCreate.7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ElectricityPriceConfig electricityPriceConfig) {
                invoke2(electricityPriceConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ElectricityPriceConfig electricityPriceConfig) {
                BillSettingActivity.this.zh(electricityPriceConfig);
                if (BillSettingActivity.this.rh().a0(electricityPriceConfig) && !BillSettingActivity.this.getHasShownInitFragment()) {
                    BillSettingActivity.this.Ah(true);
                    BillSettingActivity.this.Od("BillTypeKasaStyleFragment", null);
                }
                BillSettingActivity.this.nh();
            }
        };
        mediatorLiveDataT.observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingActivity.yh(lVar4, obj);
            }
        });
    }

    /* JADX INFO: renamed from: qh, reason: from getter */
    public final boolean getHasShownInitFragment() {
        return this.hasShownInitFragment;
    }

    public final BillSettingViewModel rh() {
        return (BillSettingViewModel) this.mViewModel.getValue();
    }

    public final void setMDeviceIdMD5(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.mDeviceIdMD5 = str;
    }

    public final void zh(ElectricityPriceConfig electricityPriceConfig) {
        this.cachedPriceConfig = electricityPriceConfig;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
    }
}
