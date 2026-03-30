package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.view.View;
import androidx.core.text.TextUtilsCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.ActivityEnergyUsageCalendarKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.plug.EnergyCalendarViewV2;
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

/* JADX INFO: compiled from: EnergyUsageCalendarKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/EnergyUsageCalendarKasaStyleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityEnergyUsageCalendarKasaStyleBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "subscribeToViewModel", "", "a", "Ljava/lang/String;", "mUnit", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "b", "Lpf0/f;", "lh", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "Ljava/util/TimeZone;", "c", "kh", "()Ljava/util/TimeZone;", "deviceTimeZone", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyUsageCalendarKasaStyleActivity extends IoTMVVMBaseActivity<ActivityEnergyUsageCalendarKasaStyleBinding> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f45250d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mUnit = "$";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyUsageCalendarKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            EnergyUsageCalendarKasaStyleActivity energyUsageCalendarKasaStyleActivity = this.this$0;
            EnergyUsageCalendarKasaStyleActivity energyUsageCalendarKasaStyleActivity2 = this.this$0;
            return (PlugEnergyMonitorViewModel) new ViewModelProvider(energyUsageCalendarKasaStyleActivity, new IoTViewModelFactory(energyUsageCalendarKasaStyleActivity2, energyUsageCalendarKasaStyleActivity2.getMDeviceIdMD5())).get(PlugEnergyMonitorViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f deviceTimeZone = kotlin.b.b(new yf0.a<TimeZone>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyUsageCalendarKasaStyleActivity$deviceTimeZone$2
        {
            super(0);
        }

        @Override // yf0.a
        public final TimeZone invoke() {
            return com.tplink.libbaseui.base.utils.z.d(this.this$0.lh().getDeviceRegion());
        }
    });

    public static final /* synthetic */ ActivityEnergyUsageCalendarKasaStyleBinding ih(EnergyUsageCalendarKasaStyleActivity energyUsageCalendarKasaStyleActivity) {
        return energyUsageCalendarKasaStyleActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TimeZone kh() {
        Object value = this.deviceTimeZone.getValue();
        kotlin.jvm.internal.j.g(value, "<get-deviceTimeZone>(...)");
        return (TimeZone) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(ActivityEnergyUsageCalendarKasaStyleBinding this_apply) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        if (this_apply.f26732s.getLineCount() > 1) {
            this_apply.f26732s.setVisibility(8);
            this_apply.f26729p.setVisibility(8);
            this_apply.f26728o.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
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
        this.f45250d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f45250d;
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
        return R.layout.activity_energy_usage_calendar_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.energy_calendar);
        String strA = yr.c.a(this);
        kotlin.jvm.internal.j.g(strA, "getLocationAndSetSymbol(this)");
        this.mUnit = strA;
        getMBinding().f26726i.setMCurrency(this.mUnit);
        getMBinding().f26725g.setMCurrency(this.mUnit);
        getMBinding().f26724f.setMCurrency(this.mUnit);
        String string = getString(R.string.power_unit);
        kotlin.jvm.internal.j.g(string, "getString(R.string.power_unit)");
        ActivityEnergyUsageCalendarKasaStyleBinding mBinding = getMBinding();
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            mBinding.f26727k.setVisibility(8);
            mBinding.f26719a.setVisibility(0);
            Formatter formatter = new Formatter().format(TimeModel.NUMBER_FORMAT, 1);
            Formatter formatter2 = new Formatter().format(TimeModel.NUMBER_FORMAT, 2);
            getMBinding().f26720b.setText((char) 8804 + formatter + string);
            getMBinding().f26722d.setText(formatter + '~' + formatter2 + string);
            getMBinding().f26723e.setText('>' + formatter2 + string);
            formatter.close();
            formatter2.close();
        }
        getMBinding().f26731r.setText("≤1" + string);
        getMBinding().f26733v.setText("1~2" + string);
        getMBinding().f26734w.setText(">2" + string);
        EnergyPowerDataResult value = lh().E("month_energy").getValue();
        Long lValueOf = value != null ? Long.valueOf(value.getStartTimestamp()) : null;
        Calendar calendar = Calendar.getInstance(kh());
        if (lValueOf == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.set(11, 0);
            calendar.set(5, 1);
            calendar.add(2, -2);
            getMBinding().f26726i.setData(calendar.get(1), calendar.get(2), kotlin.collections.r.i(), kh(), 0);
            calendar.add(2, 1);
            getMBinding().f26725g.setData(calendar.get(1), calendar.get(2), kotlin.collections.r.i(), kh(), 0);
            calendar.add(2, 1);
            getMBinding().f26724f.setData(calendar.get(1), calendar.get(2), kotlin.collections.r.i(), kh(), 0);
        }
        final ActivityEnergyUsageCalendarKasaStyleBinding mBinding2 = getMBinding();
        mBinding2.f26732s.post(new Runnable() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.t1
            @Override // java.lang.Runnable
            public final void run() {
                EnergyUsageCalendarKasaStyleActivity.mh(mBinding2);
            }
        });
    }

    public final PlugEnergyMonitorViewModel lh() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<EnergyPowerDataResult> mutableLiveDataE = lh().E("month_energy");
        final yf0.l<EnergyPowerDataResult, pf0.j> lVar = new yf0.l<EnergyPowerDataResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyUsageCalendarKasaStyleActivity.subscribeToViewModel.1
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
                sb2.append(EnergyUsageCalendarKasaStyleActivity.this.kh());
                sb2.append(" startTimestamp: ");
                sb2.append(energyPowerDataResult.getStartTimestamp());
                sb2.append(" endTimestamp: ");
                sb2.append(energyPowerDataResult.getEndTimestamp());
                sb2.append(" currentTimestamp: ");
                long j11 = 1000;
                sb2.append(System.currentTimeMillis() / j11);
                qb0.a.d("updateEnergyCalendar", sb2.toString());
                Calendar calendar = Calendar.getInstance(EnergyUsageCalendarKasaStyleActivity.this.kh());
                calendar.setTimeInMillis(energyPowerDataResult.getStartTimestamp() * j11);
                int actualMaximum = calendar.getActualMaximum(5);
                EnergyCalendarViewV2 energyCalendarViewV2 = EnergyUsageCalendarKasaStyleActivity.ih(EnergyUsageCalendarKasaStyleActivity.this).f26726i;
                int i11 = calendar.get(1);
                int i12 = calendar.get(2);
                int iIntValue = 0;
                List<Integer> listSubList = energyPowerDataResult.getData().subList(0, actualMaximum);
                TimeZone timeZoneKh = EnergyUsageCalendarKasaStyleActivity.this.kh();
                EnergyUsageResult value = EnergyUsageCalendarKasaStyleActivity.this.lh().L().getValue();
                energyCalendarViewV2.setData(i11, i12, listSubList, timeZoneKh, (value == null || (electricityCharge3 = value.getElectricityCharge()) == null) ? 0 : electricityCharge3.get(0).intValue());
                qb0.a.d("updateEnergyCalendar", "prevDays: 0, dayOfCurMonth: " + actualMaximum);
                calendar.add(2, 1);
                int i13 = actualMaximum + 0;
                int actualMaximum2 = calendar.getActualMaximum(5);
                EnergyCalendarViewV2 energyCalendarViewV22 = EnergyUsageCalendarKasaStyleActivity.ih(EnergyUsageCalendarKasaStyleActivity.this).f26725g;
                int i14 = calendar.get(1);
                int i15 = calendar.get(2);
                int i16 = actualMaximum2 + i13;
                List<Integer> listSubList2 = energyPowerDataResult.getData().subList(i13, i16);
                TimeZone timeZoneKh2 = EnergyUsageCalendarKasaStyleActivity.this.kh();
                EnergyUsageResult value2 = EnergyUsageCalendarKasaStyleActivity.this.lh().L().getValue();
                energyCalendarViewV22.setData(i14, i15, listSubList2, timeZoneKh2, (value2 == null || (electricityCharge2 = value2.getElectricityCharge()) == null) ? 0 : electricityCharge2.get(1).intValue());
                qb0.a.d("updateEnergyCalendar", "prevDays: " + i13 + ", prevDays + dayOfCurMonth: " + i16);
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i17 = calendar.get(5);
                EnergyCalendarViewV2 energyCalendarViewV23 = EnergyUsageCalendarKasaStyleActivity.ih(EnergyUsageCalendarKasaStyleActivity.this).f26724f;
                int i18 = calendar.get(1);
                int i19 = calendar.get(2);
                int i21 = i17 + i16;
                List<Integer> listSubList3 = energyPowerDataResult.getData().subList(i16, i21);
                TimeZone timeZoneKh3 = EnergyUsageCalendarKasaStyleActivity.this.kh();
                EnergyUsageResult value3 = EnergyUsageCalendarKasaStyleActivity.this.lh().L().getValue();
                if (value3 != null && (electricityCharge = value3.getElectricityCharge()) != null) {
                    iIntValue = electricityCharge.get(2).intValue();
                }
                energyCalendarViewV23.setData(i18, i19, listSubList3, timeZoneKh3, iIntValue);
                qb0.a.d("updateEnergyCalendar", "prevDays: " + i16 + ", prevDays + today: " + i21);
            }
        };
        mutableLiveDataE.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.r1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyUsageCalendarKasaStyleActivity.nh(lVar, obj);
            }
        });
        LiveData<EnergyUsageResult> liveDataL = lh().L();
        final yf0.l<EnergyUsageResult, pf0.j> lVar2 = new yf0.l<EnergyUsageResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyUsageCalendarKasaStyleActivity.subscribeToViewModel.2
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
                EnergyUsageCalendarKasaStyleActivity energyUsageCalendarKasaStyleActivity = EnergyUsageCalendarKasaStyleActivity.this;
                EnergyUsageCalendarKasaStyleActivity.ih(energyUsageCalendarKasaStyleActivity).f26724f.setData(electricityCharge.get(2).intValue());
                EnergyUsageCalendarKasaStyleActivity.ih(energyUsageCalendarKasaStyleActivity).f26725g.setData(electricityCharge.get(1).intValue());
                EnergyUsageCalendarKasaStyleActivity.ih(energyUsageCalendarKasaStyleActivity).f26726i.setData(electricityCharge.get(0).intValue());
            }
        };
        liveDataL.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.s1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyUsageCalendarKasaStyleActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
    }
}
