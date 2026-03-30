package com.tplink.iot.view.ipcamera.setting.floodlight;

import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityFloodlightAutoOffBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoOffViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightAutoOffActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u0006\u0010\u0010\u001a\u00020\u0005R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/floodlight/FloodLightAutoOffActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityFloodlightAutoOffBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "initData", "setupDataBinding", "subscribeToViewModel", "loadData", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "onBackPressed", "kh", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightAutoOffViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightAutoOffViewModel;", "mFLAutoOffViewModel", "", "b", "Ljava/util/List;", "mAutoTimeIntsList", "c", "I", "mDefaultSelectedItem", "d", "mSecItemNums", "", "", "e", "[Ljava/lang/String;", "mAutoOnTimeItems", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightAutoOffActivity extends IoTMVVMBaseActivity<ActivityFloodlightAutoOffBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private FloodLightAutoOffViewModel mFLAutoOffViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String[] mAutoOnTimeItems;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f54253f = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> mAutoTimeIntsList = kotlin.collections.r.l(15, 30, 1, 3, 5, 15, 30, 60);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int mDefaultSelectedItem = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int mSecItemNums = 2;

    public static final /* synthetic */ ActivityFloodlightAutoOffBinding hh(FloodLightAutoOffActivity floodLightAutoOffActivity) {
        return floodLightAutoOffActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(FloodLightAutoOffActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            FloodLightAutoOffViewModel floodLightAutoOffViewModel = this$0.mFLAutoOffViewModel;
            if (floodLightAutoOffViewModel == null) {
                kotlin.jvm.internal.j.y("mFLAutoOffViewModel");
                floodLightAutoOffViewModel = null;
            }
            floodLightAutoOffViewModel.w().setValue(Boolean.valueOf(z11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f54253f.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f54253f;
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
        return R.layout.activity_floodlight_auto_off;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.mFLAutoOffViewModel = (FloodLightAutoOffViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(FloodLightAutoOffViewModel.class);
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
        setToolbarTitle(getString(R.string.floodlight_auto_off_title));
        getMBinding().f26818c.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.h
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                FloodLightAutoOffActivity.jh(this.f54319a, compoundButton, z11, z12);
            }
        });
        NumberPickerView numberPickerView = getMBinding().f26819d;
        String[] strArr = this.mAutoOnTimeItems;
        if (strArr == null) {
            kotlin.jvm.internal.j.y("mAutoOnTimeItems");
            strArr = null;
        }
        numberPickerView.S(strArr);
        getMBinding().f26819d.setValue(this.mDefaultSelectedItem);
    }

    public final void kh() {
        FloodLightAutoOffViewModel floodLightAutoOffViewModel = null;
        if (!getMBinding().f26818c.isChecked()) {
            FloodLightAutoOffViewModel floodLightAutoOffViewModel2 = this.mFLAutoOffViewModel;
            if (floodLightAutoOffViewModel2 == null) {
                kotlin.jvm.internal.j.y("mFLAutoOffViewModel");
            } else {
                floodLightAutoOffViewModel = floodLightAutoOffViewModel2;
            }
            floodLightAutoOffViewModel.G(getMBinding().f26818c.isChecked(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoOffActivity$saveData$3
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.finish();
                }
            }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoOffActivity$saveData$4
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    final FloodLightAutoOffActivity floodLightAutoOffActivity = this.this$0;
                    com.tplink.iot.Utils.extension.l.k(floodLightAutoOffActivity, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoOffActivity$saveData$4.1
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            floodLightAutoOffActivity.finish();
                        }
                    });
                }
            });
            return;
        }
        int value = getMBinding().f26819d.getValue();
        FloodLightAutoOffViewModel floodLightAutoOffViewModel3 = this.mFLAutoOffViewModel;
        if (floodLightAutoOffViewModel3 == null) {
            kotlin.jvm.internal.j.y("mFLAutoOffViewModel");
        } else {
            floodLightAutoOffViewModel = floodLightAutoOffViewModel3;
        }
        floodLightAutoOffViewModel.B(true, value < this.mSecItemNums ? this.mAutoTimeIntsList.get(value).intValue() : this.mAutoTimeIntsList.get(value).intValue() * 60, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoOffActivity$saveData$1
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.finish();
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoOffActivity$saveData$2
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final FloodLightAutoOffActivity floodLightAutoOffActivity = this.this$0;
                com.tplink.iot.Utils.extension.l.k(floodLightAutoOffActivity, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoOffActivity$saveData$2.1
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        floodLightAutoOffActivity.finish();
                    }
                });
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        FloodLightAutoOffViewModel floodLightAutoOffViewModel = this.mFLAutoOffViewModel;
        if (floodLightAutoOffViewModel == null) {
            kotlin.jvm.internal.j.y("mFLAutoOffViewModel");
            floodLightAutoOffViewModel = null;
        }
        floodLightAutoOffViewModel.A();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        kh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return true;
        }
        kh();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityFloodlightAutoOffBinding mBinding = getMBinding();
        FloodLightAutoOffViewModel floodLightAutoOffViewModel = this.mFLAutoOffViewModel;
        if (floodLightAutoOffViewModel == null) {
            kotlin.jvm.internal.j.y("mFLAutoOffViewModel");
            floodLightAutoOffViewModel = null;
        }
        mBinding.d(floodLightAutoOffViewModel);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        FloodLightAutoOffViewModel floodLightAutoOffViewModel = this.mFLAutoOffViewModel;
        if (floodLightAutoOffViewModel == null) {
            kotlin.jvm.internal.j.y("mFLAutoOffViewModel");
            floodLightAutoOffViewModel = null;
        }
        MutableLiveData<Integer> mutableLiveDataY = floodLightAutoOffViewModel.y();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.FloodLightAutoOffActivity.subscribeToViewModel.1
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
                if (num == null) {
                    return;
                }
                int iIndexOf = num.intValue() < 60 ? FloodLightAutoOffActivity.this.mAutoTimeIntsList.indexOf(num) : FloodLightAutoOffActivity.this.mAutoTimeIntsList.lastIndexOf(Integer.valueOf(num.intValue() / 60));
                if (iIndexOf < 0) {
                    iIndexOf = FloodLightAutoOffActivity.this.mDefaultSelectedItem;
                }
                FloodLightAutoOffActivity.hh(FloodLightAutoOffActivity.this).f26819d.setValue(iIndexOf);
            }
        };
        mutableLiveDataY.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FloodLightAutoOffActivity.lh(lVar, obj);
            }
        });
    }
}
