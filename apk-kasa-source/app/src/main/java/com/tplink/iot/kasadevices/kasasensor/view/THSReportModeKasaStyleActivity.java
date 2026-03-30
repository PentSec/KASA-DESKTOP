package com.tplink.iot.kasadevices.kasasensor.view;

import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityThsReportModeKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.ths.viewmodel.THSReportModeViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.THSReportMode;
import com.tplink.libtpnetwork.enumerate.EnumTHSReportMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: THSReportModeKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\"\u0010\u0014\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/THSReportModeKasaStyleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityThsReportModeKasaStyleBinding;", "Lpf0/j;", "nh", "", "getLayoutId", "initView", "subscribeToViewModel", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "onBackPressed", "a", "Z", "jh", "()Z", "oh", "(Z)V", "mIsHighSensitivity", "Lcom/tplink/iot/devices/ths/viewmodel/THSReportModeViewModel;", "b", "Lpf0/f;", "kh", "()Lcom/tplink/iot/devices/ths/viewmodel/THSReportModeViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSReportModeKasaStyleActivity extends IoTMVVMBaseActivity<ActivityThsReportModeKasaStyleBinding> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f42739c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mIsHighSensitivity = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<THSReportModeViewModel>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.THSReportModeKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final THSReportModeViewModel invoke() {
            THSReportModeKasaStyleActivity tHSReportModeKasaStyleActivity = this.this$0;
            return (THSReportModeViewModel) ((AndroidViewModel) new ViewModelProvider(tHSReportModeKasaStyleActivity, new IoTViewModelFactory(tHSReportModeKasaStyleActivity, tHSReportModeKasaStyleActivity.getMDeviceIdMD5())).get(THSReportModeViewModel.class));
        }
    });

    public static final /* synthetic */ ActivityThsReportModeKasaStyleBinding hh(THSReportModeKasaStyleActivity tHSReportModeKasaStyleActivity) {
        return tHSReportModeKasaStyleActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(ActivityThsReportModeKasaStyleBinding this_apply, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this_apply.f30255a.setVisibility(0);
        this_apply.f30256b.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(ActivityThsReportModeKasaStyleBinding this_apply, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this_apply.f30255a.setVisibility(4);
        this_apply.f30256b.setVisibility(0);
    }

    private final void nh() {
        if (this.mIsHighSensitivity == (getMBinding().f30255a.getVisibility() == 0)) {
            return;
        }
        kh().q(getMBinding().f30255a.getVisibility() == 0 ? EnumTHSReportMode.HIGH_SENSITIVITY : EnumTHSReportMode.LONG_BATTERY_LIFE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42739c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42739c;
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
        return R.layout.activity_ths_report_mode_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        final ActivityThsReportModeKasaStyleBinding mBinding = getMBinding();
        mBinding.f30257c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasasensor.view.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSReportModeKasaStyleActivity.lh(mBinding, view);
            }
        });
        mBinding.f30258d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasasensor.view.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSReportModeKasaStyleActivity.mh(mBinding, view);
            }
        });
    }

    /* JADX INFO: renamed from: jh, reason: from getter */
    public final boolean getMIsHighSensitivity() {
        return this.mIsHighSensitivity;
    }

    public final THSReportModeViewModel kh() {
        return (THSReportModeViewModel) this.mViewModel.getValue();
    }

    public final void oh(boolean z11) {
        this.mIsHighSensitivity = z11;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        nh();
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<THSReportMode> mutableLiveDataO = kh().o();
        final yf0.l<THSReportMode, pf0.j> lVar = new yf0.l<THSReportMode, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.THSReportModeKasaStyleActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(THSReportMode tHSReportMode) {
                invoke2(tHSReportMode);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(THSReportMode tHSReportMode) {
                if (tHSReportMode != null) {
                    THSReportModeKasaStyleActivity tHSReportModeKasaStyleActivity = THSReportModeKasaStyleActivity.this;
                    tHSReportModeKasaStyleActivity.oh(TextUtils.equals(tHSReportMode.getReportMode(), EnumTHSReportMode.HIGH_SENSITIVITY.getValue()));
                    THSReportModeKasaStyleActivity.hh(tHSReportModeKasaStyleActivity).f30255a.setVisibility(tHSReportModeKasaStyleActivity.getMIsHighSensitivity() ? 0 : 4);
                    THSReportModeKasaStyleActivity.hh(tHSReportModeKasaStyleActivity).f30256b.setVisibility(tHSReportModeKasaStyleActivity.getMIsHighSensitivity() ? 4 : 0);
                }
            }
        };
        mutableLiveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSReportModeKasaStyleActivity.ph(lVar, obj);
            }
        });
    }
}
