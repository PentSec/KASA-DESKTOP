package com.tplink.iot.kasadevices.common.view;

import android.view.MenuItem;
import android.view.View;
import android.widget.RadioGroup;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityIotDefaultStatesKasaStyleBinding;
import com.tplink.iot.databinding.LayoutDefaultStatesSettingKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devicefeature.defaultstates.IoTDefaultStatesViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesStateBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TapoIoTDefaultStatesActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b*\u0010+J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012R\u0016\u0010 \u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/TapoIoTDefaultStatesActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityIotDefaultStatesKasaStyleBinding;", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "Lpf0/j;", "oh", "kh", "", "getLayoutId", "initView", "subscribeToViewModel", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "onBackPressed", "a", "I", "mDefaultStatesLastStatesRbId", "b", "mDefaultStatesCustomRbId", "c", "mRepowerAlwaysOnRbId", "d", "mRepowerAlwaysOffRbId", "e", "mRepowerLastStateRbId", "f", "mRepowerToggleStateRbId", "g", "Z", "isHasInit", "i", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "mCurDefaultStates", "Lcom/tplink/iot/devicefeature/defaultstates/IoTDefaultStatesViewModel;", "k", "Lpf0/f;", "lh", "()Lcom/tplink/iot/devicefeature/defaultstates/IoTDefaultStatesViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoIoTDefaultStatesActivity extends IoTMVVMBaseActivity<ActivityIotDefaultStatesKasaStyleBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isHasInit;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DefaultStatesBean mCurDefaultStates;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f42384o = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultStatesLastStatesRbId = R.id.rb_state_last;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultStatesCustomRbId = R.id.rb_state_custom;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int mRepowerAlwaysOnRbId = R.id.rb_re_power_state_always_on;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int mRepowerAlwaysOffRbId = R.id.rb_re_power_state_always_off;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int mRepowerLastStateRbId = R.id.rb_re_power_state_last_state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int mRepowerToggleStateRbId = R.id.rb_re_power_state_toggle_state;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<IoTDefaultStatesViewModel>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDefaultStatesActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final IoTDefaultStatesViewModel invoke() {
            TapoIoTDefaultStatesActivity tapoIoTDefaultStatesActivity = this.this$0;
            return (IoTDefaultStatesViewModel) ((AndroidViewModel) new ViewModelProvider(tapoIoTDefaultStatesActivity, new IoTViewModelFactory(tapoIoTDefaultStatesActivity, tapoIoTDefaultStatesActivity.getMDeviceIdMD5())).get(IoTDefaultStatesViewModel.class));
        }
    });

    public static final /* synthetic */ ActivityIotDefaultStatesKasaStyleBinding hh(TapoIoTDefaultStatesActivity tapoIoTDefaultStatesActivity) {
        return tapoIoTDefaultStatesActivity.getMBinding();
    }

    private final DefaultStatesBean kh() {
        DefaultStatesBean defaultStatesBean = new DefaultStatesBean();
        DefaultStatesBean defaultStatesBean2 = this.mCurDefaultStates;
        String str = null;
        defaultStatesBean.setRePowerTypeCapability(defaultStatesBean2 != null ? defaultStatesBean2.getRePowerTypeCapability() : null);
        boolean z11 = false;
        if (lh().getIsSupportBrightness().get()) {
            int checkedRadioButtonId = getMBinding().f27175b.f37068c.getCheckedRadioButtonId();
            if (checkedRadioButtonId == this.mDefaultStatesLastStatesRbId) {
                defaultStatesBean.setType("last_states");
            } else if (checkedRadioButtonId == this.mDefaultStatesCustomRbId) {
                defaultStatesBean.setType("custom");
                DefaultStatesStateBean defaultStatesStateBean = new DefaultStatesStateBean();
                defaultStatesStateBean.setBrightness(getMBinding().f27174a.getBrightness());
                defaultStatesBean.setState(defaultStatesStateBean);
            }
            DefaultStatesBean defaultStatesBean3 = this.mCurDefaultStates;
            if (defaultStatesBean3 != null && defaultStatesBean3.isSupportRepowerType()) {
                z11 = true;
            }
            if (z11) {
                int checkedRadioButtonId2 = getMBinding().f27176c.f37809f.getCheckedRadioButtonId();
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
            int checkedRadioButtonId3 = getMBinding().f27176c.f37809f.getCheckedRadioButtonId();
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

    private final IoTDefaultStatesViewModel lh() {
        return (IoTDefaultStatesViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(TapoIoTDefaultStatesActivity this$0, RadioGroup radioGroup, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        BulbBrightnessView2 bulbBrightnessView2 = this$0.getMBinding().f27174a;
        kotlin.jvm.internal.j.g(bulbBrightnessView2, "mBinding.brightnessSettingView");
        bulbBrightnessView2.setVisibility(i11 == R.id.rb_state_custom ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void oh(com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean r15) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.common.view.TapoIoTDefaultStatesActivity.oh(com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42384o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42384o;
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
        return R.layout.activity_iot_default_states_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.bulb_settings_default_state);
        ActivityIotDefaultStatesKasaStyleBinding mBinding = getMBinding();
        LayoutDefaultStatesSettingKasaStyleBinding layoutDefaultStatesSettingKasaStyleBinding = mBinding.f27175b;
        mBinding.f27177d.setText(lh().p());
        layoutDefaultStatesSettingKasaStyleBinding.f37067b.setText(lh().q());
        mBinding.f27176c.f37810g.setText(lh().t());
        mBinding.d(lh().getIsSupportBrightness());
        mBinding.f27175b.f37068c.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.kasadevices.common.view.m
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                TapoIoTDefaultStatesActivity.mh(this.f42493a, radioGroup, i11);
            }
        });
        if (qs.a.f87274a.i(getMDeviceIdMD5())) {
            mBinding.f27176c.f37807d.setText(getString(R.string.last_on_state));
            mBinding.f27176c.f37806c.setText(getString(R.string.common_on));
            mBinding.f27176c.f37805b.setText(getString(R.string.common_off));
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        lh().w(kh());
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        lh().w(kh());
        finish();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<DefaultStatesBean> liveDataR = lh().r();
        final yf0.l<DefaultStatesBean, pf0.j> lVar = new yf0.l<DefaultStatesBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDefaultStatesActivity.subscribeToViewModel.1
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
                TapoIoTDefaultStatesActivity.this.oh(defaultStatesBean);
            }
        };
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoIoTDefaultStatesActivity.nh(lVar, obj);
            }
        });
        LiveData<List<Integer>> liveDataO = lh().o();
        final yf0.l<List<? extends Integer>, pf0.j> lVar2 = new yf0.l<List<? extends Integer>, pf0.j>() { // from class: com.tplink.iot.kasadevices.common.view.TapoIoTDefaultStatesActivity.subscribeToViewModel.2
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
                    TapoIoTDefaultStatesActivity.hh(TapoIoTDefaultStatesActivity.this).f27174a.setPresets(integers);
                } else {
                    TapoIoTDefaultStatesActivity.hh(TapoIoTDefaultStatesActivity.this).f27174a.setDefaultPresets();
                }
            }
        };
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoIoTDefaultStatesActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
    }
}
