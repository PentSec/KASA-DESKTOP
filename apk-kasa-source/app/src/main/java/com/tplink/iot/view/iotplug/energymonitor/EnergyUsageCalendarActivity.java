package com.tplink.iot.view.iotplug.energymonitor;

import android.view.View;
import androidx.core.text.TextUtilsCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.ActivityEnergyUsageCalendarBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.plug.EnergyCalendarView;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import java.util.Calendar;
import java.util.Formatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnergyUsageCalendarActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016R\u001b\u0010\r\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/EnergyUsageCalendarActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityEnergyUsageCalendarBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "subscribeToViewModel", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "a", "Lpf0/f;", "mh", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "Ljava/util/TimeZone;", "b", "lh", "()Ljava/util/TimeZone;", "deviceTimeZone", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyUsageCalendarActivity extends IoTMVVMBaseActivity<ActivityEnergyUsageCalendarBinding> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f51191c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyUsageCalendarActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            EnergyUsageCalendarActivity energyUsageCalendarActivity = this.this$0;
            EnergyUsageCalendarActivity energyUsageCalendarActivity2 = this.this$0;
            return (PlugEnergyMonitorViewModel) new ViewModelProvider(energyUsageCalendarActivity, new IoTViewModelFactory(energyUsageCalendarActivity2, energyUsageCalendarActivity2.getMDeviceIdMD5())).get(PlugEnergyMonitorViewModel.class);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f deviceTimeZone = kotlin.b.b(new yf0.a<TimeZone>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyUsageCalendarActivity$deviceTimeZone$2
        {
            super(0);
        }

        @Override // yf0.a
        public final TimeZone invoke() {
            return com.tplink.libbaseui.base.utils.z.d(this.this$0.mh().getDeviceRegion());
        }
    });

    public static final /* synthetic */ ActivityEnergyUsageCalendarBinding jh(EnergyUsageCalendarActivity energyUsageCalendarActivity) {
        return energyUsageCalendarActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TimeZone lh() {
        Object value = this.deviceTimeZone.getValue();
        kotlin.jvm.internal.j.g(value, "<get-deviceTimeZone>(...)");
        return (TimeZone) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(ActivityEnergyUsageCalendarBinding this_apply) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        if (this_apply.f26713s.getLineCount() > 1) {
            this_apply.f26713s.setVisibility(8);
            this_apply.f26710p.setVisibility(8);
            this_apply.f26709o.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f51191c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f51191c;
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
        return R.layout.activity_energy_usage_calendar;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.energy_calendar);
        getMBinding().f26707i.setMCurrency(mh().v());
        getMBinding().f26706g.setMCurrency(mh().v());
        getMBinding().f26705f.setMCurrency(mh().v());
        String string = getString(R.string.power_unit);
        kotlin.jvm.internal.j.g(string, "getString(R.string.power_unit)");
        ActivityEnergyUsageCalendarBinding mBinding = getMBinding();
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            mBinding.f26708k.setVisibility(8);
            mBinding.f26700a.setVisibility(0);
            Formatter formatter = new Formatter().format(TimeModel.NUMBER_FORMAT, 1);
            Formatter formatter2 = new Formatter().format(TimeModel.NUMBER_FORMAT, 2);
            getMBinding().f26701b.setText((char) 8804 + formatter + string);
            getMBinding().f26703d.setText(formatter + '~' + formatter2 + string);
            getMBinding().f26704e.setText('>' + formatter2 + string);
            formatter.close();
            formatter2.close();
        }
        getMBinding().f26712r.setText("≤1" + string);
        getMBinding().f26714v.setText("1~2" + string);
        getMBinding().f26715w.setText(">2" + string);
        EnergyPowerDataResult value = mh().E("month_energy").getValue();
        Long lValueOf = value != null ? Long.valueOf(value.getStartTimestamp()) : null;
        Calendar calendar = Calendar.getInstance(lh());
        if (lValueOf == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.set(11, 0);
            calendar.set(5, 1);
            calendar.add(2, -2);
            getMBinding().f26707i.setData(calendar.get(1), calendar.get(2), kotlin.collections.r.i(), lh(), 0);
            calendar.add(2, 1);
            getMBinding().f26706g.setData(calendar.get(1), calendar.get(2), kotlin.collections.r.i(), lh(), 0);
            calendar.add(2, 1);
            getMBinding().f26705f.setData(calendar.get(1), calendar.get(2), kotlin.collections.r.i(), lh(), 0);
        }
        final ActivityEnergyUsageCalendarBinding mBinding2 = getMBinding();
        mBinding2.f26713s.post(new Runnable() { // from class: com.tplink.iot.view.iotplug.energymonitor.s
            @Override // java.lang.Runnable
            public final void run() {
                EnergyUsageCalendarActivity.nh(mBinding2);
            }
        });
    }

    public final PlugEnergyMonitorViewModel mh() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MediatorLiveData<String> mediatorLiveDataW = mh().w();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyUsageCalendarActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                EnergyCalendarView energyCalendarView = EnergyUsageCalendarActivity.jh(EnergyUsageCalendarActivity.this).f26705f;
                kotlin.jvm.internal.j.g(it, "it");
                energyCalendarView.f(it);
                EnergyUsageCalendarActivity.jh(EnergyUsageCalendarActivity.this).f26706g.f(it);
                EnergyUsageCalendarActivity.jh(EnergyUsageCalendarActivity.this).f26707i.f(it);
            }
        };
        mediatorLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyUsageCalendarActivity.oh(lVar, obj);
            }
        });
        MutableLiveData<EnergyPowerDataResult> mutableLiveDataE = mh().E("month_energy");
        final yf0.l<EnergyPowerDataResult, pf0.j> lVar2 = new yf0.l<EnergyPowerDataResult, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyUsageCalendarActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EnergyPowerDataResult energyPowerDataResult) {
                invoke2(energyPowerDataResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EnergyPowerDataResult energyPowerDataResult) {
                List<Integer> electricityCharge;
                List<Integer> electricityCharge2;
                List<Integer> electricityCharge3;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("deviceTimezone: ");
                sb2.append(EnergyUsageCalendarActivity.this.lh());
                sb2.append(" startTimestamp: ");
                sb2.append(energyPowerDataResult.getStartTimestamp());
                sb2.append(" endTimestamp: ");
                sb2.append(energyPowerDataResult.getEndTimestamp());
                sb2.append(" currentTimestamp: ");
                long j11 = 1000;
                sb2.append(System.currentTimeMillis() / j11);
                qb0.a.d("updateEnergyCalendar", sb2.toString());
                Calendar calendar = Calendar.getInstance(EnergyUsageCalendarActivity.this.lh());
                calendar.setTimeInMillis(energyPowerDataResult.getStartTimestamp() * j11);
                int actualMaximum = calendar.getActualMaximum(5);
                EnergyCalendarView energyCalendarView = EnergyUsageCalendarActivity.jh(EnergyUsageCalendarActivity.this).f26707i;
                int i11 = calendar.get(1);
                int i12 = calendar.get(2);
                int iIntValue = 0;
                List<Integer> listSubList = energyPowerDataResult.getData().subList(0, actualMaximum);
                TimeZone timeZoneLh = EnergyUsageCalendarActivity.this.lh();
                EnergyUsageResult value = EnergyUsageCalendarActivity.this.mh().L().getValue();
                energyCalendarView.setData(i11, i12, listSubList, timeZoneLh, (value == null || (electricityCharge3 = value.getElectricityCharge()) == null) ? 0 : electricityCharge3.get(0).intValue());
                qb0.a.d("updateEnergyCalendar", "prevDays: 0, dayOfCurMonth: " + actualMaximum);
                calendar.add(2, 1);
                int i13 = actualMaximum + 0;
                int actualMaximum2 = calendar.getActualMaximum(5);
                EnergyCalendarView energyCalendarView2 = EnergyUsageCalendarActivity.jh(EnergyUsageCalendarActivity.this).f26706g;
                int i14 = calendar.get(1);
                int i15 = calendar.get(2);
                int i16 = actualMaximum2 + i13;
                List<Integer> listSubList2 = energyPowerDataResult.getData().subList(i13, i16);
                TimeZone timeZoneLh2 = EnergyUsageCalendarActivity.this.lh();
                EnergyUsageResult value2 = EnergyUsageCalendarActivity.this.mh().L().getValue();
                energyCalendarView2.setData(i14, i15, listSubList2, timeZoneLh2, (value2 == null || (electricityCharge2 = value2.getElectricityCharge()) == null) ? 0 : electricityCharge2.get(1).intValue());
                qb0.a.d("updateEnergyCalendar", "prevDays: " + i13 + ", prevDays + dayOfCurMonth: " + i16);
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i17 = calendar.get(5);
                EnergyCalendarView energyCalendarView3 = EnergyUsageCalendarActivity.jh(EnergyUsageCalendarActivity.this).f26705f;
                int i18 = calendar.get(1);
                int i19 = calendar.get(2);
                int i21 = i17 + i16;
                List<Integer> listSubList3 = energyPowerDataResult.getData().subList(i16, i21);
                TimeZone timeZoneLh3 = EnergyUsageCalendarActivity.this.lh();
                EnergyUsageResult value3 = EnergyUsageCalendarActivity.this.mh().L().getValue();
                if (value3 != null && (electricityCharge = value3.getElectricityCharge()) != null) {
                    iIntValue = electricityCharge.get(2).intValue();
                }
                energyCalendarView3.setData(i18, i19, listSubList3, timeZoneLh3, iIntValue);
                qb0.a.d("updateEnergyCalendar", "prevDays: " + i16 + ", prevDays + today: " + i21);
            }
        };
        mutableLiveDataE.observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyUsageCalendarActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
        LiveData<EnergyUsageResult> liveDataL = mh().L();
        final yf0.l<EnergyUsageResult, pf0.j> lVar3 = new yf0.l<EnergyUsageResult, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.EnergyUsageCalendarActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EnergyUsageResult energyUsageResult) {
                invoke2(energyUsageResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EnergyUsageResult energyUsageResult) {
                List<Integer> electricityCharge;
                if (energyUsageResult == null || (electricityCharge = energyUsageResult.getElectricityCharge()) == null) {
                    return;
                }
                EnergyUsageCalendarActivity energyUsageCalendarActivity = EnergyUsageCalendarActivity.this;
                EnergyUsageCalendarActivity.jh(energyUsageCalendarActivity).f26705f.setData(electricityCharge.get(2).intValue());
                EnergyUsageCalendarActivity.jh(energyUsageCalendarActivity).f26706g.setData(electricityCharge.get(1).intValue());
                EnergyUsageCalendarActivity.jh(energyUsageCalendarActivity).f26707i.setData(electricityCharge.get(0).intValue());
            }
        };
        liveDataL.observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyUsageCalendarActivity.ph(lVar3, obj);
            }
        });
    }
}
