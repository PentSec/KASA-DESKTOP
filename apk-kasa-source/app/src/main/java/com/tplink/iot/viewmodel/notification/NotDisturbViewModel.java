package com.tplink.iot.viewmodel.notification;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.push.SilentModeRule;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.TCMessagePushRepository;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import uo.r;
import yf0.l;

/* JADX INFO: compiled from: NotDisturbViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 W2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VJ\u0018\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002H\u0002J\u0006\u0010\n\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0003J2\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0010\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001a\u001a\u00020\u0003J\u0006\u0010\u001c\u001a\u00020\u0003J\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0006J\u000e\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0006J\u0006\u0010!\u001a\u00020\bR\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00100\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,R\u0017\u00103\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b2\u0010&R\u0017\u00106\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010,R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR#\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00020C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020I0C8\u0006¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010GR#\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00020M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q¨\u0006X"}, d2 = {"Lcom/tplink/iot/viewmodel/notification/NotDisturbViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "", "weekDayArr", "M", "", "deviceIdList", "Lpf0/j;", "O", "P", "K", "time", "F", "Landroid/content/Context;", "context", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevices", "", "Lcom/tplink/iot/cloud/bean/family/common/FamilyInfo;", "mFamilyInfoList", "Lcom/tplink/iot/model/notification/a;", "N", "familyId", "", "H", "weekDays", "L", ExifInterface.LONGITUDE_EAST, "deviceId", "I", "J", "u", "v", "Landroidx/databinding/ObservableBoolean;", "a", "Landroidx/databinding/ObservableBoolean;", "B", "()Landroidx/databinding/ObservableBoolean;", "ruleEnable", "Landroidx/databinding/ObservableInt;", "b", "Landroidx/databinding/ObservableInt;", "D", "()Landroidx/databinding/ObservableInt;", "startTimeInt", "c", "y", "endTimeInt", "d", "C", "showNextDay", "e", "G", "weekDaysInt", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "f", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "g", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "mFamilyManagerRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/TCMessagePushRepository;", "i", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/TCMessagePushRepository;", "mMessagePushRepository", "Landroidx/lifecycle/MediatorLiveData;", "k", "Landroidx/lifecycle/MediatorLiveData;", "w", "()Landroidx/lifecycle/MediatorLiveData;", "cloudIoTDevicesLiveData", "Lcom/tplink/cloud/bean/push/SilentModeRule;", "o", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mSileModeRuleLiveData", "Landroidx/lifecycle/MutableLiveData;", "p", "Landroidx/lifecycle/MutableLiveData;", "z", "()Landroidx/lifecycle/MutableLiveData;", "familyInfoListLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "q", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotDisturbViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final HashSet<String> f61727r = new HashSet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean ruleEnable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt startTimeInt;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt endTimeInt;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean showNextDay;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt weekDaysInt;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager mTPIoTClientManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final FamilyManagerRepository mFamilyManagerRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final TCMessagePushRepository mMessagePushRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<BaseALIoTDevice>> cloudIoTDevicesLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<SilentModeRule> mSileModeRuleLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<FamilyInfo>> familyInfoListLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotDisturbViewModel(Application application) {
        super(application);
        j.h(application, "application");
        this.ruleEnable = new ObservableBoolean(false);
        this.startTimeInt = new ObservableInt(0);
        this.endTimeInt = new ObservableInt(420);
        this.showNextDay = new ObservableBoolean(false);
        this.weekDaysInt = new ObservableInt(BR.liveTagVisible);
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.cloudIoTDevicesLiveData = mediatorLiveData;
        MediatorLiveData<SilentModeRule> mediatorLiveData2 = new MediatorLiveData<>();
        this.mSileModeRuleLiveData = mediatorLiveData2;
        zp.a aVarG = u10.a.g();
        s7.a aVarA = s7.b.a(aVarG, TPIoTClientManager.class);
        j.g(aVarA, "create(\n            acco…ger::class.java\n        )");
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) aVarA;
        this.mTPIoTClientManager = tPIoTClientManager;
        s7.a aVarA2 = s7.b.a(aVarG, FamilyManagerRepository.class);
        j.g(aVarA2, "create(accountContext,\n …erRepository::class.java)");
        FamilyManagerRepository familyManagerRepository = (FamilyManagerRepository) aVarA2;
        this.mFamilyManagerRepository = familyManagerRepository;
        s7.a aVarA3 = s7.b.a(aVarG, TCMessagePushRepository.class);
        j.g(aVarA3, "create(\n            acco…ory::class.java\n        )");
        TCMessagePushRepository tCMessagePushRepository = (TCMessagePushRepository) aVarA3;
        this.mMessagePushRepository = tCMessagePushRepository;
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = tPIoTClientManager.Q0();
        final l<List<BaseALIoTDevice>, pf0.j> lVar = new l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.viewmodel.notification.NotDisturbViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (BaseALIoTDevice baseALIoTDevice : list) {
                        if (baseALIoTDevice != null && (baseALIoTDevice.getCloudIoTDevice() != null || baseALIoTDevice.getThingDevice() != null)) {
                            arrayList.add(baseALIoTDevice);
                        }
                    }
                }
                NotDisturbViewModel.this.w().postValue(arrayList);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataQ0, new Observer() { // from class: com.tplink.iot.viewmodel.notification.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotDisturbViewModel.q(lVar, obj);
            }
        });
        MutableLiveData<SilentModeRule> mutableLiveDataB = tCMessagePushRepository.B();
        final l<SilentModeRule, pf0.j> lVar2 = new l<SilentModeRule, pf0.j>() { // from class: com.tplink.iot.viewmodel.notification.NotDisturbViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SilentModeRule silentModeRule) {
                invoke2(silentModeRule);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SilentModeRule silentModeRule) {
                Integer status;
                qb0.a.d("msgDotDisturb", "NotDisturbViewModel=" + silentModeRule.getStatus());
                NotDisturbViewModel.this.getRuleEnable().set((silentModeRule.getStatus() == null || (status = silentModeRule.getStatus()) == null || status.intValue() != 0) ? false : true);
                NotDisturbViewModel.this.getStartTimeInt().set(silentModeRule.getStartMin());
                NotDisturbViewModel.this.getEndTimeInt().set(silentModeRule.getEndMin());
                NotDisturbViewModel.this.P();
                NotDisturbViewModel.this.getWeekDaysInt().set(NotDisturbViewModel.this.M(silentModeRule.getDayOfWeek()));
                NotDisturbViewModel.this.O(silentModeRule.getExcludeDevices());
                NotDisturbViewModel.this.A().postValue(silentModeRule);
            }
        };
        mediatorLiveData2.addSource(mutableLiveDataB, new Observer() { // from class: com.tplink.iot.viewmodel.notification.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotDisturbViewModel.r(lVar2, obj);
            }
        });
        MutableLiveData<List<FamilyInfo>> mutableLiveDataK0 = familyManagerRepository.k0();
        j.g(mutableLiveDataK0, "mFamilyManagerRepository.familyInfoListLiveData");
        this.familyInfoListLiveData = mutableLiveDataK0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int M(List<Integer> weekDayArr) {
        List<Integer> list = weekDayArr;
        if (list == null || list.isEmpty()) {
            return BR.liveTagVisible;
        }
        Iterator<Integer> it = weekDayArr.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (1 <= iIntValue && iIntValue < 7) {
                i11 += 1 << iIntValue;
            } else if (iIntValue == 7) {
                i11++;
            }
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(List<String> list) {
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            f61727r.clear();
            return;
        }
        List<BaseALIoTDevice> value = this.cloudIoTDevicesLiveData.getValue();
        if (value == null || value.isEmpty()) {
            f61727r.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                f61727r.add(it.next());
            }
            return;
        }
        f61727r.clear();
        List<BaseALIoTDevice> value2 = this.cloudIoTDevicesLiveData.getValue();
        if (value2 != null) {
            for (BaseALIoTDevice baseALIoTDevice : value2) {
                if (list.contains(baseALIoTDevice.getDeviceId())) {
                    f61727r.add(baseALIoTDevice.getDeviceId());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MediatorLiveData<SilentModeRule> A() {
        return this.mSileModeRuleLiveData;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final ObservableBoolean getRuleEnable() {
        return this.ruleEnable;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final ObservableBoolean getShowNextDay() {
        return this.showNextDay;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final ObservableInt getStartTimeInt() {
        return this.startTimeInt;
    }

    public final int E() {
        return f61727r.size();
    }

    public final String F(int time) {
        String strA = y.a(AppContext.f64084c, time);
        j.g(strA, "get12And24hourTimeStr(AppContext.instance, time)");
        return strA;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final ObservableInt getWeekDaysInt() {
        return this.weekDaysInt;
    }

    public final boolean H(String familyId) {
        return this.mFamilyManagerRepository.r0(familyId);
    }

    public final boolean I(String deviceId) {
        j.h(deviceId, "deviceId");
        return f61727r.contains(deviceId);
    }

    public final boolean J(String deviceId) {
        j.h(deviceId, "deviceId");
        return f61727r.remove(deviceId);
    }

    public final void K() {
        TimeZone timeZone = TimeZone.getDefault();
        TCAccountBean tCAccountBeanE = u10.a.g().e();
        SilentModeRule silentModeRule = new SilentModeRule(tCAccountBeanE != null ? tCAccountBeanE.getToken() : null, timeZone.getID(), Integer.valueOf(this.ruleEnable.get() ? 0 : -1), 1, L(this.weekDaysInt.get()), this.startTimeInt.get(), this.endTimeInt.get(), CollectionsKt___CollectionsKt.o0(f61727r));
        r.j(silentModeRule);
        this.mMessagePushRepository.U(silentModeRule).L0();
    }

    public final List<Integer> L(int weekDays) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 1; i11 < 7; i11++) {
            if (((1 << i11) & weekDays) > 0) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        if ((weekDays & 1) > 0) {
            arrayList.add(7);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.tplink.iot.model.notification.DeviceFamilyBean> N(android.content.Context r12, java.util.List<? extends com.tplink.libbasenetwork.base.BaseALIoTDevice> r13, java.util.List<com.tplink.iot.cloud.bean.family.common.FamilyInfo> r14) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.notification.NotDisturbViewModel.N(android.content.Context, java.util.List, java.util.List):java.util.List");
    }

    public final void P() {
        this.showNextDay.set(this.startTimeInt.get() >= this.endTimeInt.get());
    }

    public final void u(String deviceId) {
        j.h(deviceId, "deviceId");
        f61727r.add(deviceId);
    }

    public final void v() {
        f61727r.clear();
    }

    public final MediatorLiveData<List<BaseALIoTDevice>> w() {
        return this.cloudIoTDevicesLiveData;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final ObservableInt getEndTimeInt() {
        return this.endTimeInt;
    }

    public final MutableLiveData<List<FamilyInfo>> z() {
        return this.familyInfoListLiveData;
    }
}
