package com.tplink.iot.view.iotplug.energymonitor.bill;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.FragmentBillSettingBinding;
import com.tplink.iot.view.iotplug.energymonitor.adapter.BillSeasonAdapter;
import com.tplink.iot.view.iotplug.energymonitor.adapter.SyncPlugItemBean;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import com.tplink.libtpnetwork.enumerate.EnumPlugBillType;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: BillSettingFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\f\u0010\t\u001a\u00020\b*\u00020\bH\u0002J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingFragment;", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillBaseFragment;", "Lcom/tplink/iot/databinding/FragmentBillSettingBinding;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "config", "Lpf0/j;", "Ze", "ve", "", "xe", "initView", "td", "", "getLayoutId", "jd", "", "onBackPressed", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Zc", "()Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "mOnMenuItemClickListener", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillSettingFragment extends BillBaseFragment<FragmentBillSettingBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f51334k = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ke(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ve(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ye(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ze(ElectricityPriceConfig electricityPriceConfig) {
        Integer constantPrice;
        FragmentBillSettingBinding mBinding = getMBinding();
        boolean zC = kotlin.jvm.internal.j.c(electricityPriceConfig.getType(), EnumPlugBillType.TIME_OF_USE.getType());
        mBinding.f31368k.setText(getString(zC ? R.string.periodic_billing : R.string.singular_billing));
        ConstraintLayout rlSingularBill = mBinding.f31364e;
        kotlin.jvm.internal.j.g(rlSingularBill, "rlSingularBill");
        rlSingularBill.setVisibility(zC ^ true ? 0 : 8);
        if (electricityPriceConfig.getConstantPrice() == null || ((constantPrice = electricityPriceConfig.getConstantPrice()) != null && constantPrice.intValue() == 0)) {
            mBinding.f31360a.setText("");
        } else {
            AppCompatEditText appCompatEditText = mBinding.f31360a;
            kotlin.jvm.internal.j.e(electricityPriceConfig.getConstantPrice());
            String str = String.format("%s", Arrays.copyOf(new Object[]{Float.valueOf(r9.intValue() / 1000.0f)}, 1));
            kotlin.jvm.internal.j.g(str, "format(this, *args)");
            appCompatEditText.setText(xe(str));
        }
        FrameLayout flTab = mBinding.f31361b;
        kotlin.jvm.internal.j.g(flTab, "flTab");
        flTab.setVisibility(zC ? 0 : 8);
        ViewPager2 vp2 = mBinding.f31373s;
        kotlin.jvm.internal.j.g(vp2, "vp2");
        vp2.setVisibility(zC ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean de(BillSettingFragment this$0, MenuItem menuItem) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = false;
        if (menuItem != null && menuItem.getItemId() == R.id.common_save) {
            z11 = true;
        }
        if (z11) {
            com.tplink.libbaseui.base.utils.f0.w(this$0.Wc());
            this$0.cd().m0();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(BillSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wc().Od("BillTypeFragment", null);
        this$0.cd().g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(BillSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        BillSyncToPlugsFragment billSyncToPlugsFragment = new BillSyncToPlugsFragment(this$0.getMDeviceIdMD5());
        FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
        kotlin.jvm.internal.j.g(parentFragmentManager, "parentFragmentManager");
        billSyncToPlugsFragment.showSingle(parentFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(FragmentBillSettingBinding this_apply, BillSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.f31360a.requestFocus();
        Object systemService = this$0.Wc().getSystemService("input_method");
        if (systemService == null || !(systemService instanceof InputMethodManager)) {
            return;
        }
        ((InputMethodManager) systemService).showSoftInput(this_apply.f31360a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 == 0 ? R.string.summer : R.string.winter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(BillSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wc().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ve() {
        ElectricityPriceConfig electricityPriceConfigS = cd().getTempElectricityPriceConfig();
        uo.i.J(getMDeviceIdMD5(), electricityPriceConfigS.getType());
        if (!kotlin.jvm.internal.j.c(electricityPriceConfigS.getType(), EnumPlugBillType.CONSTANT.getType())) {
            uo.i.K(getMDeviceIdMD5(), electricityPriceConfigS.getTimeOfUseConfig(), cd().J(), cd().getDeviceRegion());
            return;
        }
        uo.i.L(getMDeviceIdMD5(), (electricityPriceConfigS.getConstantPrice() != null ? r0.intValue() : 0) / 1000.0f, cd().J());
    }

    private final String xe(String str) {
        String strG0 = StringsKt__StringsKt.G0(str, '0');
        if (!(strG0.length() > 0) || Character.isDigit(kotlin.text.v.J0(strG0))) {
            return strG0;
        }
        String strSubstring = strG0.substring(0, strG0.length() - 1);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public Toolbar.OnMenuItemClickListener Zc() {
        return new Toolbar.OnMenuItemClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.t
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BillSettingFragment.de(this.f51405a, menuItem);
            }
        };
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f51334k.clear();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_bill_setting;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void initView() {
        super.initView();
        final FragmentBillSettingBinding mBinding = getMBinding();
        mBinding.f31363d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingFragment.le(this.f51413a, view);
            }
        });
        mBinding.f31372r.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingFragment.me(this.f51364a, view);
            }
        });
        mBinding.f31373s.setAdapter(new BillSeasonAdapter(Wc(), getMDeviceIdMD5()));
        mBinding.f31364e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingFragment.ne(mBinding, this, view);
            }
        });
        mBinding.f31360a.addTextChangedListener(new b(mBinding));
        mBinding.f31360a.setFilters(new jr.a[]{new jr.a(5, 3)});
        new TabLayoutMediator(mBinding.f31365f, mBinding.f31373s, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.c0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                BillSettingFragment.pe(tab, i11);
            }
        }).attach();
        if (!TextUtils.isEmpty(cd().J())) {
            getMBinding().f31370p.setText(cd().J() + "/kWh");
        }
        ((Toolbar) mBinding.getRoot().findViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingFragment.re(this.f51403a, view);
            }
        });
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int jd() {
        return R.string.bill_settings;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (cd().W()) {
            Wc().Bh();
            return true;
        }
        Wc().finish();
        return true;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void td() {
        MediatorLiveData<ElectricityPriceConfig> mediatorLiveDataT = cd().T();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ElectricityPriceConfig electricityPriceConfig) {
                invoke2(electricityPriceConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ElectricityPriceConfig electricityPriceConfig) {
                if (electricityPriceConfig != null) {
                    this.this$0.Ze(electricityPriceConfig);
                }
            }
        };
        mediatorLiveDataT.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingFragment.Le(lVar, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataU = cd().U();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar2 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingFragment$subscribeToViewModel$2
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
                    BillSettingFragment billSettingFragment = this.this$0;
                    com.tplink.libbaseui.base.utils.f0.j();
                    if (!boolA.booleanValue()) {
                        com.tplink.libbaseui.base.utils.f0.A(billSettingFragment.requireActivity(), R.string.common_operation_failed);
                    } else {
                        billSettingFragment.Wc().finish();
                        billSettingFragment.ve();
                    }
                }
            }
        };
        mutableLiveDataU.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingFragment.Ve(lVar2, obj);
            }
        });
        LiveData<List<BaseALIoTDevice>> liveDataI = cd().I();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar3 = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                if (list != null) {
                    TextView textView = this.this$0.getMBinding().f31372r;
                    kotlin.jvm.internal.j.g(textView, "mBinding.tvSync");
                    textView.setVisibility(list.isEmpty() ^ true ? 0 : 8);
                }
            }
        };
        liveDataI.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingFragment.Ye(lVar3, obj);
            }
        });
        MutableLiveData<List<SyncPlugItemBean>> mutableLiveDataR = cd().R();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<List<? extends SyncPlugItemBean>, pf0.j> lVar4 = new yf0.l<List<? extends SyncPlugItemBean>, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingFragment$subscribeToViewModel$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends SyncPlugItemBean> list) {
                invoke2((List<SyncPlugItemBean>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SyncPlugItemBean> list) {
                if (list == null) {
                    this.this$0.getMBinding().f31372r.setText(R.string.sync_bill_settings_to_all_plugs);
                } else if ((!list.isEmpty()) && ((SyncPlugItemBean) CollectionsKt___CollectionsKt.L(list)).getStatus() == 3) {
                    this.this$0.getMBinding().f31372r.setText(R.string.sync_bill_settings_to_all_plugs);
                } else {
                    this.this$0.getMBinding().f31372r.setText(R.string.syncing);
                }
            }
        };
        mutableLiveDataR.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingFragment.De(lVar4, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataO = cd().O();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar5 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingFragment$subscribeToViewModel$5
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
                    BillSettingFragment billSettingFragment = this.this$0;
                    if (bool.booleanValue()) {
                        View saveItemView = billSettingFragment.getSaveItemView();
                        if (saveItemView == null) {
                            return;
                        }
                        saveItemView.setEnabled(billSettingFragment.cd().W());
                        return;
                    }
                    View saveItemView2 = billSettingFragment.getSaveItemView();
                    if (saveItemView2 == null) {
                        return;
                    }
                    saveItemView2.setEnabled(false);
                }
            }
        };
        mutableLiveDataO.observe(viewLifecycleOwner5, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingFragment.Fe(lVar5, obj);
            }
        });
        MediatorLiveData<String> mediatorLiveDataK = cd().K();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        final yf0.l<String, pf0.j> lVar6 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingFragment$subscribeToViewModel$6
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
                if (str != null) {
                    this.this$0.getMBinding().f31370p.setText(str + "/kWh");
                }
            }
        };
        mediatorLiveDataK.observe(viewLifecycleOwner6, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingFragment.Ke(lVar6, obj);
            }
        });
    }

    /* JADX INFO: compiled from: BillSettingFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/bill/BillSettingFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FragmentBillSettingBinding f51336b;

        b(FragmentBillSettingBinding fragmentBillSettingBinding) {
            this.f51336b = fragmentBillSettingBinding;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Float fA = jr.a.INSTANCE.a(String.valueOf(editable));
            if (fA != null) {
                BillSettingFragment.this.getMBinding().f31370p.setVisibility(0);
                if (fA.floatValue() > 15000.0f) {
                    this.f51336b.f31360a.setText("15000");
                    return;
                }
                BillSettingFragment.this.cd().getTempElectricityPriceConfig().setConstantPrice(Integer.valueOf(ag0.c.b(fA.floatValue() * 100.0f) * 10));
            } else {
                BillSettingFragment.this.getMBinding().f31370p.setVisibility(8);
                BillSettingFragment.this.cd().getTempElectricityPriceConfig().setConstantPrice(0);
            }
            View viewGd = BillSettingFragment.this.getSaveItemView();
            if (viewGd == null) {
                return;
            }
            viewGd.setEnabled(BillSettingFragment.this.cd().W());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
