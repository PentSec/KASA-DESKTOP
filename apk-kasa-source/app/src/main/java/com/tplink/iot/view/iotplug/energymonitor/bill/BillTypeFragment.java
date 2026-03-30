package com.tplink.iot.view.iotplug.energymonitor.bill;

import android.view.MenuItem;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentBillTypeBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import com.tplink.libtpnetwork.enumerate.EnumPlugBillType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BillTypeFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016R\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillTypeFragment;", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillBaseFragment;", "Lcom/tplink/iot/databinding/FragmentBillTypeBinding;", "Lpf0/j;", "initView", "td", "", "getLayoutId", "jd", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Zc", "()Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "mOnMenuItemClickListener", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillTypeFragment extends BillBaseFragment<FragmentBillTypeBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f51358k = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Ed(BillTypeFragment this$0, MenuItem menuItem) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = false;
        if (menuItem != null && menuItem.getItemId() == R.id.common_save) {
            z11 = true;
        }
        if (z11) {
            this$0.cd().getTempElectricityPriceConfig().setType((this$0.getMBinding().f31417c.isChecked() ? EnumPlugBillType.CONSTANT : EnumPlugBillType.TIME_OF_USE).getType());
            this$0.cd().g0();
            this$0.Lc();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(BillTypeFragment this$0, RadioGroup radioGroup, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        View viewGd = this$0.getSaveItemView();
        if (viewGd != null) {
            viewGd.setEnabled(((i11 == R.id.rb_singular && kotlin.jvm.internal.j.c(this$0.cd().getTempElectricityPriceConfig().getType(), EnumPlugBillType.CONSTANT.getType())) || (i11 == R.id.rb_periodic && kotlin.jvm.internal.j.c(this$0.cd().getTempElectricityPriceConfig().getType(), EnumPlugBillType.TIME_OF_USE.getType()))) ? false : true);
        }
        TextView textView = this$0.getMBinding().f31419e;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvSingularTip");
        textView.setVisibility(i11 == R.id.rb_singular ? 0 : 8);
        TextView textView2 = this$0.getMBinding().f31418d;
        kotlin.jvm.internal.j.g(textView2, "mBinding.tvPeriodicTip");
        textView2.setVisibility(i11 == R.id.rb_periodic ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(BillTypeFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f31416b.setChecked(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(BillTypeFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f31417c.setChecked(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public Toolbar.OnMenuItemClickListener Zc() {
        return new Toolbar.OnMenuItemClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.t0
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BillTypeFragment.Ed(this.f51406a, menuItem);
            }
        };
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f51358k.clear();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_bill_type;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void initView() {
        super.initView();
        View viewGd = getSaveItemView();
        if (viewGd != null) {
            viewGd.setEnabled(false);
        }
        getMBinding().f31415a.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.p0
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                BillTypeFragment.Gd(this.f51398a, radioGroup, i11);
            }
        });
        getMBinding().f31418d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillTypeFragment.Ld(this.f51400a, view);
            }
        });
        getMBinding().f31419e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillTypeFragment.Od(this.f51402a, view);
            }
        });
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int jd() {
        return R.string.bill_type;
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
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillTypeFragment$subscribeToViewModel$1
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
                    BillTypeFragment billTypeFragment = this.this$0;
                    if (kotlin.jvm.internal.j.c(electricityPriceConfig.getType(), EnumPlugBillType.TIME_OF_USE.getType())) {
                        billTypeFragment.getMBinding().f31416b.setChecked(true);
                        TextView textView = billTypeFragment.getMBinding().f31419e;
                        kotlin.jvm.internal.j.g(textView, "mBinding.tvSingularTip");
                        textView.setVisibility(8);
                        TextView textView2 = billTypeFragment.getMBinding().f31418d;
                        kotlin.jvm.internal.j.g(textView2, "mBinding.tvPeriodicTip");
                        textView2.setVisibility(0);
                        return;
                    }
                    billTypeFragment.getMBinding().f31417c.setChecked(true);
                    TextView textView3 = billTypeFragment.getMBinding().f31419e;
                    kotlin.jvm.internal.j.g(textView3, "mBinding.tvSingularTip");
                    textView3.setVisibility(0);
                    TextView textView4 = billTypeFragment.getMBinding().f31418d;
                    kotlin.jvm.internal.j.g(textView4, "mBinding.tvPeriodicTip");
                    textView4.setVisibility(8);
                }
            }
        };
        mediatorLiveDataT.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillTypeFragment.Sd(lVar, obj);
            }
        });
    }
}
