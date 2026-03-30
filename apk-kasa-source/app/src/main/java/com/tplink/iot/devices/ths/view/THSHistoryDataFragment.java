package com.tplink.iot.devices.ths.view;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.databinding.FragmentThsHistoryDataBinding;
import com.tplink.iot.devices.ths.view.chart.TempHumidityBarChart;
import com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart;
import com.tplink.iot.devices.ths.viewmodel.THSHistoryDataViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataDayBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataMonthYearBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: THSHistoryDataFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\n\u001a\u00020\t2\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007H\u0002J$\u0010\r\u001a\u00020\t2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0007H\u0002J\u001a\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016J\b\u0010\u0016\u001a\u00020\tH\u0016J\u000e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0003R\u0016\u0010\u001b\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSHistoryDataFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentThsHistoryDataBinding;", "", "ud", "Ljava/util/ArrayList;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataDayBean;", "Lkotlin/collections/ArrayList;", "dayData", "Lpf0/j;", "sd", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataMonthYearBean;", "monthAndYearData", "td", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "getLayoutId", "Zc", "initView", "isEmpty", "Cd", "i", "I", "mPosition", "Lcom/tplink/iot/devices/ths/viewmodel/THSHistoryDataViewModel;", "k", "Lpf0/f;", "yd", "()Lcom/tplink/iot/devices/ths/viewmodel/THSHistoryDataViewModel;", "mViewModel", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSHistoryDataFragment extends IoTMVVMBaseFragment<FragmentThsHistoryDataBinding> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f41348o = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(THSHistoryDataViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.devices.ths.view.THSHistoryDataFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.devices.ths.view.THSHistoryDataFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.ths.view.THSHistoryDataFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: THSHistoryDataFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSHistoryDataFragment$a;", "", "", "position", "", "deviceIdMD5", "Lcom/tplink/iot/devices/ths/view/THSHistoryDataFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final THSHistoryDataFragment a(int position, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putInt("position", position);
            bundle.putString("device_id_md5", deviceIdMD5);
            THSHistoryDataFragment tHSHistoryDataFragment = new THSHistoryDataFragment();
            tHSHistoryDataFragment.setArguments(bundle);
            return tHSHistoryDataFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sd(ArrayList<THSHistoryDataDayBean> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            getMBinding().f35886o.setVisibility(8);
            return;
        }
        getMBinding().f35886o.setVisibility(8);
        for (THSHistoryDataDayBean tHSHistoryDataDayBean : arrayList) {
            if (tHSHistoryDataDayBean.getHmdtException() == -1000 || tHSHistoryDataDayBean.getHmdtException() == 0) {
                if (!(tHSHistoryDataDayBean.getTempException() == -1000.0f)) {
                    if (!(tHSHistoryDataDayBean.getTempException() == 0.0f)) {
                    }
                }
            }
            getMBinding().f35886o.setVisibility(0);
            return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void td(java.util.ArrayList<com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataMonthYearBean> r7) {
        /*
            r6 = this;
            r0 = 8
            if (r7 == 0) goto L85
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto Lc
            goto L85
        Lc:
            androidx.databinding.ViewDataBinding r1 = r6.getMBinding()
            com.tplink.iot.databinding.FragmentThsHistoryDataBinding r1 = (com.tplink.iot.databinding.FragmentThsHistoryDataBinding) r1
            android.widget.TextView r1 = r1.f35886o
            r1.setVisibility(r0)
            java.util.Iterator r7 = r7.iterator()
        L1b:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r7.next()
            com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataMonthYearBean r0 = (com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataMonthYearBean) r0
            float r1 = r0.getTempMinException()
            r2 = -998637568(0xffffffffc47a0000, float:-1000.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L35
            r1 = r3
            goto L36
        L35:
            r1 = r4
        L36:
            r5 = 0
            if (r1 != 0) goto L46
            float r1 = r0.getTempMinException()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L43
            r1 = r3
            goto L44
        L43:
            r1 = r4
        L44:
            if (r1 == 0) goto L79
        L46:
            float r1 = r0.getTempMaxException()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L50
            r1 = r3
            goto L51
        L50:
            r1 = r4
        L51:
            if (r1 != 0) goto L5f
            float r1 = r0.getTempMaxException()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L5c
            goto L5d
        L5c:
            r3 = r4
        L5d:
            if (r3 == 0) goto L79
        L5f:
            int r1 = r0.getHmdtMaxException()
            r2 = -1000(0xfffffffffffffc18, float:NaN)
            if (r1 == r2) goto L6d
            int r1 = r0.getHmdtMaxException()
            if (r1 != 0) goto L79
        L6d:
            int r1 = r0.getHmdtMinException()
            if (r1 == r2) goto L1b
            int r0 = r0.getHmdtMinException()
            if (r0 == 0) goto L1b
        L79:
            androidx.databinding.ViewDataBinding r7 = r6.getMBinding()
            com.tplink.iot.databinding.FragmentThsHistoryDataBinding r7 = (com.tplink.iot.databinding.FragmentThsHistoryDataBinding) r7
            android.widget.TextView r7 = r7.f35886o
            r7.setVisibility(r4)
            goto L90
        L85:
            androidx.databinding.ViewDataBinding r7 = r6.getMBinding()
            com.tplink.iot.databinding.FragmentThsHistoryDataBinding r7 = (com.tplink.iot.databinding.FragmentThsHistoryDataBinding) r7
            android.widget.TextView r7 = r7.f35886o
            r7.setVisibility(r0)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.view.THSHistoryDataFragment.td(java.util.ArrayList):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ud() {
        String tempUnit;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(getMDeviceIdMD5());
        Object localIoTDevice = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getLocalIoTDevice() : null;
        IoTSubDevice value = yd().L().getValue();
        if (value == null || (tempUnit = value.getTempUnit()) == null) {
            tempUnit = localIoTDevice instanceof IoTSubDevice ? ((IoTSubDevice) localIoTDevice).getTempUnit() : EnumTemperatureUnit.CELSIUS.getValue();
        }
        return kotlin.jvm.internal.j.c(tempUnit, EnumTemperatureUnit.CELSIUS.getValue());
    }

    public final void Cd(boolean z11) {
        FragmentThsHistoryDataBinding mBinding = getMBinding();
        LinearLayout rlInfo = mBinding.f35883g;
        kotlin.jvm.internal.j.g(rlInfo, "rlInfo");
        rlInfo.setVisibility(z11 ^ true ? 0 : 8);
        RelativeLayout rlEmpty = mBinding.f35882f;
        kotlin.jvm.internal.j.g(rlEmpty, "rlEmpty");
        rlEmpty.setVisibility(z11 ? 0 : 8);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        MutableLiveData<THSHistoryDataResult> mutableLiveDataM = yd().M();
        final yf0.l<THSHistoryDataResult, pf0.j> lVar = new yf0.l<THSHistoryDataResult, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSHistoryDataFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(THSHistoryDataResult tHSHistoryDataResult) {
                invoke2(tHSHistoryDataResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(THSHistoryDataResult tHSHistoryDataResult) {
                String tempUnit;
                THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean;
                THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean2;
                THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean3;
                THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean4;
                int i11 = this.this$0.mPosition;
                boolean z11 = false;
                if (i11 == 0) {
                    if (tHSHistoryDataResult.getData().getDay() != null) {
                        kotlin.jvm.internal.j.e(tHSHistoryDataResult.getData().getDay());
                        if (!r1.isEmpty()) {
                            z11 = true;
                        }
                    }
                    this.this$0.sd(tHSHistoryDataResult.getData().getDay());
                    this.this$0.Cd(!z11);
                    if (z11) {
                        TempHumidityLineChart tempHumidityLineChart = this.this$0.getMBinding().f35885k;
                        ArrayList<THSHistoryDataDayBean> day = tHSHistoryDataResult.getData().getDay();
                        IoTSubDevice value = this.this$0.yd().L().getValue();
                        if (value == null || (tempUnit = value.getTempUnit()) == null) {
                            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.this$0.getMDeviceIdMD5());
                            Object localIoTDevice = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getLocalIoTDevice() : null;
                            kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
                            tempUnit = ((IoTSubDevice) localIoTDevice).getTempUnit();
                        }
                        if (tempUnit == null) {
                            tempUnit = EnumTemperatureUnit.CELSIUS.getValue();
                        }
                        tempHumidityLineChart.setTemperatureData(day, tempUnit);
                        this.this$0.getMBinding().f35880d.setHumidityData(tHSHistoryDataResult.getData().getDay());
                        return;
                    }
                    return;
                }
                long timeStamp = 0;
                if (i11 != 1) {
                    this.this$0.td(tHSHistoryDataResult.getData().getYear());
                    if (tHSHistoryDataResult.getData().getYear() != null) {
                        kotlin.jvm.internal.j.e(tHSHistoryDataResult.getData().getYear());
                        if (!r1.isEmpty()) {
                            z11 = true;
                        }
                    }
                    this.this$0.Cd(!z11);
                    if (z11) {
                        ArrayList<Float> arrayList = new ArrayList<>();
                        ArrayList<Float> arrayList2 = new ArrayList<>();
                        ArrayList<Float> arrayList3 = new ArrayList<>();
                        ArrayList<Float> arrayList4 = new ArrayList<>();
                        ArrayList<THSHistoryDataMonthYearBean> year = tHSHistoryDataResult.getData().getYear();
                        kotlin.jvm.internal.j.e(year);
                        for (THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean5 : year) {
                            arrayList.add(Float.valueOf(tHSHistoryDataMonthYearBean5.getTempMax()));
                            arrayList2.add(Float.valueOf(tHSHistoryDataMonthYearBean5.getTempMin()));
                            arrayList3.add(Float.valueOf(tHSHistoryDataMonthYearBean5.getTempMaxException()));
                            arrayList4.add(Float.valueOf(tHSHistoryDataMonthYearBean5.getTempMinException()));
                        }
                        TempHumidityBarChart tempHumidityBarChart = this.this$0.getMBinding().f35884i;
                        ArrayList<THSHistoryDataMonthYearBean> year2 = tHSHistoryDataResult.getData().getYear();
                        long j11 = 1000;
                        tempHumidityBarChart.setHighAndLowData(arrayList, arrayList2, arrayList3, arrayList4, ((year2 == null || (tHSHistoryDataMonthYearBean4 = (THSHistoryDataMonthYearBean) CollectionsKt___CollectionsKt.W(year2)) == null) ? 0L : tHSHistoryDataMonthYearBean4.getTimeStamp()) * j11, Boolean.valueOf(this.this$0.ud()));
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList<THSHistoryDataMonthYearBean> year3 = tHSHistoryDataResult.getData().getYear();
                        kotlin.jvm.internal.j.e(year3);
                        for (THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean6 : year3) {
                            arrayList5.add(Integer.valueOf(tHSHistoryDataMonthYearBean6.getHmdtMax()));
                            arrayList6.add(Integer.valueOf(tHSHistoryDataMonthYearBean6.getHmdtMin()));
                            arrayList7.add(Integer.valueOf(tHSHistoryDataMonthYearBean6.getHmdtMaxException()));
                            arrayList8.add(Integer.valueOf(tHSHistoryDataMonthYearBean6.getHmdtMinException()));
                        }
                        TempHumidityBarChart tempHumidityBarChart2 = this.this$0.getMBinding().f35879c;
                        ArrayList<Float> arrayList9 = new ArrayList<>(kotlin.collections.s.s(arrayList5, 10));
                        Iterator it = arrayList5.iterator();
                        while (it.hasNext()) {
                            arrayList9.add(Float.valueOf(((Number) it.next()).intValue()));
                        }
                        ArrayList<Float> arrayList10 = new ArrayList<>(kotlin.collections.s.s(arrayList6, 10));
                        Iterator it2 = arrayList6.iterator();
                        while (it2.hasNext()) {
                            arrayList10.add(Float.valueOf(((Number) it2.next()).intValue()));
                        }
                        ArrayList<Float> arrayList11 = new ArrayList<>(kotlin.collections.s.s(arrayList7, 10));
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            arrayList11.add(Float.valueOf(((Number) it3.next()).intValue()));
                        }
                        ArrayList<Float> arrayList12 = new ArrayList<>(kotlin.collections.s.s(arrayList8, 10));
                        Iterator it4 = arrayList8.iterator();
                        while (it4.hasNext()) {
                            arrayList12.add(Float.valueOf(((Number) it4.next()).intValue()));
                        }
                        ArrayList<THSHistoryDataMonthYearBean> year4 = tHSHistoryDataResult.getData().getYear();
                        if (year4 != null && (tHSHistoryDataMonthYearBean3 = (THSHistoryDataMonthYearBean) CollectionsKt___CollectionsKt.W(year4)) != null) {
                            timeStamp = tHSHistoryDataMonthYearBean3.getTimeStamp();
                        }
                        tempHumidityBarChart2.setHighAndLowData(arrayList9, arrayList10, arrayList11, arrayList12, timeStamp * j11, null);
                        return;
                    }
                    return;
                }
                this.this$0.td(tHSHistoryDataResult.getData().getMonth());
                if (tHSHistoryDataResult.getData().getMonth() != null) {
                    kotlin.jvm.internal.j.e(tHSHistoryDataResult.getData().getMonth());
                    if (!r1.isEmpty()) {
                        z11 = true;
                    }
                }
                this.this$0.Cd(!z11);
                if (z11) {
                    ArrayList<Float> arrayList13 = new ArrayList<>();
                    ArrayList<Float> arrayList14 = new ArrayList<>();
                    ArrayList<Float> arrayList15 = new ArrayList<>();
                    ArrayList<Float> arrayList16 = new ArrayList<>();
                    ArrayList<THSHistoryDataMonthYearBean> month = tHSHistoryDataResult.getData().getMonth();
                    kotlin.jvm.internal.j.e(month);
                    for (THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean7 : month) {
                        arrayList13.add(Float.valueOf(tHSHistoryDataMonthYearBean7.getTempMax()));
                        arrayList14.add(Float.valueOf(tHSHistoryDataMonthYearBean7.getTempMin()));
                        arrayList15.add(Float.valueOf(tHSHistoryDataMonthYearBean7.getTempMaxException()));
                        arrayList16.add(Float.valueOf(tHSHistoryDataMonthYearBean7.getTempMinException()));
                    }
                    TempHumidityBarChart tempHumidityBarChart3 = this.this$0.getMBinding().f35884i;
                    ArrayList<THSHistoryDataMonthYearBean> month2 = tHSHistoryDataResult.getData().getMonth();
                    long j12 = 1000;
                    tempHumidityBarChart3.setHighAndLowData(arrayList13, arrayList14, arrayList15, arrayList16, ((month2 == null || (tHSHistoryDataMonthYearBean2 = (THSHistoryDataMonthYearBean) CollectionsKt___CollectionsKt.W(month2)) == null) ? 0L : tHSHistoryDataMonthYearBean2.getTimeStamp()) * j12, Boolean.valueOf(this.this$0.ud()));
                    ArrayList arrayList17 = new ArrayList();
                    ArrayList arrayList18 = new ArrayList();
                    ArrayList arrayList19 = new ArrayList();
                    ArrayList arrayList20 = new ArrayList();
                    ArrayList<THSHistoryDataMonthYearBean> month3 = tHSHistoryDataResult.getData().getMonth();
                    kotlin.jvm.internal.j.e(month3);
                    for (THSHistoryDataMonthYearBean tHSHistoryDataMonthYearBean8 : month3) {
                        arrayList17.add(Integer.valueOf(tHSHistoryDataMonthYearBean8.getHmdtMax()));
                        arrayList18.add(Integer.valueOf(tHSHistoryDataMonthYearBean8.getHmdtMin()));
                        arrayList19.add(Integer.valueOf(tHSHistoryDataMonthYearBean8.getHmdtMaxException()));
                        arrayList20.add(Integer.valueOf(tHSHistoryDataMonthYearBean8.getHmdtMinException()));
                    }
                    TempHumidityBarChart tempHumidityBarChart4 = this.this$0.getMBinding().f35879c;
                    ArrayList<Float> arrayList21 = new ArrayList<>(kotlin.collections.s.s(arrayList17, 10));
                    Iterator it5 = arrayList17.iterator();
                    while (it5.hasNext()) {
                        arrayList21.add(Float.valueOf(((Number) it5.next()).intValue()));
                    }
                    ArrayList<Float> arrayList22 = new ArrayList<>(kotlin.collections.s.s(arrayList18, 10));
                    Iterator it6 = arrayList18.iterator();
                    while (it6.hasNext()) {
                        arrayList22.add(Float.valueOf(((Number) it6.next()).intValue()));
                    }
                    ArrayList<Float> arrayList23 = new ArrayList<>(kotlin.collections.s.s(arrayList19, 10));
                    Iterator it7 = arrayList19.iterator();
                    while (it7.hasNext()) {
                        arrayList23.add(Float.valueOf(((Number) it7.next()).intValue()));
                    }
                    ArrayList<Float> arrayList24 = new ArrayList<>(kotlin.collections.s.s(arrayList20, 10));
                    Iterator it8 = arrayList20.iterator();
                    while (it8.hasNext()) {
                        arrayList24.add(Float.valueOf(((Number) it8.next()).intValue()));
                    }
                    ArrayList<THSHistoryDataMonthYearBean> month4 = tHSHistoryDataResult.getData().getMonth();
                    if (month4 != null && (tHSHistoryDataMonthYearBean = (THSHistoryDataMonthYearBean) CollectionsKt___CollectionsKt.W(month4)) != null) {
                        timeStamp = tHSHistoryDataMonthYearBean.getTimeStamp();
                    }
                    tempHumidityBarChart4.setHighAndLowData(arrayList21, arrayList22, arrayList23, arrayList24, timeStamp * j12, null);
                }
            }
        };
        mutableLiveDataM.observe(this, new Observer() { // from class: com.tplink.iot.devices.ths.view.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSHistoryDataFragment.Ad(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f41348o.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_ths_history_data;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        if (this.mPosition == 0) {
            getMBinding().f35885k.setVisibility(0);
            getMBinding().f35884i.setVisibility(8);
            getMBinding().f35880d.setVisibility(0);
            getMBinding().f35879c.setVisibility(8);
            TempHumidityLineChart tempHumidityLineChart = getMBinding().f35885k;
            TimeZone timeZoneD = com.tplink.libbaseui.base.utils.z.d(yd().getDeviceRegion());
            kotlin.jvm.internal.j.g(timeZoneD, "getDeviceTimeZone(mViewModel.deviceRegion)");
            tempHumidityLineChart.A(timeZoneD);
            TempHumidityLineChart tempHumidityLineChart2 = getMBinding().f35880d;
            TimeZone timeZoneD2 = com.tplink.libbaseui.base.utils.z.d(yd().getDeviceRegion());
            kotlin.jvm.internal.j.g(timeZoneD2, "getDeviceTimeZone(mViewModel.deviceRegion)");
            tempHumidityLineChart2.A(timeZoneD2);
        } else {
            getMBinding().f35884i.setVisibility(0);
            getMBinding().f35885k.setVisibility(8);
            getMBinding().f35879c.setVisibility(0);
            getMBinding().f35880d.setVisibility(8);
            TempHumidityBarChart tempHumidityBarChart = getMBinding().f35884i;
            TimeZone timeZoneD3 = com.tplink.libbaseui.base.utils.z.d(yd().getDeviceRegion());
            kotlin.jvm.internal.j.g(timeZoneD3, "getDeviceTimeZone(mViewModel.deviceRegion)");
            tempHumidityBarChart.q(timeZoneD3);
            TempHumidityBarChart tempHumidityBarChart2 = getMBinding().f35879c;
            TimeZone timeZoneD4 = com.tplink.libbaseui.base.utils.z.d(yd().getDeviceRegion());
            kotlin.jvm.internal.j.g(timeZoneD4, "getDeviceTimeZone(mViewModel.deviceRegion)");
            tempHumidityBarChart2.q(timeZoneD4);
        }
        if (com.tplink.libbaseui.base.core.m.i()) {
            getMBinding().f35878b.setCardElevation(0.0f);
            getMBinding().f35877a.setCardElevation(0.0f);
            getMBinding().f35881e.setImageResource(2131232817);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position") : 0;
        super.onViewCreated(view, bundle);
    }

    public final THSHistoryDataViewModel yd() {
        return (THSHistoryDataViewModel) this.mViewModel.getValue();
    }
}
