package com.tplink.iot.kasadevices.common.view;

import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.ActivitySwitchStripDefaultStatesKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devicefeature.defaultstates.IoTDefaultStatesViewModel;
import com.tplink.iot.kasadevices.common.adapter.DefaultStateFragmentAdapter;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TapoSwitchStripDefaultStatesActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/TapoSwitchStripDefaultStatesActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySwitchStripDefaultStatesKasaStyleBinding;", "Lpf0/j;", "jh", "kh", "", "getLayoutId", "initView", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "onBackPressed", "Lcom/tplink/iot/devicefeature/defaultstates/IoTDefaultStatesViewModel;", "a", "Lpf0/f;", "getMViewModel", "()Lcom/tplink/iot/devicefeature/defaultstates/IoTDefaultStatesViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoSwitchStripDefaultStatesActivity extends IoTMVVMBaseActivity<ActivitySwitchStripDefaultStatesKasaStyleBinding> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f42458b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<IoTDefaultStatesViewModel>() { // from class: com.tplink.iot.kasadevices.common.view.TapoSwitchStripDefaultStatesActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final IoTDefaultStatesViewModel invoke() {
            TapoSwitchStripDefaultStatesActivity tapoSwitchStripDefaultStatesActivity = this.this$0;
            TapoSwitchStripDefaultStatesActivity tapoSwitchStripDefaultStatesActivity2 = this.this$0;
            return (IoTDefaultStatesViewModel) new ViewModelProvider(tapoSwitchStripDefaultStatesActivity, new IoTViewModelFactory(tapoSwitchStripDefaultStatesActivity2, tapoSwitchStripDefaultStatesActivity2.getMDeviceIdMD5())).get(IoTDefaultStatesViewModel.class);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 == 0 ? R.string.dimmer_switch : R.string.ceiling_fan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        StringBuilder sb2 = new StringBuilder();
        sb2.append('f');
        RecyclerView.Adapter adapter = getMBinding().f30011b.getAdapter();
        sb2.append(adapter != null ? Long.valueOf(adapter.getItemId(0)) : null);
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(sb2.toString());
        if (fragmentFindFragmentByTag == null || !(fragmentFindFragmentByTag instanceof TapoSwitchStripDefaultStatesFragment)) {
            return;
        }
        ((TapoSwitchStripDefaultStatesFragment) fragmentFindFragmentByTag).ud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        StringBuilder sb2 = new StringBuilder();
        sb2.append('f');
        RecyclerView.Adapter adapter = getMBinding().f30011b.getAdapter();
        sb2.append(adapter != null ? Long.valueOf(adapter.getItemId(1)) : null);
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(sb2.toString());
        if (fragmentFindFragmentByTag == null || !(fragmentFindFragmentByTag instanceof FanDefaultStatesFragment)) {
            return;
        }
        ((FanDefaultStatesFragment) fragmentFindFragmentByTag).rd();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42458b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42458b;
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
        return R.layout.activity_switch_strip_default_states_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.bulb_settings_default_state);
        ActivitySwitchStripDefaultStatesKasaStyleBinding mBinding = getMBinding();
        mBinding.f30011b.setAdapter(new DefaultStateFragmentAdapter(this, getMDeviceIdMD5()));
        new TabLayoutMediator(mBinding.f30010a, mBinding.f30011b, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.kasadevices.common.view.g0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                TapoSwitchStripDefaultStatesActivity.ih(tab, i11);
            }
        }).attach();
        mBinding.f30011b.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasadevices.common.view.TapoSwitchStripDefaultStatesActivity$initView$1$2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                if (i11 == 0) {
                    this.f42459a.kh();
                } else {
                    this.f42459a.jh();
                }
                super.onPageSelected(i11);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        kh();
        jh();
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        kh();
        jh();
        finish();
        return true;
    }
}
