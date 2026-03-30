package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.annotation.SuppressLint;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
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
import com.tplink.iot.databinding.FragmentBillSettingKasaStyleBinding;
import com.tplink.iot.view.iotplug.energymonitor.adapter.BillSeasonAdapter;
import com.tplink.iot.view.iotplug.energymonitor.adapter.SyncPlugItemBean;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.TimeOfUseConfig;
import com.tplink.libtpnetwork.enumerate.EnumPlugBillType;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: BillSettingKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\f\u0010\t\u001a\u00020\b*\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0017J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSettingKasaStyleFragment;", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillBaseFragment;", "Lcom/tplink/iot/databinding/FragmentBillSettingKasaStyleBinding;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "config", "Lpf0/j;", "Lg", "Xf", "", "bg", "", "showTab", "Ig", "Hg", "ag", "initView", "td", "", "getLayoutId", "jd", "onBackPressed", "onResume", "k", "Z", "mSavetoSync", "o", "Ljava/lang/String;", "mCurr", "p", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "mOriginPriceConfig", "q", "mOriginSwitch", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Zc", "()Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "mOnMenuItemClickListener", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillSettingKasaStyleFragment extends BillBaseFragment<FragmentBillSettingKasaStyleBinding> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private ElectricityPriceConfig mOriginPriceConfig;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f45196r = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mSavetoSync = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mCurr = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mOriginSwitch = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bf(BillSettingKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        BillSyncToPlugsKasaStyleFragment billSyncToPlugsKasaStyleFragment = new BillSyncToPlugsKasaStyleFragment(this$0.getMDeviceIdMD5());
        FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
        kotlin.jvm.internal.j.g(parentFragmentManager, "parentFragmentManager");
        billSyncToPlugsKasaStyleFragment.showSingle(parentFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ff(BillSettingKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.w(this$0.Wc());
        this$0.cd().m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Hg(ElectricityPriceConfig electricityPriceConfig) {
        if (electricityPriceConfig != null) {
            if (cd().a0(electricityPriceConfig)) {
                sd(R.string.initial_set_price);
                FragmentBillSettingKasaStyleBinding mBinding = getMBinding();
                mBinding.f31385i.setVisibility(8);
                mBinding.H.setVisibility(8);
                View viewGd = getSaveItemView();
                if (viewGd != null) {
                    viewGd.setVisibility(8);
                }
                mBinding.B.setVisibility(8);
                mBinding.L.setUserInputEnabled(false);
                return;
            }
            sd(R.string.bill_settings);
            FragmentBillSettingKasaStyleBinding mBinding2 = getMBinding();
            mBinding2.f31385i.setVisibility(0);
            mBinding2.H.setVisibility(0);
            mBinding2.f31379b.setVisibility(8);
            mBinding2.f31380c.setVisibility(8);
            View viewGd2 = getSaveItemView();
            if (viewGd2 != null) {
                viewGd2.setVisibility(0);
            }
            mBinding2.f31378a.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void If(BillSettingKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.w(this$0.Wc());
        this$0.cd().s0();
    }

    private final void Ig(boolean z11) {
        final FragmentBillSettingKasaStyleBinding mBinding = getMBinding();
        if (!z11) {
            mBinding.L.setCurrentItem(0);
        }
        mBinding.f31387o.post(new Runnable() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.v
            @Override // java.lang.Runnable
            public final void run() {
                BillSettingKasaStyleFragment.Jg(mBinding);
            }
        });
        if (z11 && cd().a0(this.mOriginPriceConfig)) {
            if (mBinding.L.getCurrentItem() == 0) {
                TextView btnSaveToSync = mBinding.f31380c;
                kotlin.jvm.internal.j.g(btnSaveToSync, "btnSaveToSync");
                btnSaveToSync.setVisibility(8);
                TextView btnSave = mBinding.f31379b;
                kotlin.jvm.internal.j.g(btnSave, "btnSave");
                btnSave.setVisibility(8);
                TextView btnNext = mBinding.f31378a;
                kotlin.jvm.internal.j.g(btnNext, "btnNext");
                btnNext.setVisibility(0);
            } else {
                TextView btnNext2 = mBinding.f31378a;
                kotlin.jvm.internal.j.g(btnNext2, "btnNext");
                btnNext2.setVisibility(8);
                ag();
            }
        } else if (z11 || !cd().a0(this.mOriginPriceConfig)) {
            TextView btnNext3 = mBinding.f31378a;
            kotlin.jvm.internal.j.g(btnNext3, "btnNext");
            btnNext3.setVisibility(8);
        } else {
            TextView btnNext4 = mBinding.f31378a;
            kotlin.jvm.internal.j.g(btnNext4, "btnNext");
            btnNext4.setVisibility(8);
            ag();
        }
        if (z11) {
            TimeOfUseConfig timeOfUseConfig = cd().getTempElectricityPriceConfig().getTimeOfUseConfig();
            if (timeOfUseConfig != null) {
                timeOfUseConfig.getSummerConfig().getPeriod().set(0, 5);
                timeOfUseConfig.getSummerConfig().getPeriod().set(1, 1);
                timeOfUseConfig.getSummerConfig().getPeriod().set(2, 10);
                timeOfUseConfig.getSummerConfig().getPeriod().set(3, 31);
                timeOfUseConfig.getWinterConfig().getPeriod().set(0, 11);
                timeOfUseConfig.getWinterConfig().getPeriod().set(1, 1);
                timeOfUseConfig.getWinterConfig().getPeriod().set(2, 4);
                timeOfUseConfig.getWinterConfig().getPeriod().set(3, 30);
            }
            cd().g0();
        }
        FrameLayout flTab = mBinding.f31382e;
        kotlin.jvm.internal.j.g(flTab, "flTab");
        flTab.setVisibility(z11 && !cd().a0(this.mOriginPriceConfig) ? 0 : 8);
        cd().Y().postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jg(FragmentBillSettingKasaStyleBinding this_apply) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this_apply.f31387o.fullScroll(33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lf(final FragmentBillSettingKasaStyleBinding this_apply, BillSettingKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.L.setCurrentItem(1);
        this_apply.f31387o.post(new Runnable() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.x
            @Override // java.lang.Runnable
            public final void run() {
                BillSettingKasaStyleFragment.Pf(this_apply);
            }
        });
        TextView btnNext = this_apply.f31378a;
        kotlin.jvm.internal.j.g(btnNext, "btnNext");
        btnNext.setVisibility(8);
        FrameLayout flTab = this_apply.f31382e;
        kotlin.jvm.internal.j.g(flTab, "flTab");
        flTab.setVisibility(8);
        this$0.ag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lg(ElectricityPriceConfig electricityPriceConfig) {
        Integer constantPrice;
        FragmentBillSettingKasaStyleBinding mBinding = getMBinding();
        boolean zC = kotlin.jvm.internal.j.c(electricityPriceConfig.getType(), EnumPlugBillType.TIME_OF_USE.getType());
        mBinding.I.setVisibility(zC ? 0 : 8);
        mBinding.f31394x.setText(getString(zC ? R.string.periodic_billing : R.string.singular_billing));
        ConstraintLayout rlSingularBill = mBinding.f31386k;
        kotlin.jvm.internal.j.g(rlSingularBill, "rlSingularBill");
        rlSingularBill.setVisibility(zC ^ true ? 0 : 8);
        if (electricityPriceConfig.getConstantPrice() == null || ((constantPrice = electricityPriceConfig.getConstantPrice()) != null && constantPrice.intValue() == 0)) {
            mBinding.f31381d.setText("");
        } else {
            AppCompatEditText appCompatEditText = mBinding.f31381d;
            kotlin.jvm.internal.j.e(electricityPriceConfig.getConstantPrice());
            String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(r9.intValue() / 1000.0f)}, 1));
            kotlin.jvm.internal.j.g(str, "format(this, *args)");
            appCompatEditText.setText(bg(str));
        }
        FrameLayout flTab = mBinding.f31382e;
        kotlin.jvm.internal.j.g(flTab, "flTab");
        flTab.setVisibility(zC && kotlin.jvm.internal.j.c(cd().Y().getValue(), Boolean.TRUE) && !cd().a0(this.mOriginPriceConfig) ? 0 : 8);
        ViewPager2 vp2 = mBinding.L;
        kotlin.jvm.internal.j.g(vp2, "vp2");
        vp2.setVisibility(zC ? 0 : 8);
        if (cd().a0(this.mOriginPriceConfig) && zC && kotlin.jvm.internal.j.c(cd().Y().getValue(), Boolean.TRUE)) {
            FrameLayout flTab2 = mBinding.f31382e;
            kotlin.jvm.internal.j.g(flTab2, "flTab");
            flTab2.setVisibility(8);
            if (mBinding.L.getCurrentItem() == 0) {
                TextView btnSaveToSync = mBinding.f31380c;
                kotlin.jvm.internal.j.g(btnSaveToSync, "btnSaveToSync");
                btnSaveToSync.setVisibility(8);
                TextView btnSave = mBinding.f31379b;
                kotlin.jvm.internal.j.g(btnSave, "btnSave");
                btnSave.setVisibility(8);
                TextView btnNext = mBinding.f31378a;
                kotlin.jvm.internal.j.g(btnNext, "btnNext");
                btnNext.setVisibility(0);
            } else {
                TextView btnNext2 = mBinding.f31378a;
                kotlin.jvm.internal.j.g(btnNext2, "btnNext");
                btnNext2.setVisibility(8);
                ag();
            }
        }
        if (!cd().a0(this.mOriginPriceConfig) || zC) {
            return;
        }
        TextView textView = getMBinding().B;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvSync");
        textView.setVisibility(this.mSavetoSync ? 0 : 8);
        TextView textView2 = getMBinding().f31380c;
        kotlin.jvm.internal.j.g(textView2, "mBinding.btnSaveToSync");
        textView2.setVisibility(this.mSavetoSync ? 0 : 8);
        TextView textView3 = getMBinding().f31379b;
        kotlin.jvm.internal.j.g(textView3, "mBinding.btnSave");
        TextView textView4 = getMBinding().f31380c;
        kotlin.jvm.internal.j.g(textView4, "mBinding.btnSaveToSync");
        textView3.setVisibility((textView4.getVisibility() == 0) ^ true ? 0 : 8);
        Hg(this.mOriginPriceConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pf(FragmentBillSettingKasaStyleBinding this_apply) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this_apply.f31387o.fullScroll(33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sf(FragmentBillSettingKasaStyleBinding this_apply, BillSettingKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.f31381d.requestFocus();
        Object systemService = this$0.Wc().getSystemService("input_method");
        if (systemService == null || !(systemService instanceof InputMethodManager)) {
            return;
        }
        ((InputMethodManager) systemService).showSoftInput(this_apply.f31381d, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vf(TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(tab, "tab");
        tab.setText(i11 == 0 ? R.string.summer : R.string.winter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wf(BillSettingKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wc().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Xf() {
        ElectricityPriceConfig electricityPriceConfigS = cd().getTempElectricityPriceConfig();
        uo.i.J(getMDeviceIdMD5(), electricityPriceConfigS.getType());
        if (!kotlin.jvm.internal.j.c(electricityPriceConfigS.getType(), EnumPlugBillType.CONSTANT.getType())) {
            uo.i.K(getMDeviceIdMD5(), electricityPriceConfigS.getTimeOfUseConfig(), cd().J(), cd().getDeviceRegion());
            return;
        }
        uo.i.L(getMDeviceIdMD5(), (electricityPriceConfigS.getConstantPrice() != null ? r0.intValue() : 0) / 1000.0f, cd().J());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ag() {
        TextView textView = getMBinding().B;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvSync");
        textView.setVisibility(this.mSavetoSync ? 0 : 8);
        TextView textView2 = getMBinding().f31380c;
        kotlin.jvm.internal.j.g(textView2, "mBinding.btnSaveToSync");
        textView2.setVisibility(this.mSavetoSync && getMBinding().L.getCurrentItem() == 1 ? 0 : 8);
        TextView textView3 = getMBinding().f31379b;
        kotlin.jvm.internal.j.g(textView3, "mBinding.btnSave");
        TextView textView4 = getMBinding().f31380c;
        kotlin.jvm.internal.j.g(textView4, "mBinding.btnSaveToSync");
        textView3.setVisibility(!(textView4.getVisibility() == 0) && getMBinding().L.getCurrentItem() == 1 ? 0 : 8);
        Hg(this.mOriginPriceConfig);
    }

    private final String bg(String str) {
        String strG0 = StringsKt__StringsKt.G0(str, '0');
        if (!(strG0.length() > 0) || Character.isDigit(kotlin.text.v.J0(strG0))) {
            return strG0;
        }
        String strSubstring = strG0.substring(0, strG0.length() - 1);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ng(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tf(BillSettingKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wc().Od("BillTypeKasaStyleFragment", null);
        this$0.cd().g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wf(FragmentBillSettingKasaStyleBinding this_apply, BillSettingKasaStyleFragment this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        View viewGd;
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.L.setUserInputEnabled(z11 && !this$0.cd().a0(this$0.mOriginPriceConfig));
        if (z12) {
            if (this$0.mOriginSwitch != z11 && (viewGd = this$0.getSaveItemView()) != null) {
                viewGd.setEnabled(true);
            }
            this$0.Ig(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean xe(BillSettingKasaStyleFragment this$0, MenuItem menuItem) {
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
    public static final void yg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public Toolbar.OnMenuItemClickListener Zc() {
        return new Toolbar.OnMenuItemClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.u
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BillSettingKasaStyleFragment.xe(this.f45344a, menuItem);
            }
        };
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f45196r.clear();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_bill_setting_kasa_style;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    @SuppressLint({"SetTextI18n"})
    public void initView() {
        super.initView();
        final FragmentBillSettingKasaStyleBinding mBinding = getMBinding();
        mBinding.f31379b.setEnabled(false);
        mBinding.f31378a.setEnabled(false);
        mBinding.f31380c.setEnabled(false);
        mBinding.f31385i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingKasaStyleFragment.tf(this.f45316a, view);
            }
        });
        mBinding.f31388p.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.w
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                BillSettingKasaStyleFragment.wf(mBinding, this, compoundButton, z11, z12);
            }
        });
        mBinding.B.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingKasaStyleFragment.Bf(this.f45357a, view);
            }
        });
        mBinding.f31379b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingKasaStyleFragment.Ff(this.f45360a, view);
            }
        });
        mBinding.f31380c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingKasaStyleFragment.If(this.f45275a, view);
            }
        });
        mBinding.L.setAdapter(new BillSeasonAdapter(Wc(), getMDeviceIdMD5()));
        mBinding.f31378a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingKasaStyleFragment.Lf(mBinding, this, view);
            }
        });
        mBinding.f31386k.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingKasaStyleFragment.Sf(mBinding, this, view);
            }
        });
        mBinding.f31381d.addTextChangedListener(new b(mBinding));
        mBinding.f31381d.setFilters(new jr.a[]{new jr.a(5, 3)});
        new TabLayoutMediator(mBinding.f31389q, mBinding.L, true, true, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.d0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                BillSettingKasaStyleFragment.Vf(tab, i11);
            }
        }).attach();
        String strA = yr.c.a(getContext());
        kotlin.jvm.internal.j.g(strA, "getLocationAndSetSymbol(context)");
        this.mCurr = strA;
        getMBinding().f31396z.setText(this.mCurr + "/kWh");
        ((Toolbar) mBinding.getRoot().findViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSettingKasaStyleFragment.Wf(this.f45293a, view);
            }
        });
        Hg(this.mOriginPriceConfig);
        mBinding.L.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$initView$1$11
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                if (this.f45199a.cd().a0(this.f45199a.mOriginPriceConfig) && kotlin.jvm.internal.j.c(this.f45199a.cd().Y().getValue(), Boolean.TRUE)) {
                    ElectricityPriceConfig value = this.f45199a.cd().T().getValue();
                    if (kotlin.jvm.internal.j.c(value != null ? value.getType() : null, EnumPlugBillType.TIME_OF_USE.getType())) {
                        FrameLayout flTab = mBinding.f31382e;
                        kotlin.jvm.internal.j.g(flTab, "flTab");
                        flTab.setVisibility(8);
                        if (i11 != 0) {
                            TextView btnNext = mBinding.f31378a;
                            kotlin.jvm.internal.j.g(btnNext, "btnNext");
                            btnNext.setVisibility(8);
                            this.f45199a.ag();
                            return;
                        }
                        TextView btnSaveToSync = mBinding.f31380c;
                        kotlin.jvm.internal.j.g(btnSaveToSync, "btnSaveToSync");
                        btnSaveToSync.setVisibility(8);
                        TextView btnSave = mBinding.f31379b;
                        kotlin.jvm.internal.j.g(btnSave, "btnSave");
                        btnSave.setVisibility(8);
                        TextView btnNext2 = mBinding.f31378a;
                        kotlin.jvm.internal.j.g(btnNext2, "btnNext");
                        btnNext2.setVisibility(0);
                    }
                }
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

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getMBinding().L.setUserInputEnabled(getMBinding().f31388p.isChecked() && !cd().a0(this.mOriginPriceConfig));
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void td() {
        LiveData<ElectricityPriceConfig> liveDataM = cd().M();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$subscribeToViewModel$1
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
                this.this$0.mOriginPriceConfig = electricityPriceConfig;
            }
        };
        liveDataM.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingKasaStyleFragment.cg(lVar, obj);
            }
        });
        MediatorLiveData<ElectricityPriceConfig> mediatorLiveDataT = cd().T();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar2 = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$subscribeToViewModel$2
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
                    this.this$0.Lg(electricityPriceConfig);
                }
            }
        };
        mediatorLiveDataT.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingKasaStyleFragment.dg(lVar2, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataU = cd().U();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar3 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$subscribeToViewModel$3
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
                    BillSettingKasaStyleFragment billSettingKasaStyleFragment = this.this$0;
                    com.tplink.libbaseui.base.utils.f0.j();
                    if (!boolA.booleanValue()) {
                        com.tplink.libbaseui.base.utils.f0.A(billSettingKasaStyleFragment.requireActivity(), R.string.common_operation_failed);
                    } else {
                        billSettingKasaStyleFragment.Wc().finish();
                        billSettingKasaStyleFragment.Xf();
                    }
                }
            }
        };
        mutableLiveDataU.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingKasaStyleFragment.lg(lVar3, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataV = cd().V();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar4 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$subscribeToViewModel$4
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
                    BillSettingKasaStyleFragment billSettingKasaStyleFragment = this.this$0;
                    com.tplink.libbaseui.base.utils.f0.j();
                    if (!boolA.booleanValue()) {
                        com.tplink.libbaseui.base.utils.f0.A(billSettingKasaStyleFragment.requireActivity(), R.string.common_operation_failed);
                    } else {
                        billSettingKasaStyleFragment.Wc().Od("BillAllSetDoneFragment", null);
                        billSettingKasaStyleFragment.Xf();
                    }
                }
            }
        };
        mutableLiveDataV.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingKasaStyleFragment.ng(lVar4, obj);
            }
        });
        LiveData<List<BaseALIoTDevice>> liveDataI = cd().I();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar5 = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$subscribeToViewModel$5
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
                    BillSettingKasaStyleFragment billSettingKasaStyleFragment = this.this$0;
                    List<? extends BaseALIoTDevice> list2 = list;
                    billSettingKasaStyleFragment.mSavetoSync = !list2.isEmpty();
                    TextView textView = billSettingKasaStyleFragment.getMBinding().B;
                    kotlin.jvm.internal.j.g(textView, "mBinding.tvSync");
                    textView.setVisibility(list2.isEmpty() ^ true ? 0 : 8);
                    billSettingKasaStyleFragment.Hg(billSettingKasaStyleFragment.mOriginPriceConfig);
                }
            }
        };
        liveDataI.observe(viewLifecycleOwner5, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingKasaStyleFragment.sg(lVar5, obj);
            }
        });
        MutableLiveData<List<SyncPlugItemBean>> mutableLiveDataR = cd().R();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        final yf0.l<List<? extends SyncPlugItemBean>, pf0.j> lVar6 = new yf0.l<List<? extends SyncPlugItemBean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$subscribeToViewModel$6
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
                    this.this$0.getMBinding().B.setText(R.string.sync_bill_settings_to_all_plugs);
                } else if ((!list.isEmpty()) && ((SyncPlugItemBean) CollectionsKt___CollectionsKt.L(list)).getStatus() == 3) {
                    this.this$0.getMBinding().B.setText(R.string.sync_bill_settings_to_all_plugs);
                } else {
                    this.this$0.getMBinding().B.setText(R.string.syncing);
                }
            }
        };
        mutableLiveDataR.observe(viewLifecycleOwner6, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingKasaStyleFragment.tg(lVar6, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataY = cd().Y();
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar7 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$subscribeToViewModel$7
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
                    BillSettingKasaStyleFragment billSettingKasaStyleFragment = this.this$0;
                    boolean zBooleanValue = bool.booleanValue();
                    billSettingKasaStyleFragment.getMBinding().f31388p.setChecked(zBooleanValue);
                    billSettingKasaStyleFragment.mOriginSwitch = zBooleanValue;
                }
            }
        };
        mutableLiveDataY.observe(viewLifecycleOwner7, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingKasaStyleFragment.vg(lVar7, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataO = cd().O();
        LifecycleOwner viewLifecycleOwner8 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar8 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$subscribeToViewModel$8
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
                    BillSettingKasaStyleFragment billSettingKasaStyleFragment = this.this$0;
                    if (bool.booleanValue()) {
                        View saveItemView = billSettingKasaStyleFragment.getSaveItemView();
                        if (saveItemView != null) {
                            saveItemView.setEnabled(billSettingKasaStyleFragment.cd().W());
                        }
                        billSettingKasaStyleFragment.getMBinding().f31379b.setEnabled(billSettingKasaStyleFragment.cd().W());
                        billSettingKasaStyleFragment.getMBinding().f31380c.setEnabled(billSettingKasaStyleFragment.cd().W());
                        billSettingKasaStyleFragment.getMBinding().f31378a.setEnabled(billSettingKasaStyleFragment.cd().X());
                        return;
                    }
                    View saveItemView2 = billSettingKasaStyleFragment.getSaveItemView();
                    if (saveItemView2 != null) {
                        saveItemView2.setEnabled(false);
                    }
                    billSettingKasaStyleFragment.getMBinding().f31379b.setEnabled(false);
                    billSettingKasaStyleFragment.getMBinding().f31378a.setEnabled(false);
                    billSettingKasaStyleFragment.getMBinding().f31380c.setEnabled(false);
                }
            }
        };
        mutableLiveDataO.observe(viewLifecycleOwner8, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingKasaStyleFragment.yg(lVar8, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataD0 = cd().d0();
        LifecycleOwner viewLifecycleOwner9 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar9 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSettingKasaStyleFragment$subscribeToViewModel$9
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
                BillSettingKasaStyleFragment billSettingKasaStyleFragment = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue()) {
                    billSettingKasaStyleFragment.getMBinding().f31379b.setEnabled(billSettingKasaStyleFragment.cd().W());
                    billSettingKasaStyleFragment.getMBinding().f31380c.setEnabled(billSettingKasaStyleFragment.cd().W());
                    billSettingKasaStyleFragment.getMBinding().f31378a.setEnabled(billSettingKasaStyleFragment.cd().X());
                    View saveItemView = billSettingKasaStyleFragment.getSaveItemView();
                    if (saveItemView != null) {
                        saveItemView.setEnabled(billSettingKasaStyleFragment.cd().W());
                    }
                    billSettingKasaStyleFragment.getMBinding().f31392v.c();
                    return;
                }
                billSettingKasaStyleFragment.getMBinding().f31379b.setEnabled(false);
                billSettingKasaStyleFragment.getMBinding().f31378a.setEnabled(false);
                billSettingKasaStyleFragment.getMBinding().f31380c.setEnabled(false);
                View saveItemView2 = billSettingKasaStyleFragment.getSaveItemView();
                if (saveItemView2 != null) {
                    saveItemView2.setEnabled(false);
                }
                billSettingKasaStyleFragment.getMBinding().f31392v.setMessage(R.string.Mode_edit_time_pick_equal);
                billSettingKasaStyleFragment.getMBinding().f31392v.d();
            }
        };
        mutableLiveDataD0.observe(viewLifecycleOwner9, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingKasaStyleFragment.zg(lVar9, obj);
            }
        });
    }

    /* JADX INFO: compiled from: BillSettingKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSettingKasaStyleFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FragmentBillSettingKasaStyleBinding f45198b;

        b(FragmentBillSettingKasaStyleBinding fragmentBillSettingKasaStyleBinding) {
            this.f45198b = fragmentBillSettingKasaStyleBinding;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Float fA = jr.a.INSTANCE.a(String.valueOf(editable));
            if (fA != null) {
                BillSettingKasaStyleFragment.this.getMBinding().f31396z.setVisibility(0);
                if (fA.floatValue() > 15000.0f) {
                    this.f45198b.f31381d.setText("15000");
                    return;
                }
                BillSettingKasaStyleFragment.this.cd().getTempElectricityPriceConfig().setConstantPrice(Integer.valueOf(ag0.c.b(fA.floatValue() * 100.0f) * 10));
            } else {
                BillSettingKasaStyleFragment.this.getMBinding().f31396z.setVisibility(8);
                BillSettingKasaStyleFragment.this.cd().getTempElectricityPriceConfig().setConstantPrice(0);
            }
            View viewGd = BillSettingKasaStyleFragment.this.getSaveItemView();
            if (viewGd != null) {
                viewGd.setEnabled(BillSettingKasaStyleFragment.this.cd().W());
            }
            BillSettingKasaStyleFragment.this.getMBinding().f31379b.setEnabled(BillSettingKasaStyleFragment.this.cd().W());
            BillSettingKasaStyleFragment.this.getMBinding().f31380c.setEnabled(BillSettingKasaStyleFragment.this.cd().W());
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            BillSettingKasaStyleFragment.this.getMBinding().f31396z.setVisibility(0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
