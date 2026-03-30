package com.tplink.iot.view.iotplug.energymonitor.bill;

import android.app.Application;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.view.iotplug.energymonitor.adapter.SyncPlugItemBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.SeasonConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.TimeOfUseConfig;
import com.tplink.libtpnetwork.enumerate.EnumPlugBillType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: BillSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010e\u001a\u00020d\u0012\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bh\u0010iJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0015\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ@\u0010\u000f\u001a\u00020\b2\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\f2\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\fH\u0002J\f\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0002J\u0006\u0010\u001b\u001a\u00020\u0006J\u0006\u0010\u001c\u001a\u00020\u0006J\u0006\u0010\u001d\u001a\u00020\u0010J\u0012\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eJ\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eJ\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100#J\u0016\u0010'\u001a\u00020\u00062\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001fJ\u0006\u0010(\u001a\u00020\u0002J\u0006\u0010)\u001a\u00020\bJ\u0006\u0010*\u001a\u00020\bJ\u0010\u0010+\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010J\u000e\u0010,\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0010R#\u00103\u001a\n .*\u0004\u0018\u00010-0-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u0010:\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00105R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00100=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010G\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR#\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0=8\u0006¢\u0006\f\n\u0004\bH\u0010?\u001a\u0004\bI\u0010AR#\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0L0K8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR#\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0L0K8\u0006¢\u0006\f\n\u0004\bR\u0010N\u001a\u0004\bS\u0010PR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\b0K8\u0006¢\u0006\f\n\u0004\bU\u0010N\u001a\u0004\bV\u0010PR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\b0K8\u0006¢\u0006\f\n\u0004\bX\u0010N\u001a\u0004\bY\u0010PR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00020=8\u0006¢\u0006\f\n\u0004\b[\u0010?\u001a\u0004\b\\\u0010AR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020\b0K8\u0006¢\u0006\f\n\u0004\b^\u0010N\u001a\u0004\b_\u0010PR%\u0010c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001f0K8\u0006¢\u0006\f\n\u0004\ba\u0010N\u001a\u0004\bb\u0010P¨\u0006j"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSettingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "deviceId", "", "status", "Lpf0/j;", "F", "", "c0", "(Ljava/lang/Integer;)Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "summerPeriod", "winterPeriod", "G", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "H", "config", "b0", "g0", "hasEdit", "e0", "isSame", "f0", "deviceIdMD5", "p0", "m0", "s0", "h0", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "I", "M", "Lze0/q;", "N", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/d;", "onlineAndSelectedDevices", "j0", "J", "X", ExifInterface.LONGITUDE_WEST, "a0", "Z", "Lcom/tplink/libtapoiotapi/repository/parent/PlugRepository;", "kotlin.jvm.PlatformType", "a", "Lpf0/f;", "P", "()Lcom/tplink/libtapoiotapi/repository/parent/PlugRepository;", "mPlugRepository", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", ExifInterface.LATITUDE_SOUTH, "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;", "i0", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/ElectricityPriceConfig;)V", "tempElectricityPriceConfig", "c", "originalElectricityPriceConfig", "Landroidx/lifecycle/MediatorLiveData;", "d", "Landroidx/lifecycle/MediatorLiveData;", ExifInterface.GPS_DIRECTION_TRUE, "()Landroidx/lifecycle/MediatorLiveData;", "tempElectricityPriceConfigLiveData", "e", "Ljava/lang/String;", "L", "()Ljava/lang/String;", "deviceRegion", "f", "Q", "plugHaveSetPriceConfigListLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "g", "Landroidx/lifecycle/MutableLiveData;", "U", "()Landroidx/lifecycle/MutableLiveData;", "updateElectricityPriceConfigEventLiveData", "i", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "updateInitElectricityPriceConfigEventLiveData", "k", "O", "hasEditLiveData", "o", "d0", "isSameTimeLiveData", "p", "K", "currencyLiveData", "q", "Y", "isDivideLiveData", "r", "R", "syncPlugListLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mPlugRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ElectricityPriceConfig tempElectricityPriceConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ElectricityPriceConfig originalElectricityPriceConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<ElectricityPriceConfig> tempElectricityPriceConfigLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String deviceRegion;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<BaseALIoTDevice>> plugHaveSetPriceConfigListLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> updateElectricityPriceConfigEventLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> updateInitElectricityPriceConfigEventLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> hasEditLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isSameTimeLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<String> currencyLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isDivideLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<SyncPlugItemBean>> syncPlugListLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillSettingViewModel(Application application, final ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mPlugRepository = kotlin.b.b(new yf0.a<PlugRepository>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel$mPlugRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PlugRepository invoke() {
                return (PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(iotDeviceContext, PlugRepository.class);
            }
        });
        this.tempElectricityPriceConfig = new ElectricityPriceConfig(EnumPlugBillType.CONSTANT.getType(), 0, new TimeOfUseConfig(new SeasonConfig(), new SeasonConfig()));
        this.originalElectricityPriceConfig = new ElectricityPriceConfig(null, null, null);
        MediatorLiveData<ElectricityPriceConfig> mediatorLiveData = new MediatorLiveData<>();
        this.tempElectricityPriceConfigLiveData = mediatorLiveData;
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        String deviceRegion = ioTDevice != null ? ioTDevice.getDeviceRegion() : null;
        this.deviceRegion = deviceRegion == null ? "" : deviceRegion;
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData2 = new MediatorLiveData<>();
        this.plugHaveSetPriceConfigListLiveData = mediatorLiveData2;
        this.updateElectricityPriceConfigEventLiveData = new MutableLiveData<>();
        this.updateInitElectricityPriceConfigEventLiveData = new MutableLiveData<>();
        this.hasEditLiveData = new MutableLiveData<>();
        this.isSameTimeLiveData = new MutableLiveData<>();
        this.currencyLiveData = new MediatorLiveData<>();
        this.isDivideLiveData = new MutableLiveData<>();
        this.syncPlugListLiveData = new MutableLiveData<>(null);
        LiveData<ElectricityPriceConfig> liveDataZ2 = P().z2();
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ElectricityPriceConfig electricityPriceConfig) {
                invoke2(electricityPriceConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ElectricityPriceConfig it) {
                BillSettingViewModel.this.T().postValue(it);
                BillSettingViewModel billSettingViewModel = BillSettingViewModel.this;
                kotlin.jvm.internal.j.g(it, "it");
                billSettingViewModel.i0(it);
                BillSettingViewModel billSettingViewModel2 = BillSettingViewModel.this;
                billSettingViewModel2.originalElectricityPriceConfig = billSettingViewModel2.H(it);
                BillSettingViewModel.this.Y().postValue(Boolean.valueOf(!BillSettingViewModel.this.b0(it)));
            }
        };
        mediatorLiveData.addSource(liveDataZ2, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingViewModel.z(lVar, obj);
            }
        });
        LiveData<List<BaseALIoTDevice>> liveDataI = I();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar2 = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel.2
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
                ArrayList arrayList = new ArrayList();
                for (BaseALIoTDevice baseALIoTDevice : list) {
                    String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
                    ThingBaseRepository thingBaseRepositoryI = c30.b.i(deviceIdMD5);
                    if (thingBaseRepositoryI != null && (thingBaseRepositoryI instanceof PlugRepository) && !com.tplink.iot.Utils.iot.y.t(((PlugRepository) thingBaseRepositoryI).z2().getValue())) {
                        arrayList.add(baseALIoTDevice);
                    }
                }
                BillSettingViewModel.this.Q().postValue(arrayList);
            }
        };
        mediatorLiveData2.addSource(liveDataI, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSettingViewModel.A(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(String str, int i11) {
        List<SyncPlugItemBean> value = this.syncPlugListLiveData.getValue();
        if (value != null) {
            for (SyncPlugItemBean syncPlugItemBean : value) {
                if (kotlin.jvm.internal.j.c(syncPlugItemBean.getDevice().getDeviceId(), str)) {
                    syncPlugItemBean.e(i11);
                    this.syncPlugListLiveData.postValue(value);
                    return;
                }
            }
        }
    }

    private final boolean G(ArrayList<Integer> summerPeriod, ArrayList<Integer> winterPeriod) {
        if (summerPeriod == null || winterPeriod == null || summerPeriod.contains(0) || winterPeriod.contains(0)) {
            return true;
        }
        for (int i11 = 0; i11 < 4; i11++) {
            if (!kotlin.jvm.internal.j.c(summerPeriod.get(i11), winterPeriod.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ElectricityPriceConfig H(ElectricityPriceConfig electricityPriceConfig) {
        SeasonConfig seasonConfig;
        SeasonConfig seasonConfig2;
        SeasonConfig winterConfig;
        SeasonConfig winterConfig2;
        SeasonConfig summerConfig;
        SeasonConfig summerConfig2;
        TimeOfUseConfig timeOfUseConfig = electricityPriceConfig.getTimeOfUseConfig();
        if (timeOfUseConfig == null || (summerConfig2 = timeOfUseConfig.getSummerConfig()) == null || (seasonConfig = SeasonConfig.copy$default(summerConfig2, null, null, null, null, null, null, 63, null)) == null) {
            seasonConfig = new SeasonConfig();
        }
        TimeOfUseConfig timeOfUseConfig2 = electricityPriceConfig.getTimeOfUseConfig();
        if (timeOfUseConfig2 != null && (summerConfig = timeOfUseConfig2.getSummerConfig()) != null) {
            seasonConfig.setPeriod(new ArrayList<>());
            ArrayList<Integer> period = seasonConfig.getPeriod();
            ArrayList<Integer> period2 = summerConfig.getPeriod();
            ArrayList arrayList = new ArrayList(kotlin.collections.s.s(period2, 10));
            Iterator<T> it = period2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Number) it.next()).intValue()));
            }
            period.addAll(arrayList);
            seasonConfig.setWeekdayConfig(new ArrayList<>());
            ArrayList<Integer> weekdayConfig = seasonConfig.getWeekdayConfig();
            ArrayList<Integer> weekdayConfig2 = summerConfig.getWeekdayConfig();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(weekdayConfig2, 10));
            Iterator<T> it2 = weekdayConfig2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(((Number) it2.next()).intValue()));
            }
            weekdayConfig.addAll(arrayList2);
            seasonConfig.setWeekendConfig(new ArrayList<>());
            ArrayList<Integer> weekendConfig = seasonConfig.getWeekendConfig();
            ArrayList<Integer> weekendConfig2 = summerConfig.getWeekendConfig();
            ArrayList arrayList3 = new ArrayList(kotlin.collections.s.s(weekendConfig2, 10));
            Iterator<T> it3 = weekendConfig2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Integer.valueOf(((Number) it3.next()).intValue()));
            }
            weekendConfig.addAll(arrayList3);
        }
        TimeOfUseConfig timeOfUseConfig3 = electricityPriceConfig.getTimeOfUseConfig();
        if (timeOfUseConfig3 == null || (winterConfig2 = timeOfUseConfig3.getWinterConfig()) == null || (seasonConfig2 = SeasonConfig.copy$default(winterConfig2, null, null, null, null, null, null, 63, null)) == null) {
            seasonConfig2 = new SeasonConfig();
        }
        TimeOfUseConfig timeOfUseConfig4 = electricityPriceConfig.getTimeOfUseConfig();
        if (timeOfUseConfig4 != null && (winterConfig = timeOfUseConfig4.getWinterConfig()) != null) {
            seasonConfig2.setPeriod(new ArrayList<>());
            ArrayList<Integer> period3 = seasonConfig2.getPeriod();
            ArrayList<Integer> period4 = winterConfig.getPeriod();
            ArrayList arrayList4 = new ArrayList(kotlin.collections.s.s(period4, 10));
            Iterator<T> it4 = period4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(Integer.valueOf(((Number) it4.next()).intValue()));
            }
            period3.addAll(arrayList4);
            seasonConfig2.setWeekdayConfig(new ArrayList<>());
            ArrayList<Integer> weekdayConfig3 = seasonConfig2.getWeekdayConfig();
            ArrayList<Integer> weekdayConfig4 = winterConfig.getWeekdayConfig();
            ArrayList arrayList5 = new ArrayList(kotlin.collections.s.s(weekdayConfig4, 10));
            Iterator<T> it5 = weekdayConfig4.iterator();
            while (it5.hasNext()) {
                arrayList5.add(Integer.valueOf(((Number) it5.next()).intValue()));
            }
            weekdayConfig3.addAll(arrayList5);
            seasonConfig2.setWeekendConfig(new ArrayList<>());
            ArrayList<Integer> weekendConfig3 = seasonConfig2.getWeekendConfig();
            ArrayList<Integer> weekendConfig4 = winterConfig.getWeekendConfig();
            ArrayList arrayList6 = new ArrayList(kotlin.collections.s.s(weekendConfig4, 10));
            Iterator<T> it6 = weekendConfig4.iterator();
            while (it6.hasNext()) {
                arrayList6.add(Integer.valueOf(((Number) it6.next()).intValue()));
            }
            weekendConfig3.addAll(arrayList6);
        }
        return new ElectricityPriceConfig(electricityPriceConfig.getType(), electricityPriceConfig.getConstantPrice(), new TimeOfUseConfig(seasonConfig, seasonConfig2));
    }

    private final PlugRepository P() {
        return (PlugRepository) this.mPlugRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b0(ElectricityPriceConfig config) {
        TimeOfUseConfig timeOfUseConfig;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        return (config.getTimeOfUseConfig() == null || (timeOfUseConfig = config.getTimeOfUseConfig()) == null || (num = timeOfUseConfig.getSummerConfig().getPeriod().get(0)) == null || num.intValue() != 1 || (num2 = timeOfUseConfig.getSummerConfig().getPeriod().get(1)) == null || num2.intValue() != 1 || (num3 = timeOfUseConfig.getSummerConfig().getPeriod().get(2)) == null || num3.intValue() != 12 || (num4 = timeOfUseConfig.getSummerConfig().getPeriod().get(3)) == null || num4.intValue() != 31) ? false : true;
    }

    private final boolean c0(Integer num) {
        return num == null || num.intValue() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(BillSettingViewModel this$0, SyncPlugItemBean deviceItem) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceItem, "$deviceItem");
        String deviceId = deviceItem.getDevice().getDeviceId();
        kotlin.jvm.internal.j.g(deviceId, "deviceItem.device.deviceId");
        this$0.F(deviceId, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(BillSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.updateElectricityPriceConfigEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(BillSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.updateElectricityPriceConfigEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(BillSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.updateInitElectricityPriceConfigEventLiveData.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<List<BaseALIoTDevice>> I() {
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataK2 = P().K2();
        kotlin.jvm.internal.j.g(mediatorLiveDataK2, "mPlugRepository.supportEnergyMonitoringPlugs");
        return mediatorLiveDataK2;
    }

    public final String J() {
        String strU2 = P().u2();
        kotlin.jvm.internal.j.g(strU2, "mPlugRepository.currency");
        return strU2;
    }

    public final MediatorLiveData<String> K() {
        return this.currencyLiveData;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final String getDeviceRegion() {
        return this.deviceRegion;
    }

    public final LiveData<ElectricityPriceConfig> M() {
        LiveData<ElectricityPriceConfig> liveDataZ2 = P().z2();
        kotlin.jvm.internal.j.g(liveDataZ2, "mPlugRepository.electricityPriceConfigLiveData");
        return liveDataZ2;
    }

    public final ze0.q<ElectricityPriceConfig> N() {
        ze0.q<ElectricityPriceConfig> qVarY2 = P().y2();
        kotlin.jvm.internal.j.g(qVarY2, "mPlugRepository.electricityPriceConfig");
        return qVarY2;
    }

    public final MutableLiveData<Boolean> O() {
        return this.hasEditLiveData;
    }

    public final MediatorLiveData<List<BaseALIoTDevice>> Q() {
        return this.plugHaveSetPriceConfigListLiveData;
    }

    public final MutableLiveData<List<SyncPlugItemBean>> R() {
        return this.syncPlugListLiveData;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final ElectricityPriceConfig getTempElectricityPriceConfig() {
        return this.tempElectricityPriceConfig;
    }

    public final MediatorLiveData<ElectricityPriceConfig> T() {
        return this.tempElectricityPriceConfigLiveData;
    }

    public final MutableLiveData<p20.a<Boolean>> U() {
        return this.updateElectricityPriceConfigEventLiveData;
    }

    public final MutableLiveData<p20.a<Boolean>> V() {
        return this.updateInitElectricityPriceConfigEventLiveData;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        if (c0((r0 == null || (r0 = r0.getSummerConfig()) == null) ? null : r0.getOffPeak()) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x013a, code lost:
    
        if (G(r0, (r4 == null || (r4 = r4.getWinterConfig()) == null) ? null : r4.getPeriod()) != false) goto L171;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean W() {
        /*
            Method dump skipped, instruction units count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel.W():boolean");
    }

    public final boolean X() {
        SeasonConfig summerConfig;
        SeasonConfig summerConfig2;
        SeasonConfig summerConfig3;
        if (!TextUtils.equals(this.tempElectricityPriceConfig.getType(), EnumPlugBillType.TIME_OF_USE.getType())) {
            return false;
        }
        TimeOfUseConfig timeOfUseConfig = this.tempElectricityPriceConfig.getTimeOfUseConfig();
        Integer offPeak = null;
        if (c0((timeOfUseConfig == null || (summerConfig3 = timeOfUseConfig.getSummerConfig()) == null) ? null : summerConfig3.getOnPeak())) {
            return false;
        }
        TimeOfUseConfig timeOfUseConfig2 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
        if (((timeOfUseConfig2 == null || (summerConfig2 = timeOfUseConfig2.getSummerConfig()) == null) ? null : summerConfig2.getMidPeak()) == null) {
            return false;
        }
        TimeOfUseConfig timeOfUseConfig3 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
        if (timeOfUseConfig3 != null && (summerConfig = timeOfUseConfig3.getSummerConfig()) != null) {
            offPeak = summerConfig.getOffPeak();
        }
        return !c0(offPeak);
    }

    public final MutableLiveData<Boolean> Y() {
        return this.isDivideLiveData;
    }

    public final boolean Z(ElectricityPriceConfig config) {
        SeasonConfig winterConfig;
        Integer onPeak;
        kotlin.jvm.internal.j.h(config, "config");
        TimeOfUseConfig timeOfUseConfig = config.getTimeOfUseConfig();
        return (timeOfUseConfig == null || (winterConfig = timeOfUseConfig.getWinterConfig()) == null || (onPeak = winterConfig.getOnPeak()) == null || onPeak.intValue() != 0) ? false : true;
    }

    public final boolean a0(ElectricityPriceConfig config) {
        Integer constantPrice;
        SeasonConfig winterConfig;
        Integer onPeak;
        SeasonConfig summerConfig;
        Integer onPeak2;
        if (config == null || (constantPrice = config.getConstantPrice()) == null || constantPrice.intValue() != 0) {
            return false;
        }
        TimeOfUseConfig timeOfUseConfig = config.getTimeOfUseConfig();
        if (!((timeOfUseConfig == null || (summerConfig = timeOfUseConfig.getSummerConfig()) == null || (onPeak2 = summerConfig.getOnPeak()) == null || onPeak2.intValue() != 0) ? false : true)) {
            return false;
        }
        TimeOfUseConfig timeOfUseConfig2 = config.getTimeOfUseConfig();
        return timeOfUseConfig2 != null && (winterConfig = timeOfUseConfig2.getWinterConfig()) != null && (onPeak = winterConfig.getOnPeak()) != null && onPeak.intValue() == 0;
    }

    public final MutableLiveData<Boolean> d0() {
        return this.isSameTimeLiveData;
    }

    public final void e0(boolean z11) {
        this.hasEditLiveData.setValue(Boolean.valueOf(z11));
    }

    public final void f0(boolean z11) {
        this.isSameTimeLiveData.setValue(Boolean.valueOf(z11));
    }

    public final void g0() {
        if (this.tempElectricityPriceConfig.getType() == null || this.tempElectricityPriceConfig.getConstantPrice() == null || this.tempElectricityPriceConfig.getTimeOfUseConfig() == null) {
            return;
        }
        this.tempElectricityPriceConfigLiveData.setValue(this.tempElectricityPriceConfig);
        e0(true);
    }

    public final ElectricityPriceConfig h0() {
        SeasonConfig winterConfig;
        SeasonConfig summerConfig;
        SeasonConfig summerConfig2;
        SeasonConfig summerConfig3;
        SeasonConfig summerConfig4;
        SeasonConfig summerConfig5;
        SeasonConfig winterConfig2;
        Integer offPeak;
        SeasonConfig winterConfig3;
        Integer midPeak;
        SeasonConfig winterConfig4;
        SeasonConfig winterConfig5;
        Integer onPeak;
        SeasonConfig winterConfig6;
        SeasonConfig winterConfig7;
        Integer offPeak2;
        SeasonConfig summerConfig6;
        SeasonConfig summerConfig7;
        Integer midPeak2;
        SeasonConfig summerConfig8;
        SeasonConfig summerConfig9;
        Integer onPeak2;
        SeasonConfig summerConfig10;
        SeasonConfig summerConfig11;
        if (kotlin.jvm.internal.j.c(this.tempElectricityPriceConfig.getType(), EnumPlugBillType.CONSTANT.getType())) {
            TimeOfUseConfig timeOfUseConfig = this.tempElectricityPriceConfig.getTimeOfUseConfig();
            if (((timeOfUseConfig == null || (summerConfig11 = timeOfUseConfig.getSummerConfig()) == null) ? null : summerConfig11.getOnPeak()) == null) {
                TimeOfUseConfig timeOfUseConfig2 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig summerConfig12 = timeOfUseConfig2 != null ? timeOfUseConfig2.getSummerConfig() : null;
                if (summerConfig12 != null) {
                    TimeOfUseConfig timeOfUseConfig3 = this.originalElectricityPriceConfig.getTimeOfUseConfig();
                    if (timeOfUseConfig3 == null || (summerConfig10 = timeOfUseConfig3.getSummerConfig()) == null || (onPeak2 = summerConfig10.getOnPeak()) == null) {
                        onPeak2 = num;
                    }
                    summerConfig12.setOnPeak(onPeak2);
                }
            }
            TimeOfUseConfig timeOfUseConfig4 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
            if (((timeOfUseConfig4 == null || (summerConfig9 = timeOfUseConfig4.getSummerConfig()) == null) ? null : summerConfig9.getMidPeak()) == null) {
                TimeOfUseConfig timeOfUseConfig5 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig summerConfig13 = timeOfUseConfig5 != null ? timeOfUseConfig5.getSummerConfig() : null;
                if (summerConfig13 != null) {
                    TimeOfUseConfig timeOfUseConfig6 = this.originalElectricityPriceConfig.getTimeOfUseConfig();
                    if (timeOfUseConfig6 == null || (summerConfig8 = timeOfUseConfig6.getSummerConfig()) == null || (midPeak2 = summerConfig8.getMidPeak()) == null) {
                        midPeak2 = num;
                    }
                    summerConfig13.setMidPeak(midPeak2);
                }
            }
            TimeOfUseConfig timeOfUseConfig7 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
            if (((timeOfUseConfig7 == null || (summerConfig7 = timeOfUseConfig7.getSummerConfig()) == null) ? null : summerConfig7.getOffPeak()) == null) {
                TimeOfUseConfig timeOfUseConfig8 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig summerConfig14 = timeOfUseConfig8 != null ? timeOfUseConfig8.getSummerConfig() : null;
                if (summerConfig14 != null) {
                    TimeOfUseConfig timeOfUseConfig9 = this.originalElectricityPriceConfig.getTimeOfUseConfig();
                    if (timeOfUseConfig9 == null || (summerConfig6 = timeOfUseConfig9.getSummerConfig()) == null || (offPeak2 = summerConfig6.getOffPeak()) == null) {
                        offPeak2 = num;
                    }
                    summerConfig14.setOffPeak(offPeak2);
                }
            }
            TimeOfUseConfig timeOfUseConfig10 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
            if (((timeOfUseConfig10 == null || (winterConfig7 = timeOfUseConfig10.getWinterConfig()) == null) ? null : winterConfig7.getOnPeak()) == null) {
                TimeOfUseConfig timeOfUseConfig11 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig winterConfig8 = timeOfUseConfig11 != null ? timeOfUseConfig11.getWinterConfig() : null;
                if (winterConfig8 != null) {
                    TimeOfUseConfig timeOfUseConfig12 = this.originalElectricityPriceConfig.getTimeOfUseConfig();
                    if (timeOfUseConfig12 == null || (winterConfig6 = timeOfUseConfig12.getWinterConfig()) == null || (onPeak = winterConfig6.getOnPeak()) == null) {
                        onPeak = num;
                    }
                    winterConfig8.setOnPeak(onPeak);
                }
            }
            TimeOfUseConfig timeOfUseConfig13 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
            if (((timeOfUseConfig13 == null || (winterConfig5 = timeOfUseConfig13.getWinterConfig()) == null) ? null : winterConfig5.getMidPeak()) == null) {
                TimeOfUseConfig timeOfUseConfig14 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig winterConfig9 = timeOfUseConfig14 != null ? timeOfUseConfig14.getWinterConfig() : null;
                if (winterConfig9 != null) {
                    TimeOfUseConfig timeOfUseConfig15 = this.originalElectricityPriceConfig.getTimeOfUseConfig();
                    if (timeOfUseConfig15 == null || (winterConfig4 = timeOfUseConfig15.getWinterConfig()) == null || (midPeak = winterConfig4.getMidPeak()) == null) {
                        midPeak = num;
                    }
                    winterConfig9.setMidPeak(midPeak);
                }
            }
            TimeOfUseConfig timeOfUseConfig16 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
            if (((timeOfUseConfig16 == null || (winterConfig3 = timeOfUseConfig16.getWinterConfig()) == null) ? null : winterConfig3.getOffPeak()) == null) {
                TimeOfUseConfig timeOfUseConfig17 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                winterConfig = timeOfUseConfig17 != null ? timeOfUseConfig17.getWinterConfig() : null;
                if (winterConfig != null) {
                    TimeOfUseConfig timeOfUseConfig18 = this.originalElectricityPriceConfig.getTimeOfUseConfig();
                    if (timeOfUseConfig18 != null && (winterConfig2 = timeOfUseConfig18.getWinterConfig()) != null && (offPeak = winterConfig2.getOffPeak()) != null) {
                        num = offPeak;
                    }
                    winterConfig.setOffPeak(num);
                }
            }
        } else {
            if (this.tempElectricityPriceConfig.getConstantPrice() == null) {
                ElectricityPriceConfig electricityPriceConfig = this.tempElectricityPriceConfig;
                Integer constantPrice = this.originalElectricityPriceConfig.getConstantPrice();
                electricityPriceConfig.setConstantPrice(constantPrice != null ? constantPrice : 0);
            }
            if (kotlin.jvm.internal.j.c(this.isDivideLiveData.getValue(), Boolean.FALSE)) {
                TimeOfUseConfig timeOfUseConfig19 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig winterConfig10 = timeOfUseConfig19 != null ? timeOfUseConfig19.getWinterConfig() : null;
                if (winterConfig10 != null) {
                    TimeOfUseConfig timeOfUseConfig20 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                    winterConfig10.setOffPeak((timeOfUseConfig20 == null || (summerConfig5 = timeOfUseConfig20.getSummerConfig()) == null) ? null : summerConfig5.getOffPeak());
                }
                TimeOfUseConfig timeOfUseConfig21 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig winterConfig11 = timeOfUseConfig21 != null ? timeOfUseConfig21.getWinterConfig() : null;
                if (winterConfig11 != null) {
                    TimeOfUseConfig timeOfUseConfig22 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                    winterConfig11.setMidPeak((timeOfUseConfig22 == null || (summerConfig4 = timeOfUseConfig22.getSummerConfig()) == null) ? null : summerConfig4.getMidPeak());
                }
                TimeOfUseConfig timeOfUseConfig23 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig winterConfig12 = timeOfUseConfig23 != null ? timeOfUseConfig23.getWinterConfig() : null;
                if (winterConfig12 != null) {
                    TimeOfUseConfig timeOfUseConfig24 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                    winterConfig12.setOnPeak((timeOfUseConfig24 == null || (summerConfig3 = timeOfUseConfig24.getSummerConfig()) == null) ? null : summerConfig3.getOnPeak());
                }
                TimeOfUseConfig timeOfUseConfig25 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig winterConfig13 = timeOfUseConfig25 != null ? timeOfUseConfig25.getWinterConfig() : null;
                if (winterConfig13 != null) {
                    TimeOfUseConfig timeOfUseConfig26 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                    ArrayList<Integer> weekdayConfig = (timeOfUseConfig26 == null || (summerConfig2 = timeOfUseConfig26.getSummerConfig()) == null) ? null : summerConfig2.getWeekdayConfig();
                    kotlin.jvm.internal.j.e(weekdayConfig);
                    winterConfig13.setWeekdayConfig(weekdayConfig);
                }
                TimeOfUseConfig timeOfUseConfig27 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig winterConfig14 = timeOfUseConfig27 != null ? timeOfUseConfig27.getWinterConfig() : null;
                if (winterConfig14 != null) {
                    TimeOfUseConfig timeOfUseConfig28 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                    ArrayList<Integer> weekendConfig = (timeOfUseConfig28 == null || (summerConfig = timeOfUseConfig28.getSummerConfig()) == null) ? null : summerConfig.getWeekendConfig();
                    kotlin.jvm.internal.j.e(weekendConfig);
                    winterConfig14.setWeekendConfig(weekendConfig);
                }
                TimeOfUseConfig timeOfUseConfig29 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                SeasonConfig summerConfig15 = timeOfUseConfig29 != null ? timeOfUseConfig29.getSummerConfig() : null;
                if (summerConfig15 != null) {
                    summerConfig15.setPeriod(kotlin.collections.r.e(1, 1, 12, 31));
                }
                TimeOfUseConfig timeOfUseConfig30 = this.tempElectricityPriceConfig.getTimeOfUseConfig();
                winterConfig = timeOfUseConfig30 != null ? timeOfUseConfig30.getWinterConfig() : null;
                if (winterConfig != null) {
                    winterConfig.setPeriod(kotlin.collections.r.e(11, 1, 4, 30));
                }
            }
        }
        return this.tempElectricityPriceConfig;
    }

    public final void i0(ElectricityPriceConfig electricityPriceConfig) {
        kotlin.jvm.internal.j.h(electricityPriceConfig, "<set-?>");
        this.tempElectricityPriceConfig = electricityPriceConfig;
    }

    public final void j0(List<SyncPlugItemBean> list) {
        if (list != null) {
            for (final SyncPlugItemBean syncPlugItemBean : list) {
                String deviceId = syncPlugItemBean.getDevice().getDeviceId();
                kotlin.jvm.internal.j.g(deviceId, "deviceItem.device.deviceId");
                F(deviceId, 1);
                String deviceIdMD5 = syncPlugItemBean.getDevice().getDeviceIdMD5();
                kotlin.jvm.internal.j.g(deviceIdMD5, "deviceItem.device.deviceIdMD5");
                ThingBaseRepository thingBaseRepositoryI = c30.b.i(deviceIdMD5);
                if (thingBaseRepositoryI == null || !(thingBaseRepositoryI instanceof PlugRepository)) {
                    syncPlugItemBean.e(2);
                } else {
                    ze0.a aVarL = ((PlugRepository) thingBaseRepositoryI).J3(P().z2().getValue()).H(30L, TimeUnit.SECONDS).l(new df0.a() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.f0
                        @Override // df0.a
                        public final void run() {
                            BillSettingViewModel.k0(this.f51375a, syncPlugItemBean);
                        }
                    });
                    final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel$syncPlugs$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                            invoke2(th2);
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable th2) {
                            BillSettingViewModel billSettingViewModel = this.this$0;
                            String deviceId2 = syncPlugItemBean.getDevice().getDeviceId();
                            kotlin.jvm.internal.j.g(deviceId2, "deviceItem.device.deviceId");
                            billSettingViewModel.F(deviceId2, 2);
                        }
                    };
                    aVarL.m(new df0.g() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.g0
                        @Override // df0.g
                        public final void accept(Object obj) {
                            BillSettingViewModel.l0(lVar, obj);
                        }
                    }).C();
                }
            }
        }
    }

    public final void m0() {
        ze0.a aVarL = P().J3(h0()).l(new df0.a() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.l0
            @Override // df0.a
            public final void run() {
                BillSettingViewModel.n0(this.f51391a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel$updateElectricityPriceConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.U().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.m0
            @Override // df0.g
            public final void accept(Object obj) {
                BillSettingViewModel.o0(lVar, obj);
            }
        }).C();
    }

    public final boolean p0(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ThingBaseRepository thingBaseRepositoryI = c30.b.i(deviceIdMD5);
        if (thingBaseRepositoryI == null || !(thingBaseRepositoryI instanceof PlugRepository)) {
            return false;
        }
        PlugRepository plugRepository = (PlugRepository) thingBaseRepositoryI;
        if (plugRepository.z2().getValue() == null) {
            return false;
        }
        ze0.a aVarL = P().J3(plugRepository.z2().getValue()).l(new df0.a() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.d0
            @Override // df0.a
            public final void run() {
                BillSettingViewModel.q0(this.f51371a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel$updateElectricityPriceConfigByDeviceIdMD5$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.U().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.e0
            @Override // df0.g
            public final void accept(Object obj) {
                BillSettingViewModel.r0(lVar, obj);
            }
        }).C();
        return true;
    }

    public final void s0() {
        ze0.a aVarL = P().J3(h0()).l(new df0.a() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.j0
            @Override // df0.a
            public final void run() {
                BillSettingViewModel.t0(this.f51387a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel$updateInitElectricityPriceConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.V().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.k0
            @Override // df0.g
            public final void accept(Object obj) {
                BillSettingViewModel.u0(lVar, obj);
            }
        }).C();
    }
}
