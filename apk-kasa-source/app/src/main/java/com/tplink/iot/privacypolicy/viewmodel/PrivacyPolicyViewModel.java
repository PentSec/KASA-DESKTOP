package com.tplink.iot.privacypolicy.viewmodel;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.privacypolicy.repository.TapoCarePrivacyPolicyRepository;
import com.tplink.iot.weeklyreport.WeeklyReportRepository;
import com.tplink.libtpnetwork.enumerate.PrivacyType;
import df0.g;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: PrivacyPolicyViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0006J\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\tJ\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\tJ\u0014\u0010\r\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\tR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\u001c\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\"\u0010 \u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001b¨\u0006&"}, d2 = {"Lcom/tplink/iot/privacypolicy/viewmodel/PrivacyPolicyViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtpnetwork/enumerate/PrivacyType;", "privacyType", "", "agree", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "F", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "y", "w", "z", "Lcom/tplink/iot/privacypolicy/repository/TapoCarePrivacyPolicyRepository;", "a", "Lcom/tplink/iot/privacypolicy/repository/TapoCarePrivacyPolicyRepository;", "mPrivacyPolicyRepository", "Lcom/tplink/iot/weeklyreport/WeeklyReportRepository;", "b", "Lcom/tplink/iot/weeklyreport/WeeklyReportRepository;", "mWeeklyReportRepository", "", "c", "I", "mCurrentPrivacyCode", "d", "Landroidx/lifecycle/MutableLiveData;", "mLoadingLiveData", "e", "mErrorLiveData", "f", "mUpdateStatusDoneLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PrivacyPolicyViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TapoCarePrivacyPolicyRepository mPrivacyPolicyRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private WeeklyReportRepository mWeeklyReportRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mCurrentPrivacyCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mLoadingLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mErrorLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mUpdateStatusDoneLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyPolicyViewModel(Application application) {
        super(application);
        j.h(application, "application");
        this.mCurrentPrivacyCode = -1;
        Boolean bool = Boolean.FALSE;
        this.mLoadingLiveData = new MutableLiveData<>(bool);
        this.mErrorLiveData = new MutableLiveData<>(bool);
        this.mUpdateStatusDoneLiveData = new MutableLiveData<>(bool);
        zp.a aVarG = u10.a.g();
        this.mPrivacyPolicyRepository = (TapoCarePrivacyPolicyRepository) s7.b.a(aVarG, TapoCarePrivacyPolicyRepository.class);
        this.mWeeklyReportRepository = (WeeklyReportRepository) s7.b.a(aVarG, WeeklyReportRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(PrivacyPolicyViewModel this$0) {
        j.h(this$0, "this$0");
        this$0.mLoadingLiveData.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(PrivacyPolicyViewModel this$0) {
        j.h(this$0, "this$0");
        this$0.mUpdateStatusDoneLiveData.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(String str) {
        w10.c.i1(str);
        qb0.a.f("PrivacyPolicyViewModel", "updateWeeklyReportTimezone success: \n New timezone = " + str + '.');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void A(PrivacyType privacyType, boolean z11) {
        j.h(privacyType, "privacyType");
        TapoCarePrivacyPolicyRepository tapoCarePrivacyPolicyRepository = this.mPrivacyPolicyRepository;
        if (tapoCarePrivacyPolicyRepository != null) {
            ze0.a aVarR = tapoCarePrivacyPolicyRepository.r(privacyType, z11);
            final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.privacypolicy.viewmodel.PrivacyPolicyViewModel$updateAgreementStatus$1$1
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
                    this.this$0.mLoadingLiveData.postValue(Boolean.TRUE);
                }
            };
            ze0.a aVarL = aVarR.o(new g() { // from class: com.tplink.iot.privacypolicy.viewmodel.a
                @Override // df0.g
                public final void accept(Object obj) {
                    PrivacyPolicyViewModel.B(lVar, obj);
                }
            }).k(new df0.a() { // from class: com.tplink.iot.privacypolicy.viewmodel.b
                @Override // df0.a
                public final void run() {
                    PrivacyPolicyViewModel.C(this.f46847a);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.privacypolicy.viewmodel.c
                @Override // df0.a
                public final void run() {
                    PrivacyPolicyViewModel.D(this.f46848a);
                }
            });
            final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.privacypolicy.viewmodel.PrivacyPolicyViewModel$updateAgreementStatus$1$4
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
                    this.this$0.mErrorLiveData.postValue(Boolean.TRUE);
                    qb0.a.f("PrivacyPolicyViewModel", "updateAgreementStatus failed: " + th2.getMessage());
                }
            };
            aVarL.m(new g() { // from class: com.tplink.iot.privacypolicy.viewmodel.d
                @Override // df0.g
                public final void accept(Object obj) {
                    PrivacyPolicyViewModel.E(lVar2, obj);
                }
            }).C();
        }
    }

    public final void F() {
        WeeklyReportRepository weeklyReportRepository = this.mWeeklyReportRepository;
        if (weeklyReportRepository != null) {
            final String id2 = TimeZone.getDefault().getID();
            if (!j.c(id2, w10.c.P())) {
                ze0.a aVarY = weeklyReportRepository.v(id2).l(new df0.a() { // from class: com.tplink.iot.privacypolicy.viewmodel.e
                    @Override // df0.a
                    public final void run() {
                        PrivacyPolicyViewModel.G(id2);
                    }
                }).y(3L);
                final PrivacyPolicyViewModel$updateWeeklyReportTimezone$1$2 privacyPolicyViewModel$updateWeeklyReportTimezone$1$2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.privacypolicy.viewmodel.PrivacyPolicyViewModel$updateWeeklyReportTimezone$1$2
                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                        invoke2(th2);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable th2) {
                        qb0.a.f("PrivacyPolicyViewModel", "updateWeeklyReportTimezone failed: " + th2.getMessage());
                    }
                };
                aVarY.m(new g() { // from class: com.tplink.iot.privacypolicy.viewmodel.f
                    @Override // df0.g
                    public final void accept(Object obj) {
                        PrivacyPolicyViewModel.H(privacyPolicyViewModel$updateWeeklyReportTimezone$1$2, obj);
                    }
                }).C();
            } else {
                qb0.a.f("PrivacyPolicyViewModel", "updateWeeklyReportTimezone: \n Current timezone = " + id2 + " is same with SP record.");
            }
        }
    }

    public final MutableLiveData<Boolean> w() {
        return this.mErrorLiveData;
    }

    public final MutableLiveData<Boolean> y() {
        return this.mLoadingLiveData;
    }

    public final MutableLiveData<Boolean> z() {
        return this.mUpdateStatusDoneLiveData;
    }
}
