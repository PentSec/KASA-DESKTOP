package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentBillTypeKasaStyleBinding;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import com.tplink.libtpnetwork.enumerate.EnumPlugBillType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BillTypeKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\bH\u0016R\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillTypeKasaStyleFragment;", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillBaseFragment;", "Lcom/tplink/iot/databinding/FragmentBillTypeKasaStyleBinding;", "Lpf0/j;", "ve", "re", "initView", "td", "", "getLayoutId", "", "onBackPressed", "jd", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Zc", "()Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "mOnMenuItemClickListener", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillTypeKasaStyleFragment extends BillBaseFragment<FragmentBillTypeKasaStyleBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f45209k = new LinkedHashMap();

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
    public static final boolean Sd(BillTypeKasaStyleFragment this$0, MenuItem menuItem) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = false;
        if (menuItem != null && menuItem.getItemId() == R.id.common_save) {
            z11 = true;
        }
        if (z11) {
            this$0.cd().getTempElectricityPriceConfig().setType((this$0.getMBinding().f31426c.isChecked() ? EnumPlugBillType.CONSTANT : EnumPlugBillType.TIME_OF_USE).getType());
            this$0.cd().g0();
            this$0.Lc();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(BillTypeKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.cd().getTempElectricityPriceConfig().setType((this$0.getMBinding().f31426c.isChecked() ? EnumPlugBillType.CONSTANT : EnumPlugBillType.TIME_OF_USE).getType());
        this$0.cd().g0();
        this$0.Lc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(BillTypeKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ve();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(BillTypeKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.re();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(BillTypeKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.re();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(BillTypeKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ve();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void re() {
        getMBinding().f31425b.setChecked(true);
        getMBinding().f31426c.setChecked(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ve() {
        getMBinding().f31426c.setChecked(true);
        getMBinding().f31425b.setChecked(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public Toolbar.OnMenuItemClickListener Zc() {
        return new Toolbar.OnMenuItemClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.j0
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BillTypeKasaStyleFragment.Sd(this.f45311a, menuItem);
            }
        };
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f45209k.clear();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_bill_type_kasa_style;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void initView() {
        super.initView();
        View viewGd = getSaveItemView();
        if (viewGd != null) {
            viewGd.setVisibility(8);
        }
        View viewGd2 = getSaveItemView();
        if (viewGd2 != null) {
            viewGd2.setEnabled(false);
        }
        getMBinding().f31424a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillTypeKasaStyleFragment.je(this.f45320a, view);
            }
        });
        getMBinding().f31426c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillTypeKasaStyleFragment.le(this.f45323a, view);
            }
        });
        getMBinding().f31425b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillTypeKasaStyleFragment.me(this.f45326a, view);
            }
        });
        getMBinding().f31427d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillTypeKasaStyleFragment.ne(this.f45328a, view);
            }
        });
        getMBinding().f31428e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillTypeKasaStyleFragment.pe(this.f45331a, view);
            }
        });
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int jd() {
        return R.string.bill_type;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        MediatorLiveData<ElectricityPriceConfig> mediatorLiveDataT = cd().T();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillTypeKasaStyleFragment.onBackPressed.1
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
                    BillTypeKasaStyleFragment billTypeKasaStyleFragment = BillTypeKasaStyleFragment.this;
                    if (billTypeKasaStyleFragment.cd().a0(electricityPriceConfig)) {
                        billTypeKasaStyleFragment.Wc().finish();
                    } else {
                        billTypeKasaStyleFragment.Wc().getSupportFragmentManager().popBackStack();
                    }
                }
            }
        };
        mediatorLiveDataT.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillTypeKasaStyleFragment.xe(lVar, obj);
            }
        });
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
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillTypeKasaStyleFragment$subscribeToViewModel$1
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
                    BillTypeKasaStyleFragment billTypeKasaStyleFragment = this.this$0;
                    billTypeKasaStyleFragment.sd(billTypeKasaStyleFragment.cd().a0(electricityPriceConfig) ? R.string.initial_bill_type : R.string.bill_type);
                    if (kotlin.jvm.internal.j.c(electricityPriceConfig.getType(), EnumPlugBillType.TIME_OF_USE.getType())) {
                        billTypeKasaStyleFragment.re();
                    } else {
                        billTypeKasaStyleFragment.ve();
                    }
                }
            }
        };
        mediatorLiveDataT.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillTypeKasaStyleFragment.De(lVar, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataU = cd().U();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar2 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillTypeKasaStyleFragment$subscribeToViewModel$2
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
                    BillTypeKasaStyleFragment billTypeKasaStyleFragment = this.this$0;
                    com.tplink.libbaseui.base.utils.f0.j();
                    if (boolA.booleanValue()) {
                        billTypeKasaStyleFragment.Wc().finish();
                    } else {
                        com.tplink.libbaseui.base.utils.f0.A(billTypeKasaStyleFragment.requireActivity(), R.string.common_operation_failed);
                    }
                }
            }
        };
        mutableLiveDataU.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillTypeKasaStyleFragment.Fe(lVar2, obj);
            }
        });
    }
}
