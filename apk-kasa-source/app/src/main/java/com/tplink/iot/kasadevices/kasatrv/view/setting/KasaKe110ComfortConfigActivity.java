package com.tplink.iot.kasadevices.kasatrv.view.setting;

import android.content.Context;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.databinding.ActivitySensorComfortConfigKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.ths.view.adapter.ComfortConfigFragmentAdapter;
import com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortHumidityConfigParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaKe110ComfortConfigActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/setting/KasaKe110ComfortConfigActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySensorComfortConfigKasaStyleBinding;", "Lpf0/j;", "yh", "", "uh", "vh", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onBackPressed", "", "getLayoutId", "initData", "initView", "subscribeToViewModel", "", "a", "Ljava/lang/String;", "getMTempUnitStr", "()Ljava/lang/String;", "setMTempUnitStr", "(Ljava/lang/String;)V", "mTempUnitStr", "b", "Landroid/view/MenuItem;", "qh", "()Landroid/view/MenuItem;", "setMSaveItem", "(Landroid/view/MenuItem;)V", "mSaveItem", "Lcom/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel;", "c", "Lpf0/f;", "rh", "()Lcom/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel;", "mViewModel", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKe110ComfortConfigActivity extends IoTMVVMBaseActivity<ActivitySensorComfortConfigKasaStyleBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveItem;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f44028d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mTempUnitStr = EnumTemperatureUnit.CELSIUS.getValue();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<THSSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110ComfortConfigActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final THSSettingsViewModel invoke() {
            KasaKe110ComfortConfigActivity kasaKe110ComfortConfigActivity = this.this$0;
            return (THSSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaKe110ComfortConfigActivity, new IoTViewModelFactory(kasaKe110ComfortConfigActivity, kasaKe110ComfortConfigActivity.getMDeviceIdMD5())).get(THSSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110ComfortConfigActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaKe110ComfortConfigActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/setting/KasaKe110ComfortConfigActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "unitStr", "Lpf0/j;", "a", "TEMP_UNIT", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, String unitStr) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(unitStr, "unitStr");
            Intent intent = new Intent(context, (Class<?>) KasaKe110ComfortConfigActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("temp_unit", unitStr);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivitySensorComfortConfigKasaStyleBinding nh(KasaKe110ComfortConfigActivity kasaKe110ComfortConfigActivity) {
        return kasaKe110ComfortConfigActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 == 0 ? R.string.temperature : R.string.humidity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(KasaKe110ComfortConfigActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = this$0.getMBinding().f29661b;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.mainSwitch");
            z.f(tPSwitchCompat, 0L, 1, null);
            LinearLayout linearLayout = this$0.getMBinding().f29660a;
            kotlin.jvm.internal.j.g(linearLayout, "mBinding.comfortSetLayout");
            linearLayout.setVisibility(z11 ? 0 : 8);
            this$0.rh().z0().postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean uh() {
        return !kotlin.jvm.internal.j.c(Boolean.valueOf(getMBinding().f29661b.isChecked()), rh().I0().getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void vh() {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110ComfortConfigActivity.vh():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(KasaKe110ComfortConfigActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        f0.j();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void yh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).j(getString(R.string.smart_action_quit_edit)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_leave, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.c
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaKe110ComfortConfigActivity.zh(this.f44054a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "Builder(this)\n          …se)\n            .create()");
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(KasaKe110ComfortConfigActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44028d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44028d;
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
        rh().x0();
        rh().H0();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        LinearLayout linearLayout = getMBinding().f29662c;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.mainSwitchLayout");
        linearLayout.setVisibility(0);
        TextView toolbarTitle = getToolbarTitle();
        TextViewCompat.setAutoSizeTextTypeWithDefaults(toolbarTitle, 1);
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(toolbarTitle, 12, 20, 1, 2);
        setToolbarTitle(R.string.temperature_and_humidity_reminder);
        ActivitySensorComfortConfigKasaStyleBinding mBinding = getMBinding();
        mBinding.f29664e.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new b());
        mBinding.f29669o.setAdapter(new ComfortConfigFragmentAdapter(this, getMDeviceIdMD5(), this.mTempUnitStr));
        new TabLayoutMediator(mBinding.f29664e, mBinding.f29669o, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.f
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                KasaKe110ComfortConfigActivity.sh(tab, i11);
            }
        }).attach();
        getMBinding().f29661b.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.g
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                KasaKe110ComfortConfigActivity.th(this.f44057a, compoundButton, z11, z12);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        MenuItem menuItem = this.mSaveItem;
        boolean z11 = false;
        if (menuItem != null && menuItem.isEnabled()) {
            z11 = true;
        }
        if (z11) {
            yh();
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
            vh();
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX INFO: renamed from: qh, reason: from getter */
    public final MenuItem getMSaveItem() {
        return this.mSaveItem;
    }

    public final THSSettingsViewModel rh() {
        return (THSSettingsViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<Boolean> mutableLiveDataZ0 = rh().z0();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110ComfortConfigActivity.subscribeToViewModel.1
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
                    KasaKe110ComfortConfigActivity kasaKe110ComfortConfigActivity = KasaKe110ComfortConfigActivity.this;
                    bool.booleanValue();
                    MenuItem mSaveItem = kasaKe110ComfortConfigActivity.getMSaveItem();
                    if (mSaveItem == null) {
                        return;
                    }
                    mSaveItem.setEnabled(kasaKe110ComfortConfigActivity.rh().J0() || kasaKe110ComfortConfigActivity.uh());
                }
            }
        };
        mutableLiveDataZ0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaKe110ComfortConfigActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
        LiveData<ComfortTempConfigParams> liveDataC0 = rh().C0();
        final yf0.l<ComfortTempConfigParams, pf0.j> lVar2 = new yf0.l<ComfortTempConfigParams, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110ComfortConfigActivity.subscribeToViewModel.2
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
                    KasaKe110ComfortConfigActivity.this.rh().U0(ComfortTempConfigParams.copy$default(comfortTempConfigParams, null, 0.0f, 0.0f, false, 15, null));
                }
            }
        };
        liveDataC0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaKe110ComfortConfigActivity.Ah(lVar2, obj);
            }
        });
        LiveData<ComfortHumidityConfigParams> liveDataB0 = rh().B0();
        final yf0.l<ComfortHumidityConfigParams, pf0.j> lVar3 = new yf0.l<ComfortHumidityConfigParams, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110ComfortConfigActivity.subscribeToViewModel.3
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
                    KasaKe110ComfortConfigActivity.this.rh().S0(ComfortHumidityConfigParams.copy$default(comfortHumidityConfigParams, 0, 0, false, 7, null));
                }
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaKe110ComfortConfigActivity.Bh(lVar3, obj);
            }
        });
        LiveData<Boolean> liveDataI0 = rh().I0();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110ComfortConfigActivity.subscribeToViewModel.4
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
                TPSwitchCompat tPSwitchCompat = KasaKe110ComfortConfigActivity.nh(KasaKe110ComfortConfigActivity.this).f29661b;
                kotlin.jvm.internal.j.g(it, "it");
                tPSwitchCompat.setChecked(it.booleanValue());
                LinearLayout linearLayout = KasaKe110ComfortConfigActivity.nh(KasaKe110ComfortConfigActivity.this).f29660a;
                kotlin.jvm.internal.j.g(linearLayout, "mBinding.comfortSetLayout");
                linearLayout.setVisibility(it.booleanValue() ? 0 : 8);
            }
        };
        liveDataI0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaKe110ComfortConfigActivity.Ch(lVar4, obj);
            }
        });
    }

    /* JADX INFO: compiled from: KasaKe110ComfortConfigActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/setting/KasaKe110ComfortConfigActivity$b", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "Lpf0/j;", "onTabSelected", "onTabUnselected", "onTabReselected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
