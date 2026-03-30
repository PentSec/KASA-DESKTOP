package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.Toast;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.ActivityEnergyPowerMonitoringKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.iotplug.energymonitor.adapter.EnergyPowerMonitoringFragmentAdapter;
import com.tplink.iot.view.iotplug.energymonitor.dialog.EnergyExportDataSheetDialog;
import com.tplink.iot.viewmodel.iotplug.PlugDetailViewModel;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnergyPowerMonitoringKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0014J\b\u0010\u0013\u001a\u00020\u0003H\u0014J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyPowerMonitoringKasaStyleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityEnergyPowerMonitoringKasaStyleBinding;", "Lpf0/j;", "sh", "Landroid/view/View;", "view", "ph", "lh", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "", "getLayoutId", "onResume", "onStop", "initView", "subscribeToViewModel", "Landroid/widget/PopupWindow;", "a", "Landroid/widget/PopupWindow;", "popupMenu", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "b", "Lpf0/f;", "mh", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/iotplug/PlugDetailViewModel;", "c", "nh", "()Lcom/tplink/iot/viewmodel/iotplug/PlugDetailViewModel;", "mViewModel2", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyPowerMonitoringKasaStyleActivity extends IoTMVVMBaseActivity<ActivityEnergyPowerMonitoringKasaStyleBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private PopupWindow popupMenu;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f45246d = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyPowerMonitoringKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            EnergyPowerMonitoringKasaStyleActivity energyPowerMonitoringKasaStyleActivity = this.this$0;
            EnergyPowerMonitoringKasaStyleActivity energyPowerMonitoringKasaStyleActivity2 = this.this$0;
            return (PlugEnergyMonitorViewModel) new ViewModelProvider(energyPowerMonitoringKasaStyleActivity, new IoTViewModelFactory(energyPowerMonitoringKasaStyleActivity2, energyPowerMonitoringKasaStyleActivity2.getMDeviceIdMD5())).get(PlugEnergyMonitorViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel2 = kotlin.b.b(new yf0.a<PlugDetailViewModel>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyPowerMonitoringKasaStyleActivity$mViewModel2$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugDetailViewModel invoke() {
            EnergyPowerMonitoringKasaStyleActivity energyPowerMonitoringKasaStyleActivity = this.this$0;
            EnergyPowerMonitoringKasaStyleActivity energyPowerMonitoringKasaStyleActivity2 = this.this$0;
            return (PlugDetailViewModel) new ViewModelProvider(energyPowerMonitoringKasaStyleActivity, new IoTViewModelFactory(energyPowerMonitoringKasaStyleActivity2, energyPowerMonitoringKasaStyleActivity2.getMDeviceIdMD5())).get(PlugDetailViewModel.class);
        }
    });

    private final void lh() {
        PopupWindow popupWindow;
        PopupWindow popupWindow2 = this.popupMenu;
        if (popupWindow2 != null) {
            boolean z11 = false;
            if (popupWindow2 != null && popupWindow2.isShowing()) {
                z11 = true;
            }
            if (!z11 || (popupWindow = this.popupMenu) == null) {
                return;
            }
            popupWindow.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 == 0 ? R.string.usage : R.string.plug_power_statistic_title);
    }

    private final void ph(View view) {
        PopupWindow popupWindow = this.popupMenu;
        if (popupWindow != null) {
            boolean z11 = false;
            if (popupWindow != null && popupWindow.isShowing()) {
                z11 = true;
            }
            if (z11) {
                return;
            }
        }
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_plug_energy_popup, (ViewGroup) null);
        PopupWindow popupWindow2 = new PopupWindow(viewInflate, wb0.a.a(this, 190.0f), wb0.a.a(this, 110.0f), true);
        this.popupMenu = popupWindow2;
        popupWindow2.setContentView(viewInflate);
        PopupWindow popupWindow3 = this.popupMenu;
        if (popupWindow3 != null) {
            popupWindow3.setElevation(wb0.a.a(this, 4.0f));
        }
        PopupWindow popupWindow4 = this.popupMenu;
        if (popupWindow4 != null) {
            popupWindow4.setOutsideTouchable(true);
        }
        PopupWindow popupWindow5 = this.popupMenu;
        if (popupWindow5 != null) {
            popupWindow5.setAnimationStyle(R.style.popupAnim);
        }
        View viewFindViewById = viewInflate.findViewById(R.id.btn_delete_all_data);
        if (kotlin.jvm.internal.j.c(mh().P().getValue(), Boolean.TRUE)) {
            viewFindViewById.setBackgroundResource(R.color.white);
            viewInflate.findViewById(R.id.tv_delete_all_data).setAlpha(0.4f);
        } else {
            viewFindViewById.setBackgroundResource(R.drawable.clickable_item_background);
            viewInflate.findViewById(R.id.tv_delete_all_data).setAlpha(1.0f);
        }
        viewInflate.findViewById(R.id.btn_export_all_data).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EnergyPowerMonitoringKasaStyleActivity.qh(this.f45321a, view2);
            }
        });
        viewInflate.findViewById(R.id.btn_delete_all_data).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EnergyPowerMonitoringKasaStyleActivity.rh(this.f45324a, view2);
            }
        });
        PopupWindow popupWindow6 = this.popupMenu;
        if (popupWindow6 != null) {
            popupWindow6.showAsDropDown(view, wb0.a.a(this, -8.0f), wb0.a.a(this, 6.0f), GravityCompat.END);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(EnergyPowerMonitoringKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (com.tplink.libbaseui.base.core.m.i()) {
            EnergyExportDataSheetKasaStyleDialog energyExportDataSheetKasaStyleDialogRd = EnergyExportDataSheetKasaStyleDialog.rd(this$0.getMDeviceIdMD5());
            FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            energyExportDataSheetKasaStyleDialogRd.showSingle(supportFragmentManager);
            return;
        }
        EnergyExportDataSheetDialog energyExportDataSheetDialogRd = EnergyExportDataSheetDialog.rd(this$0.getMDeviceIdMD5());
        FragmentManager supportFragmentManager2 = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager2, "supportFragmentManager");
        energyExportDataSheetDialogRd.showSingle(supportFragmentManager2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(EnergyPowerMonitoringKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (kotlin.jvm.internal.j.c(this$0.mh().P().getValue(), Boolean.TRUE)) {
            Toast.makeText(this$0, R.string.camera_share_tip_no_permission, 0).show();
        } else {
            this$0.sh();
        }
        PopupWindow popupWindow = this$0.popupMenu;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    private final void sh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.delete_all_data_warning)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.p1
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                EnergyPowerMonitoringKasaStyleActivity.th(this.f45329a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(EnergyPowerMonitoringKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PopupWindow popupWindow = this$0.popupMenu;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        com.tplink.libbaseui.base.utils.f0.w(this$0);
        this$0.mh().r();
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
        this.f45246d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f45246d;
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
        return R.layout.activity_energy_power_monitoring_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.energy_monitoring);
        ActivityEnergyPowerMonitoringKasaStyleBinding mBinding = getMBinding();
        mBinding.f26695c.setUserInputEnabled(false);
        mBinding.f26695c.setAdapter(new EnergyPowerMonitoringFragmentAdapter(this, getMDeviceIdMD5()));
        new TabLayoutMediator(mBinding.f26693a, mBinding.f26695c, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.o1
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                EnergyPowerMonitoringKasaStyleActivity.oh(tab, i11);
            }
        }).attach();
        mh().A();
    }

    public final PlugEnergyMonitorViewModel mh() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    public final PlugDetailViewModel nh() {
        return (PlugDetailViewModel) this.mViewModel2.getValue();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_energy_power_monitoring, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        int itemId = item.getItemId();
        if (itemId == R.id.action_calendar) {
            gotoActivityByDeviceIdMD5(EnergyUsageCalendarKasaStyleActivity.class, getMDeviceIdMD5());
        } else if (itemId == R.id.action_second_menu) {
            View view = getMBinding().f26694b;
            kotlin.jvm.internal.j.g(view, "mBinding.toolbar");
            ph(view);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        mh().D();
        mh().K();
        mh().F(true);
        nh().l0();
        mh().A();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        lh();
        nh().o0();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        if (TextUtils.isEmpty(mh().v())) {
            MediatorLiveData<String> mediatorLiveDataW = mh().w();
            final AnonymousClass1 anonymousClass1 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyPowerMonitoringKasaStyleActivity.subscribeToViewModel.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String str) {
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                    invoke2(str);
                    return pf0.j.f86523a;
                }
            };
            mediatorLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.k1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    EnergyPowerMonitoringKasaStyleActivity.uh(anonymousClass1, obj);
                }
            });
        }
        MutableLiveData<p20.a<Boolean>> mutableLiveDataH = mh().H();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyPowerMonitoringKasaStyleActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA;
                com.tplink.libbaseui.base.utils.f0.j();
                if (aVar == null || (boolA = aVar.a()) == null) {
                    return;
                }
                EnergyPowerMonitoringKasaStyleActivity energyPowerMonitoringKasaStyleActivity = EnergyPowerMonitoringKasaStyleActivity.this;
                if (!boolA.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.A(energyPowerMonitoringKasaStyleActivity, R.string.common_operation_failed);
                } else {
                    energyPowerMonitoringKasaStyleActivity.mh().F(true);
                    energyPowerMonitoringKasaStyleActivity.mh().D();
                }
            }
        };
        mutableLiveDataH.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.l1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyPowerMonitoringKasaStyleActivity.vh(lVar, obj);
            }
        });
    }
}
