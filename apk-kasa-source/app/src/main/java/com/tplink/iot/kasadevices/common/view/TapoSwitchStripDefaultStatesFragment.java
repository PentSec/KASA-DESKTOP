package com.tplink.iot.kasadevices.common.view;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentDimmerDefaultStatesBinding;
import com.tplink.iot.databinding.LayoutDefaultStatesSettingKasaStyleBinding;
import com.tplink.iot.devicefeature.defaultstates.IoTDefaultStatesViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesStateBean;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TapoSwitchStripDefaultStatesFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b0\u00101J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u001a\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u0006\u0010\u0011\u001a\u00020\u0005R\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013R\u0014\u0010 \u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u0013R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.¨\u00064"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/TapoSwitchStripDefaultStatesFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentDimmerDefaultStatesBinding;", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "Lpf0/j;", "yd", "qd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "getLayoutId", "Zc", "initView", "ud", "i", "I", "mPosition", "k", "mDefaultStatesLastStatesRbId", "o", "mDefaultStatesCustomRbId", "p", "mRepowerAlwaysOnRbId", "q", "mRepowerAlwaysOffRbId", "r", "mRepowerLastStateRbId", "s", "mRepowerToggleStateRbId", "", "v", "Z", "isHasInit", "w", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "mCurDefaultStates", "", "x", "Ljava/lang/String;", "dimmerChildDeviceIdMd5", "Lcom/tplink/iot/devicefeature/defaultstates/IoTDefaultStatesViewModel;", "y", "Lcom/tplink/iot/devicefeature/defaultstates/IoTDefaultStatesViewModel;", "mDimmerViewModel", "<init>", "()V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoSwitchStripDefaultStatesFragment extends IoTMVVMBaseFragment<FragmentDimmerDefaultStatesBinding> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean isHasInit;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private DefaultStatesBean mCurDefaultStates;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private IoTDefaultStatesViewModel mDimmerViewModel;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Map<Integer, View> f42471z = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultStatesLastStatesRbId = R.id.rb_state_last;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultStatesCustomRbId = R.id.rb_state_custom;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int mRepowerAlwaysOnRbId = R.id.rb_re_power_state_always_on;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int mRepowerAlwaysOffRbId = R.id.rb_re_power_state_always_off;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int mRepowerLastStateRbId = R.id.rb_re_power_state_last_state;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int mRepowerToggleStateRbId = R.id.rb_re_power_state_toggle_state;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String dimmerChildDeviceIdMd5 = "";

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.common.view.TapoSwitchStripDefaultStatesFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TapoSwitchStripDefaultStatesFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/TapoSwitchStripDefaultStatesFragment$a;", "", "", "position", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/common/view/TapoSwitchStripDefaultStatesFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TapoSwitchStripDefaultStatesFragment a(int position, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putInt("position", position);
            bundle.putString("device_id_md5", deviceIdMD5);
            TapoSwitchStripDefaultStatesFragment tapoSwitchStripDefaultStatesFragment = new TapoSwitchStripDefaultStatesFragment();
            tapoSwitchStripDefaultStatesFragment.setArguments(bundle);
            return tapoSwitchStripDefaultStatesFragment;
        }

        private Companion() {
        }
    }

    private final DefaultStatesBean qd() {
        DefaultStatesBean defaultStatesBean = new DefaultStatesBean();
        DefaultStatesBean defaultStatesBean2 = this.mCurDefaultStates;
        String str = null;
        defaultStatesBean.setRePowerTypeCapability(defaultStatesBean2 != null ? defaultStatesBean2.getRePowerTypeCapability() : null);
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel = this.mDimmerViewModel;
        if (ioTDefaultStatesViewModel == null) {
            kotlin.jvm.internal.j.y("mDimmerViewModel");
            ioTDefaultStatesViewModel = null;
        }
        boolean z11 = false;
        if (ioTDefaultStatesViewModel.getIsSupportBrightness().get()) {
            int checkedRadioButtonId = getMBinding().f32667b.f37068c.getCheckedRadioButtonId();
            if (checkedRadioButtonId == this.mDefaultStatesLastStatesRbId) {
                defaultStatesBean.setType("last_states");
            } else if (checkedRadioButtonId == this.mDefaultStatesCustomRbId) {
                defaultStatesBean.setType("custom");
                DefaultStatesStateBean defaultStatesStateBean = new DefaultStatesStateBean();
                defaultStatesStateBean.setBrightness(getMBinding().f32666a.getBrightness());
                defaultStatesBean.setState(defaultStatesStateBean);
            }
            DefaultStatesBean defaultStatesBean3 = this.mCurDefaultStates;
            if (defaultStatesBean3 != null && defaultStatesBean3.isSupportRepowerType()) {
                z11 = true;
            }
            if (z11) {
                int checkedRadioButtonId2 = getMBinding().f32668c.f37809f.getCheckedRadioButtonId();
                if (checkedRadioButtonId2 == this.mRepowerAlwaysOnRbId) {
                    str = "always_on";
                } else if (checkedRadioButtonId2 == this.mRepowerAlwaysOffRbId) {
                    str = DefaultStatesBean.REPOWER_CAPABILITY_ALWAYS_OFF;
                } else if (checkedRadioButtonId2 == this.mRepowerLastStateRbId) {
                    str = "last_states";
                } else if (checkedRadioButtonId2 == this.mRepowerToggleStateRbId) {
                    str = "toggle_states";
                }
            }
            defaultStatesBean.setRePowerType(str);
        } else {
            int checkedRadioButtonId3 = getMBinding().f32668c.f37809f.getCheckedRadioButtonId();
            if (checkedRadioButtonId3 == this.mRepowerAlwaysOnRbId) {
                defaultStatesBean.setType("custom");
                DefaultStatesStateBean defaultStatesStateBean2 = new DefaultStatesStateBean();
                defaultStatesStateBean2.setOn(true);
                defaultStatesBean.setState(defaultStatesStateBean2);
            } else if (checkedRadioButtonId3 == this.mRepowerAlwaysOffRbId) {
                defaultStatesBean.setType("custom");
                DefaultStatesStateBean defaultStatesStateBean3 = new DefaultStatesStateBean();
                defaultStatesStateBean3.setOn(false);
                defaultStatesBean.setState(defaultStatesStateBean3);
            } else if (checkedRadioButtonId3 == this.mRepowerLastStateRbId) {
                defaultStatesBean.setType("last_states");
            } else if (checkedRadioButtonId3 == this.mRepowerToggleStateRbId) {
                defaultStatesBean.setType("toggle_states");
            }
        }
        return defaultStatesBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(TapoSwitchStripDefaultStatesFragment this$0, RadioGroup radioGroup, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        BulbBrightnessView2 bulbBrightnessView2 = this$0.getMBinding().f32666a;
        kotlin.jvm.internal.j.g(bulbBrightnessView2, "mBinding.brightnessSettingView");
        bulbBrightnessView2.setVisibility(i11 == R.id.rb_state_custom ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void yd(com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean r15) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.common.view.TapoSwitchStripDefaultStatesFragment.yd(com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean):void");
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        super.Zc();
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel = this.mDimmerViewModel;
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel2 = null;
        if (ioTDefaultStatesViewModel == null) {
            kotlin.jvm.internal.j.y("mDimmerViewModel");
            ioTDefaultStatesViewModel = null;
        }
        LiveData<DefaultStatesBean> liveDataR = ioTDefaultStatesViewModel.r();
        final yf0.l<DefaultStatesBean, pf0.j> lVar = new yf0.l<DefaultStatesBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.common.view.TapoSwitchStripDefaultStatesFragment$subscribeToViewModel$1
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
                this.this$0.yd(defaultStatesBean);
            }
        };
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoSwitchStripDefaultStatesFragment.sd(lVar, obj);
            }
        });
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel3 = this.mDimmerViewModel;
        if (ioTDefaultStatesViewModel3 == null) {
            kotlin.jvm.internal.j.y("mDimmerViewModel");
        } else {
            ioTDefaultStatesViewModel2 = ioTDefaultStatesViewModel3;
        }
        LiveData<List<Integer>> liveDataO = ioTDefaultStatesViewModel2.o();
        final yf0.l<List<? extends Integer>, pf0.j> lVar2 = new yf0.l<List<? extends Integer>, pf0.j>() { // from class: com.tplink.iot.kasadevices.common.view.TapoSwitchStripDefaultStatesFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends Integer> list) {
                invoke2((List<Integer>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<Integer> integers) {
                kotlin.jvm.internal.j.g(integers, "integers");
                if (!integers.isEmpty()) {
                    this.this$0.getMBinding().f32666a.setPresets(integers);
                } else {
                    this.this$0.getMBinding().f32666a.setDefaultPresets();
                }
            }
        };
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.j0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoSwitchStripDefaultStatesFragment.td(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f42471z.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_dimmer_default_states;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        FragmentDimmerDefaultStatesBinding mBinding = getMBinding();
        LayoutDefaultStatesSettingKasaStyleBinding layoutDefaultStatesSettingKasaStyleBinding = mBinding.f32667b;
        TextView textView = mBinding.f32670e;
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel = this.mDimmerViewModel;
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel2 = null;
        if (ioTDefaultStatesViewModel == null) {
            kotlin.jvm.internal.j.y("mDimmerViewModel");
            ioTDefaultStatesViewModel = null;
        }
        textView.setText(ioTDefaultStatesViewModel.p());
        TPRadioButton tPRadioButton = layoutDefaultStatesSettingKasaStyleBinding.f37067b;
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel3 = this.mDimmerViewModel;
        if (ioTDefaultStatesViewModel3 == null) {
            kotlin.jvm.internal.j.y("mDimmerViewModel");
            ioTDefaultStatesViewModel3 = null;
        }
        tPRadioButton.setText(ioTDefaultStatesViewModel3.q());
        TextView textView2 = mBinding.f32668c.f37810g;
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel4 = this.mDimmerViewModel;
        if (ioTDefaultStatesViewModel4 == null) {
            kotlin.jvm.internal.j.y("mDimmerViewModel");
            ioTDefaultStatesViewModel4 = null;
        }
        textView2.setText(ioTDefaultStatesViewModel4.t());
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel5 = this.mDimmerViewModel;
        if (ioTDefaultStatesViewModel5 == null) {
            kotlin.jvm.internal.j.y("mDimmerViewModel");
        } else {
            ioTDefaultStatesViewModel2 = ioTDefaultStatesViewModel5;
        }
        mBinding.d(ioTDefaultStatesViewModel2.getIsSupportBrightness());
        mBinding.f32667b.f37068c.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.kasadevices.common.view.h0
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                TapoSwitchStripDefaultStatesFragment.rd(this.f42486a, radioGroup, i11);
            }
        });
        mBinding.f32668c.f37805b.setText(getString(R.string.common_off));
        mBinding.f32668c.f37806c.setText(getString(R.string.common_on));
        mBinding.f32668c.f37807d.setText(getString(R.string.last_on_state));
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
        String strValueOf = String.valueOf(qs.a.f87274a.e(getMDeviceIdMD5()));
        this.dimmerChildDeviceIdMd5 = strValueOf;
        this.mDimmerViewModel = (IoTDefaultStatesViewModel) ((AndroidViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, strValueOf)).get(IoTDefaultStatesViewModel.class));
        super.onViewCreated(view, bundle);
    }

    public final void ud() {
        IoTDefaultStatesViewModel ioTDefaultStatesViewModel = this.mDimmerViewModel;
        if (ioTDefaultStatesViewModel == null) {
            kotlin.jvm.internal.j.y("mDimmerViewModel");
            ioTDefaultStatesViewModel = null;
        }
        ioTDefaultStatesViewModel.w(qd());
    }
}
