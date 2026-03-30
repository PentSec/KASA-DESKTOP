package com.tplink.iot.kasadevices.kasaswitch.view;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.devicesettings.smartdimmer.DimmerSettingsHelper;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.CustomAction;
import com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.EnumGentleOnOff;
import com.tplink.iot.databinding.FragmentWifiSwitchDimmerConfigurationBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.kasadevices.kasaswitch.view.SwitchCustomActionSettingFragment;
import com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment;
import com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightDurationSetActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffState;
import com.tplink.libtpnetwork.IoTNetwork.bean.switches.DimmerActionBean;
import com.tplinkra.iot.devices.common.LightMode;
import gh.b;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchDimmerConfigurationFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001=B\u0007¢\u0006\u0004\b:\u0010;J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010$R\u001b\u0010(\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010$R\u001b\u0010+\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010$R\u001b\u0010.\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010$R\u001b\u00101\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0019\u001a\u0004\b0\u0010$R\u001b\u00104\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u0019\u001a\u0004\b3\u0010$R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u0019\u001a\u0004\b7\u00108¨\u0006>"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchDimmerConfigurationFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentWifiSwitchDimmerConfigurationBinding;", "Lcom/tplink/iot/kasadevices/kasaswitch/view/a;", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "info", "Lpf0/j;", "tf", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "qf", "", "pe", "", "getLayoutId", "Landroid/content/Context;", "context", "onAttach", "Vc", "initView", "Zc", "U8", "()Ljava/lang/Boolean;", "D9", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "i", "Lpf0/f;", "ne", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "Lve/a;", "k", "Lve/a;", "hostActivity", "Lgh/a;", "o", "de", "()Lgh/a;", "fadeOnSpeedDelegate", "p", "ce", "fadeOffSpeedDelegate", "q", "Wd", "doubleTapViewDelegate", "r", "me", "longPressViewDelegate", "s", "le", "gentleOnViewDelegate", "v", "fe", "gentleOffViewDelegate", "Landroid/widget/LinearLayout;", "w", "je", "()Landroid/widget/LinearLayout;", "gentleOnOffView", "<init>", "()V", "y", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchDimmerConfigurationFragment extends IoTMVVMBaseFragment<FragmentWifiSwitchDimmerConfigurationBinding> implements a {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f42940z = SwitchDimmerConfigurationFragment.class.getSimpleName();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ve.a hostActivity;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f42950x = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WiFiSwitchSettingsViewModel invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (WiFiSwitchSettingsViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(this.this$0.requireActivity(), this.this$0.getMDeviceIdMD5())).get(WiFiSwitchSettingsViewModel.class);
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f fadeOnSpeedDelegate = kotlin.b.b(new yf0.a<gh.a>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$fadeOnSpeedDelegate$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final gh.a invoke() {
            return new gh.a(this.this$0.getMBinding().f36035f);
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f fadeOffSpeedDelegate = kotlin.b.b(new yf0.a<gh.a>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$fadeOffSpeedDelegate$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final gh.a invoke() {
            return new gh.a(this.this$0.getMBinding().f36034e);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f doubleTapViewDelegate = kotlin.b.b(new yf0.a<gh.a>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$doubleTapViewDelegate$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final gh.a invoke() {
            return new gh.a(this.this$0.getMBinding().f36033d);
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f longPressViewDelegate = kotlin.b.b(new yf0.a<gh.a>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$longPressViewDelegate$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final gh.a invoke() {
            return new gh.a(this.this$0.getMBinding().f36038k);
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f gentleOnViewDelegate = kotlin.b.b(new yf0.a<gh.a>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$gentleOnViewDelegate$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final gh.a invoke() {
            return new gh.a(this.this$0.getMBinding().f36037i);
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f gentleOffViewDelegate = kotlin.b.b(new yf0.a<gh.a>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$gentleOffViewDelegate$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final gh.a invoke() {
            return new gh.a(this.this$0.getMBinding().f36036g);
        }
    });

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f gentleOnOffView = kotlin.b.b(new yf0.a<LinearLayout>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$gentleOnOffView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LinearLayout invoke() {
            return this.this$0.getMBinding().f36031b;
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchDimmerConfigurationFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0002H\u0002R\u001f\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchDimmerConfigurationFragment$a;", "", "", "c", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "OFF_REQUEST_CODE", "I", "ON_REQUEST_CODE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int i11) {
            return i11 * 1000;
        }

        public final String b() {
            return SwitchDimmerConfigurationFragment.f42940z;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(SwitchDimmerConfigurationFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SwitchCustomActionSettingFragment.Companion companion = SwitchCustomActionSettingFragment.INSTANCE;
        SwitchCustomActionSettingFragment switchCustomActionSettingFragmentB = companion.b(this$0.getMDeviceIdMD5(), CustomAction.LONG_PRESS);
        ve.a aVar = this$0.hostActivity;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("hostActivity");
            aVar = null;
        }
        aVar.jf(switchCustomActionSettingFragmentB, companion.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(SwitchDimmerConfigurationFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SwitchGentleOnOffSettingFragment.Companion companion = SwitchGentleOnOffSettingFragment.INSTANCE;
        SwitchGentleOnOffSettingFragment switchGentleOnOffSettingFragmentE = companion.e(this$0.getMDeviceIdMD5(), EnumGentleOnOff.GENTLE_ON);
        ve.a aVar = this$0.hostActivity;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("hostActivity");
            aVar = null;
        }
        aVar.jf(switchGentleOnOffSettingFragmentE, companion.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ke(SwitchDimmerConfigurationFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SwitchGentleOnOffSettingFragment.Companion companion = SwitchGentleOnOffSettingFragment.INSTANCE;
        SwitchGentleOnOffSettingFragment switchGentleOnOffSettingFragmentE = companion.e(this$0.getMDeviceIdMD5(), EnumGentleOnOff.GENTLE_OFF);
        ve.a aVar = this$0.hostActivity;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("hostActivity");
            aVar = null;
        }
        aVar.jf(switchGentleOnOffSettingFragmentE, companion.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ve() {
        com.tplink.iot.Utils.extension.l.j();
    }

    private final gh.a Wd() {
        return (gh.a) this.doubleTapViewDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ye(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ze(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final gh.a ce() {
        return (gh.a) this.fadeOffSpeedDelegate.getValue();
    }

    private final gh.a de() {
        return (gh.a) this.fadeOnSpeedDelegate.getValue();
    }

    private final gh.a fe() {
        return (gh.a) this.gentleOffViewDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ff(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final LinearLayout je() {
        return (LinearLayout) this.gentleOnOffView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final gh.a le() {
        return (gh.a) this.gentleOnViewDelegate.getValue();
    }

    private final gh.a me() {
        return (gh.a) this.longPressViewDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WiFiSwitchSettingsViewModel ne() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean pe(DimmerActionBean info) {
        if (info == null) {
            return false;
        }
        LightMode lightMode = LightMode.GENTLE_ON_OFF;
        return lightMode == LightMode.fromValue(info.getDoubleTap()) || lightMode == LightMode.fromValue(info.getLongPress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qf(DimmerActionBean dimmerActionBean) {
        if (dimmerActionBean == null) {
            return;
        }
        Wd().x(DimmerSettingsHelper.b(getResources(), LightMode.fromValue(dimmerActionBean.getDoubleTap())));
        me().x(DimmerSettingsHelper.b(getResources(), LightMode.fromValue(dimmerActionBean.getLongPress())));
        LinearLayout gentleOnOffView = je();
        kotlin.jvm.internal.j.g(gentleOnOffView, "gentleOnOffView");
        gentleOnOffView.setVisibility(pe(dimmerActionBean) ? 0 : 8);
        if (pe(dimmerActionBean)) {
            gh.a aVarLe = le();
            Resources resources = getResources();
            Integer gentleOn = dimmerActionBean.getGentleOn();
            aVarLe.x(DimmerSettingsHelper.e(resources, gentleOn != null ? Integer.valueOf(INSTANCE.c(gentleOn.intValue())) : null));
            gh.a aVarFe = fe();
            Resources resources2 = getResources();
            Integer gentleOff = dimmerActionBean.getGentleOff();
            aVarFe.x(DimmerSettingsHelper.e(resources2, gentleOff != null ? Integer.valueOf(INSTANCE.c(gentleOff.intValue())) : null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(SwitchDimmerConfigurationFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WiFiSwitchLightDurationSetActivity.Companion companion = WiFiSwitchLightDurationSetActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        companion.b(fragmentActivityRequireActivity, this$0.getMDeviceIdMD5(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tf(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
        String str;
        Integer duration;
        String str2;
        Integer duration2;
        OnOffState on_state = onOffGraduallyInfoResult.getOn_state();
        if (on_state != null ? kotlin.jvm.internal.j.c(on_state.getEnable(), Boolean.TRUE) : false) {
            OnOffState on_state2 = onOffGraduallyInfoResult.getOn_state();
            int iIntValue = (on_state2 == null || (duration2 = on_state2.getDuration()) == null) ? 1 : duration2.intValue();
            gh.a aVarDe = de();
            if (iIntValue == 1) {
                kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                String string = getString(R.string.time_second);
                kotlin.jvm.internal.j.g(string, "getString(R.string.time_second)");
                str2 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            } else {
                kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
                String string2 = getString(R.string.int_x_seconds);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.int_x_seconds)");
                str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            }
            aVarDe.x(str2);
        } else {
            de().x(getString(R.string.dimmer_settings_fade_on_off_instant));
        }
        OnOffState off_state = onOffGraduallyInfoResult.getOff_state();
        if (!(off_state != null ? kotlin.jvm.internal.j.c(off_state.getEnable(), Boolean.TRUE) : false)) {
            ce().x(getString(R.string.dimmer_settings_fade_on_off_instant));
            return;
        }
        OnOffState off_state2 = onOffGraduallyInfoResult.getOff_state();
        int iIntValue2 = (off_state2 == null || (duration = off_state2.getDuration()) == null) ? 1 : duration.intValue();
        gh.a aVarCe = ce();
        if (iIntValue2 == 1) {
            kotlin.jvm.internal.p pVar3 = kotlin.jvm.internal.p.f81172a;
            String string3 = getString(R.string.time_second);
            kotlin.jvm.internal.j.g(string3, "getString(R.string.time_second)");
            str = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
        } else {
            kotlin.jvm.internal.p pVar4 = kotlin.jvm.internal.p.f81172a;
            String string4 = getString(R.string.int_x_seconds);
            kotlin.jvm.internal.j.g(string4, "getString(R.string.int_x_seconds)");
            str = String.format(string4, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
        }
        aVarCe.x(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(SwitchDimmerConfigurationFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WiFiSwitchLightDurationSetActivity.Companion companion = WiFiSwitchLightDurationSetActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        companion.b(fragmentActivityRequireActivity, this$0.getMDeviceIdMD5(), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(SwitchDimmerConfigurationFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SwitchCustomActionSettingFragment.Companion companion = SwitchCustomActionSettingFragment.INSTANCE;
        SwitchCustomActionSettingFragment switchCustomActionSettingFragmentB = companion.b(this$0.getMDeviceIdMD5(), CustomAction.DOUBLE_TAP);
        ve.a aVar = this$0.hostActivity;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("hostActivity");
            aVar = null;
        }
        aVar.jf(switchCustomActionSettingFragmentB, companion.a());
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.a
    public Boolean D9() {
        return Boolean.FALSE;
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.a
    public Boolean U8() {
        DimmerActionBean value = ne().U0().getValue();
        DimmerActionBean value2 = ne().L0().getValue();
        if (value2 == null || value == null || kotlin.jvm.internal.j.c(value2, value)) {
            return Boolean.FALSE;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
        }
        ne().h1(value);
        return Boolean.TRUE;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        super.Vc();
        ze0.a aVarU = ne().K0().u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$loadData$1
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
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
                }
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.j0
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchDimmerConfigurationFragment.Le(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.n0
            @Override // df0.a
            public final void run() {
                SwitchDimmerConfigurationFragment.Ve();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$loadData$3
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
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
                }
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.o0
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchDimmerConfigurationFragment.Ye(lVar2, obj);
            }
        }).C();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        super.Zc();
        LiveData<DimmerActionBean> liveDataL0 = ne().L0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<DimmerActionBean, pf0.j> lVar = new yf0.l<DimmerActionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DimmerActionBean dimmerActionBean) {
                invoke2(dimmerActionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DimmerActionBean dimmerActionBean) {
                this.this$0.qf(dimmerActionBean);
            }
        };
        liveDataL0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.v0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchDimmerConfigurationFragment.nf(lVar, obj);
            }
        });
        MediatorLiveData<DimmerActionBean> mediatorLiveDataU0 = ne().U0();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<DimmerActionBean, pf0.j> lVar2 = new yf0.l<DimmerActionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DimmerActionBean dimmerActionBean) {
                invoke2(dimmerActionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DimmerActionBean dimmerActionBean) {
                this.this$0.qf(dimmerActionBean);
            }
        };
        mediatorLiveDataU0.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchDimmerConfigurationFragment.Ze(lVar2, obj);
            }
        });
        LiveData<OnOffGraduallyInfoResult> liveDataR0 = ne().R0();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<OnOffGraduallyInfoResult, pf0.j> lVar3 = new yf0.l<OnOffGraduallyInfoResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$subscribeToViewModel$3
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
                if (onOffGraduallyInfoResult == null) {
                    return;
                }
                this.this$0.tf(onOffGraduallyInfoResult);
            }
        };
        liveDataR0.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchDimmerConfigurationFragment.ff(lVar3, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataJ0 = ne().J0();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar4 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$subscribeToViewModel$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA;
                com.tplink.iot.Utils.extension.l.j();
                if (aVar == null || (boolA = aVar.a()) == null) {
                    return;
                }
                final SwitchDimmerConfigurationFragment switchDimmerConfigurationFragment = this.this$0;
                if (boolA.booleanValue()) {
                    uo.x.F(switchDimmerConfigurationFragment.getMDeviceIdMD5(), switchDimmerConfigurationFragment.ne().L0().getValue());
                    FragmentActivity activity = switchDimmerConfigurationFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                        return;
                    }
                    return;
                }
                FragmentActivity activity2 = switchDimmerConfigurationFragment.getActivity();
                if (activity2 != null) {
                    kotlin.jvm.internal.j.g(activity2, "activity");
                    com.tplink.iot.Utils.extension.l.k(activity2, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchDimmerConfigurationFragment$subscribeToViewModel$4$1$1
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
                            FragmentActivity activity3 = switchDimmerConfigurationFragment.getActivity();
                            if (activity3 != null) {
                                activity3.finish();
                            }
                        }
                    });
                }
            }
        };
        liveDataJ0.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchDimmerConfigurationFragment.jf(lVar4, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f42950x.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_wifi_switch_dimmer_configuration;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        de().a(new b.C0502b().o(getString(R.string.fade_on)).p(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchDimmerConfigurationFragment.re(this.f43074a, view);
            }
        }).n());
        ce().a(new b.C0502b().o(getString(R.string.fade_off)).p(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchDimmerConfigurationFragment.ve(this.f43077a, view);
            }
        }).n());
        Wd().a(new b.C0502b().o(getString(R.string.device_settings_double_tap)).p(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchDimmerConfigurationFragment.xe(this.f43080a, view);
            }
        }).n());
        me().a(new b.C0502b().o(getString(R.string.device_settings_long_press)).p(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchDimmerConfigurationFragment.De(this.f43083a, view);
            }
        }).n());
        le().a(new b.C0502b().o(getString(R.string.smart_dimmer_configuration_gentle_on)).p(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchDimmerConfigurationFragment.Fe(this.f43086a, view);
            }
        }).n());
        fe().a(new b.C0502b().o(getString(R.string.button_gentle_off)).p(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchDimmerConfigurationFragment.Ke(this.f43089a, view);
            }
        }).n());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        super.onAttach(context);
        if (context instanceof ve.a) {
            this.hostActivity = (ve.a) context;
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
