package com.tplink.iot.kasadevices.kasatrv.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityKe110HistoryDataBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.adapter.Ke110HistoryDataFragmentAdapter;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.KE110DownloadDataFragment;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110HistoryDataViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVKe110HistoryDataActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0011B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u001b\u0010\u0015\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110HistoryDataActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKe110HistoryDataBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "lh", "nh", "qh", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "initView", "subscribeToViewModel", "loadData", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "a", "Lpf0/f;", "mh", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "mViewModel", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVKe110HistoryDataActivity extends IoTMVVMBaseActivity<ActivityKe110HistoryDataBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f43316b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<Ke110HistoryDataViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110HistoryDataActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Ke110HistoryDataViewModel invoke() {
            KasaTRVKe110HistoryDataActivity kasaTRVKe110HistoryDataActivity = this.this$0;
            return (Ke110HistoryDataViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVKe110HistoryDataActivity, new IoTViewModelFactory(kasaTRVKe110HistoryDataActivity, kasaTRVKe110HistoryDataActivity.getMDeviceIdMD5())).get(Ke110HistoryDataViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110HistoryDataActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVKe110HistoryDataActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110HistoryDataActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) KasaTRVKe110HistoryDataActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public static final /* synthetic */ ActivityKe110HistoryDataBinding hh(KasaTRVKe110HistoryDataActivity kasaTRVKe110HistoryDataActivity) {
        return kasaTRVKe110HistoryDataActivity.getMBinding();
    }

    private final void lh() {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KasaTRVKe110HistoryDataActivity$getAllHistoryData$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nh() {
        TextViewPlus textViewPlus = getMBinding().f27948k;
        kotlin.jvm.internal.j.g(textViewPlus, "mBinding.tvTitle");
        textViewPlus.setVisibility(0);
        ImageView imageView = getMBinding().f27942c;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivDownload");
        imageView.setVisibility(0);
        RelativeLayout relativeLayout = getMBinding().f27944e;
        kotlin.jvm.internal.j.g(relativeLayout, "mBinding.llNetworkError");
        relativeLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 != 0 ? i11 != 1 ? R.string.pem_year_tab : R.string.pem_month_tab : R.string.common_day);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(ToastTipBarView this_apply, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this_apply.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh() {
        TextViewPlus textViewPlus = getMBinding().f27948k;
        kotlin.jvm.internal.j.g(textViewPlus, "mBinding.tvTitle");
        textViewPlus.setVisibility(8);
        ImageView imageView = getMBinding().f27942c;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivDownload");
        imageView.setVisibility(8);
        RelativeLayout relativeLayout = getMBinding().f27944e;
        kotlin.jvm.internal.j.g(relativeLayout, "mBinding.llNetworkError");
        relativeLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43316b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43316b;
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
        return R.layout.activity_ke110_history_data;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.standard_background));
        ActivityKe110HistoryDataBinding mBinding = getMBinding();
        mBinding.d(this);
        mBinding.f27949o.setAdapter(new Ke110HistoryDataFragmentAdapter(this, getMDeviceIdMD5()));
        new TabLayoutMediator(mBinding.f27945f, mBinding.f27949o, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a2
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                KasaTRVKe110HistoryDataActivity.oh(tab, i11);
            }
        }).attach();
        final ToastTipBarView toastTipBarView = getMBinding().f27946g;
        toastTipBarView.setOnTipBarClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVKe110HistoryDataActivity.ph(toastTipBarView, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        lh();
    }

    public final Ke110HistoryDataViewModel mh() {
        return (Ke110HistoryDataViewModel) this.mViewModel.getValue();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.iv_download) {
            if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
                finish();
                return;
            } else {
                if (numValueOf != null && numValueOf.intValue() == R.id.btn_retry) {
                    lh();
                    return;
                }
                return;
            }
        }
        if (kotlin.jvm.internal.j.c(mh().f0().getValue(), Boolean.TRUE)) {
            if (es.a.f75371a.a()) {
                return;
            }
            getMBinding().f27946g.f(3000);
        } else {
            KE110DownloadDataFragment kE110DownloadDataFragmentA = KE110DownloadDataFragment.INSTANCE.a(getMDeviceIdMD5());
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            kE110DownloadDataFragmentA.showSingle(supportFragmentManager);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<Boolean> liveDataF0 = mh().f0();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110HistoryDataActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean hasNoHistoryData) {
                kotlin.jvm.internal.j.g(hasNoHistoryData, "hasNoHistoryData");
                if (hasNoHistoryData.booleanValue()) {
                    KasaTRVKe110HistoryDataActivity.hh(KasaTRVKe110HistoryDataActivity.this).f27942c.setAlpha(0.4f);
                } else {
                    KasaTRVKe110HistoryDataActivity.hh(KasaTRVKe110HistoryDataActivity.this).f27942c.setAlpha(1.0f);
                }
            }
        };
        liveDataF0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110HistoryDataActivity.rh(lVar, obj);
            }
        });
    }
}
