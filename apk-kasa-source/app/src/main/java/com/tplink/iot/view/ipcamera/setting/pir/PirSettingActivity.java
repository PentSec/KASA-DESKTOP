package com.tplink.iot.view.ipcamera.setting.pir;

import android.content.Context;
import android.content.Intent;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityPirSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel;
import com.tplink.iot.widget.PirRangeView;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.WakeUpConfig;
import com.tplink.libtapocameranetwork.model.WakeUpEnum;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: PirSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0012B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\u0012\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/pir/PirSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityPirSettingBinding;", "Landroid/view/View$OnClickListener;", "", "position", "allSteps", "Lpf0/j;", "kh", "getLayoutId", "initData", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/viewmodel/ipcamera/setting/pir/PirSettingViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/pir/PirSettingViewModel;", "mViewModel", "", "b", "Ljava/lang/Boolean;", "supportWakeupType", "<init>", "()V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PirSettingActivity extends IoTMVVMBaseActivity<ActivityPirSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private PirSettingViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f54573c = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Boolean supportWakeupType = Boolean.FALSE;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.pir.PirSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PirSettingActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/pir/PirSettingActivity$a;", "", "Landroid/content/Context;", "mContext", "", "deviceIdMD5", "", "supportWakeUpType", "Lpf0/j;", "a", "SUPPORT_WAKEUP_TYPE", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context mContext, String deviceIdMD5, boolean z11) {
            j.h(mContext, "mContext");
            j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(mContext, (Class<?>) PirSettingActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("support_wakeup_type", z11);
            mContext.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PirSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/setting/pir/PirSettingActivity$b", "Lcom/tplink/iot/widget/SmoothSeekbar$b;", "", "visibleProgress", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SmoothSeekbar.b {
        b() {
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            PirSettingActivity.this.kh(i11, 10);
            PirSettingActivity.hh(PirSettingActivity.this).f28714q.setText(String.valueOf(i11));
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void b(int i11) {
            PirSettingViewModel pirSettingViewModel = PirSettingActivity.this.mViewModel;
            if (pirSettingViewModel == null) {
                j.y("mViewModel");
                pirSettingViewModel = null;
            }
            pirSettingViewModel.W(i11 * 10);
        }
    }

    public static final /* synthetic */ ActivityPirSettingBinding hh(PirSettingActivity pirSettingActivity) {
        return pirSettingActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kh(int i11, int i12) {
        ViewGroup.LayoutParams layoutParams = getMBinding().f28714q.getLayoutParams();
        j.f(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        layoutParams2.setMarginStart(com.tplink.iot.Utils.j.a(this, 20.0f) + (((displayMetrics.widthPixels - com.tplink.iot.Utils.j.a(this, 48.0f)) * (i11 - 1)) / (i12 - 1)));
        getMBinding().f28714q.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f54573c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f54573c;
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
        return R.layout.activity_pir_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.supportWakeupType = Boolean.valueOf(getIntent().getBooleanExtra("support_wakeup_type", false));
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        setMDeviceIdMD5(stringExtra);
        PirSettingViewModel pirSettingViewModel = (PirSettingViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(PirSettingViewModel.class);
        this.mViewModel = pirSettingViewModel;
        if (pirSettingViewModel == null) {
            j.y("mViewModel");
            pirSettingViewModel = null;
        }
        pirSettingViewModel.Q();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        getMBinding().d(this);
        if (org.apache.commons.lang.b.d(this.supportWakeupType)) {
            setToolbarTitle(R.string.doorbell_wake_up_setting);
            getMBinding().f28720y.setText(R.string.doorbell_wakeup_sensitivity_descption);
            getMBinding().f28721z.setText(R.string.wake_up_sensitivity);
            getMBinding().f28703a.setVisibility(8);
            getMBinding().f28709g.setVisibility(8);
        } else {
            setToolbarTitle(R.string.wake_up_sensitivity);
            getMBinding().f28711k.setVisibility(8);
            getMBinding().f28709g.setVisibility(0);
        }
        getMBinding().f28713p.setVisibleProgressListener(new b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PirSettingViewModel pirSettingViewModel = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.ll_detect_wakeup_option) {
            PirSettingViewModel pirSettingViewModel2 = this.mViewModel;
            if (pirSettingViewModel2 == null) {
                j.y("mViewModel");
            } else {
                pirSettingViewModel = pirSettingViewModel2;
            }
            pirSettingViewModel.E(new WakeUpConfig(WakeUpEnum.DETECTION));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ll_doorbell_wakeup_option) {
            PirSettingViewModel pirSettingViewModel3 = this.mViewModel;
            if (pirSettingViewModel3 == null) {
                j.y("mViewModel");
            } else {
                pirSettingViewModel = pirSettingViewModel3;
            }
            pirSettingViewModel.E(new WakeUpConfig(WakeUpEnum.DOORBELL));
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityPirSettingBinding mBinding = getMBinding();
        PirSettingViewModel pirSettingViewModel = this.mViewModel;
        if (pirSettingViewModel == null) {
            j.y("mViewModel");
            pirSettingViewModel = null;
        }
        mBinding.e(pirSettingViewModel);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        PirSettingViewModel pirSettingViewModel = this.mViewModel;
        PirSettingViewModel pirSettingViewModel2 = null;
        if (pirSettingViewModel == null) {
            j.y("mViewModel");
            pirSettingViewModel = null;
        }
        MutableLiveData<Boolean> mutableLiveDataP = pirSettingViewModel.P();
        final l<Boolean, pf0.j> lVar = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.pir.PirSettingActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                j.g(it, "it");
                if (it.booleanValue()) {
                    TSnackbar.x(PirSettingActivity.this, R.string.common_operation_failed, -1).O();
                }
            }
        };
        mutableLiveDataP.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.pir.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PirSettingActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        PirSettingViewModel pirSettingViewModel3 = this.mViewModel;
        if (pirSettingViewModel3 == null) {
            j.y("mViewModel");
            pirSettingViewModel3 = null;
        }
        MediatorLiveData<Integer> mediatorLiveDataM = pirSettingViewModel3.M();
        final l<Integer, pf0.j> lVar2 = new l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.pir.PirSettingActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                PirSettingActivity.hh(PirSettingActivity.this).f28713p.setVisibleProgress(it.intValue() / 10);
                PirSettingActivity.this.kh(it.intValue() / 10, 10);
                PirSettingActivity.hh(PirSettingActivity.this).f28714q.setText(String.valueOf(it.intValue() / 10));
                PirRangeView pirRangeView = PirSettingActivity.hh(PirSettingActivity.this).f28703a;
                j.g(it, "it");
                pirRangeView.setSensitivityLevel(it.intValue());
            }
        };
        mediatorLiveDataM.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.pir.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PirSettingActivity.lh(lVar2, obj);
            }
        });
        if (org.apache.commons.lang.b.d(this.supportWakeupType)) {
            PirSettingViewModel pirSettingViewModel4 = this.mViewModel;
            if (pirSettingViewModel4 == null) {
                j.y("mViewModel");
            } else {
                pirSettingViewModel2 = pirSettingViewModel4;
            }
            MutableLiveData<Boolean> mutableLiveDataK = pirSettingViewModel2.K();
            final l<Boolean, pf0.j> lVar3 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.pir.PirSettingActivity.subscribeToViewModel.3
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                    invoke2(bool);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Boolean it) {
                    LinearLayout linearLayout = (LinearLayout) PirSettingActivity.this._$_findCachedViewById(oo.a.ll_sensitivity);
                    j.g(it, "it");
                    linearLayout.setVisibility(it.booleanValue() ? 0 : 8);
                }
            };
            mutableLiveDataK.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.pir.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PirSettingActivity.mh(lVar3, obj);
                }
            });
        }
    }
}
