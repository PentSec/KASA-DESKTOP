package com.tplink.iot.kasadevices.powerstrip.view;

import android.content.Intent;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.hellotp.features.device.DevicePowerButtonView2;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.databinding.FragmentPowerStripChildPlugKasauiBinding;
import com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment;
import com.tplink.iot.kasadevices.common.DeviceBackgroundResolver;
import com.tplink.iot.kasadevices.common.feature.AwayModeKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.RuntimeKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.ScheduleListKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.TimerKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.UsageKasaStyleActivity;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;

/* JADX INFO: compiled from: PowerStripChildPlugFragmentKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u00015B\u0007¢\u0006\u0004\b2\u00103J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0012\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0006\u0010\u001a\u001a\u00020\u0005J\b\u0010\u001b\u001a\u00020\u0005H\u0014J\b\u0010\u001d\u001a\u00020\u001cH\u0014J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001cH\u0016J \u0010&\u001a\u00020\u00052\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00066"}, d2 = {"Lcom/tplink/iot/kasadevices/powerstrip/view/PowerStripChildPlugFragmentKasaUi;", "Lcom/tplink/iot/devices/powerstrip/view/PowerStripChildDeviceBaseFragment;", "Lcom/tplink/iot/databinding/FragmentPowerStripChildPlugKasauiBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", "Lpf0/j;", "Yc", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "pd", "kd", "", "isOn", "inProgress", "cd", "animate", "Zc", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "Vc", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "view", "onViewCreated", "initView", "Jc", "", "getLayoutId", "v", "onClick", "identifier", "r7", "Ljava/lang/Class;", "activity", "", "deviceIdMD5", "Wc", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "g", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "powerButtonView", "i", "Z", "mIsToggleFromUser", "Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;", "k", "Lcom/tplink/iot/kasadevices/common/DeviceBackgroundResolver;", "deviceBackgroundResolver", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class PowerStripChildPlugFragmentKasaUi extends PowerStripChildDeviceBaseFragment<FragmentPowerStripChildPlugKasauiBinding> implements View.OnClickListener, MultiFeaturesGridView.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private DevicePowerButtonView2 powerButtonView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsToggleFromUser;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private DeviceBackgroundResolver deviceBackgroundResolver;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f44759o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.powerstrip.view.PowerStripChildPlugFragmentKasaUi$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerStripChildPlugFragmentKasaUi.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/kasadevices/powerstrip/view/PowerStripChildPlugFragmentKasaUi$a;", "", "", "deviceIdMD5", "parentDeviceIdMD5", "Lcom/tplink/iot/kasadevices/powerstrip/view/PowerStripChildPlugFragmentKasaUi;", "a", "", "FEATURE_AWAY_MODE", "I", "FEATURE_RUNTIME", "FEATURE_SCHEDULE", "FEATURE_TIMER", "", "SPOTLIGHT_SCALE", "F", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PowerStripChildPlugFragmentKasaUi a(String deviceIdMD5, String parentDeviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(parentDeviceIdMD5, "parentDeviceIdMD5");
            PowerStripChildPlugFragmentKasaUi powerStripChildPlugFragmentKasaUi = new PowerStripChildPlugFragmentKasaUi();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putString("parent_device_id_md5", parentDeviceIdMD5);
            powerStripChildPlugFragmentKasaUi.setArguments(bundle);
            return powerStripChildPlugFragmentKasaUi;
        }

        private Companion() {
        }
    }

    private final List<MultiFeaturesGridView.FeatureData> Vc() {
        return r.n(new MultiFeaturesGridView.FeatureData(R.drawable.ic_schedule, R.string.plug_schedule, 0, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_timer, R.string.plug_timer, 2, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_away, R.string.plug_mode_away, 1, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_runtime_switch, R.string.plug_runtime, 3, null, 8, null));
    }

    private final void Yc() {
        List<MultiFeaturesGridView.FeatureData> listVc = Vc();
        int i11 = listVc.size() != 4 ? 3 : 4;
        MultiFeaturesGridView multiFeaturesGridView = ((FragmentPowerStripChildPlugKasauiBinding) this.f40715f).f33871c;
        multiFeaturesGridView.f(i11);
        multiFeaturesGridView.setFeatureData(listVc);
        multiFeaturesGridView.setOnFeatureItemClickListener(this);
    }

    private final void Zc(boolean z11, boolean z12) {
        cd(z11, false);
        if (z12) {
            ((FragmentPowerStripChildPlugKasauiBinding) this.f40715f).f33872d.a(z11);
        } else {
            ((FragmentPowerStripChildPlugKasauiBinding) this.f40715f).f33872d.setFullScreenLight(z11);
        }
    }

    private final void cd(boolean z11, boolean z12) {
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerButtonView;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setPowerState(z11);
        }
        DevicePowerButtonView2 devicePowerButtonView22 = this.powerButtonView;
        if (devicePowerButtonView22 != null) {
            devicePowerButtonView22.B(z12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kd() {
        BaseALIoTDevice baseALIoTDevice = this.f40714e;
        if (baseALIoTDevice != null) {
            DeviceBackgroundResolver deviceBackgroundResolver = this.deviceBackgroundResolver;
            StateListDrawable stateListDrawableD = deviceBackgroundResolver != null ? deviceBackgroundResolver.d(EnumDeviceType.fromType(baseALIoTDevice.getDeviceType()), EnumIoTAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel()) : null;
            if (stateListDrawableD != null) {
                ((FragmentPowerStripChildPlugKasauiBinding) this.f40715f).f33870b.setImageDrawable(stateListDrawableD);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pd(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        boolean zIsDeviceOn = baseALIoTDevice.isDeviceOn();
        Zc(zIsDeviceOn, this.mIsToggleFromUser);
        ((FragmentPowerStripChildPlugKasauiBinding) this.f40715f).f33870b.setActivated(zIsDeviceOn);
        this.mIsToggleFromUser = false;
        this.f40710a.X0().postValue(Boolean.TRUE);
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment
    protected void Jc() {
        MediatorLiveData<BaseALIoTDevice> mediatorLiveDataS = this.f40711b.s();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripChildPlugFragmentKasaUi$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                ((PowerStripChildDeviceBaseFragment) this.this$0).f40714e = baseALIoTDevice;
                this.this$0.pd(baseALIoTDevice);
            }
        };
        mediatorLiveDataS.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripChildPlugFragmentKasaUi.gd(lVar, obj);
            }
        });
        LiveData<String> liveDataR = this.f40711b.r();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripChildPlugFragmentKasaUi$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                this.this$0.kd();
            }
        };
        liveDataR.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripChildPlugFragmentKasaUi.jd(lVar2, obj);
            }
        });
    }

    public void Wc(Class<?> cls, String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent(activity, cls);
            intent.putExtra("device_id_md5", str);
            activity.startActivity(intent);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f44759o.clear();
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_power_strip_child_plug_kasaui;
    }

    public final void initView() {
        View view = ((FragmentPowerStripChildPlugKasauiBinding) this.f40715f).f33869a;
        DevicePowerButtonView2 devicePowerButtonView2 = view instanceof DevicePowerButtonView2 ? (DevicePowerButtonView2) view : null;
        this.powerButtonView = devicePowerButtonView2;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.button_power) {
            BaseALIoTDevice baseALIoTDevice = this.f40714e;
            boolean z11 = false;
            if (baseALIoTDevice != null && !baseALIoTDevice.isDeviceOn()) {
                z11 = true;
            }
            cd(z11, true);
            this.f40711b.z(z11);
            this.mIsToggleFromUser = true;
            if (z.a(this.f40714e, EnumOverheatStatus.COOL_DOWN)) {
                BaseALIoTDevice baseALIoTDevice2 = this.f40714e;
                z.o(baseALIoTDevice2 != null ? baseALIoTDevice2.getDeviceId() : null);
            }
        }
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.deviceBackgroundResolver = new DeviceBackgroundResolver(requireContext());
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.devices.powerstrip.view.PowerStripChildDeviceBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        Yc();
    }

    @Override // com.tplink.iot.widget.viewgroup.MultiFeaturesGridView.e
    public void r7(int i11) {
        if (i11 == 0) {
            ScheduleListKasaStyleActivity.nh(requireContext(), this.f40713d, false);
            return;
        }
        if (i11 == 1) {
            Wc(AwayModeKasaStyleActivity.class, this.f40713d);
            return;
        }
        if (i11 == 2) {
            Wc(TimerKasaStyleActivity.class, this.f40713d);
        } else {
            if (i11 != 3) {
                return;
            }
            if (so.a.h(this.f40713d, EnumIoTComponent.ENERGY_MONITORING)) {
                UsageKasaStyleActivity.qh(getContext(), this.f40713d);
            } else {
                RuntimeKasaStyleActivity.mh(getContext(), this.f40713d);
            }
        }
    }
}
