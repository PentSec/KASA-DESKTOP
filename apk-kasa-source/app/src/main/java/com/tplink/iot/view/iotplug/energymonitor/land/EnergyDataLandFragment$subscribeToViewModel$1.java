package com.tplink.iot.view.iotplug.energymonitor.land;

import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: EnergyDataLandFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyPowerDataResult;", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyPowerDataResult;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class EnergyDataLandFragment$subscribeToViewModel$1 extends Lambda implements yf0.l<EnergyPowerDataResult, pf0.j> {
    final /* synthetic */ EnergyDataLandFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EnergyDataLandFragment$subscribeToViewModel$1(EnergyDataLandFragment energyDataLandFragment) {
        super(1);
        this.this$0 = energyDataLandFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(EnergyDataLandFragment this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.isVisible()) {
            EnergyDataLandFragment.kd(this$0).f32773c.setCurrentItem(i11 - 1, false);
        }
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(EnergyPowerDataResult energyPowerDataResult) {
        invoke2(energyPowerDataResult);
        return pf0.j.f86523a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke2(com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            if (r7 == 0) goto L1d
            java.util.List r2 = r7.getData()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Comparable r2 = kotlin.collections.p.X(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L17
            int r2 = r2.intValue()
            goto L18
        L17:
            r2 = r1
        L18:
            if (r2 != 0) goto L1b
            goto L1d
        L1b:
            r2 = r1
            goto L1e
        L1d:
            r2 = r0
        L1e:
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r3 = r6.this$0
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment.td(r3, r2)
            if (r2 != 0) goto Lae
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r2 = r6.this$0
            int r2 = com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment.qd(r2)
            r3 = 2
            if (r2 != r3) goto Lae
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r2 = r6.this$0
            java.util.List r7 = r7.getData()
            int r7 = com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment.sd(r2, r7)
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r2 = r6.this$0
            com.tplink.iot.databinding.FragmentEnergyDataLandBinding r2 = com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment.kd(r2)
            com.tplink.iot.widget.PowerStripBottomDots r2 = r2.f32771a
            java.lang.String r4 = "mBinding.bottomDots"
            kotlin.jvm.internal.j.g(r2, r4)
            if (r7 != r3) goto L48
            goto L49
        L48:
            r0 = r1
        L49:
            if (r0 == 0) goto L4c
            goto L4e
        L4c:
            r1 = 8
        L4e:
            r2.setVisibility(r1)
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r0 = r6.this$0
            com.tplink.iot.databinding.FragmentEnergyDataLandBinding r0 = com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment.kd(r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f32773c
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            java.lang.String r1 = "null cannot be cast to non-null type com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragmentAdapter"
            kotlin.jvm.internal.j.f(r0, r1)
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragmentAdapter r0 = (com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragmentAdapter) r0
            java.lang.Integer r0 = r0.getMItemCount()
            if (r0 != 0) goto L6b
            goto L71
        L6b:
            int r0 = r0.intValue()
            if (r0 == r7) goto Lae
        L71:
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r0 = r6.this$0
            com.tplink.iot.databinding.FragmentEnergyDataLandBinding r0 = com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment.kd(r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f32773c
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragmentAdapter r1 = new com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragmentAdapter
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r2 = r6.this$0
            androidx.fragment.app.FragmentActivity r2 = r2.requireActivity()
            java.lang.String r3 = "requireActivity()"
            kotlin.jvm.internal.j.g(r2, r3)
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r3 = r6.this$0
            java.lang.String r3 = com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment.pd(r3)
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r4 = r6.this$0
            java.lang.String r4 = com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment.rd(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            r1.<init>(r2, r3, r4, r5)
            r0.setAdapter(r1)
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r0 = r6.this$0
            com.tplink.iot.databinding.FragmentEnergyDataLandBinding r0 = com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment.kd(r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f32773c
            com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment r1 = r6.this$0
            com.tplink.iot.view.iotplug.energymonitor.land.g r2 = new com.tplink.iot.view.iotplug.energymonitor.land.g
            r2.<init>()
            r0.post(r2)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataLandFragment$subscribeToViewModel$1.invoke2(com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult):void");
    }
}
