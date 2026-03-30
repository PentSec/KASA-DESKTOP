package com.tplink.iot.kasadevices.kasaswitch.view;

import android.os.Bundle;
import android.view.View;
import android.widget.Checkable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.EnumGentleOnOff;
import com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.GentleOffTime;
import com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.gentleoffcircularpicker.GentleOffCircularPicker;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplink.iot.databinding.FragmentSwitchGentleOnOffSettingBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.switches.DimmerActionBean;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchGentleOnOffSettingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001JB\u0007¢\u0006\u0004\bG\u0010HJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\rH\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010\u0014\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010#R\u001b\u0010*\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010#R\u001b\u0010-\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010#R\u001b\u00100\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010#R\u001b\u00103\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001d\u001a\u0004\b2\u0010#R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001d\u001a\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00060C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006K"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchGentleOnOffSettingFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSwitchGentleOnOffSettingBinding;", "Lcom/tplink/iot/kasadevices/kasaswitch/view/a;", "Lpf0/j;", "de", "Lcom/tplink/hellotp/ui/singlechoicelistitemview/ListItemViewWithCheckBox;", "checkBox", "Wd", "ce", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "info", "je", "", "id", "Lcom/tplink/hellotp/features/devicesettings/smartdimmer/gentleoff/GentleOffTime;", "Sd", "td", "Lcom/tplink/hellotp/features/devicesettings/smartdimmer/gentleoff/EnumGentleOnOff;", "Od", "getLayoutId", "initView", "Zc", "", "U8", "()Ljava/lang/Boolean;", "D9", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "i", "Lpf0/f;", "Ad", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "k", "Gd", "()Lcom/tplink/hellotp/ui/singlechoicelistitemview/ListItemViewWithCheckBox;", "radio3Secs", "o", "Cd", "radio10Secs", "p", "Ed", "radio30Secs", "q", "Dd", "radio1Min", "r", "Ld", "radio5Mins", "s", "ud", "custom", "Lcom/tplink/hellotp/ui/c;", "v", "Lcom/tplink/hellotp/ui/c;", "checkableRadioGroup", "Lcom/tplink/hellotp/features/devicesettings/smartdimmer/gentleoff/gentleoffcircularpicker/GentleOffCircularPicker;", "w", "yd", "()Lcom/tplink/hellotp/features/devicesettings/smartdimmer/gentleoff/gentleoffcircularpicker/GentleOffCircularPicker;", "gentleOffCircularPicker", "x", "Lcom/tplink/hellotp/features/devicesettings/smartdimmer/gentleoff/GentleOffTime;", "currentSelectedOption", "y", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "dimmerActionInfo", "Lcom/tplink/hellotp/ui/i;", "z", "Lcom/tplink/hellotp/ui/i;", "checkedChangeListener", "<init>", "()V", "B", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchGentleOnOffSettingFragment extends IoTMVVMBaseFragment<FragmentSwitchGentleOnOffSettingBinding> implements a {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String H;
    private static final String I;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.ui.c checkableRadioGroup;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private GentleOffTime currentSelectedOption;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private DimmerActionBean dimmerActionInfo;
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$mViewModel$2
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

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f radio3Secs = kotlin.b.b(new yf0.a<ListItemViewWithCheckBox>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$radio3Secs$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ListItemViewWithCheckBox invoke() {
            View view = this.this$0.getMBinding().f35620i;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox");
            return (ListItemViewWithCheckBox) view;
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f radio10Secs = kotlin.b.b(new yf0.a<ListItemViewWithCheckBox>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$radio10Secs$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ListItemViewWithCheckBox invoke() {
            View view = this.this$0.getMBinding().f35618f;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox");
            return (ListItemViewWithCheckBox) view;
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f radio30Secs = kotlin.b.b(new yf0.a<ListItemViewWithCheckBox>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$radio30Secs$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ListItemViewWithCheckBox invoke() {
            View view = this.this$0.getMBinding().f35619g;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox");
            return (ListItemViewWithCheckBox) view;
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f radio1Min = kotlin.b.b(new yf0.a<ListItemViewWithCheckBox>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$radio1Min$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ListItemViewWithCheckBox invoke() {
            View view = this.this$0.getMBinding().f35617e;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox");
            return (ListItemViewWithCheckBox) view;
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f radio5Mins = kotlin.b.b(new yf0.a<ListItemViewWithCheckBox>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$radio5Mins$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ListItemViewWithCheckBox invoke() {
            View view = this.this$0.getMBinding().f35614b;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox");
            return (ListItemViewWithCheckBox) view;
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f custom = kotlin.b.b(new yf0.a<ListItemViewWithCheckBox>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$custom$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ListItemViewWithCheckBox invoke() {
            View view = this.this$0.getMBinding().f35613a;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox");
            return (ListItemViewWithCheckBox) view;
        }
    });

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f gentleOffCircularPicker = kotlin.b.b(new yf0.a<GentleOffCircularPicker>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$gentleOffCircularPicker$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GentleOffCircularPicker invoke() {
            View view = this.this$0.getMBinding().f35615c;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.gentleoffcircularpicker.GentleOffCircularPicker");
            return (GentleOffCircularPicker) view;
        }
    });

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.ui.i<ListItemViewWithCheckBox> checkedChangeListener = new com.tplink.hellotp.ui.i() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.w0
        @Override // com.tplink.hellotp.ui.i
        public final void v9(Checkable checkable, boolean z11) {
            SwitchGentleOnOffSettingFragment.sd(this.f43095a, (ListItemViewWithCheckBox) checkable, z11);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchGentleOnOffSettingFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0002H\u0002J\f\u0010\u0004\u001a\u00020\u0002*\u00020\u0002H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchGentleOnOffSettingFragment$a;", "", "", "d", "f", "", "deviceIdMD5", "Lcom/tplink/hellotp/features/devicesettings/smartdimmer/gentleoff/EnumGentleOnOff;", "action", "Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchGentleOnOffSettingFragment;", "e", "TAG", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "KEY_GENTLE_ON_OFF_MODE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int i11) {
            return i11 * 1000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int f(int i11) {
            return i11 / 1000;
        }

        public final String c() {
            return SwitchGentleOnOffSettingFragment.H;
        }

        public final SwitchGentleOnOffSettingFragment e(String deviceIdMD5, EnumGentleOnOff action) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(action, "action");
            Bundle bundle = new Bundle();
            bundle.putSerializable(SwitchGentleOnOffSettingFragment.I, action);
            bundle.putString("device_id_md5", deviceIdMD5);
            SwitchGentleOnOffSettingFragment switchGentleOnOffSettingFragment = new SwitchGentleOnOffSettingFragment();
            switchGentleOnOffSettingFragment.setArguments(bundle);
            return switchGentleOnOffSettingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SwitchGentleOnOffSettingFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f42964b;

        static {
            int[] iArr = new int[EnumGentleOnOff.values().length];
            try {
                iArr[EnumGentleOnOff.GENTLE_ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumGentleOnOff.GENTLE_OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f42963a = iArr;
            int[] iArr2 = new int[GentleOffTime.values().length];
            try {
                iArr2[GentleOffTime.THREE_SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[GentleOffTime.TEN_SECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[GentleOffTime.THIRTY_SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[GentleOffTime.ONE_MINUTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[GentleOffTime.FIVE_MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[GentleOffTime.CUSTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            f42964b = iArr2;
        }
    }

    static {
        String simpleName = SwitchGentleOnOffSettingFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "SwitchGentleOnOffSetting…nt::class.java.simpleName");
        H = simpleName;
        I = simpleName + "KEY_GENTLE_ON_OFF_MODE";
    }

    private final WiFiSwitchSettingsViewModel Ad() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    private final ListItemViewWithCheckBox Cd() {
        return (ListItemViewWithCheckBox) this.radio10Secs.getValue();
    }

    private final ListItemViewWithCheckBox Dd() {
        return (ListItemViewWithCheckBox) this.radio1Min.getValue();
    }

    private final ListItemViewWithCheckBox Ed() {
        return (ListItemViewWithCheckBox) this.radio30Secs.getValue();
    }

    private final ListItemViewWithCheckBox Gd() {
        return (ListItemViewWithCheckBox) this.radio3Secs.getValue();
    }

    private final ListItemViewWithCheckBox Ld() {
        return (ListItemViewWithCheckBox) this.radio5Mins.getValue();
    }

    private final EnumGentleOnOff Od() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return null;
        }
        String str = I;
        if (!arguments.containsKey(str)) {
            return null;
        }
        Serializable serializable = arguments.getSerializable(str);
        if (serializable instanceof EnumGentleOnOff) {
            return (EnumGentleOnOff) serializable;
        }
        return null;
    }

    private final GentleOffTime Sd(int id2) {
        if (id2 == getMBinding().f35620i.getId()) {
            return GentleOffTime.THREE_SECONDS;
        }
        if (id2 == getMBinding().f35618f.getId()) {
            return GentleOffTime.TEN_SECONDS;
        }
        if (id2 == getMBinding().f35619g.getId()) {
            return GentleOffTime.THIRTY_SECONDS;
        }
        if (id2 == getMBinding().f35617e.getId()) {
            return GentleOffTime.ONE_MINUTE;
        }
        if (id2 == getMBinding().f35614b.getId()) {
            return GentleOffTime.FIVE_MINUTES;
        }
        if (id2 == getMBinding().f35613a.getId()) {
            return GentleOffTime.CUSTOM;
        }
        return null;
    }

    private final void Wd(ListItemViewWithCheckBox listItemViewWithCheckBox) {
        GentleOffTime gentleOffTimeSd = Sd(listItemViewWithCheckBox.getId());
        if (gentleOffTimeSd == null) {
            return;
        }
        listItemViewWithCheckBox.a(new wg.a(getResources(), gentleOffTimeSd));
    }

    private final void ce() {
        List listN = kotlin.collections.r.n(Gd(), Cd(), Ed(), Dd(), Ld(), ud());
        Wd(Gd());
        Wd(Cd());
        Wd(Ed());
        Wd(Dd());
        Wd(Ld());
        Wd(ud());
        ListItemViewWithCheckBox[] listItemViewWithCheckBoxArr = (ListItemViewWithCheckBox[]) listN.toArray(new ListItemViewWithCheckBox[0]);
        com.tplink.hellotp.ui.c cVar = new com.tplink.hellotp.ui.c((View[]) Arrays.copyOf(listItemViewWithCheckBoxArr, listItemViewWithCheckBoxArr.length));
        this.checkableRadioGroup = cVar;
        cVar.e(this.checkedChangeListener);
    }

    private final void de() {
        EnumGentleOnOff enumGentleOnOffOd = Od();
        if (enumGentleOnOffOd != null) {
            if (enumGentleOnOffOd == EnumGentleOnOff.GENTLE_ON) {
                getMBinding().f35621k.setTitleText(getString(R.string.smart_dimmer_configuration_gentle_on));
                getMBinding().f35616d.setText(getString(R.string.smart_dimmer_configuration_gentle_on_description));
            } else {
                getMBinding().f35621k.setTitleText(getString(R.string.dimmer_settings_gentle_off_title));
                getMBinding().f35616d.setText(getString(R.string.dimmer_settings_gentle_off_description));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void je(DimmerActionBean dimmerActionBean) {
        EnumGentleOnOff enumGentleOnOffOd;
        if (dimmerActionBean == null || (enumGentleOnOffOd = Od()) == null) {
            return;
        }
        this.dimmerActionInfo = DimmerActionBean.copy$default(dimmerActionBean, null, null, null, null, 15, null);
        Integer gentleOn = dimmerActionBean.getGentleOn();
        Integer gentleOff = dimmerActionBean.getGentleOff();
        if (gentleOn == null || gentleOff == null) {
            return;
        }
        int iIntValue = gentleOff.intValue();
        int iIntValue2 = gentleOn.intValue();
        int[] iArr = b.f42963a;
        GentleOffTime gentleOffTimeFromValue = iArr[enumGentleOnOffOd.ordinal()] == 1 ? GentleOffTime.fromValue(INSTANCE.d(iIntValue2)) : GentleOffTime.fromValue(INSTANCE.d(iIntValue));
        int iD = iArr[enumGentleOnOffOd.ordinal()] == 1 ? INSTANCE.d(iIntValue2) : INSTANCE.d(iIntValue);
        yd().setVisibility(8);
        this.currentSelectedOption = gentleOffTimeFromValue;
        switch (gentleOffTimeFromValue == null ? -1 : b.f42964b[gentleOffTimeFromValue.ordinal()]) {
            case 1:
                Gd().setChecked(true);
                break;
            case 2:
                Cd().setChecked(true);
                break;
            case 3:
                Ed().setChecked(true);
                break;
            case 4:
                Dd().setChecked(true);
                break;
            case 5:
                Ld().setChecked(true);
                break;
            case 6:
                ud().setChecked(true);
                yd().setVisibility(0);
                yd().setGentleOffTime(iD);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(SwitchGentleOnOffSettingFragment this$0, ListItemViewWithCheckBox listItemViewWithCheckBox, boolean z11) {
        GentleOffTime gentleOffTimeSd;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.hellotp.ui.c cVar = this$0.checkableRadioGroup;
        if (cVar == null || (gentleOffTimeSd = this$0.Sd(cVar.d())) == null) {
            return;
        }
        this$0.currentSelectedOption = gentleOffTimeSd;
        this$0.yd().setVisibility(gentleOffTimeSd == GentleOffTime.CUSTOM ? 0 : 8);
    }

    private final int td() {
        GentleOffTime gentleOffTime = this.currentSelectedOption;
        if (gentleOffTime == null) {
            return -1;
        }
        switch (gentleOffTime != null ? b.f42964b[gentleOffTime.ordinal()] : -1) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return GentleOffTime.resolveGentleOffTime(this.currentSelectedOption);
            case 6:
                return yd().getPickerTimeInMillSecs();
            default:
                return 300000;
        }
    }

    private final ListItemViewWithCheckBox ud() {
        return (ListItemViewWithCheckBox) this.custom.getValue();
    }

    private final GentleOffCircularPicker yd() {
        return (GentleOffCircularPicker) this.gentleOffCircularPicker.getValue();
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.a
    public Boolean D9() {
        return Boolean.TRUE;
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.a
    public Boolean U8() {
        if (this.dimmerActionInfo == null) {
            return Boolean.FALSE;
        }
        EnumGentleOnOff enumGentleOnOffOd = Od();
        int iTd = td();
        if (enumGentleOnOffOd != null) {
            int i11 = b.f42963a[enumGentleOnOffOd.ordinal()];
            DimmerActionBean dimmerActionBean = null;
            if (i11 == 1) {
                DimmerActionBean dimmerActionBean2 = this.dimmerActionInfo;
                if (dimmerActionBean2 == null) {
                    kotlin.jvm.internal.j.y("dimmerActionInfo");
                    dimmerActionBean2 = null;
                }
                dimmerActionBean2.setGentleOn(Integer.valueOf(INSTANCE.f(iTd)));
            } else if (i11 == 2) {
                DimmerActionBean dimmerActionBean3 = this.dimmerActionInfo;
                if (dimmerActionBean3 == null) {
                    kotlin.jvm.internal.j.y("dimmerActionInfo");
                    dimmerActionBean3 = null;
                }
                dimmerActionBean3.setGentleOff(Integer.valueOf(INSTANCE.f(iTd)));
            }
            MediatorLiveData<DimmerActionBean> mediatorLiveDataU0 = Ad().U0();
            DimmerActionBean dimmerActionBean4 = this.dimmerActionInfo;
            if (dimmerActionBean4 == null) {
                kotlin.jvm.internal.j.y("dimmerActionInfo");
            } else {
                dimmerActionBean = dimmerActionBean4;
            }
            mediatorLiveDataU0.postValue(dimmerActionBean);
        }
        return Boolean.FALSE;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        super.Zc();
        MediatorLiveData<DimmerActionBean> mediatorLiveDataU0 = Ad().U0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<DimmerActionBean, pf0.j> lVar = new yf0.l<DimmerActionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchGentleOnOffSettingFragment$subscribeToViewModel$1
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
                this.this$0.je(dimmerActionBean);
            }
        };
        mediatorLiveDataU0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchGentleOnOffSettingFragment.fe(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.A.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_switch_gentle_on_off_setting;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        de();
        ce();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
