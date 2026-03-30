package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.FragmentBillAllSetDoneKasaStyleBinding;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BillAllSetDoneFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillAllSetDoneFragment;", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillBaseFragment;", "Lcom/tplink/iot/databinding/FragmentBillAllSetDoneKasaStyleBinding;", "Lpf0/j;", "initView", "", "getLayoutId", "jd", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Zc", "()Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "mOnMenuItemClickListener", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillAllSetDoneFragment extends BillBaseFragment<FragmentBillAllSetDoneKasaStyleBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f45151k = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Dd(MenuItem menuItem) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(BillAllSetDoneFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        BillSyncToPlugsKasaStyleFragment billSyncToPlugsKasaStyleFragment = new BillSyncToPlugsKasaStyleFragment(this$0.getMDeviceIdMD5());
        FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
        kotlin.jvm.internal.j.g(parentFragmentManager, "parentFragmentManager");
        billSyncToPlugsKasaStyleFragment.showSingle(parentFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(BillAllSetDoneFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wc().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(BillAllSetDoneFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wc().finish();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public Toolbar.OnMenuItemClickListener Zc() {
        return new Toolbar.OnMenuItemClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.a
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return BillAllSetDoneFragment.Dd(menuItem);
            }
        };
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f45151k.clear();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_bill_all_set_done_kasa_style;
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
        getMBinding().f31275b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillAllSetDoneFragment.Ed(this.f45280a, view);
            }
        });
        getMBinding().f31274a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillAllSetDoneFragment.Gd(this.f45285a, view);
            }
        });
        getMBinding().f31276c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillAllSetDoneFragment.Ld(this.f45289a, view);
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
}
