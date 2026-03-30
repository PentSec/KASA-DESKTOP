package com.tplink.iot.kasadevices.kasaswitch.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffState;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WiFiSwitchLightOnOffGraduallyKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0015J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006 "}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/WiFiSwitchLightOnOffGraduallyKasaStyleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initDataBinding", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "Landroid/view/View;", "v", "onClick", "subscribeToViewModel", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "a", "Lpf0/f;", "hh", "()Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "b", "I", "getON_REQUEST_CODE", "()I", "ON_REQUEST_CODE", "c", "getOFF_REQUEST_CODE", "OFF_REQUEST_CODE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchLightOnOffGraduallyKasaStyleActivity extends IoTMVVMBaseActivity<ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f43008d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<WiFiSwitchSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightOnOffGraduallyKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final WiFiSwitchSettingsViewModel invoke() {
            WiFiSwitchLightOnOffGraduallyKasaStyleActivity wiFiSwitchLightOnOffGraduallyKasaStyleActivity = this.this$0;
            return (WiFiSwitchSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(wiFiSwitchLightOnOffGraduallyKasaStyleActivity, new IoTViewModelFactory(wiFiSwitchLightOnOffGraduallyKasaStyleActivity, wiFiSwitchLightOnOffGraduallyKasaStyleActivity.getMDeviceIdMD5())).get(WiFiSwitchSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int ON_REQUEST_CODE = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int OFF_REQUEST_CODE = 2;

    public static final /* synthetic */ ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding fh(WiFiSwitchLightOnOffGraduallyKasaStyleActivity wiFiSwitchLightOnOffGraduallyKasaStyleActivity) {
        return wiFiSwitchLightOnOffGraduallyKasaStyleActivity.getMBinding();
    }

    private final WiFiSwitchSettingsViewModel hh() {
        return (WiFiSwitchSettingsViewModel) this.mViewModel.getValue();
    }

    private final void initDataBinding() {
        ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding mBinding = getMBinding();
        mBinding.e(hh());
        mBinding.d(this);
        mBinding.setLifecycleOwner(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43008d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43008d;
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
        return R.layout.activity_wifi_switch_light_on_off_gradually_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.fade_on_and_off);
        getMBinding().f30706a.getRightAnnotationTv().setText(getString(R.string.schedule_instant));
        getMBinding().f30707b.getRightAnnotationTv().setText(getString(R.string.schedule_instant));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_light_on_gradually) {
            WiFiSwitchLightDurationSetActivity.INSTANCE.b(this, getMDeviceIdMD5(), this.ON_REQUEST_CODE);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_light_off_gradually) {
            WiFiSwitchLightDurationSetActivity.INSTANCE.b(this, getMDeviceIdMD5(), this.OFF_REQUEST_CODE);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @CallSuper
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
        subscribeToViewModel();
        loadData();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<OnOffGraduallyInfoResult> liveDataR0 = hh().R0();
        final yf0.l<OnOffGraduallyInfoResult, pf0.j> lVar = new yf0.l<OnOffGraduallyInfoResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchLightOnOffGraduallyKasaStyleActivity.subscribeToViewModel.1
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
                    int iIntValue = (onOffGraduallyInfoResult == null || (on_state = onOffGraduallyInfoResult.getOn_state()) == null || (duration2 = on_state.getDuration()) == null) ? 1 : duration2.intValue();
                    if (iIntValue == 1) {
                        TextView rightAnnotationTv = WiFiSwitchLightOnOffGraduallyKasaStyleActivity.fh(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this).f30707b.getRightAnnotationTv();
                        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                        String string = WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this.getString(R.string.time_second);
                        kotlin.jvm.internal.j.g(string, "getString(R.string.time_second)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                        kotlin.jvm.internal.j.g(str, "format(format, *args)");
                        rightAnnotationTv.setText(str);
                    } else {
                        TextView rightAnnotationTv2 = WiFiSwitchLightOnOffGraduallyKasaStyleActivity.fh(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this).f30707b.getRightAnnotationTv();
                        kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
                        String string2 = WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this.getString(R.string.int_x_seconds);
                        kotlin.jvm.internal.j.g(string2, "getString(R.string.int_x_seconds)");
                        String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
                        rightAnnotationTv2.setText(str2);
                    }
                } else {
                    WiFiSwitchLightOnOffGraduallyKasaStyleActivity.fh(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this).f30707b.getRightAnnotationTv().setText(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this.getString(R.string.schedule_instant));
                }
                if (!((onOffGraduallyInfoResult == null || (off_state2 = onOffGraduallyInfoResult.getOff_state()) == null) ? false : kotlin.jvm.internal.j.c(off_state2.getEnable(), Boolean.TRUE))) {
                    WiFiSwitchLightOnOffGraduallyKasaStyleActivity.fh(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this).f30706a.getRightAnnotationTv().setText(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this.getString(R.string.schedule_instant));
                    return;
                }
                int iIntValue2 = (onOffGraduallyInfoResult == null || (off_state = onOffGraduallyInfoResult.getOff_state()) == null || (duration = off_state.getDuration()) == null) ? 1 : duration.intValue();
                if (iIntValue2 == 1) {
                    TextView rightAnnotationTv3 = WiFiSwitchLightOnOffGraduallyKasaStyleActivity.fh(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this).f30706a.getRightAnnotationTv();
                    kotlin.jvm.internal.p pVar3 = kotlin.jvm.internal.p.f81172a;
                    String string3 = WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this.getString(R.string.time_second);
                    kotlin.jvm.internal.j.g(string3, "getString(R.string.time_second)");
                    String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2)}, 1));
                    kotlin.jvm.internal.j.g(str3, "format(format, *args)");
                    rightAnnotationTv3.setText(str3);
                    return;
                }
                TextView rightAnnotationTv4 = WiFiSwitchLightOnOffGraduallyKasaStyleActivity.fh(WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this).f30706a.getRightAnnotationTv();
                kotlin.jvm.internal.p pVar4 = kotlin.jvm.internal.p.f81172a;
                String string4 = WiFiSwitchLightOnOffGraduallyKasaStyleActivity.this.getString(R.string.int_x_seconds);
                kotlin.jvm.internal.j.g(string4, "getString(R.string.int_x_seconds)");
                String str4 = String.format(string4, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2)}, 1));
                kotlin.jvm.internal.j.g(str4, "format(format, *args)");
                rightAnnotationTv4.setText(str4);
            }
        };
        liveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.t1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchLightOnOffGraduallyKasaStyleActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
    }
}
