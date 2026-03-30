package com.tplink.iot.devices.trv.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityTrvSetRemoveScaleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.RemoveScaleInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.RemoveScaleStatusResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TRVSetRemoveScaleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\u000f\u001a\u00020\u0003H\u0014R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSetRemoveScaleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTrvSetRemoveScaleBinding;", "Lpf0/j;", "nh", "kh", "lh", "", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onDestroy", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "mh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "", "b", "Z", "mIsClearing", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSetRemoveScaleActivity extends IoTMVVMBaseActivity<ActivityTrvSetRemoveScaleBinding> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean mIsClearing;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f41630c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.devices.trv.view.TRVSetRemoveScaleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            TRVSetRemoveScaleActivity tRVSetRemoveScaleActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(tRVSetRemoveScaleActivity, new IoTViewModelFactory(tRVSetRemoveScaleActivity, tRVSetRemoveScaleActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    private final void kh() {
        if (this.mIsClearing) {
            return;
        }
        this.mIsClearing = true;
        ActivityTrvSetRemoveScaleBinding mBinding = getMBinding();
        mBinding.f30351e.setAlpha(0.5f);
        mBinding.f30352f.setEnabled(false);
        mBinding.f30353g.setAlpha(0.5f);
        mBinding.f30353g.setEnabled(false);
        TPCircleProgressBar circleProgressBar = mBinding.f30347a;
        kotlin.jvm.internal.j.g(circleProgressBar, "circleProgressBar");
        circleProgressBar.setVisibility(0);
        mBinding.f30347a.h();
    }

    private final void lh() {
        if (this.mIsClearing) {
            this.mIsClearing = false;
            ActivityTrvSetRemoveScaleBinding mBinding = getMBinding();
            mBinding.f30351e.setAlpha(1.0f);
            mBinding.f30352f.setEnabled(true);
            mBinding.f30353g.setAlpha(1.0f);
            mBinding.f30353g.setEnabled(true);
            TPCircleProgressBar circleProgressBar = mBinding.f30347a;
            kotlin.jvm.internal.j.g(circleProgressBar, "circleProgressBar");
            circleProgressBar.setVisibility(8);
            mBinding.f30347a.i();
        }
    }

    private final TRVSettingsViewModel mh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    private final void nh() {
        kh();
        mh().y2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TRVSetRemoveScaleActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = this$0.getMBinding().f30352f;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.switchButton");
            com.tplink.iot.Utils.extension.z.f(tPSwitchCompat, 0L, 1, null);
            this$0.mh().C2(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(TRVSetRemoveScaleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.nh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(TRVSetRemoveScaleActivity this$0, RemoveScaleInfoBean removeScaleInfoBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (removeScaleInfoBean == null) {
            return;
        }
        this$0.getMBinding().f30352f.setChecked(removeScaleInfoBean.getAuto());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(TRVSetRemoveScaleActivity this$0, RemoveScaleStatusResult removeScaleStatusResult) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (removeScaleStatusResult == null) {
            return;
        }
        if (removeScaleStatusResult.getStatus() == 1) {
            this$0.kh();
        } else {
            this$0.lh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(TRVSetRemoveScaleActivity this$0, p20.a aVar) {
        Boolean bool;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || (bool = (Boolean) aVar.a()) == null || bool.booleanValue()) {
            return;
        }
        com.tplink.iot.Utils.extension.l.l(this$0, null, 1, null);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41630c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41630c;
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
        return R.layout.activity_trv_set_remove_scale;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_remove_scale_title);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mh().f1();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        mh().b1();
        super.onDestroy();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        ActivityTrvSetRemoveScaleBinding mBinding = getMBinding();
        mBinding.f30347a.setProgressBarColor(getResources().getColor(R.color.common_iot_main_blue));
        mBinding.f30352f.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devices.trv.view.z
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                TRVSetRemoveScaleActivity.oh(this.f41748a, compoundButton, z11, z12);
            }
        });
        mBinding.f30353g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.trv.view.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TRVSetRemoveScaleActivity.ph(this.f41682a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        mh().L1().observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetRemoveScaleActivity.qh(this.f41684a, (RemoveScaleInfoBean) obj);
            }
        });
        mh().M1().observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetRemoveScaleActivity.rh(this.f41686a, (RemoveScaleStatusResult) obj);
            }
        });
        mh().K1().observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetRemoveScaleActivity.sh(this.f41704a, (p20.a) obj);
            }
        });
    }
}
