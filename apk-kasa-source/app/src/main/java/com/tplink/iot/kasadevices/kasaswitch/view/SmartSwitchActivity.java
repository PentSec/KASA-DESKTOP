package com.tplink.iot.kasadevices.kasaswitch.view;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.databinding.ActivitySmartSwitchBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.kasadevices.kasaswitch.viewmodel.SmartLightingModeViewModel;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartSwitchActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b(\u0010)J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\u0012\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$¨\u0006*"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SmartSwitchActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySmartSwitchBinding;", "Landroid/view/View$OnClickListener;", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartActionList", "", "th", "Lpf0/j;", "wh", "", "getLayoutId", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "a", "Lpf0/f;", "rh", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/kasadevices/kasaswitch/viewmodel/SmartLightingModeViewModel;", "b", "qh", "()Lcom/tplink/iot/kasadevices/kasaswitch/viewmodel/SmartLightingModeViewModel;", "mSmartLightingModeViewModel", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "c", "sh", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "smartRepository", "Lcom/tplink/libtpcontrols/materialnormalcompat/swicth/TPSwitchCompat$a;", "d", "Lcom/tplink/libtpcontrols/materialnormalcompat/swicth/TPSwitchCompat$a;", "onSmartSwitchButtonChecked", "e", "onSmartRelayButtonChecked", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartSwitchActivity extends IoTMVVMBaseActivity<ActivitySmartSwitchBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f42913f = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartSwitchActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WiFiSwitchSettingsViewModel invoke() {
            SmartSwitchActivity smartSwitchActivity = this.this$0;
            return (WiFiSwitchSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(smartSwitchActivity, new IoTViewModelFactory(smartSwitchActivity, smartSwitchActivity.getMDeviceIdMD5())).get(WiFiSwitchSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSmartLightingModeViewModel = kotlin.b.b(new yf0.a<SmartLightingModeViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartSwitchActivity$mSmartLightingModeViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartLightingModeViewModel invoke() {
            return (SmartLightingModeViewModel) new ViewModelProvider(this.this$0).get(SmartLightingModeViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f smartRepository = kotlin.b.b(new yf0.a<SmartRepository>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartSwitchActivity$smartRepository$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SmartRepository invoke() {
            zp.a aVarG = u10.a.g();
            kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
            return (SmartRepository) s7.b.a(aVarG, SmartRepository.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TPSwitchCompat.a onSmartSwitchButtonChecked = new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.s
        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            SmartSwitchActivity.vh(this.f43082a, compoundButton, z11, z12);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TPSwitchCompat.a onSmartRelayButtonChecked = new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.t
        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            SmartSwitchActivity.uh(this.f43085a, compoundButton, z11, z12);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivitySmartSwitchBinding lh(SmartSwitchActivity smartSwitchActivity) {
        return smartSwitchActivity.getMBinding();
    }

    private final SmartLightingModeViewModel qh() {
        return (SmartLightingModeViewModel) this.mSmartLightingModeViewModel.getValue();
    }

    private final WiFiSwitchSettingsViewModel rh() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    private final SmartRepository sh() {
        Object value = this.smartRepository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-smartRepository>(...)");
        return (SmartRepository) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean th(List<? extends SmartInfo> smartActionList) {
        ThingEventParams event;
        for (SmartInfo smartInfo : smartActionList) {
            if (smartInfo.getTriggerSetting().getThings() != null) {
                Iterator<SmartThingTrigger> it = smartInfo.getTriggerSetting().getThings().iterator();
                while (it.hasNext()) {
                    SmartThingTrigger next = it.next();
                    String name = null;
                    String thingName = next != null ? next.getThingName() : null;
                    IoTWiFiSwitchDevice value = rh().H0().getValue();
                    if (kotlin.jvm.internal.j.c(thingName, value != null ? value.getDeviceId() : null)) {
                        if (next != null && (event = next.getEvent()) != null) {
                            name = event.getName();
                        }
                        if (kotlin.jvm.internal.j.c("smartSingleClick", name)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(SmartSwitchActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            if (z11) {
                this$0.wh();
            } else {
                com.tplink.libbaseui.base.utils.f0.w(this$0);
                this$0.rh().g1(z11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(SmartSwitchActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            com.tplink.libbaseui.base.utils.f0.w(this$0);
            this$0.rh().m1(z11);
        }
    }

    private final void wh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).t(getString(R.string.smart_lighting_mode_turn_on_switch_confirm_message)).o(R.string.turn_on, R.color.muted_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.x
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                SmartSwitchActivity.xh(this.f43097a, view);
            }
        }).m(R.string.common_cancel, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.y
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                SmartSwitchActivity.yh(this.f43107a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "builder\n                …                .create()");
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(SmartSwitchActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.w(this$0);
        this$0.rh().g1(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(SmartSwitchActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f29807g.setOnSwitchCheckedChangeListener(null);
        this$0.getMBinding().f29807g.setChecked(false);
        this$0.getMBinding().f29807g.setOnSwitchCheckedChangeListener(this$0.onSmartRelayButtonChecked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42913f.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42913f;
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
        return R.layout.activity_smart_switch;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.smart_lighting_mode);
        getMBinding().f29806f.setOnSwitchCheckedChangeListener(this.onSmartSwitchButtonChecked);
        getMBinding().f29807g.setOnSwitchCheckedChangeListener(this.onSmartRelayButtonChecked);
        getMBinding().f29808i.setOnClickListener(this);
        getMBinding().f29802b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_add_smart) {
            startActivity(SmartActionDetailActivity.INSTANCE.f(this, 2, qh().q(TPIoTClientManager.W0(getMDeviceIdMD5())), false));
        } else if (numValueOf != null && numValueOf.intValue() == R.id.ll_configured_smart) {
            gotoActivityByDeviceIdMD5(DeviceTriggerSmartActionListActivity.class, getMDeviceIdMD5());
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<IoTWiFiSwitchDevice> liveDataH0 = rh().H0();
        final yf0.l<IoTWiFiSwitchDevice, pf0.j> lVar = new yf0.l<IoTWiFiSwitchDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartSwitchActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
                invoke2(ioTWiFiSwitchDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
                com.tplink.libbaseui.base.utils.f0.j();
                if (ioTWiFiSwitchDevice == null) {
                    return;
                }
                SmartSwitchActivity.lh(SmartSwitchActivity.this).f29806f.setOnSwitchCheckedChangeListener(null);
                SmartSwitchActivity.lh(SmartSwitchActivity.this).f29807g.setOnSwitchCheckedChangeListener(null);
                SmartSwitchActivity.lh(SmartSwitchActivity.this).f29806f.setChecked(ioTWiFiSwitchDevice.getSmartSwitchState());
                SmartSwitchActivity.lh(SmartSwitchActivity.this).f29807g.setChecked(ioTWiFiSwitchDevice.isDeviceOn());
                SmartSwitchActivity.lh(SmartSwitchActivity.this).f29806f.setOnSwitchCheckedChangeListener(SmartSwitchActivity.this.onSmartSwitchButtonChecked);
                SmartSwitchActivity.lh(SmartSwitchActivity.this).f29807g.setOnSwitchCheckedChangeListener(SmartSwitchActivity.this.onSmartRelayButtonChecked);
                LinearLayout linearLayout = SmartSwitchActivity.lh(SmartSwitchActivity.this).f29804d;
                kotlin.jvm.internal.j.g(linearLayout, "mBinding.llSwitchButton");
                linearLayout.setVisibility(SmartSwitchActivity.lh(SmartSwitchActivity.this).f29806f.isChecked() ? 0 : 8);
                LinearLayout linearLayout2 = SmartSwitchActivity.lh(SmartSwitchActivity.this).f29803c;
                kotlin.jvm.internal.j.g(linearLayout2, "mBinding.llSmart");
                linearLayout2.setVisibility(SmartSwitchActivity.lh(SmartSwitchActivity.this).f29806f.isChecked() ? 0 : 8);
            }
        };
        liveDataH0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartSwitchActivity.zh(lVar, obj);
            }
        });
        MediatorLiveData<List<SmartInfo>> mediatorLiveDataR = qh().r();
        final yf0.l<List<? extends SmartInfo>, pf0.j> lVar2 = new yf0.l<List<? extends SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartSwitchActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends SmartInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends SmartInfo> smartInfos) {
                SmartSwitchActivity smartSwitchActivity = SmartSwitchActivity.this;
                kotlin.jvm.internal.j.g(smartInfos, "smartInfos");
                boolean zTh = smartSwitchActivity.th(smartInfos);
                TextViewPlus textViewPlus = SmartSwitchActivity.lh(SmartSwitchActivity.this).f29808i;
                kotlin.jvm.internal.j.g(textViewPlus, "mBinding.tvAddSmart");
                textViewPlus.setVisibility(zTh ^ true ? 0 : 8);
                LinearLayout linearLayout = SmartSwitchActivity.lh(SmartSwitchActivity.this).f29802b;
                kotlin.jvm.internal.j.g(linearLayout, "mBinding.llConfiguredSmart");
                linearLayout.setVisibility(zTh ? 0 : 8);
            }
        };
        mediatorLiveDataR.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartSwitchActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        MutableLiveData<List<SmartInfo>> mutableLiveDataL0 = sh().l0();
        final yf0.l<List<SmartInfo>, pf0.j> lVar3 = new yf0.l<List<SmartInfo>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartSwitchActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<SmartInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SmartInfo> list) {
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (SmartInfo smartInfo : list) {
                        if (smartInfo.getTriggerSetting() != null && !smartInfo.getTriggerSetting().isManual() && smartInfo.getTriggerSetting().getThings() != null) {
                            Iterator<SmartThingTrigger> it = smartInfo.getTriggerSetting().getThings().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    SmartThingTrigger next = it.next();
                                    if (next.getThingName() != null && kotlin.jvm.internal.j.c(ac0.a.h(next.getThingName()), SmartSwitchActivity.this.getMDeviceIdMD5())) {
                                        arrayList.add(smartInfo);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        };
        mutableLiveDataL0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartSwitchActivity.Ah(lVar3, obj);
            }
        });
    }
}
