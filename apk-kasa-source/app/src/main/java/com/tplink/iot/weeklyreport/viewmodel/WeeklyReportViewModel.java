package com.tplink.iot.weeklyreport.viewmodel;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.privacypolicy.repository.TapoCarePrivacyPolicyRepository;
import com.tplink.iot.tapocarenotification.TapoCareNotificationRepository;
import com.tplink.iot.weeklyreport.WeeklyReportRepository;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpnetwork.enumerate.PrivacyType;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: WeeklyReportViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 D2\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\bJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R0\u0010(\u001a\u0010\u0012\f\u0012\n #*\u0004\u0018\u00010\b0\b0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010'R0\u0010,\u001a\u0010\u0012\f\u0012\n #*\u0004\u0018\u00010\b0\b0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010'R(\u00101\u001a\b\u0012\u0004\u0012\u00020-0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u0010!\"\u0004\b0\u0010'R0\u00105\u001a\u0010\u0012\f\u0012\n #*\u0004\u0018\u00010\b0\b0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001f\u001a\u0004\b3\u0010!\"\u0004\b4\u0010'R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\b0\u00108F¢\u0006\u0006\u001a\u0004\b>\u0010!¨\u0006E"}, d2 = {"Lcom/tplink/iot/weeklyreport/viewmodel/WeeklyReportViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "", "M", "Lpf0/j;", "H", ExifInterface.LATITUDE_SOUTH, "", "R", "Y", "O", "P", "Q", PreviewAudio.AUDIO_ENABLE, "X", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/iot/weeklyreport/WeeklyReportRepository;", "a", "Lcom/tplink/iot/weeklyreport/WeeklyReportRepository;", "mWeeklyReportRepository", "Lcom/tplink/iot/privacypolicy/repository/TapoCarePrivacyPolicyRepository;", "b", "Lcom/tplink/iot/privacypolicy/repository/TapoCarePrivacyPolicyRepository;", "mPrivacyPolicyRepository", "Lcom/tplink/iot/tapocarenotification/TapoCareNotificationRepository;", "c", "Lcom/tplink/iot/tapocarenotification/TapoCareNotificationRepository;", "mTapoCareNotificationRepository", "d", "Landroidx/lifecycle/MutableLiveData;", "G", "()Landroidx/lifecycle/MutableLiveData;", "showWeeklyReportSwitchLiveData", "kotlin.jvm.PlatformType", "e", "D", "setLoadingLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "loadingLiveData", "f", "C", "setLoadingFailLiveData", "loadingFailLiveData", "", "g", "B", "setLoadMoreHistory", "loadMoreHistory", "i", "F", "setRefreshHistory", "refreshHistory", "Landroidx/databinding/ObservableBoolean;", "k", "Landroidx/databinding/ObservableBoolean;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroidx/databinding/ObservableBoolean;", "setHasWeeklyHistoryReport", "(Landroidx/databinding/ObservableBoolean;)V", "hasWeeklyHistoryReport", "N", "weeklyReportNotificationLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WeeklyReportViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final WeeklyReportRepository mWeeklyReportRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TapoCarePrivacyPolicyRepository mPrivacyPolicyRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TapoCareNotificationRepository mTapoCareNotificationRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> showWeeklyReportSwitchLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> loadingLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> loadingFailLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Integer> loadMoreHistory;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> refreshHistory;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean hasWeeklyHistoryReport;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeeklyReportViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.showWeeklyReportSwitchLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.loadingLiveData = new MutableLiveData<>(bool);
        this.loadingFailLiveData = new MutableLiveData<>(bool);
        this.loadMoreHistory = new MutableLiveData<>();
        this.refreshHistory = new MutableLiveData<>(bool);
        this.hasWeeklyHistoryReport = new ObservableBoolean(false);
        zp.a aVarG = u10.a.g();
        s7.a aVarA = s7.b.a(aVarG, WeeklyReportRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "create(\n                …ory::class.java\n        )");
        this.mWeeklyReportRepository = (WeeklyReportRepository) aVarA;
        s7.a aVarA2 = s7.b.a(aVarG, TapoCarePrivacyPolicyRepository.class);
        kotlin.jvm.internal.j.g(aVarA2, "create(\n                …ory::class.java\n        )");
        this.mPrivacyPolicyRepository = (TapoCarePrivacyPolicyRepository) aVarA2;
        s7.a aVarA3 = s7.b.a(aVarG, TapoCareNotificationRepository.class);
        kotlin.jvm.internal.j.g(aVarA3, "create(\n                …ory::class.java\n        )");
        this.mTapoCareNotificationRepository = (TapoCareNotificationRepository) aVarA3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(WeeklyReportViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.loadingLiveData.setValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(WeeklyReportViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.loadingLiveData.setValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(String str) {
        w10.c.i1(str);
        qb0.a.f("tylertest", "updateWeeklyReportTimezone success: \n New timezone = " + str + '.');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final ObservableBoolean getHasWeeklyHistoryReport() {
        return this.hasWeeklyHistoryReport;
    }

    public final MutableLiveData<Integer> B() {
        return this.loadMoreHistory;
    }

    public final MutableLiveData<Boolean> C() {
        return this.loadingFailLiveData;
    }

    public final MutableLiveData<Boolean> D() {
        return this.loadingLiveData;
    }

    public final MutableLiveData<Boolean> E() {
        return this.mTapoCareNotificationRepository.n();
    }

    public final MutableLiveData<Boolean> F() {
        return this.refreshHistory;
    }

    public final MutableLiveData<Boolean> G() {
        return this.showWeeklyReportSwitchLiveData;
    }

    public final void H() {
        q<Boolean> qVarM = this.mWeeklyReportRepository.m();
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel$getWeeklyReportDates$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.D().setValue(Boolean.TRUE);
            }
        };
        q<Boolean> qVarH = qVarM.H(new df0.g() { // from class: com.tplink.iot.weeklyreport.viewmodel.a
            @Override // df0.g
            public final void accept(Object obj) {
                WeeklyReportViewModel.I(lVar, obj);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel$getWeeklyReportDates$2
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
                this.this$0.C().postValue(Boolean.TRUE);
            }
        };
        q<Boolean> qVarE = qVarH.E(new df0.g() { // from class: com.tplink.iot.weeklyreport.viewmodel.b
            @Override // df0.g
            public final void accept(Object obj) {
                WeeklyReportViewModel.J(lVar2, obj);
            }
        });
        final l<Boolean, pf0.j> lVar3 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel$getWeeklyReportDates$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue() || this.this$0.mWeeklyReportRepository.p().size() == 0) {
                    return;
                }
                this.this$0.B().postValue(Integer.valueOf(this.this$0.mWeeklyReportRepository.getNextPage() - 1));
                this.this$0.getHasWeeklyHistoryReport().set(true);
            }
        };
        qVarE.G(new df0.g() { // from class: com.tplink.iot.weeklyreport.viewmodel.c
            @Override // df0.g
            public final void accept(Object obj) {
                WeeklyReportViewModel.K(lVar3, obj);
            }
        }).o0(bf0.a.a()).A(new df0.a() { // from class: com.tplink.iot.weeklyreport.viewmodel.d
            @Override // df0.a
            public final void run() {
                WeeklyReportViewModel.L(this.f62431a);
            }
        }).L0();
    }

    public final List<String> M() {
        return this.mWeeklyReportRepository.p();
    }

    public final MutableLiveData<Boolean> N() {
        return this.mTapoCareNotificationRepository.q(TapoCareNotificationRepository.NotificationType.WEEKLY_REPORT);
    }

    public final boolean Q() {
        Integer numP = this.mPrivacyPolicyRepository.p(PrivacyType.WEEKLY_REPORT);
        return numP != null && numP.intValue() == 1;
    }

    public final boolean R() {
        return this.mWeeklyReportRepository.q();
    }

    public final void S() {
        q<Boolean> qVarR = this.mWeeklyReportRepository.r();
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel$refreshWeeklyReportDatas$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.D().setValue(Boolean.TRUE);
            }
        };
        q<Boolean> qVarH = qVarR.H(new df0.g() { // from class: com.tplink.iot.weeklyreport.viewmodel.g
            @Override // df0.g
            public final void accept(Object obj) {
                WeeklyReportViewModel.T(lVar, obj);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel$refreshWeeklyReportDatas$2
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
                this.this$0.C().postValue(Boolean.TRUE);
            }
        };
        q<Boolean> qVarE = qVarH.E(new df0.g() { // from class: com.tplink.iot.weeklyreport.viewmodel.h
            @Override // df0.g
            public final void accept(Object obj) {
                WeeklyReportViewModel.U(lVar2, obj);
            }
        });
        final l<Boolean, pf0.j> lVar3 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel$refreshWeeklyReportDatas$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue() || this.this$0.mWeeklyReportRepository.p().size() == 0) {
                    return;
                }
                this.this$0.F().postValue(Boolean.TRUE);
                this.this$0.getHasWeeklyHistoryReport().set(true);
            }
        };
        qVarE.G(new df0.g() { // from class: com.tplink.iot.weeklyreport.viewmodel.i
            @Override // df0.g
            public final void accept(Object obj) {
                WeeklyReportViewModel.V(lVar3, obj);
            }
        }).o0(bf0.a.a()).A(new df0.a() { // from class: com.tplink.iot.weeklyreport.viewmodel.j
            @Override // df0.a
            public final void run() {
                WeeklyReportViewModel.W(this.f62437a);
            }
        }).L0();
    }

    public final void X(boolean z11) {
        this.mTapoCareNotificationRepository.r(TapoCareNotificationRepository.NotificationType.WEEKLY_REPORT, z11);
    }

    public final void Y() {
        WeeklyReportRepository weeklyReportRepository = this.mWeeklyReportRepository;
        final String id2 = TimeZone.getDefault().getID();
        if (!kotlin.jvm.internal.j.c(id2, w10.c.P())) {
            ze0.a aVarL = weeklyReportRepository.v(id2).l(new df0.a() { // from class: com.tplink.iot.weeklyreport.viewmodel.e
                @Override // df0.a
                public final void run() {
                    WeeklyReportViewModel.Z(id2);
                }
            });
            final WeeklyReportViewModel$updateWeeklyReportTimezone$1$2 weeklyReportViewModel$updateWeeklyReportTimezone$1$2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel$updateWeeklyReportTimezone$1$2
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    qb0.a.f("tylertest", "updateWeeklyReportTimezone failed: " + th2.getMessage());
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.weeklyreport.viewmodel.f
                @Override // df0.g
                public final void accept(Object obj) {
                    WeeklyReportViewModel.a0(weeklyReportViewModel$updateWeeklyReportTimezone$1$2, obj);
                }
            }).C();
        } else {
            qb0.a.f("tylertest", "updateWeeklyReportTimezone: \n Current timezone = " + id2 + " is same with SP record.");
        }
    }

    public final void O() {
    }

    public final void P() {
    }
}
