package com.tplink.iot.kasadevices.kasaswitch.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.features.devicesettings.smartdimmer.DimmerSettingsHelper;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.CustomAction;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplink.iot.databinding.FragmentSwitchCustomActionSettingBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.switches.DimmerActionBean;
import com.tplinkra.iot.devices.common.LightMode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchCustomActionSettingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00018B\u0007¢\u0006\u0004\b5\u00106J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010#\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\"R\u001b\u0010)\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\"R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\f0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103¨\u00069"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchCustomActionSettingFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSwitchCustomActionSettingBinding;", "Lcom/tplink/iot/kasadevices/kasaswitch/view/a;", "Lcom/tplink/hellotp/features/devicesettings/smartdimmer/customaction/CustomAction;", "yd", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "info", "Lpf0/j;", "Ld", "Dd", "Ed", "Lcom/tplink/hellotp/ui/singlechoicelistitemview/ListItemViewWithCheckBox;", "listItemViewWithCheckBox", "Cd", "", "resId", "Lcom/tplinkra/iot/devices/common/LightMode;", "Ad", "getLayoutId", "initView", "Zc", "", "U8", "()Ljava/lang/Boolean;", "D9", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "i", "Lpf0/f;", "td", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "k", "ud", "()Lcom/tplink/hellotp/ui/singlechoicelistitemview/ListItemViewWithCheckBox;", "none", "o", "sd", "instantOnOff", "p", "rd", "gentleOnOff", "", "q", "Ljava/util/List;", "listItemViewWithCheckBoxList", "Lcom/tplink/hellotp/ui/c;", "r", "Lcom/tplink/hellotp/ui/c;", "checkableRadioGroup", "s", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/switches/DimmerActionBean;", "dimmerActionInfo", "<init>", "()V", "w", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchCustomActionSettingFragment extends IoTMVVMBaseFragment<FragmentSwitchCustomActionSettingBinding> implements a {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f42926x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f42927y;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.ui.c checkableRadioGroup;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private DimmerActionBean dimmerActionInfo;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f42935v = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchCustomActionSettingFragment$mViewModel$2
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
    private final pf0.f none = kotlin.b.b(new yf0.a<ListItemViewWithCheckBox>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchCustomActionSettingFragment$none$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ListItemViewWithCheckBox invoke() {
            View view = this.this$0.getMBinding().f35605c;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox");
            return (ListItemViewWithCheckBox) view;
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f instantOnOff = kotlin.b.b(new yf0.a<ListItemViewWithCheckBox>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchCustomActionSettingFragment$instantOnOff$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ListItemViewWithCheckBox invoke() {
            View view = this.this$0.getMBinding().f35604b;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox");
            return (ListItemViewWithCheckBox) view;
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f gentleOnOff = kotlin.b.b(new yf0.a<ListItemViewWithCheckBox>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchCustomActionSettingFragment$gentleOnOff$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ListItemViewWithCheckBox invoke() {
            View view = this.this$0.getMBinding().f35603a;
            kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox");
            return (ListItemViewWithCheckBox) view;
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final List<ListItemViewWithCheckBox> listItemViewWithCheckBoxList = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.SwitchCustomActionSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchCustomActionSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchCustomActionSettingFragment$a;", "", "", "mDeviceIMD5", "Lcom/tplink/hellotp/features/devicesettings/smartdimmer/customaction/CustomAction;", "specialAction", "Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchCustomActionSettingFragment;", "b", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "KEY_SPECIAL_ACTION_TYPE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return SwitchCustomActionSettingFragment.f42926x;
        }

        public final SwitchCustomActionSettingFragment b(String mDeviceIMD5, CustomAction specialAction) {
            kotlin.jvm.internal.j.h(mDeviceIMD5, "mDeviceIMD5");
            kotlin.jvm.internal.j.h(specialAction, "specialAction");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", mDeviceIMD5);
            bundle.putSerializable(SwitchCustomActionSettingFragment.f42927y, specialAction);
            SwitchCustomActionSettingFragment switchCustomActionSettingFragment = new SwitchCustomActionSettingFragment();
            switchCustomActionSettingFragment.setArguments(bundle);
            return switchCustomActionSettingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SwitchCustomActionSettingFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f42937b;

        static {
            int[] iArr = new int[CustomAction.values().length];
            try {
                iArr[CustomAction.DOUBLE_TAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomAction.LONG_PRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f42936a = iArr;
            int[] iArr2 = new int[LightMode.values().length];
            try {
                iArr2[LightMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LightMode.INSTANT_ON_OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LightMode.GENTLE_ON_OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f42937b = iArr2;
        }
    }

    static {
        String simpleName = SwitchCustomActionSettingFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "SwitchCustomActionSettin…nt::class.java.simpleName");
        f42926x = simpleName;
        f42927y = simpleName + "KEY_SPECIAL_ACTION_TYPE";
    }

    private final LightMode Ad(int resId) {
        if (resId == getMBinding().f35605c.getId()) {
            return LightMode.NONE;
        }
        if (resId == getMBinding().f35604b.getId()) {
            return LightMode.INSTANT_ON_OFF;
        }
        if (resId == getMBinding().f35603a.getId()) {
            return LightMode.GENTLE_ON_OFF;
        }
        return null;
    }

    private final void Cd(ListItemViewWithCheckBox listItemViewWithCheckBox) {
        LightMode lightModeAd = Ad(listItemViewWithCheckBox.getId());
        if (lightModeAd == null || getResources() == null) {
            return;
        }
        listItemViewWithCheckBox.a(new xn.a(DimmerSettingsHelper.b(getResources(), lightModeAd), lightModeAd));
    }

    private final void Dd() {
        List listN = kotlin.collections.r.n(ud(), sd(), rd());
        Cd(ud());
        Cd(sd());
        Cd(rd());
        List list = listN;
        this.listItemViewWithCheckBoxList.addAll(list);
        ListItemViewWithCheckBox[] listItemViewWithCheckBoxArr = (ListItemViewWithCheckBox[]) list.toArray(new ListItemViewWithCheckBox[0]);
        this.checkableRadioGroup = new com.tplink.hellotp.ui.c((View[]) Arrays.copyOf(listItemViewWithCheckBoxArr, listItemViewWithCheckBoxArr.length));
    }

    private final void Ed() {
        CustomAction customActionYd = yd();
        if (customActionYd != null) {
            if (customActionYd == CustomAction.DOUBLE_TAP) {
                getMBinding().f35607e.setTitleText(getString(R.string.device_settings_double_tap));
                getMBinding().f35606d.setText(R.string.dimmer_settings_double_tap_description);
            } else {
                getMBinding().f35607e.setTitleText(getString(R.string.device_settings_long_press));
                getMBinding().f35606d.setText(R.string.dimmer_settings_long_press_description);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ld(DimmerActionBean dimmerActionBean) {
        if (dimmerActionBean == null) {
            return;
        }
        this.dimmerActionInfo = dimmerActionBean;
        CustomAction customActionYd = yd();
        if (customActionYd == null) {
            return;
        }
        LightMode lightModeFromValue = b.f42936a[customActionYd.ordinal()] == 1 ? LightMode.fromValue(dimmerActionBean.getDoubleTap()) : LightMode.fromValue(dimmerActionBean.getLongPress());
        com.tplink.hellotp.ui.c cVar = this.checkableRadioGroup;
        if (cVar != null) {
            cVar.b();
        }
        int i11 = lightModeFromValue == null ? -1 : b.f42937b[lightModeFromValue.ordinal()];
        if (i11 == 1) {
            ud().setChecked(true);
        } else if (i11 == 2) {
            sd().setChecked(true);
        } else {
            if (i11 != 3) {
                return;
            }
            rd().setChecked(true);
        }
    }

    private final ListItemViewWithCheckBox rd() {
        return (ListItemViewWithCheckBox) this.gentleOnOff.getValue();
    }

    private final ListItemViewWithCheckBox sd() {
        return (ListItemViewWithCheckBox) this.instantOnOff.getValue();
    }

    private final WiFiSwitchSettingsViewModel td() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    private final ListItemViewWithCheckBox ud() {
        return (ListItemViewWithCheckBox) this.none.getValue();
    }

    private final CustomAction yd() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return null;
        }
        String str = f42927y;
        if (!arguments.containsKey(str)) {
            return null;
        }
        Serializable serializable = arguments.getSerializable(str);
        if (serializable instanceof CustomAction) {
            return (CustomAction) serializable;
        }
        return null;
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.a
    public Boolean D9() {
        return Boolean.TRUE;
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.a
    public Boolean U8() {
        CustomAction customActionYd = yd();
        if (this.dimmerActionInfo == null) {
            return Boolean.FALSE;
        }
        if (customActionYd != null) {
            com.tplink.hellotp.ui.c cVar = this.checkableRadioGroup;
            LightMode lightModeAd = Ad(cVar != null ? cVar.d() : 0);
            DimmerActionBean dimmerActionBean = null;
            if (lightModeAd != null) {
                int i11 = b.f42936a[customActionYd.ordinal()];
                if (i11 == 1) {
                    DimmerActionBean dimmerActionBean2 = this.dimmerActionInfo;
                    if (dimmerActionBean2 == null) {
                        kotlin.jvm.internal.j.y("dimmerActionInfo");
                        dimmerActionBean2 = null;
                    }
                    String value = lightModeAd.getValue();
                    kotlin.jvm.internal.j.g(value, "mode.value");
                    dimmerActionBean2.setDoubleTap(value);
                } else if (i11 == 2) {
                    DimmerActionBean dimmerActionBean3 = this.dimmerActionInfo;
                    if (dimmerActionBean3 == null) {
                        kotlin.jvm.internal.j.y("dimmerActionInfo");
                        dimmerActionBean3 = null;
                    }
                    String value2 = lightModeAd.getValue();
                    kotlin.jvm.internal.j.g(value2, "mode.value");
                    dimmerActionBean3.setLongPress(value2);
                }
            }
            MediatorLiveData<DimmerActionBean> mediatorLiveDataU0 = td().U0();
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
        MediatorLiveData<DimmerActionBean> mediatorLiveDataU0 = td().U0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<DimmerActionBean, pf0.j> lVar = new yf0.l<DimmerActionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchCustomActionSettingFragment$subscribeToViewModel$1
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
                this.this$0.Ld(dimmerActionBean);
            }
        };
        mediatorLiveDataU0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchCustomActionSettingFragment.Gd(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f42935v.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_switch_custom_action_setting;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        Dd();
        Ed();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
