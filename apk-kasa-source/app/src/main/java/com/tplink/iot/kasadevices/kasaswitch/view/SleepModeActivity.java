package com.tplink.iot.kasadevices.kasaswitch.view;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivitySleepModeBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SleepModeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001bB\u0007¢\u0006\u0004\b \u0010!J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\"\u0010\u0019\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SleepModeActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySleepModeBinding;", "Lcom/tplink/libbaseui/base/widget/NumberPickerView$e;", "", "", "hh", "()[Ljava/lang/String;", "", "getLayoutId", "Lpf0/j;", "initView", "subscribeToViewModel", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onBackPressed", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "picker", "oldVal", "newVal", "ag", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "a", "Lpf0/f;", "ih", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SleepModeActivity extends IoTMVVMBaseActivity<ActivitySleepModeBinding> implements NumberPickerView.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f42900b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SleepModeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WiFiSwitchSettingsViewModel invoke() {
            SleepModeActivity sleepModeActivity = this.this$0;
            return (WiFiSwitchSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(sleepModeActivity, new IoTViewModelFactory(sleepModeActivity, sleepModeActivity.getMDeviceIdMD5())).get(WiFiSwitchSettingsViewModel.class));
        }
    });

    public static final /* synthetic */ ActivitySleepModeBinding fh(SleepModeActivity sleepModeActivity) {
        return sleepModeActivity.getMBinding();
    }

    private final String[] hh() {
        String[] strArr = new String[12];
        int i11 = 0;
        while (i11 < 12) {
            int i12 = i11 + 1;
            strArr[i11] = String.valueOf(i12 * 10);
            i11 = i12;
        }
        return strArr;
    }

    private final WiFiSwitchSettingsViewModel ih() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42900b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42900b;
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

    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
    public void ag(NumberPickerView numberPickerView, int i11, int i12) {
        getMBinding().f29760b.setText(getString(R.string.dimmer_settings_min, getMBinding().f29759a.getContentByCurrValue()));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_sleep_mode;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_shutdown_mode_title);
        ActivitySleepModeBinding mBinding = getMBinding();
        mBinding.f29759a.setHintText(getString(R.string.plug_time_unit_min));
        mBinding.f29759a.setSelectedTextColor(ContextCompat.getColor(this, R.color.text_black));
        mBinding.f29759a.setDisplayedValues(hh());
        mBinding.f29759a.setMinValue(0);
        mBinding.f29759a.setMaxValue(11);
        mBinding.f29759a.setOnValueChangeListenerInScrolling(this);
        ih().T0();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String contentByCurrValue = getMBinding().f29759a.getContentByCurrValue();
        kotlin.jvm.internal.j.g(contentByCurrValue, "mBinding.sleepModePicker.contentByCurrValue");
        ih().l1(Integer.parseInt(contentByCurrValue));
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "menu");
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == 16908332) {
            String contentByCurrValue = getMBinding().f29759a.getContentByCurrValue();
            kotlin.jvm.internal.j.g(contentByCurrValue, "mBinding.sleepModePicker.contentByCurrValue");
            ih().l1(Integer.parseInt(contentByCurrValue));
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<Integer> liveDataS0 = ih().S0();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SleepModeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                int iIntValue = (num.intValue() - 10) / 10;
                if (iIntValue < 0 || iIntValue > 11) {
                    return;
                }
                SleepModeActivity.fh(SleepModeActivity.this).f29760b.setText(SleepModeActivity.this.getString(R.string.dimmer_settings_min, String.valueOf(num)));
                SleepModeActivity.fh(SleepModeActivity.this).f29759a.setValue(iIntValue);
            }
        };
        liveDataS0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepModeActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
    }
}
