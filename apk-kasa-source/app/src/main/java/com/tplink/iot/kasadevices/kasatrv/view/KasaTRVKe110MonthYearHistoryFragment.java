package com.tplink.iot.kasadevices.kasatrv.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.databinding.FragmentKe110HistoryDataMonthAndYearBinding;
import com.tplink.iot.kasadevices.kasatrv.view.chart.HeatingTimeBarChartView;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityBarChartView;
import com.tplink.iot.kasadevices.kasatrv.view.dialog.HeatingTimeReportDialogFragment;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110HistoryDataViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import es.HumidityBarData;
import es.MonthOrYearItemLocal;
import es.TemperatureBarData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: KasaTRVKe110MonthYearHistoryFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001)B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0016\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J&\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u001e\u0010\u0013\u001a\u00020\u00122\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u001a\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\b\u0010\u001c\u001a\u00020\u0012H\u0016R\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110MonthYearHistoryFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKe110HistoryDataMonthAndYearBinding;", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChartView$a;", "", "kd", "", "Les/h;", "dataList", "Les/m;", "rd", "Les/e;", "qd", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "pd", "position", "Lpf0/j;", "td", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "getLayoutId", "Zc", "initView", "k3", "i", "I", "mPosition", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "k", "Lpf0/f;", "sd", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/Ke110HistoryDataViewModel;", "mViewModel", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVKe110MonthYearHistoryFragment extends IoTMVVMBaseFragment<FragmentKe110HistoryDataMonthAndYearBinding> implements HeatingTimeBarChartView.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f43320o = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(Ke110HistoryDataViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110MonthYearHistoryFragment$special$$inlined$activityViewModels$default$1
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
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110MonthYearHistoryFragment$special$$inlined$activityViewModels$default$2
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

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110MonthYearHistoryFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVKe110MonthYearHistoryFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110MonthYearHistoryFragment$a;", "", "", "position", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVKe110MonthYearHistoryFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final KasaTRVKe110MonthYearHistoryFragment a(int position, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            KasaTRVKe110MonthYearHistoryFragment kasaTRVKe110MonthYearHistoryFragment = new KasaTRVKe110MonthYearHistoryFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("position", position);
            bundle.putString("device_id_md5", deviceIdMD5);
            kasaTRVKe110MonthYearHistoryFragment.setArguments(bundle);
            return kasaTRVKe110MonthYearHistoryFragment;
        }

        private Companion() {
        }
    }

    private final boolean kd() {
        String tempUnit;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(getMDeviceIdMD5());
        Object localIoTDevice = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getLocalIoTDevice() : null;
        IoTSubDevice value = sd().L().getValue();
        if (value == null || (tempUnit = value.getTempUnit()) == null) {
            tempUnit = localIoTDevice instanceof IoTSubDevice ? ((IoTSubDevice) localIoTDevice).getTempUnit() : EnumTemperatureUnit.CELSIUS.getValue();
        }
        return kotlin.jvm.internal.j.c(tempUnit, EnumTemperatureUnit.CELSIUS.getValue());
    }

    private final ArrayList<Integer> pd(List<MonthOrYearItemLocal> dataList) {
        List<MonthOrYearItemLocal> list = dataList;
        ArrayList<Integer> arrayList = new ArrayList<>(kotlin.collections.s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((MonthOrYearItemLocal) it.next()).getHeatingSum()));
        }
        return arrayList;
    }

    private final HumidityBarData qd(List<MonthOrYearItemLocal> dataList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (MonthOrYearItemLocal monthOrYearItemLocal : dataList) {
            arrayList.add(Float.valueOf(monthOrYearItemLocal.getHmdtMax()));
            arrayList2.add(Float.valueOf(monthOrYearItemLocal.getHmdtMin()));
            arrayList3.add(Float.valueOf(monthOrYearItemLocal.getHmdtMaxException()));
            arrayList4.add(Float.valueOf(monthOrYearItemLocal.getHmdtMinException()));
        }
        return new HumidityBarData(arrayList, arrayList2, arrayList3, arrayList4);
    }

    private final TemperatureBarData rd(List<MonthOrYearItemLocal> dataList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (MonthOrYearItemLocal monthOrYearItemLocal : dataList) {
            arrayList.add(Float.valueOf(monthOrYearItemLocal.getTempMax()));
            arrayList2.add(Float.valueOf(monthOrYearItemLocal.getTempMin()));
            arrayList3.add(Float.valueOf(monthOrYearItemLocal.getTempMaxException()));
            arrayList4.add(Float.valueOf(monthOrYearItemLocal.getTempMinException()));
        }
        return new TemperatureBarData(arrayList, arrayList2, arrayList3, arrayList4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void td(List<MonthOrYearItemLocal> list, int i11) {
        if (this.mPosition != i11 || list.isEmpty()) {
            return;
        }
        TemperatureBarData temperatureBarDataRd = rd(list);
        TempHumidityBarChartView tempHumidityBarChartView = getMBinding().f33421f;
        ArrayList<Float> arrayListA = temperatureBarDataRd.a();
        ArrayList<Float> arrayListC = temperatureBarDataRd.c();
        ArrayList<Float> arrayListB = temperatureBarDataRd.b();
        ArrayList<Float> arrayListD = temperatureBarDataRd.d();
        MonthOrYearItemLocal monthOrYearItemLocal = (MonthOrYearItemLocal) CollectionsKt___CollectionsKt.W(list);
        long j11 = 1000;
        tempHumidityBarChartView.setHighAndLowData(arrayListA, arrayListC, arrayListB, arrayListD, (monthOrYearItemLocal != null ? monthOrYearItemLocal.getTimestamp() : 0L) * j11, Boolean.valueOf(kd()));
        HumidityBarData humidityBarDataQd = qd(list);
        TempHumidityBarChartView tempHumidityBarChartView2 = getMBinding().f33419d;
        ArrayList<Float> arrayListA2 = humidityBarDataQd.a();
        ArrayList<Float> arrayListC2 = humidityBarDataQd.c();
        ArrayList<Float> arrayListB2 = humidityBarDataQd.b();
        ArrayList<Float> arrayListD2 = humidityBarDataQd.d();
        MonthOrYearItemLocal monthOrYearItemLocal2 = (MonthOrYearItemLocal) CollectionsKt___CollectionsKt.W(list);
        tempHumidityBarChartView2.setHighAndLowData(arrayListA2, arrayListC2, arrayListB2, arrayListD2, (monthOrYearItemLocal2 != null ? monthOrYearItemLocal2.getTimestamp() : 0L) * j11, null);
        ArrayList<Integer> arrayListPd = pd(list);
        HeatingTimeBarChartView heatingTimeBarChartView = getMBinding().f33418c;
        MonthOrYearItemLocal monthOrYearItemLocal3 = (MonthOrYearItemLocal) CollectionsKt___CollectionsKt.W(list);
        heatingTimeBarChartView.setData(arrayListPd, (monthOrYearItemLocal3 != null ? monthOrYearItemLocal3.getTimestamp() : 0L) * j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<List<MonthOrYearItemLocal>> liveDataE0 = sd().e0();
        final yf0.l<List<? extends MonthOrYearItemLocal>, pf0.j> lVar = new yf0.l<List<? extends MonthOrYearItemLocal>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110MonthYearHistoryFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends MonthOrYearItemLocal> list) {
                invoke2((List<MonthOrYearItemLocal>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<MonthOrYearItemLocal> data) {
                KasaTRVKe110MonthYearHistoryFragment kasaTRVKe110MonthYearHistoryFragment = this.this$0;
                kotlin.jvm.internal.j.g(data, "data");
                kasaTRVKe110MonthYearHistoryFragment.td(data, 1);
            }
        };
        liveDataE0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110MonthYearHistoryFragment.ud(lVar, obj);
            }
        });
        LiveData<List<MonthOrYearItemLocal>> liveDataG0 = sd().g0();
        final yf0.l<List<? extends MonthOrYearItemLocal>, pf0.j> lVar2 = new yf0.l<List<? extends MonthOrYearItemLocal>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110MonthYearHistoryFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends MonthOrYearItemLocal> list) {
                invoke2((List<MonthOrYearItemLocal>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<MonthOrYearItemLocal> data) {
                KasaTRVKe110MonthYearHistoryFragment kasaTRVKe110MonthYearHistoryFragment = this.this$0;
                kotlin.jvm.internal.j.g(data, "data");
                kasaTRVKe110MonthYearHistoryFragment.td(data, 2);
            }
        };
        liveDataG0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVKe110MonthYearHistoryFragment.yd(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f43320o.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_ke110_history_data_month_and_year;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        getMBinding().f33421f.setVisibility(0);
        getMBinding().f33419d.setVisibility(0);
        TimeZone it = com.tplink.libbaseui.base.utils.z.d(sd().getDeviceRegion());
        TempHumidityBarChartView tempHumidityBarChartView = getMBinding().f33421f;
        kotlin.jvm.internal.j.g(it, "it");
        tempHumidityBarChartView.o(it);
        getMBinding().f33419d.o(it);
        getMBinding().f33418c.o(it);
        getMBinding().f33418c.setOnChartHelpClickListener(this);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.chart.HeatingTimeBarChartView.a
    public void k3() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            HeatingTimeReportDialogFragment heatingTimeReportDialogFragmentA = HeatingTimeReportDialogFragment.INSTANCE.a(this.mPosition == 1);
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "it.supportFragmentManager");
            heatingTimeReportDialogFragmentA.showSingle(supportFragmentManager);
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

    public final Ke110HistoryDataViewModel sd() {
        return (Ke110HistoryDataViewModel) this.mViewModel.getValue();
    }
}
