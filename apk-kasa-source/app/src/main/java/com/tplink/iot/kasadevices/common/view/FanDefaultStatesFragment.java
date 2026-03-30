package com.tplink.iot.kasadevices.common.view;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentFanDefaultStatesBinding;
import com.tplink.iot.devicefeature.defaultstates.IoTDefaultStatesViewModel;
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FanDefaultStatesFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b*\u0010+J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u001a\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u0006\u0010\u0011\u001a\u00020\u0005R\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006."}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/FanDefaultStatesFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentFanDefaultStatesBinding;", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "Lpf0/j;", "sd", "kd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "getLayoutId", "Zc", "initView", "rd", "i", "I", "mPosition", "k", "mFanRepowerLastStateRbId", "o", "mFanRepowerAlwaysOnRbId", "p", "mFanRepowerAlwaysOffRbId", "", "q", "Z", "isFanHasInit", "r", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "mFanCurDefaultStates", "", "s", "Ljava/lang/String;", "fanChildDeviceIdMd5", "Lcom/tplink/iot/devicefeature/defaultstates/IoTDefaultStatesViewModel;", "v", "Lcom/tplink/iot/devicefeature/defaultstates/IoTDefaultStatesViewModel;", "mFanViewModel", "<init>", "()V", "x", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FanDefaultStatesFragment extends IoTMVVMBaseFragment<FragmentFanDefaultStatesBinding> {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isFanHasInit;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private DefaultStatesBean mFanCurDefaultStates;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private IoTDefaultStatesViewModel mFanViewModel;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f42333w = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int mFanRepowerLastStateRbId = R.id.rb_fan_last_on_state;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int mFanRepowerAlwaysOnRbId = R.id.rb_fan_always_on;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int mFanRepowerAlwaysOffRbId = R.id.rb_fan_always_off;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String fanChildDeviceIdMd5 = "";

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.common.view.FanDefaultStatesFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FanDefaultStatesFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/FanDefaultStatesFragment$a;", "", "", "position", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/common/view/FanDefaultStatesFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final FanDefaultStatesFragment a(int position, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putInt("position", position);
            bundle.putString("device_id_md5", deviceIdMD5);
            FanDefaultStatesFragment fanDefaultStatesFragment = new FanDefaultStatesFragment();
            fanDefaultStatesFragment.setArguments(bundle);
            return fanDefaultStatesFragment;
        }

        private Companion() {
        }
    }

    private final DefaultStatesBean kd() {
        DefaultStatesBean defaultStatesBean = new DefaultStatesBean();
        DefaultStatesBean defaultStatesBean2 = this.mFanCurDefaultStates;
        String str = null;
        defaultStatesBean.setRePowerTypeCapability(defaultStatesBean2 != null ? defaultStatesBean2.getRePowerTypeCapability() : null);
        int checkedRadioButtonId = getMBinding().f32836f.getCheckedRadioButtonId();
        if (checkedRadioButtonId == this.mFanRepowerAlwaysOnRbId) {
            str = "always_on";
        } else if (checkedRadioButtonId == this.mFanRepowerAlwaysOffRbId) {
            str = DefaultStatesBean.REPOWER_CAPABILITY_ALWAYS_OFF;
        } else if (checkedRadioButtonId == this.mFanRepowerLastStateRbId) {
            str = "last_states";
        }
        defaultStatesBean.setRePowerType(str);
        defaultStatesBean.setRePowerSpeed(Integer.valueOf(getMBinding().f32831a.getLevel()));
        return defaultStatesBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(FanDefaultStatesFragment this$0, RadioGroup radioGroup, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FanSpeedLevelView fanSpeedLevelView = this$0.getMBinding().f32831a;
        kotlin.jvm.internal.j.g(fanSpeedLevelView, "mBinding.fanSpeedLevelView");
        fanSpeedLevelView.setVisibility(i11 == R.id.rb_fan_always_on ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void sd(com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            boolean r0 = r3.isFanHasInit
            if (r0 == 0) goto L8
            return
        L8:
            r0 = 1
            r3.isFanHasInit = r0
            r3.mFanCurDefaultStates = r4
            java.lang.Integer r1 = r4.getRePowerSpeed()
            androidx.databinding.ViewDataBinding r2 = r3.getMBinding()
            com.tplink.iot.databinding.FragmentFanDefaultStatesBinding r2 = (com.tplink.iot.databinding.FragmentFanDefaultStatesBinding) r2
            com.tplink.iot.devices.switches.widget.FanSpeedLevelView r2 = r2.f32831a
            if (r1 == 0) goto L1f
            int r0 = r1.intValue()
        L1f:
            r2.setLevel(r0)
            java.lang.String r4 = r4.getRePowerType()
            if (r4 == 0) goto L60
            int r0 = r4.hashCode()
            r1 = 1146581519(0x4457720f, float:861.78217)
            if (r0 == r1) goto L54
            r1 = 1184288575(0x4696cf3f, float:19303.623)
            if (r0 == r1) goto L48
            r1 = 2035499979(0x795343cb, float:6.8559353E34)
            if (r0 == r1) goto L3c
            goto L60
        L3c:
            java.lang.String r0 = "last_states"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L45
            goto L60
        L45:
            int r4 = r3.mFanRepowerLastStateRbId
            goto L61
        L48:
            java.lang.String r0 = "always_off"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L51
            goto L60
        L51:
            int r4 = r3.mFanRepowerAlwaysOffRbId
            goto L61
        L54:
            java.lang.String r0 = "always_on"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L5d
            goto L60
        L5d:
            int r4 = r3.mFanRepowerAlwaysOnRbId
            goto L61
        L60:
            r4 = -1
        L61:
            androidx.databinding.ViewDataBinding r0 = r3.getMBinding()
            com.tplink.iot.databinding.FragmentFanDefaultStatesBinding r0 = (com.tplink.iot.databinding.FragmentFanDefaultStatesBinding) r0
            android.widget.RadioGroup r0 = r0.f32836f
            r0.check(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.common.view.FanDefaultStatesFragment.sd(com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean):void");
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        super.Zc();
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel = this.mFanViewModel;
        if (ioTDefaultStatesViewModel == null) {
            kotlin.jvm.internal.j.y("mFanViewModel");
            ioTDefaultStatesViewModel = null;
        }
        LiveData<DefaultStatesBean> liveDataR = ioTDefaultStatesViewModel.r();
        final yf0.l<DefaultStatesBean, pf0.j> lVar = new yf0.l<DefaultStatesBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.common.view.FanDefaultStatesFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DefaultStatesBean defaultStatesBean) {
                invoke2(defaultStatesBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DefaultStatesBean defaultStatesBean) {
                this.this$0.sd(defaultStatesBean);
            }
        };
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FanDefaultStatesFragment.qd(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f42333w.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_fan_default_states;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        FragmentFanDefaultStatesBinding mBinding = getMBinding();
        TextView textView = mBinding.f32837g;
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel = this.mFanViewModel;
        if (ioTDefaultStatesViewModel == null) {
            kotlin.jvm.internal.j.y("mFanViewModel");
            ioTDefaultStatesViewModel = null;
        }
        textView.setText(ioTDefaultStatesViewModel.t());
        mBinding.f32836f.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.kasadevices.common.view.b
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                FanDefaultStatesFragment.pd(this.f42474a, radioGroup, i11);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position") : 0;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        Yc(string);
        String strValueOf = String.valueOf(qs.a.f87274a.f(getMDeviceIdMD5()));
        this.fanChildDeviceIdMd5 = strValueOf;
        this.mFanViewModel = (IoTDefaultStatesViewModel) ((AndroidViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, strValueOf)).get(IoTDefaultStatesViewModel.class));
        super.onViewCreated(view, bundle);
    }

    public final void rd() {
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel = this.mFanViewModel;
        if (ioTDefaultStatesViewModel == null) {
            kotlin.jvm.internal.j.y("mFanViewModel");
            ioTDefaultStatesViewModel = null;
        }
        ioTDefaultStatesViewModel.w(kd());
    }
}
