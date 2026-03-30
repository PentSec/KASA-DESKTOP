package com.tplink.iot.devices.trv.view;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityTrvSetProgressCalibrationBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.ProgressCalibrationInfoResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: TRVSetProgressCalibrationActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u0011\u001a\u00020\u0003H\u0014R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSetProgressCalibrationActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTrvSetProgressCalibrationBinding;", "Lpf0/j;", "nh", "ih", "jh", "", "status", "mh", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onDestroy", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "kh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "", "b", "Z", "mShowToast", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSetProgressCalibrationActivity extends IoTMVVMBaseActivity<ActivityTrvSetProgressCalibrationBinding> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean mShowToast;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f41627c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.devices.trv.view.TRVSetProgressCalibrationActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            TRVSetProgressCalibrationActivity tRVSetProgressCalibrationActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(tRVSetProgressCalibrationActivity, new IoTViewModelFactory(tRVSetProgressCalibrationActivity, tRVSetProgressCalibrationActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    private final void ih() {
        this.mShowToast = true;
        if (getMBinding().f30338a.d()) {
            return;
        }
        getMBinding().f30338a.g();
    }

    private final void jh() {
        getMBinding().f30338a.h();
        getMBinding().f30338a.setText(getString(R.string.trv_calibrate));
    }

    private final TRVSettingsViewModel kh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(TRVSetProgressCalibrationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.nh();
    }

    private final void mh(int i11) {
        if (this.mShowToast) {
            this.mShowToast = false;
            if (i11 == -1) {
                getMBinding().f30339b.setMessage(R.string.trv_device_error_tip);
            } else {
                getMBinding().f30339b.setMessage(R.string.trv_finish_progress_calibration);
            }
            getMBinding().f30339b.f(3000);
        }
    }

    private final void nh() {
        ih();
        kh().P2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TRVSetProgressCalibrationActivity this$0, ProgressCalibrationInfoResult progressCalibrationInfoResult) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (progressCalibrationInfoResult == null) {
            return;
        }
        if (progressCalibrationInfoResult.getStatus() == 1) {
            this$0.ih();
        } else {
            this$0.jh();
            this$0.mh(progressCalibrationInfoResult.getStatus());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(TRVSetProgressCalibrationActivity this$0, p20.a aVar) {
        Boolean bool;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || (bool = (Boolean) aVar.a()) == null || bool.booleanValue()) {
            return;
        }
        com.tplink.iot.Utils.extension.l.l(this$0, null, 1, null);
        this$0.jh();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41627c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41627c;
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
        return R.layout.activity_trv_set_progress_calibration;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_progress_calibration_title);
        String string = getString(R.string.trv_calibration_introduce);
        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_calibration_introduce)");
        List listM0 = StringsKt__StringsKt.m0(string, new String[]{"\n"}, false, 0, 6, null);
        if (listM0.size() >= 2) {
            getMBinding().f30341d.setContent((String) listM0.get(0));
            getMBinding().f30342e.setContent((String) listM0.get(1));
        } else {
            getMBinding().f30341d.setContent(getString(R.string.trv_calibration_introduce));
            PointTextView pointTextView = getMBinding().f30342e;
            kotlin.jvm.internal.j.g(pointTextView, "mBinding.tvTip2");
            pointTextView.setVisibility(8);
        }
        getMBinding().f30338a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.trv.view.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TRVSetProgressCalibrationActivity.lh(this.f41746a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kh().c1();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        kh().a1();
        super.onDestroy();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        kh().J1().observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetProgressCalibrationActivity.oh(this.f41742a, (ProgressCalibrationInfoResult) obj);
            }
        });
        kh().H1().observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVSetProgressCalibrationActivity.ph(this.f41744a, (p20.a) obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }
}
