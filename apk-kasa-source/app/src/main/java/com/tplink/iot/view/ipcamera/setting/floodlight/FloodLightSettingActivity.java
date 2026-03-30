package com.tplink.iot.view.ipcamera.setting.floodlight;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityFloodlightSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightSettingViewModel;
import com.tplink.iot.widget.dialog.CommonBottomItemsPickerDialog;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.Switch;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0014J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/floodlight/FloodLightSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityFloodlightSettingBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "kh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "getLayoutId", "initData", "setupDataBinding", "initView", "onRestart", "subscribeToViewModel", "loadData", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightSettingViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightSettingViewModel;", "mViewModel", "Lcom/tplink/iot/widget/dialog/CommonBottomItemsPickerDialog;", "b", "Lcom/tplink/iot/widget/dialog/CommonBottomItemsPickerDialog;", "mItemsPickerDialog", "c", "I", "mDefaultTimeIndex", "d", "mSecItemNums", "", "", "e", "[Ljava/lang/String;", "mAutoOnTimeItems", "f", "[Ljava/lang/Integer;", "mTimeNumberItems", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightSettingActivity extends IoTMVVMBaseActivity<ActivityFloodlightSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private FloodLightSettingViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CommonBottomItemsPickerDialog mItemsPickerDialog;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String[] mAutoOnTimeItems;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f54305g = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultTimeIndex = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int mSecItemNums = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Integer[] mTimeNumberItems = {15, 30, 1, 3, 5, 15, 30, 60};

    public static final /* synthetic */ ActivityFloodlightSettingBinding jh(FloodLightSettingActivity floodLightSettingActivity) {
        return floodLightSettingActivity.getMBinding();
    }

    private final void kh() {
        CommonBottomItemsPickerDialog commonBottomItemsPickerDialog = this.mItemsPickerDialog;
        if (commonBottomItemsPickerDialog != null) {
            kotlin.jvm.internal.j.e(commonBottomItemsPickerDialog);
            if (commonBottomItemsPickerDialog.isVisible()) {
                return;
            }
        }
        int iY = this.mDefaultTimeIndex;
        FloodLightSettingViewModel floodLightSettingViewModel = this.mViewModel;
        if (floodLightSettingViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightSettingViewModel = null;
        }
        String value = floodLightSettingViewModel.A().getValue();
        if (value != null) {
            iY = Integer.parseInt(value) < 60 ? kotlin.collections.m.y(this.mTimeNumberItems, Integer.valueOf(Integer.parseInt(value))) : kotlin.collections.m.C(this.mTimeNumberItems, Integer.valueOf(Integer.parseInt(value) / 60));
        }
        if (iY < 0) {
            iY = this.mDefaultTimeIndex;
        }
        String[] strArr = this.mAutoOnTimeItems;
        if (strArr == null) {
            kotlin.jvm.internal.j.y("mAutoOnTimeItems");
            strArr = null;
        }
        CommonBottomItemsPickerDialog commonBottomItemsPickerDialogJc = CommonBottomItemsPickerDialog.Jc(strArr, iY);
        commonBottomItemsPickerDialogJc.Lc(new CommonBottomItemsPickerDialog.a() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.f0
            @Override // com.tplink.iot.widget.dialog.CommonBottomItemsPickerDialog.a
            public final void a(String str, int i11) {
                FloodLightSettingActivity.lh(this.f54317a, str, i11);
            }
        });
        this.mItemsPickerDialog = commonBottomItemsPickerDialogJc;
        commonBottomItemsPickerDialogJc.show(getSupportFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(FloodLightSettingActivity this$0, String str, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FloodLightSettingViewModel floodLightSettingViewModel = this$0.mViewModel;
        if (floodLightSettingViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightSettingViewModel = null;
        }
        int i12 = this$0.mSecItemNums;
        Integer[] numArr = this$0.mTimeNumberItems;
        floodLightSettingViewModel.O(i11 < i12 ? numArr[i11].intValue() : numArr[i11].intValue() * 60);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(FloodLightSettingActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.e(str);
        TSnackbar.y(this$0, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f54305g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f54305g;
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
        return R.layout.activity_floodlight_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.mViewModel = (FloodLightSettingViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(FloodLightSettingViewModel.class);
        String string = getString(R.string.time_second_abbr, 15);
        kotlin.jvm.internal.j.g(string, "getString(R.string.time_second_abbr, 15)");
        String string2 = getString(R.string.time_second_abbr, 30);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.time_second_abbr, 30)");
        String string3 = getString(R.string.time_minute_abbr, 1);
        kotlin.jvm.internal.j.g(string3, "getString(R.string.time_minute_abbr, 1)");
        String string4 = getString(R.string.time_minute_abbr, 3);
        kotlin.jvm.internal.j.g(string4, "getString(R.string.time_minute_abbr, 3)");
        String string5 = getString(R.string.time_minute_abbr, 5);
        kotlin.jvm.internal.j.g(string5, "getString(R.string.time_minute_abbr, 5)");
        String string6 = getString(R.string.time_minute_abbr, 15);
        kotlin.jvm.internal.j.g(string6, "getString(R.string.time_minute_abbr, 15)");
        String string7 = getString(R.string.time_minute_abbr, 30);
        kotlin.jvm.internal.j.g(string7, "getString(R.string.time_minute_abbr, 30)");
        String string8 = getString(R.string.time_minute_abbr, 60);
        kotlin.jvm.internal.j.g(string8, "getString(R.string.time_minute_abbr, 60)");
        this.mAutoOnTimeItems = new String[]{string, string2, string3, string4, string5, string6, string7, string8};
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.setting_flood_light));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
        FloodLightSettingViewModel floodLightSettingViewModel = this.mViewModel;
        if (floodLightSettingViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightSettingViewModel = null;
        }
        floodLightSettingViewModel.H();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.brightness_setting) {
            gotoActivityByDeviceIdMD5(FloodLightBrightnessConfigActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.flood_light_auto_switch) {
            gotoActivityByDeviceIdMD5(FloodLightAutoOffActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.flood_light_schedule) {
            gotoActivityByDeviceIdMD5(FloodLightScheduleActivity.class, getMDeviceIdMD5());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.trigger_duration) {
            kh();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.auto_trigger_setting) {
            gotoActivityByDeviceIdMD5(FloodLightAutoTriggerSettingActivity.class, getMDeviceIdMD5());
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getMBinding().d(this);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        FloodLightSettingViewModel floodLightSettingViewModel = this.mViewModel;
        if (floodLightSettingViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightSettingViewModel = null;
        }
        floodLightSettingViewModel.N();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityFloodlightSettingBinding mBinding = getMBinding();
        FloodLightSettingViewModel floodLightSettingViewModel = this.mViewModel;
        if (floodLightSettingViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightSettingViewModel = null;
        }
        mBinding.e(floodLightSettingViewModel);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        FloodLightSettingViewModel floodLightSettingViewModel = this.mViewModel;
        FloodLightSettingViewModel floodLightSettingViewModel2 = null;
        if (floodLightSettingViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightSettingViewModel = null;
        }
        MutableLiveData<String> mutableLiveDataZ = floodLightSettingViewModel.z();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightSettingActivity.subscribeToViewModel.1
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
                FloodLightSettingActivity.jh(FloodLightSettingActivity.this).f26873c.setItemInfo(str);
            }
        };
        mutableLiveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightSettingActivity.mh(lVar, obj);
            }
        });
        FloodLightSettingViewModel floodLightSettingViewModel3 = this.mViewModel;
        if (floodLightSettingViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightSettingViewModel3 = null;
        }
        MutableLiveData<String> mutableLiveDataC = floodLightSettingViewModel3.C();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightSettingActivity.subscribeToViewModel.2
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
                FloodLightSettingActivity.jh(FloodLightSettingActivity.this).f26874d.setItemInfo(FloodLightSettingActivity.this.getString(kotlin.jvm.internal.j.c(str, Switch.ON.getValue()) ? R.string.status_on : R.string.status_off));
            }
        };
        mutableLiveDataC.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightSettingActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        FloodLightSettingViewModel floodLightSettingViewModel4 = this.mViewModel;
        if (floodLightSettingViewModel4 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightSettingViewModel4 = null;
        }
        MutableLiveData<String> mutableLiveDataA = floodLightSettingViewModel4.A();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightSettingActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                String string;
                kotlin.jvm.internal.j.g(it, "it");
                if (Integer.parseInt(it) < 60) {
                    string = FloodLightSettingActivity.this.getString(R.string.time_second_abbr, Integer.valueOf(Integer.parseInt(it)));
                    kotlin.jvm.internal.j.g(string, "getString(R.string.time_second_abbr, it.toInt())");
                } else {
                    string = FloodLightSettingActivity.this.getString(R.string.time_min, Integer.valueOf(Integer.parseInt(it) / 60));
                    kotlin.jvm.internal.j.g(string, "getString(R.string.time_min, it.toInt() / 60)");
                }
                FloodLightSettingActivity.jh(FloodLightSettingActivity.this).f26876f.setItemInfo(string);
            }
        };
        mutableLiveDataA.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightSettingActivity.nh(lVar3, obj);
            }
        });
        FloodLightSettingViewModel floodLightSettingViewModel5 = this.mViewModel;
        if (floodLightSettingViewModel5 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            floodLightSettingViewModel2 = floodLightSettingViewModel5;
        }
        floodLightSettingViewModel2.B().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightSettingActivity.oh(this.f54315a, (String) obj);
            }
        });
    }
}
