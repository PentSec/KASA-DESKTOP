package com.tplink.iot.kasadevices.kasaswitch.view;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityWifiSwitchLightSetDurationBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffState;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: WiFiSwitchLightDurationSetActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\""}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/WiFiSwitchLightDurationSetActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchLightSetDurationBinding;", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "result", "", "isOn", "Lpf0/j;", "zh", "params", "vh", "", "getLayoutId", "initView", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onBackPressed", "subscribeToViewModel", "loadData", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "a", "Lpf0/f;", "qh", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "b", "I", "fadeOnMaxDuration", "c", "fadeOffMaxDuration", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchLightDurationSetActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchLightSetDurationBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f42999f = "request_code";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List<Integer> f43000g = CollectionsKt___CollectionsKt.o0(new eg0.d(1, 30));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f43004d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightDurationSetActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WiFiSwitchSettingsViewModel invoke() {
            WiFiSwitchLightDurationSetActivity wiFiSwitchLightDurationSetActivity = this.this$0;
            return (WiFiSwitchSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(wiFiSwitchLightDurationSetActivity, new IoTViewModelFactory(wiFiSwitchLightDurationSetActivity, wiFiSwitchLightDurationSetActivity.getMDeviceIdMD5())).get(WiFiSwitchSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int fadeOnMaxDuration = 30;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int fadeOffMaxDuration = 30;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightDurationSetActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WiFiSwitchLightDurationSetActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/WiFiSwitchLightDurationSetActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceId", "", "requestCode", "Lpf0/j;", "b", "REQUEST_CODE", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "DEFAULT_FADE_OFF_TIME", "I", "DEFAULT_FADE_ON_TIME", "", "durationRange", "Ljava/util/List;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return WiFiSwitchLightDurationSetActivity.f42999f;
        }

        public final void b(Activity context, String deviceId, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceId, "deviceId");
            Intent intent = new Intent(context, (Class<?>) WiFiSwitchLightDurationSetActivity.class);
            intent.putExtra("device_id_md5", deviceId);
            intent.putExtra(a(), i11);
            context.startActivityForResult(intent, i11);
        }

        private Companion() {
        }
    }

    public static final /* synthetic */ ActivityWifiSwitchLightSetDurationBinding mh(WiFiSwitchLightDurationSetActivity wiFiSwitchLightDurationSetActivity) {
        return wiFiSwitchLightDurationSetActivity.getMBinding();
    }

    private final WiFiSwitchSettingsViewModel qh() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(WiFiSwitchLightDurationSetActivity this$0, RadioGroup radioGroup, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        LinearLayout linearLayout = this$0.getMBinding().f30719f;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.tvDurationSeekbar");
        linearLayout.setVisibility(i11 == R.id.duration_rb ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void vh(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
        uo.v.a(getMDeviceIdMD5(), onOffGraduallyInfoResult);
        ze0.a aVarK1 = qh().k1(onOffGraduallyInfoResult);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightDurationSetActivity$setOnOffGraduallyInfo$1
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
        ze0.a aVarL = aVarK1.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.l1
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchLightDurationSetActivity.wh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.m1
            @Override // df0.a
            public final void run() {
                WiFiSwitchLightDurationSetActivity.xh(this.f43065a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightDurationSetActivity$setOnOffGraduallyInfo$3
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
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.n1
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchLightDurationSetActivity.yh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(WiFiSwitchLightDurationSetActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zh(OnOffGraduallyInfoResult onOffGraduallyInfoResult, boolean z11) {
        OnOffState off_state;
        OnOffState on_state;
        int max_duration = 0;
        if (z11) {
            if (onOffGraduallyInfoResult != null && (on_state = onOffGraduallyInfoResult.getOn_state()) != null) {
                max_duration = on_state.getMax_duration();
            }
            this.fadeOnMaxDuration = max_duration != 0 ? 60 : 30;
            getMBinding().f30715b.setMaxProgress(this.fadeOnMaxDuration);
            return;
        }
        if (onOffGraduallyInfoResult != null && (off_state = onOffGraduallyInfoResult.getOff_state()) != null) {
            max_duration = off_state.getMax_duration();
        }
        this.fadeOffMaxDuration = max_duration != 0 ? 60 : 30;
        getMBinding().f30715b.setMaxProgress(this.fadeOffMaxDuration);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43004d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43004d;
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
        return R.layout.activity_wifi_switch_light_set_duration;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        OnOffState off_state;
        Integer duration;
        OnOffState off_state2;
        Boolean enable;
        OnOffState on_state;
        Integer duration2;
        OnOffState on_state2;
        Boolean enable2;
        boolean zBooleanValue = false;
        boolean z11 = getIntent().getIntExtra(f42999f, 1) == 1;
        getMBinding().f30717d.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.r1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                WiFiSwitchLightDurationSetActivity.rh(this.f43081a, radioGroup, i11);
            }
        });
        zh(qh().R0().getValue(), z11);
        if (z11) {
            setToolbarTitle(R.string.fade_on);
            getMBinding().f30720g.setText(getString(R.string.device_setting_fade_on_description));
            OnOffGraduallyInfoResult value = qh().R0().getValue();
            if (value != null && (on_state2 = value.getOn_state()) != null && (enable2 = on_state2.getEnable()) != null) {
                zBooleanValue = enable2.booleanValue();
            }
            if (zBooleanValue) {
                getMBinding().f30717d.check(R.id.duration_rb);
            } else {
                getMBinding().f30717d.check(R.id.instant_rb);
            }
            OnOffGraduallyInfoResult value2 = qh().R0().getValue();
            getMBinding().f30715b.setProgress((value2 == null || (on_state = value2.getOn_state()) == null || (duration2 = on_state.getDuration()) == null) ? 3 : duration2.intValue());
            return;
        }
        setToolbarTitle(R.string.fade_off);
        getMBinding().f30720g.setText(getString(R.string.device_setting_fade_off_description));
        OnOffGraduallyInfoResult value3 = qh().R0().getValue();
        if ((value3 == null || (off_state2 = value3.getOff_state()) == null || (enable = off_state2.getEnable()) == null) ? false : enable.booleanValue()) {
            getMBinding().f30717d.check(R.id.duration_rb);
        } else {
            getMBinding().f30717d.check(R.id.instant_rb);
        }
        OnOffGraduallyInfoResult value4 = qh().R0().getValue();
        int iIntValue = (value4 == null || (off_state = value4.getOff_state()) == null || (duration = off_state.getDuration()) == null) ? 2 : duration.intValue();
        if (iIntValue == 1) {
            TextView textView = getMBinding().f30718e;
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string = getString(R.string.time_second);
            kotlin.jvm.internal.j.g(string, "getString(R.string.time_second)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            textView.setText(str);
        } else {
            TextView textView2 = getMBinding().f30718e;
            kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
            String string2 = getString(R.string.int_x_seconds);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.int_x_seconds)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            textView2.setText(str2);
        }
        getMBinding().f30715b.setProgress(iIntValue);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ze0.a aVarQ0 = qh().Q0();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightDurationSetActivity.loadData.1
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
                com.tplink.iot.Utils.extension.l.x(WiFiSwitchLightDurationSetActivity.this, null, 1, null);
            }
        };
        ze0.a aVarL = aVarQ0.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.o1
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchLightDurationSetActivity.sh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.p1
            @Override // df0.a
            public final void run() {
                WiFiSwitchLightDurationSetActivity.th();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightDurationSetActivity.loadData.3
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
                com.tplink.iot.Utils.extension.l.l(WiFiSwitchLightDurationSetActivity.this, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.q1
            @Override // df0.g
            public final void accept(Object obj) {
                WiFiSwitchLightDurationSetActivity.uh(lVar2, obj);
            }
        }).C();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        boolean z11 = getIntent().getIntExtra(f42999f, 1) == 1;
        boolean z12 = getMBinding().f30717d.getCheckedRadioButtonId() == R.id.instant_rb;
        if (z11) {
            vh(new OnOffGraduallyInfoResult(new OnOffState(Boolean.valueOf(!z12), Integer.valueOf(getMBinding().f30715b.getProgress()), this.fadeOnMaxDuration), null));
        } else {
            vh(new OnOffGraduallyInfoResult(null, new OnOffState(Boolean.valueOf(!z12), Integer.valueOf(getMBinding().f30715b.getProgress()), this.fadeOffMaxDuration)));
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = getIntent().getIntExtra(f42999f, 1) == 1;
        LiveData<OnOffGraduallyInfoResult> liveDataR0 = qh().R0();
        final yf0.l<OnOffGraduallyInfoResult, pf0.j> lVar = new yf0.l<OnOffGraduallyInfoResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightDurationSetActivity.subscribeToViewModel.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                WiFiSwitchLightDurationSetActivity.this.zh(onOffGraduallyInfoResult, ref$BooleanRef.element);
                int iIntValue = 1;
                if (ref$BooleanRef.element) {
                    if ((onOffGraduallyInfoResult == null || (on_state2 = onOffGraduallyInfoResult.getOn_state()) == null) ? false : kotlin.jvm.internal.j.c(on_state2.getEnable(), Boolean.TRUE)) {
                        ActivityWifiSwitchLightSetDurationBinding activityWifiSwitchLightSetDurationBindingMh = WiFiSwitchLightDurationSetActivity.mh(WiFiSwitchLightDurationSetActivity.this);
                        activityWifiSwitchLightSetDurationBindingMh.f30717d.check(R.id.duration_rb);
                        activityWifiSwitchLightSetDurationBindingMh.f30719f.setVisibility(0);
                    } else {
                        ActivityWifiSwitchLightSetDurationBinding activityWifiSwitchLightSetDurationBindingMh2 = WiFiSwitchLightDurationSetActivity.mh(WiFiSwitchLightDurationSetActivity.this);
                        activityWifiSwitchLightSetDurationBindingMh2.f30717d.check(R.id.instant_rb);
                        activityWifiSwitchLightSetDurationBindingMh2.f30719f.setVisibility(8);
                    }
                    if (onOffGraduallyInfoResult != null && (on_state = onOffGraduallyInfoResult.getOn_state()) != null && (duration2 = on_state.getDuration()) != null) {
                        iIntValue = duration2.intValue();
                    }
                    WiFiSwitchLightDurationSetActivity.mh(WiFiSwitchLightDurationSetActivity.this).f30715b.setProgress(iIntValue);
                    return;
                }
                if ((onOffGraduallyInfoResult == null || (off_state2 = onOffGraduallyInfoResult.getOff_state()) == null) ? false : kotlin.jvm.internal.j.c(off_state2.getEnable(), Boolean.TRUE)) {
                    ActivityWifiSwitchLightSetDurationBinding activityWifiSwitchLightSetDurationBindingMh3 = WiFiSwitchLightDurationSetActivity.mh(WiFiSwitchLightDurationSetActivity.this);
                    activityWifiSwitchLightSetDurationBindingMh3.f30717d.check(R.id.duration_rb);
                    activityWifiSwitchLightSetDurationBindingMh3.f30719f.setVisibility(0);
                } else {
                    ActivityWifiSwitchLightSetDurationBinding activityWifiSwitchLightSetDurationBindingMh4 = WiFiSwitchLightDurationSetActivity.mh(WiFiSwitchLightDurationSetActivity.this);
                    activityWifiSwitchLightSetDurationBindingMh4.f30717d.check(R.id.instant_rb);
                    activityWifiSwitchLightSetDurationBindingMh4.f30719f.setVisibility(8);
                }
                if (onOffGraduallyInfoResult != null && (off_state = onOffGraduallyInfoResult.getOff_state()) != null && (duration = off_state.getDuration()) != null) {
                    iIntValue = duration.intValue();
                }
                WiFiSwitchLightDurationSetActivity.mh(WiFiSwitchLightDurationSetActivity.this).f30715b.setProgress(iIntValue);
            }
        };
        liveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.s1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchLightDurationSetActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
    }
}
