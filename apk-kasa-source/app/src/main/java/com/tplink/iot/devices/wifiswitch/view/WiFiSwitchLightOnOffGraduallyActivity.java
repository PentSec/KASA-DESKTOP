package com.tplink.iot.devices.wifiswitch.view;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityWifiSwitchLightOnOffGraduallyBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffState;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import uo.v;

/* JADX INFO: compiled from: WiFiSwitchLightOnOffGraduallyActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/view/WiFiSwitchLightOnOffGraduallyActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchLightOnOffGraduallyBinding;", "", "isOff", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lpf0/j;", "Fh", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "params", "Bh", "getLayoutId", "initView", "subscribeToViewModel", "loadData", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "a", "Lpf0/f;", "th", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchLightOnOffGraduallyActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchLightOnOffGraduallyBinding> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<Integer> f41869d = CollectionsKt___CollectionsKt.o0(new eg0.d(1, 30));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f41871b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchLightOnOffGraduallyActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WiFiSwitchSettingsViewModel invoke() {
            WiFiSwitchLightOnOffGraduallyActivity wiFiSwitchLightOnOffGraduallyActivity = this.this$0;
            return (WiFiSwitchSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(wiFiSwitchLightOnOffGraduallyActivity, new IoTViewModelFactory(wiFiSwitchLightOnOffGraduallyActivity, wiFiSwitchLightOnOffGraduallyActivity.getMDeviceIdMD5())).get(WiFiSwitchSettingsViewModel.class));
        }
    });

    /* JADX INFO: compiled from: WiFiSwitchLightOnOffGraduallyActivity.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/devices/wifiswitch/view/WiFiSwitchLightOnOffGraduallyActivity$b", "Lcom/tplink/iot/widget/viewgroup/BottomScrollPickerFragment$b;", "", "value", "Lpf0/j;", "g", "", "k", "d", "e", "", "f", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends BottomScrollPickerFragment.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f41872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WiFiSwitchLightOnOffGraduallyActivity f41873c;

        b(boolean z11, WiFiSwitchLightOnOffGraduallyActivity wiFiSwitchLightOnOffGraduallyActivity) {
            this.f41872b = z11;
            this.f41873c = wiFiSwitchLightOnOffGraduallyActivity;
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.b, com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public boolean a() {
            return true;
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public String d() {
            String string = this.f41873c.getString(R.string.plug_time_unit_sec);
            kotlin.jvm.internal.j.g(string, "getString(R.string.plug_time_unit_sec)");
            return string;
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public int e() {
            return 0;
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public List<Integer> f() {
            return WiFiSwitchLightOnOffGraduallyActivity.f41869d;
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public void g(int i11) {
            if (this.f41872b) {
                this.f41873c.Bh(new OnOffGraduallyInfoResult(null, new OnOffState(Boolean.TRUE, Integer.valueOf(i11), 0, 4, null)));
            } else {
                this.f41873c.Bh(new OnOffGraduallyInfoResult(new OnOffState(Boolean.TRUE, Integer.valueOf(i11), 0, 4, null), null));
            }
        }

        @Override // com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.b, com.tplink.iot.widget.viewgroup.BottomScrollPickerFragment.c
        public String k() {
            String string = this.f41873c.getString(R.string.common_done);
            kotlin.jvm.internal.j.g(string, "getString(R.string.common_done)");
            return string;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bh(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
        v.a(getMDeviceIdMD5(), onOffGraduallyInfoResult);
        ze0.a aVarK1 = th().k1(onOffGraduallyInfoResult);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchLightOnOffGraduallyActivity$setOnOffGraduallyInfo$1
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
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarK1.o(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.p
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchLightOnOffGraduallyActivity.Ch(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.view.q
            @Override // df0.a
            public final void run() {
                WiFiSwitchLightOnOffGraduallyActivity.Dh(this.f41983a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchLightOnOffGraduallyActivity$setOnOffGraduallyInfo$3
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
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.h
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchLightOnOffGraduallyActivity.Eh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(WiFiSwitchLightOnOffGraduallyActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Fh(boolean z11, int i11) {
        BottomScrollPickerFragment bottomScrollPickerFragmentA = BottomScrollPickerFragment.INSTANCE.a(new b(z11, this), Integer.valueOf(i11));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomScrollPickerFragmentA.jd(supportFragmentManager);
    }

    public static final /* synthetic */ ActivityWifiSwitchLightOnOffGraduallyBinding qh(WiFiSwitchLightOnOffGraduallyActivity wiFiSwitchLightOnOffGraduallyActivity) {
        return wiFiSwitchLightOnOffGraduallyActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final WiFiSwitchSettingsViewModel th() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(WiFiSwitchLightOnOffGraduallyActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        OnOffState on_state;
        Boolean enable;
        OnOffState on_state2;
        Integer duration;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            OnOffGraduallyInfoResult value = this$0.th().R0().getValue();
            int iIntValue = (value == null || (on_state2 = value.getOn_state()) == null || (duration = on_state2.getDuration()) == null) ? 3 : duration.intValue();
            OnOffGraduallyInfoResult value2 = this$0.th().R0().getValue();
            this$0.Bh(new OnOffGraduallyInfoResult(new OnOffState(Boolean.valueOf(z11), Integer.valueOf((!((value2 == null || (on_state = value2.getOn_state()) == null || (enable = on_state.getEnable()) == null) ? false : enable.booleanValue()) && z11 && iIntValue == 0) ? 3 : iIntValue), 0, 4, null), null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(WiFiSwitchLightOnOffGraduallyActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        OnOffState off_state;
        Boolean enable;
        OnOffState off_state2;
        Integer duration;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            OnOffGraduallyInfoResult value = this$0.th().R0().getValue();
            int iIntValue = (value == null || (off_state2 = value.getOff_state()) == null || (duration = off_state2.getDuration()) == null) ? 2 : duration.intValue();
            OnOffGraduallyInfoResult value2 = this$0.th().R0().getValue();
            this$0.Bh(new OnOffGraduallyInfoResult(null, new OnOffState(Boolean.valueOf(z11), Integer.valueOf((!((value2 == null || (off_state = value2.getOff_state()) == null || (enable = off_state.getEnable()) == null) ? false : enable.booleanValue()) && z11 && iIntValue == 0) ? 2 : iIntValue), 0, 4, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(WiFiSwitchLightOnOffGraduallyActivity this$0, View view) {
        OnOffState on_state;
        Integer duration;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        OnOffGraduallyInfoResult value = this$0.th().R0().getValue();
        this$0.Fh(false, (value == null || (on_state = value.getOn_state()) == null || (duration = on_state.getDuration()) == null) ? 3 : duration.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(WiFiSwitchLightOnOffGraduallyActivity this$0, View view) {
        OnOffState off_state;
        Integer duration;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        OnOffGraduallyInfoResult value = this$0.th().R0().getValue();
        this$0.Fh(true, (value == null || (off_state = value.getOff_state()) == null || (duration = off_state.getDuration()) == null) ? 2 : duration.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41871b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41871b;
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
        return R.layout.activity_wifi_switch_light_on_off_gradually;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.light_on_off_gradually);
        ActivityWifiSwitchLightOnOffGraduallyBinding mBinding = getMBinding();
        mBinding.f30698f.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devices.wifiswitch.view.g
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                WiFiSwitchLightOnOffGraduallyActivity.uh(this.f41974a, compoundButton, z11, z12);
            }
        });
        mBinding.f30697e.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devices.wifiswitch.view.i
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                WiFiSwitchLightOnOffGraduallyActivity.vh(this.f41976a, compoundButton, z11, z12);
            }
        });
        mBinding.f30695c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchLightOnOffGraduallyActivity.wh(this.f41977a, view);
            }
        });
        mBinding.f30693a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.wifiswitch.view.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiSwitchLightOnOffGraduallyActivity.xh(this.f41978a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ze0.a aVarQ0 = th().Q0();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchLightOnOffGraduallyActivity.loadData.1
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
                com.tplink.iot.Utils.extension.l.x(WiFiSwitchLightOnOffGraduallyActivity.this, null, 1, null);
            }
        };
        ze0.a aVarL = aVarQ0.o(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.m
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchLightOnOffGraduallyActivity.yh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.wifiswitch.view.n
            @Override // df0.a
            public final void run() {
                WiFiSwitchLightOnOffGraduallyActivity.zh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchLightOnOffGraduallyActivity.loadData.3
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
                com.tplink.iot.Utils.extension.l.l(WiFiSwitchLightOnOffGraduallyActivity.this, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.wifiswitch.view.o
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchLightOnOffGraduallyActivity.Ah(lVar2, obj);
            }
        }).C();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<OnOffGraduallyInfoResult> liveDataR0 = th().R0();
        final yf0.l<OnOffGraduallyInfoResult, pf0.j> lVar = new yf0.l<OnOffGraduallyInfoResult, pf0.j>() { // from class: com.tplink.iot.devices.wifiswitch.view.WiFiSwitchLightOnOffGraduallyActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                invoke2(onOffGraduallyInfoResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                OnOffState off_state;
                Integer duration;
                OnOffState off_state2;
                OnOffState on_state;
                Integer duration2;
                OnOffState on_state2;
                if ((onOffGraduallyInfoResult == null || (on_state2 = onOffGraduallyInfoResult.getOn_state()) == null) ? false : kotlin.jvm.internal.j.c(on_state2.getEnable(), Boolean.TRUE)) {
                    ActivityWifiSwitchLightOnOffGraduallyBinding activityWifiSwitchLightOnOffGraduallyBindingQh = WiFiSwitchLightOnOffGraduallyActivity.qh(WiFiSwitchLightOnOffGraduallyActivity.this);
                    WiFiSwitchLightOnOffGraduallyActivity wiFiSwitchLightOnOffGraduallyActivity = WiFiSwitchLightOnOffGraduallyActivity.this;
                    activityWifiSwitchLightOnOffGraduallyBindingQh.f30698f.setChecked(true);
                    activityWifiSwitchLightOnOffGraduallyBindingQh.f30695c.setVisibility(0);
                    int iIntValue = (onOffGraduallyInfoResult == null || (on_state = onOffGraduallyInfoResult.getOn_state()) == null || (duration2 = on_state.getDuration()) == null) ? 1 : duration2.intValue();
                    TextView textView = activityWifiSwitchLightOnOffGraduallyBindingQh.f30700i;
                    kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                    String string = wiFiSwitchLightOnOffGraduallyActivity.getString(R.string.int_x_seconds);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.int_x_seconds)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                    kotlin.jvm.internal.j.g(str, "format(format, *args)");
                    textView.setText(str);
                } else {
                    ActivityWifiSwitchLightOnOffGraduallyBinding activityWifiSwitchLightOnOffGraduallyBindingQh2 = WiFiSwitchLightOnOffGraduallyActivity.qh(WiFiSwitchLightOnOffGraduallyActivity.this);
                    activityWifiSwitchLightOnOffGraduallyBindingQh2.f30698f.setChecked(false);
                    activityWifiSwitchLightOnOffGraduallyBindingQh2.f30695c.setVisibility(8);
                }
                if (!((onOffGraduallyInfoResult == null || (off_state2 = onOffGraduallyInfoResult.getOff_state()) == null) ? false : kotlin.jvm.internal.j.c(off_state2.getEnable(), Boolean.TRUE))) {
                    ActivityWifiSwitchLightOnOffGraduallyBinding activityWifiSwitchLightOnOffGraduallyBindingQh3 = WiFiSwitchLightOnOffGraduallyActivity.qh(WiFiSwitchLightOnOffGraduallyActivity.this);
                    activityWifiSwitchLightOnOffGraduallyBindingQh3.f30697e.setChecked(false);
                    activityWifiSwitchLightOnOffGraduallyBindingQh3.f30693a.setVisibility(8);
                    return;
                }
                ActivityWifiSwitchLightOnOffGraduallyBinding activityWifiSwitchLightOnOffGraduallyBindingQh4 = WiFiSwitchLightOnOffGraduallyActivity.qh(WiFiSwitchLightOnOffGraduallyActivity.this);
                WiFiSwitchLightOnOffGraduallyActivity wiFiSwitchLightOnOffGraduallyActivity2 = WiFiSwitchLightOnOffGraduallyActivity.this;
                activityWifiSwitchLightOnOffGraduallyBindingQh4.f30697e.setChecked(true);
                activityWifiSwitchLightOnOffGraduallyBindingQh4.f30693a.setVisibility(0);
                int iIntValue2 = (onOffGraduallyInfoResult == null || (off_state = onOffGraduallyInfoResult.getOff_state()) == null || (duration = off_state.getDuration()) == null) ? 1 : duration.intValue();
                TextView textView2 = activityWifiSwitchLightOnOffGraduallyBindingQh4.f30699g;
                kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
                String string2 = wiFiSwitchLightOnOffGraduallyActivity2.getString(R.string.int_x_seconds);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.int_x_seconds)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2)}, 1));
                kotlin.jvm.internal.j.g(str2, "format(format, *args)");
                textView2.setText(str2);
            }
        };
        liveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.devices.wifiswitch.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchLightOnOffGraduallyActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
    }
}
