package com.tplink.iot.view.ipcamera.setting.floodlight;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityFloodlightScheduleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightScheduleStatusViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: FloodLightScheduleActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b!\u0010\"J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0014J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/floodlight/FloodLightScheduleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityFloodlightScheduleBinding;", "Lcom/tplink/libtapocameranetwork/model/FloodLightConfig;", "it", "Lpf0/j;", "nh", "jh", "", "startTimeStr", "endTimeStr", "Landroid/text/SpannableString;", "ih", "initData", "setupDataBinding", "onResume", "subscribeToViewModel", "", "getLayoutId", "initView", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightScheduleStatusViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightScheduleStatusViewModel;", "mViewModel", "", "b", "Z", "is24HoursFormat", "c", "I", "mDefaultStartTime", "d", "mDefaultEndTime", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightScheduleActivity extends IoTMVVMBaseActivity<ActivityFloodlightScheduleBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private FloodLightScheduleStatusViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean is24HoursFormat;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f54298e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mDefaultStartTime = 1200;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mDefaultEndTime = 420;

    private final SpannableString ih(String startTimeStr, String endTimeStr) {
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.led_off_time_interval_desc);
        kotlin.jvm.internal.j.g(string, "getString(R.string.led_off_time_interval_desc)");
        String str = String.format(string, Arrays.copyOf(new Object[]{startTimeStr, endTimeStr}, 2));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        SpannableString spannableString = new SpannableString(str);
        int iQ = StringsKt__StringsKt.Q(str, startTimeStr, 0, false, 6, null);
        int iQ2 = StringsKt__StringsKt.Q(str, endTimeStr, 0, false, 6, null);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.common_colorAccent)), iQ, startTimeStr.length() + iQ, 17);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.common_colorAccent)), iQ2, endTimeStr.length() + iQ2, 17);
        return spannableString;
    }

    private final void jh() {
        FloodLightOnTimeActivity.rh(this, getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(FloodLightScheduleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.jh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(FloodLightScheduleActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel = this$0.mViewModel;
            if (floodLightScheduleStatusViewModel == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                floodLightScheduleStatusViewModel = null;
            }
            floodLightScheduleStatusViewModel.A((z11 ? Switch.ON : Switch.OFF).getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void nh(FloodLightConfig floodLightConfig) {
        if (kotlin.jvm.internal.j.c(floodLightConfig.getLightScheduleEnabled(), Switch.ON.getValue())) {
            String armingScheduleMode = floodLightConfig.getArmingScheduleMode();
            FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel = null;
            SpannableString spannableStringIh = null;
            if (armingScheduleMode == null || !kotlin.jvm.internal.j.c(armingScheduleMode, "custom")) {
                FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel2 = this.mViewModel;
                if (floodLightScheduleStatusViewModel2 == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                } else {
                    floodLightScheduleStatusViewModel = floodLightScheduleStatusViewModel2;
                }
                if (floodLightScheduleStatusViewModel.getMHasSetLocationInfo()) {
                    String strB = com.tplink.libbaseui.base.utils.q.b(R.string.sunset);
                    kotlin.jvm.internal.j.g(strB, "getString(R.string.sunset)");
                    String strB2 = com.tplink.libbaseui.base.utils.q.b(R.string.sunrise);
                    kotlin.jvm.internal.j.g(strB2, "getString(R.string.sunrise)");
                    spannableStringIh = ih(strB, strB2);
                } else {
                    String strA = com.tplink.libbaseui.base.utils.y.a(getApplication(), this.mDefaultStartTime);
                    kotlin.jvm.internal.j.g(strA, "get12And24hourTimeStr(ap…ation, mDefaultStartTime)");
                    String strA2 = com.tplink.libbaseui.base.utils.y.a(getApplication(), this.mDefaultEndTime);
                    kotlin.jvm.internal.j.g(strA2, "get12And24hourTimeStr(ap…ication, mDefaultEndTime)");
                    spannableStringIh = ih(strA, strA2);
                }
            } else {
                try {
                    int i11 = Integer.parseInt(floodLightConfig.getStartTime());
                    int i12 = Integer.parseInt(floodLightConfig.getEndTime());
                    String strA3 = com.tplink.libbaseui.base.utils.y.a(getApplication(), i11);
                    kotlin.jvm.internal.j.g(strA3, "get12And24hourTimeStr(application, startTime)");
                    String strA4 = com.tplink.libbaseui.base.utils.y.a(getApplication(), i12);
                    kotlin.jvm.internal.j.g(strA4, "get12And24hourTimeStr(application, endTime)");
                    spannableStringIh = ih(strA3, strA4);
                } catch (NumberFormatException unused) {
                }
            }
            getMBinding().f26860a.setItemInfo(spannableStringIh);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f54298e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f54298e;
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
        return R.layout.activity_floodlight_schedule;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.is24HoursFormat = com.tplink.libbaseui.base.utils.y.u(this);
        this.mViewModel = (FloodLightScheduleStatusViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(FloodLightScheduleStatusViewModel.class);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.flood_light_schedule));
        ActivityFloodlightScheduleBinding mBinding = getMBinding();
        mBinding.f26860a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FloodLightScheduleActivity.kh(this.f54336a, view);
            }
        });
        mBinding.f26864e.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.z
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                FloodLightScheduleActivity.lh(this.f54337a, compoundButton, z11, z12);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel = this.mViewModel;
        FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel2 = null;
        if (floodLightScheduleStatusViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightScheduleStatusViewModel = null;
        }
        floodLightScheduleStatusViewModel.y();
        FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel3 = this.mViewModel;
        if (floodLightScheduleStatusViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            floodLightScheduleStatusViewModel2 = floodLightScheduleStatusViewModel3;
        }
        floodLightScheduleStatusViewModel2.z();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityFloodlightScheduleBinding mBinding = getMBinding();
        FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel = this.mViewModel;
        if (floodLightScheduleStatusViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightScheduleStatusViewModel = null;
        }
        mBinding.d(floodLightScheduleStatusViewModel);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel = this.mViewModel;
        if (floodLightScheduleStatusViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            floodLightScheduleStatusViewModel = null;
        }
        MutableLiveData<FloodLightConfig> mutableLiveDataT = floodLightScheduleStatusViewModel.t();
        final yf0.l<FloodLightConfig, pf0.j> lVar = new yf0.l<FloodLightConfig, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightScheduleActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FloodLightConfig floodLightConfig) {
                invoke2(floodLightConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FloodLightConfig it) {
                FloodLightScheduleActivity floodLightScheduleActivity = FloodLightScheduleActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                floodLightScheduleActivity.nh(it);
            }
        };
        mutableLiveDataT.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightScheduleActivity.mh(lVar, obj);
            }
        });
    }
}
