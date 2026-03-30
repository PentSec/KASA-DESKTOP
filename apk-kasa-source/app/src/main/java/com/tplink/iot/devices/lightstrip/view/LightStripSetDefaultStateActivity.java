package com.tplink.iot.devices.lightstrip.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityLightStripSetDefaultStateBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesStateBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightStripSetDefaultStateActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b/\u00100J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0017J\b\u0010\u0010\u001a\u00020\u0006H\u0017J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\"\u0010\u001c\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0016R\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripSetDefaultStateActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityLightStripSetDefaultStateBinding;", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton$a;", "", "visible", "Lpf0/j;", "lh", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "defaultStates", "mh", "isCustom", "jh", "gh", "", "getLayoutId", "initView", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "subscribeToViewModel", "Landroid/widget/CompoundButton;", "button", "isChecked", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripSettingsViewModel;", "a", "Lpf0/f;", "ih", "()Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment;", "b", "hh", "()Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment;", "mLightEffectsFragment", "c", "Z", "mInit", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "d", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "mLightStripDevice", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripSetDefaultStateActivity extends IoTMVVMBaseActivity<ActivityLightStripSetDefaultStateBinding> implements TPRadioButton.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean mInit;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private IoTLightStripDevice mLightStripDevice;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f40260e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<LightStripSettingsViewModel>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripSetDefaultStateActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightStripSettingsViewModel invoke() {
            LightStripSetDefaultStateActivity lightStripSetDefaultStateActivity = this.this$0;
            return (LightStripSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(lightStripSetDefaultStateActivity, new IoTViewModelFactory(lightStripSetDefaultStateActivity, lightStripSetDefaultStateActivity.getMDeviceIdMD5())).get(LightStripSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLightEffectsFragment = kotlin.b.b(new yf0.a<LightStripLightSettingsFragment>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripSetDefaultStateActivity$mLightEffectsFragment$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightStripLightSettingsFragment invoke() {
            LightStripLightSettingsFragment lightStripLightSettingsFragmentA = LightStripLightSettingsFragment.INSTANCE.a(this.this$0.getMDeviceIdMD5(), 2, null);
            lightStripLightSettingsFragmentA.Wd(false);
            return lightStripLightSettingsFragmentA;
        }
    });

    private final DefaultStatesBean gh() {
        DefaultStatesBean defaultStatesBean = new DefaultStatesBean();
        boolean z11 = getMBinding().f28052d.getCheckedRadioButtonId() == R.id.rb_state_custom;
        defaultStatesBean.setType(z11 ? "custom" : "last_states");
        if (z11) {
            defaultStatesBean.setState(new DefaultStatesStateBean(hh().sd()));
        }
        return defaultStatesBean;
    }

    private final LightStripLightSettingsFragment hh() {
        return (LightStripLightSettingsFragment) this.mLightEffectsFragment.getValue();
    }

    private final LightStripSettingsViewModel ih() {
        return (LightStripSettingsViewModel) this.mViewModel.getValue();
    }

    private final void jh(boolean z11) {
        IoTLightStripDevice ioTLightStripDevice;
        Integer num;
        if (z11 || (ioTLightStripDevice = this.mLightStripDevice) == null) {
            return;
        }
        LightStateBean lightStateBean = new LightStateBean(ioTLightStripDevice.getHue(), ioTLightStripDevice.getSaturation(), ioTLightStripDevice.getColorTemp(), ioTLightStripDevice.getBrightness());
        LightingEffectData lightingEffectData = ioTLightStripDevice.getLightingEffectData();
        boolean z12 = false;
        if (lightingEffectData != null && (num = lightingEffectData.enable) != null && num.intValue() == 1) {
            z12 = true;
        }
        if (z12) {
            lightStateBean.setLightingEffectData(ioTLightStripDevice.getLightingEffectData());
        }
        hh().Sd(lightStateBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(LightStripSetDefaultStateActivity this$0, IoTLightStripDevice ioTLightStripDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLightStripDevice = ioTLightStripDevice;
        DefaultStatesBean defaultStates = ioTLightStripDevice != null ? ioTLightStripDevice.getDefaultStates() : null;
        if (defaultStates == null || this$0.mInit) {
            return;
        }
        this$0.mInit = true;
        this$0.mh(defaultStates);
    }

    private final void lh(boolean z11) {
        FrameLayout frameLayout = getMBinding().f28049a;
        kotlin.jvm.internal.j.g(frameLayout, "mBinding.fragmentContainer");
        frameLayout.setVisibility(z11 ? 0 : 8);
    }

    private final void mh(DefaultStatesBean defaultStatesBean) {
        boolean zC = kotlin.jvm.internal.j.c(defaultStatesBean.getType(), "custom");
        getMBinding().f28052d.check(zC ? R.id.rb_state_custom : R.id.rb_state_last);
        if (zC) {
            hh().Sd(defaultStatesBean.getLightState());
        }
        lh(zC);
        jh(zC);
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        lh(getMBinding().f28050b.isChecked());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40260e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40260e;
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
    @LayoutRes
    public int getLayoutId() {
        return R.layout.activity_light_strip_set_default_state;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void initView() {
        setToolbarTitle(R.string.bulb_settings_default_state);
        getMBinding().f28051c.setOnCheckedChangeListener(this);
        getMBinding().f28050b.setOnCheckedChangeListener(this);
        getSupportFragmentManager().beginTransaction().add(R.id.fragment_container, hh()).commit();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_save) {
            DefaultStatesBean defaultStatesBeanGh = gh();
            ih().G0(defaultStatesBeanGh);
            uo.c.b(getMDeviceIdMD5(), defaultStatesBeanGh);
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        ih().w0().observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripSetDefaultStateActivity.kh(this.f40482a, (IoTLightStripDevice) obj);
            }
        });
    }
}
