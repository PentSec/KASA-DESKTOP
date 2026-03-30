package com.tplink.iot.kasadevices.kasasensor.view;

import android.content.Context;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.ActivitySensorComfortConfigKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.ths.view.adapter.ComfortConfigFragmentAdapter;
import com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortHumidityConfigParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorComfortConfigKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/SensorComfortConfigKasaStyleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySensorComfortConfigKasaStyleBinding;", "Lpf0/j;", "sh", "ph", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onBackPressed", "", "getLayoutId", "initData", "initView", "subscribeToViewModel", "", "a", "Ljava/lang/String;", "getMTempUnitStr", "()Ljava/lang/String;", "setMTempUnitStr", "(Ljava/lang/String;)V", "mTempUnitStr", "b", "Landroid/view/MenuItem;", "mh", "()Landroid/view/MenuItem;", "setMSaveItem", "(Landroid/view/MenuItem;)V", "mSaveItem", "Lcom/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel;", "c", "Lpf0/f;", "nh", "()Lcom/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel;", "mViewModel", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorComfortConfigKasaStyleActivity extends IoTMVVMBaseActivity<ActivitySensorComfortConfigKasaStyleBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveItem;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f42721d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mTempUnitStr = EnumTemperatureUnit.CELSIUS.getValue();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<THSSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.SensorComfortConfigKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final THSSettingsViewModel invoke() {
            SensorComfortConfigKasaStyleActivity sensorComfortConfigKasaStyleActivity = this.this$0;
            return (THSSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(sensorComfortConfigKasaStyleActivity, new IoTViewModelFactory(sensorComfortConfigKasaStyleActivity, sensorComfortConfigKasaStyleActivity.getMDeviceIdMD5())).get(THSSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasasensor.view.SensorComfortConfigKasaStyleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SensorComfortConfigKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/SensorComfortConfigKasaStyleActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "unitStr", "Lpf0/j;", "a", "TEMP_UNIT", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, String unitStr) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(unitStr, "unitStr");
            Intent intent = new Intent(context, (Class<?>) SensorComfortConfigKasaStyleActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("temp_unit", unitStr);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 == 0 ? R.string.temperature : R.string.humidity);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ph() {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasasensor.view.SensorComfortConfigKasaStyleActivity.ph():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(SensorComfortConfigKasaStyleActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.j();
        this$0.finish();
    }

    private final void sh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).j(getString(R.string.smart_action_quit_edit)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_leave, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.kasasensor.view.o0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                SensorComfortConfigKasaStyleActivity.th(this.f42776a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "Builder(this)\n          …se)\n            .create()");
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(SensorComfortConfigKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42721d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42721d;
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
        return R.layout.activity_sensor_comfort_config_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("temp_unit");
        if (stringExtra != null) {
            this.mTempUnitStr = stringExtra;
        }
        nh().x0();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.comfort_zone);
        ActivitySensorComfortConfigKasaStyleBinding mBinding = getMBinding();
        mBinding.f29664e.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new b());
        mBinding.f29669o.setAdapter(new ComfortConfigFragmentAdapter(this, getMDeviceIdMD5(), this.mTempUnitStr));
        new TabLayoutMediator(mBinding.f29664e, mBinding.f29669o, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.kasadevices.kasasensor.view.n0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                SensorComfortConfigKasaStyleActivity.oh(tab, i11);
            }
        }).attach();
    }

    /* JADX INFO: renamed from: mh, reason: from getter */
    public final MenuItem getMSaveItem() {
        return this.mSaveItem;
    }

    public final THSSettingsViewModel nh() {
        return (THSSettingsViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        MenuItem menuItem = this.mSaveItem;
        boolean z11 = false;
        if (menuItem != null && menuItem.isEnabled()) {
            z11 = true;
        }
        if (z11) {
            sh();
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu != null ? menu.findItem(R.id.common_save) : null;
        this.mSaveItem = menuItemFindItem;
        if (menuItemFindItem != null) {
            menuItemFindItem.setEnabled(false);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId == R.id.common_save) {
            ph();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<Boolean> mutableLiveDataZ0 = nh().z0();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.SensorComfortConfigKasaStyleActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    SensorComfortConfigKasaStyleActivity sensorComfortConfigKasaStyleActivity = SensorComfortConfigKasaStyleActivity.this;
                    bool.booleanValue();
                    MenuItem mSaveItem = sensorComfortConfigKasaStyleActivity.getMSaveItem();
                    if (mSaveItem == null) {
                        return;
                    }
                    mSaveItem.setEnabled(sensorComfortConfigKasaStyleActivity.nh().J0());
                }
            }
        };
        mutableLiveDataZ0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorComfortConfigKasaStyleActivity.uh(lVar, obj);
            }
        });
        LiveData<ComfortTempConfigParams> liveDataC0 = nh().C0();
        final yf0.l<ComfortTempConfigParams, pf0.j> lVar2 = new yf0.l<ComfortTempConfigParams, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.SensorComfortConfigKasaStyleActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ComfortTempConfigParams comfortTempConfigParams) {
                invoke2(comfortTempConfigParams);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ComfortTempConfigParams comfortTempConfigParams) {
                if (comfortTempConfigParams != null) {
                    SensorComfortConfigKasaStyleActivity.this.nh().U0(ComfortTempConfigParams.copy$default(comfortTempConfigParams, null, 0.0f, 0.0f, false, 15, null));
                }
            }
        };
        liveDataC0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorComfortConfigKasaStyleActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
        LiveData<ComfortHumidityConfigParams> liveDataB0 = nh().B0();
        final yf0.l<ComfortHumidityConfigParams, pf0.j> lVar3 = new yf0.l<ComfortHumidityConfigParams, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.SensorComfortConfigKasaStyleActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ComfortHumidityConfigParams comfortHumidityConfigParams) {
                invoke2(comfortHumidityConfigParams);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ComfortHumidityConfigParams comfortHumidityConfigParams) {
                if (comfortHumidityConfigParams != null) {
                    SensorComfortConfigKasaStyleActivity.this.nh().S0(ComfortHumidityConfigParams.copy$default(comfortHumidityConfigParams, 0, 0, false, 7, null));
                }
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorComfortConfigKasaStyleActivity.vh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: compiled from: SensorComfortConfigKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/kasadevices/kasasensor/view/SensorComfortConfigKasaStyleActivity$b", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "Lpf0/j;", "onTabSelected", "onTabUnselected", "onTabReselected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TabLayout.OnTabSelectedListener {
        b() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }
}
