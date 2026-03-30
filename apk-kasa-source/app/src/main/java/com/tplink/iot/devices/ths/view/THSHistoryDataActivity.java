package com.tplink.iot.devices.ths.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.ActivityThsHistoryDataBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.ths.view.adapter.HistoryDataFragmentAdapter;
import com.tplink.iot.devices.ths.viewmodel.THSHistoryDataViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: THSHistoryDataActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000fB\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016R\u001b\u0010\u0013\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSHistoryDataActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityThsHistoryDataBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "kh", "lh", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "initView", "subscribeToViewModel", "Lcom/tplink/iot/devices/ths/viewmodel/THSHistoryDataViewModel;", "a", "Lpf0/f;", "mh", "()Lcom/tplink/iot/devices/ths/viewmodel/THSHistoryDataViewModel;", "mViewModel", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSHistoryDataActivity extends IoTMVVMBaseActivity<ActivityThsHistoryDataBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f41343b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<THSHistoryDataViewModel>() { // from class: com.tplink.iot.devices.ths.view.THSHistoryDataActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final THSHistoryDataViewModel invoke() {
            THSHistoryDataActivity tHSHistoryDataActivity = this.this$0;
            return (THSHistoryDataViewModel) ((AndroidViewModel) new ViewModelProvider(tHSHistoryDataActivity, new IoTViewModelFactory(tHSHistoryDataActivity, tHSHistoryDataActivity.getMDeviceIdMD5())).get(THSHistoryDataViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.ths.view.THSHistoryDataActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: THSHistoryDataActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSHistoryDataActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) THSHistoryDataActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public static final /* synthetic */ ActivityThsHistoryDataBinding ih(THSHistoryDataActivity tHSHistoryDataActivity) {
        return tHSHistoryDataActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kh() {
        if (mh().M().getValue() == null) {
            getMBinding().f30215c.setEnabled(false);
            getMBinding().f30215c.setAlpha(0.4f);
            return;
        }
        THSHistoryDataResult value = mh().M().getValue();
        kotlin.jvm.internal.j.e(value);
        THSHistoryData data = value.getData();
        if (CollectionUtils.isEmpty(data.getDay()) && CollectionUtils.isEmpty(data.getMonth()) && CollectionUtils.isEmpty(data.getYear())) {
            getMBinding().f30215c.setEnabled(false);
            getMBinding().f30215c.setAlpha(0.4f);
        } else {
            getMBinding().f30215c.setEnabled(true);
            getMBinding().f30215c.setAlpha(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 != 0 ? i11 != 1 ? R.string.pem_year_tab : R.string.pem_month_tab : R.string.common_day);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(THSHistoryDataActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.x.B(this$0.getMDeviceIdMD5());
        com.tplink.libbaseui.base.utils.f0.w(this$0);
        this$0.mh().E();
        this$0.mh().B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41343b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41343b;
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
        return R.layout.activity_ths_history_data;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        mh().E();
        mh().B();
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.standard_background));
        ActivityThsHistoryDataBinding mBinding = getMBinding();
        mBinding.d(this);
        mBinding.f30220i.setAdapter(new HistoryDataFragmentAdapter(this, getMDeviceIdMD5()));
        new TabLayoutMediator(mBinding.f30218f, mBinding.f30220i, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.devices.ths.view.a0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                THSHistoryDataActivity.nh(tab, i11);
            }
        }).attach();
        mBinding.f30220i.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.devices.ths.view.THSHistoryDataActivity$initView$1$2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                if (i11 == 0) {
                    uo.x.q(this.f41344a.getMDeviceIdMD5());
                } else if (i11 == 1) {
                    uo.x.r(this.f41344a.getMDeviceIdMD5());
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    uo.x.s(this.f41344a.getMDeviceIdMD5());
                }
            }
        });
        mBinding.f30213a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.ths.view.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSHistoryDataActivity.oh(this.f41373a, view);
            }
        });
        if (com.tplink.libbaseui.base.core.m.i()) {
            TabLayout tabLayout = getMBinding().f30218f;
            tabLayout.setBackground(ContextCompat.getDrawable(tabLayout.getContext(), R.drawable.shape_sliding_selector_tab_bgd_tapo));
            tabLayout.setSelectedTabIndicator(ContextCompat.getDrawable(tabLayout.getContext(), R.drawable.bg_tablayout_indicator_corners_pad1));
            getMBinding().f30213a.setStateListAnimator(null);
            getMBinding().f30216d.setImageResource(2131234750);
        }
    }

    public final void lh() {
        uo.x.t(getMDeviceIdMD5());
        THSDownloadDataFragment tHSDownloadDataFragmentA = THSDownloadDataFragment.INSTANCE.a(getMDeviceIdMD5());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        tHSDownloadDataFragmentA.showSingle(supportFragmentManager);
    }

    public final THSHistoryDataViewModel mh() {
        return (THSHistoryDataViewModel) this.mViewModel.getValue();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_download) {
            lh();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            finish();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MutableLiveData<p20.a<Boolean>> mutableLiveDataJ = mh().J();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSHistoryDataActivity.subscribeToViewModel.1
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
                Boolean boolA = aVar.a();
                if (boolA != null) {
                    THSHistoryDataActivity tHSHistoryDataActivity = THSHistoryDataActivity.this;
                    if (boolA.booleanValue()) {
                        THSHistoryDataActivity.ih(tHSHistoryDataActivity).f30215c.setVisibility(0);
                        THSHistoryDataActivity.ih(tHSHistoryDataActivity).f30217e.setVisibility(8);
                        tHSHistoryDataActivity.kh();
                    } else {
                        THSHistoryDataResult value = tHSHistoryDataActivity.mh().M().getValue();
                        if (value == null) {
                            THSHistoryDataActivity.ih(tHSHistoryDataActivity).f30215c.setVisibility(8);
                            THSHistoryDataActivity.ih(tHSHistoryDataActivity).f30217e.setVisibility(0);
                        } else if (!CollectionUtils.isEmpty(value.getData().getDay()) || !CollectionUtils.isEmpty(value.getData().getMonth()) || !CollectionUtils.isEmpty(value.getData().getYear())) {
                            com.tplink.libbaseui.base.utils.f0.A(tHSHistoryDataActivity, R.string.common_operation_failed);
                            return;
                        } else {
                            THSHistoryDataActivity.ih(tHSHistoryDataActivity).f30215c.setVisibility(8);
                            THSHistoryDataActivity.ih(tHSHistoryDataActivity).f30217e.setVisibility(0);
                        }
                    }
                    com.tplink.libbaseui.base.utils.f0.j();
                }
            }
        };
        mutableLiveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.devices.ths.view.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSHistoryDataActivity.ph(lVar, obj);
            }
        });
    }
}
