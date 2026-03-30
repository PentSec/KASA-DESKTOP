package com.tplink.iot.kasadevices.kasatrv.view;

import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityKasaTrvSetChildProtectionBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVSetChildProtectionActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetChildProtectionActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSetChildProtectionBinding;", "", "getLayoutId", "Lpf0/j;", "setupDataBinding", "initView", "subscribeToViewModel", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "jh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSetChildProtectionActivity extends IoTMVVMBaseActivity<ActivityKasaTrvSetChildProtectionBinding> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f43394b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetChildProtectionActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVSetChildProtectionActivity kasaTRVSetChildProtectionActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSetChildProtectionActivity, new IoTViewModelFactory(kasaTRVSetChildProtectionActivity, kasaTRVSetChildProtectionActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    public static final /* synthetic */ ActivityKasaTrvSetChildProtectionBinding hh(KasaTRVSetChildProtectionActivity kasaTRVSetChildProtectionActivity) {
        return kasaTRVSetChildProtectionActivity.getMBinding();
    }

    private final TRVSettingsViewModel jh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(KasaTRVSetChildProtectionActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = this$0.getMBinding().f27781b;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.switchButton");
            com.tplink.iot.Utils.extension.z.f(tPSwitchCompat, 0L, 1, null);
            this$0.jh().D2(z11);
            f00.g.e(this$0.getMDeviceIdMD5(), z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(KasaTRVSetChildProtectionActivity this$0, ChildProtectionBean childProtectionBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f27781b.setChecked(childProtectionBean != null ? childProtectionBean.getEnable() : false);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43394b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43394b;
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
        return R.layout.activity_kasa_trv_set_child_protection;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_child_protection_title);
        LiveData<BaseALIoTDevice> liveDataJ = jh().J();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetChildProtectionActivity.initView.1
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
                if (es.g.c(baseALIoTDevice)) {
                    KasaTRVSetChildProtectionActivity.hh(KasaTRVSetChildProtectionActivity.this).f27782c.setText(KasaTRVSetChildProtectionActivity.this.getString(R.string.ke110_child_protection_hint));
                }
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.r5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetChildProtectionActivity.kh(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().f27781b.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.q5
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                KasaTRVSetChildProtectionActivity.lh(this.f43993a, compoundButton, z11, z12);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        jh().p1().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetChildProtectionActivity.mh(this.f43984a, (ChildProtectionBean) obj);
            }
        });
    }
}
