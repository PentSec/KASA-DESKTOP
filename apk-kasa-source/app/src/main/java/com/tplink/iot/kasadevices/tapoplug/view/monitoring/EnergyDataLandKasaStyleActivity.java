package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.ActivityEnergyDataLandKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragmentAdapter;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnergyDataLandKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016R\"\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyDataLandKasaStyleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityEnergyDataLandKasaStyleBinding;", "", "getLayoutId", "Lpf0/j;", "initData", "initView", "a", "I", "getMPosition", "()I", "setMPosition", "(I)V", "mPosition", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyDataLandKasaStyleActivity extends IoTMVVMBaseActivity<ActivityEnergyDataLandKasaStyleBinding> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f45229b = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataLandKasaStyleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnergyDataLandKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyDataLandKasaStyleActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIDMD5", "", "position", "Lpf0/j;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIDMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIDMD5, "deviceIDMD5");
            Intent intent = new Intent(context, (Class<?>) EnergyDataLandKasaStyleActivity.class);
            intent.putExtra("device_id_md5", deviceIDMD5);
            intent.putExtra("position", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 != 0 ? i11 != 1 ? R.string.pem_year_tab : R.string.pem_month_tab : R.string.common_day);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(EnergyDataLandKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(ActivityEnergyDataLandKasaStyleBinding this_apply, EnergyDataLandKasaStyleActivity this$0) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.f26681c.setCurrentItem(this$0.mPosition, false);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f45229b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f45229b;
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
        return R.layout.activity_energy_data_land_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.mPosition = intent != null ? intent.getIntExtra("position", 0) : 0;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        final ActivityEnergyDataLandKasaStyleBinding mBinding = getMBinding();
        mBinding.f26681c.setUserInputEnabled(false);
        mBinding.f26681c.setAdapter(new EnergyDataLandFragmentAdapter(this, getMDeviceIdMD5()));
        mBinding.f26681c.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataLandKasaStyleActivity$initView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                if (i11 == 0) {
                    uo.i.p(this.f45230a.getMDeviceIdMD5());
                } else if (i11 == 1) {
                    uo.i.q(this.f45230a.getMDeviceIdMD5());
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    uo.i.r(this.f45230a.getMDeviceIdMD5());
                }
            }
        });
        new TabLayoutMediator(mBinding.f26680b, mBinding.f26681c, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.y0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                EnergyDataLandKasaStyleActivity.ih(tab, i11);
            }
        }).attach();
        mBinding.f26679a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyDataLandKasaStyleActivity.jh(this.f45361a, view);
            }
        });
        mBinding.f26681c.post(new Runnable() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.a1
            @Override // java.lang.Runnable
            public final void run() {
                EnergyDataLandKasaStyleActivity.kh(mBinding, this);
            }
        });
        mBinding.f26681c.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyDataLandKasaStyleActivity$initView$1$5
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                super.onPageSelected(i11);
                q1.b().d(i11);
            }
        });
    }
}
