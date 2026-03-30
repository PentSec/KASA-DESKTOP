package com.tplink.iot.aclauth.viewmodel;

import android.app.Application;
import android.text.format.DateUtils;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelKt;
import bg0.d;
import com.tplink.iot.aclauth.model.AclAuthEntry;
import com.tplink.iot.aclauth.utils.AclAuthUtilsKt;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthStatusResult;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.repository.AclAuthRepository;
import fg0.j;
import g20.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.l;
import w10.c;

/* JADX INFO: compiled from: AclAuthViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\u0006J\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0006R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010'\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R$\u0010-\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R'\u00103\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010)0.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001f\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020.8\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u00102R*\u00109\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u000107\u0018\u00010)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010,R-\u0010<\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u000107\u0018\u00010)0.8\u0006¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u00102R*\u0010>\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u000107\u0018\u00010)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010,R-\u0010A\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u000107\u0018\u00010)0.8\u0006¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b@\u00102R%\u0010E\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010B0.8\u0006¢\u0006\f\n\u0004\bC\u00100\u001a\u0004\bD\u00102R#\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040B0.8\u0006¢\u0006\f\n\u0004\bF\u00100\u001a\u0004\bG\u00102R\u001c\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010,R\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0.8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\bK\u00102R\u001f\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040.8\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\bM\u00102\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006S"}, d2 = {"Lcom/tplink/iot/aclauth/viewmodel/AclAuthViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/iot/cloud/bean/aclauth/result/AclAuthStatusResult;", "status", "", "z", "Lpf0/j;", "w", "D", "y", "v", "Lcom/tplink/iot/cloud/bean/common/PageListResult;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "K", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "I", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/AclAuthRepository;", "a", "Lbg0/d;", "G", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/AclAuthRepository;", "mAclAuthRepository", "Lcom/tplink/iot/aclauth/model/AclAuthEntry;", "value", "b", "Lcom/tplink/iot/aclauth/model/AclAuthEntry;", "getAclAuthEntry", "()Lcom/tplink/iot/aclauth/model/AclAuthEntry;", "O", "(Lcom/tplink/iot/aclauth/model/AclAuthEntry;)V", "aclAuthEntry", "Landroidx/databinding/ObservableBoolean;", "c", "Landroidx/databinding/ObservableBoolean;", "M", "()Landroidx/databinding/ObservableBoolean;", "isFirstTimeAclAuth", "d", "N", "isPrivacyPolicyBoxChecked", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "e", "Landroidx/lifecycle/MutableLiveData;", "mShouldShowAclAuthFirstTimePageLiveData", "Landroidx/lifecycle/LiveData;", "f", "Landroidx/lifecycle/LiveData;", "L", "()Landroidx/lifecycle/LiveData;", "shouldShowAclAuthFirstTimePageLiveData", "g", ExifInterface.LONGITUDE_EAST, "aclAuthStatusLiveData", "Lg20/b;", "i", "mAclAuthResultLiveData", "k", "C", "aclAuthResultLiveData", "o", "mCancelAclAuthResultLiveData", "p", "F", "cancelAclAuthResultLiveData", "", "q", "J", "otherBrandThingListLiveData", "r", "H", "otherAppThingListLiveData", "s", "mAclAuthLoadingLiveData", "B", "aclAuthLoadingLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "aclAuthDateTextLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AclAuthViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f23644x = {m.h(new PropertyReference1Impl(AclAuthViewModel.class, "mAclAuthRepository", "getMAclAuthRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/AclAuthRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d mAclAuthRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AclAuthEntry aclAuthEntry;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isFirstTimeAclAuth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isPrivacyPolicyBoxChecked;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mShouldShowAclAuthFirstTimePageLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Boolean>> shouldShowAclAuthFirstTimePageLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AclAuthStatusResult> aclAuthStatusLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<b<Boolean>>> mAclAuthResultLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<b<Boolean>>> aclAuthResultLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<b<Boolean>>> mCancelAclAuthResultLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<b<Boolean>>> cancelAclAuthResultLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<ThingInfo>> otherBrandThingListLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<String>> otherAppThingListLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mAclAuthLoadingLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> aclAuthLoadingLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> aclAuthDateTextLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/aclauth/viewmodel/AclAuthViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<Object, AclAuthRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final AclAuthRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.IoTNetwork.repository.AclAuthRepository, java.lang.Object, s7.a] */
        public a(n7.b bVar) {
            ?? A = s7.b.a(bVar, AclAuthRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AclAuthRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AclAuthViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mAclAuthRepository = new a(aVarG);
        this.aclAuthEntry = AclAuthEntry.NORMAL;
        this.isFirstTimeAclAuth = new ObservableBoolean(this.aclAuthEntry.isFirstTime());
        this.isPrivacyPolicyBoxChecked = new ObservableBoolean(false);
        MutableLiveData<p20.a<Boolean>> mutableLiveData = new MutableLiveData<>();
        this.mShouldShowAclAuthFirstTimePageLiveData = mutableLiveData;
        this.shouldShowAclAuthFirstTimePageLiveData = mutableLiveData;
        LiveData<AclAuthStatusResult> liveDataT = G().t();
        kotlin.jvm.internal.j.g(liveDataT, "mAclAuthRepository.aclAuthStatusResultLiveData");
        this.aclAuthStatusLiveData = liveDataT;
        MutableLiveData<p20.a<b<Boolean>>> mutableLiveData2 = new MutableLiveData<>();
        this.mAclAuthResultLiveData = mutableLiveData2;
        this.aclAuthResultLiveData = mutableLiveData2;
        MutableLiveData<p20.a<b<Boolean>>> mutableLiveData3 = new MutableLiveData<>();
        this.mCancelAclAuthResultLiveData = mutableLiveData3;
        this.cancelAclAuthResultLiveData = mutableLiveData3;
        LiveData<List<ThingInfo>> liveDataW = G().w();
        kotlin.jvm.internal.j.g(liveDataW, "mAclAuthRepository.otherBrandThingListLiveData");
        this.otherBrandThingListLiveData = liveDataW;
        LiveData<List<String>> liveDataV = G().v();
        kotlin.jvm.internal.j.g(liveDataV, "mAclAuthRepository.otherAppThingsListLiveData");
        this.otherAppThingListLiveData = liveDataV;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.mAclAuthLoadingLiveData = mutableLiveData4;
        this.aclAuthLoadingLiveData = mutableLiveData4;
        LiveData<String> map = Transformations.map(liveDataT, new Function() { // from class: com.tplink.iot.aclauth.viewmodel.a
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return AclAuthViewModel.u(this.f23662a, (AclAuthStatusResult) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(aclAuthStatusLiveDat…ateAclAuthDateText)\n    }");
        this.aclAuthDateTextLiveData = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AclAuthRepository G() {
        return (AclAuthRepository) this.mAclAuthRepository.getValue(this, f23644x[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u(AclAuthViewModel this$0, AclAuthStatusResult aclAuthStatusResult) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aclAuthStatusResult != null) {
            return this$0.z(aclAuthStatusResult);
        }
        return null;
    }

    private final String z(AclAuthStatusResult status) {
        if (!AclAuthUtilsKt.c(status)) {
            return "";
        }
        Application application = getApplication();
        kotlin.jvm.internal.j.g(application, "getApplication<Application>()");
        Long timestamp = status.getTimestamp();
        String string = application.getString(R.string.auth_authorization_date, DateUtils.formatDateTime(application, timestamp == null ? 0L : timestamp.longValue(), 524309));
        kotlin.jvm.internal.j.g(string, "{\n            val contex…date, dateText)\n        }");
        return string;
    }

    public final LiveData<String> A() {
        return this.aclAuthDateTextLiveData;
    }

    public final LiveData<Boolean> B() {
        return this.aclAuthLoadingLiveData;
    }

    public final LiveData<p20.a<b<Boolean>>> C() {
        return this.aclAuthResultLiveData;
    }

    public final void D() {
        l.d(ViewModelKt.getViewModelScope(this), null, null, new AclAuthViewModel$getAclAuthStatus$1(this, null), 3, null);
    }

    public final LiveData<AclAuthStatusResult> E() {
        return this.aclAuthStatusLiveData;
    }

    public final LiveData<p20.a<b<Boolean>>> F() {
        return this.cancelAclAuthResultLiveData;
    }

    public final LiveData<List<String>> H() {
        return this.otherAppThingListLiveData;
    }

    public final void I() {
        G().u().L0();
    }

    public final LiveData<List<ThingInfo>> J() {
        return this.otherBrandThingListLiveData;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object K(kotlin.coroutines.c<? super com.tplink.iot.cloud.bean.common.PageListResult<com.tplink.iot.cloud.bean.thing.common.ThingInfo>> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.tplink.iot.aclauth.viewmodel.AclAuthViewModel$getOtherBrandThings$1
            if (r0 == 0) goto L13
            r0 = r5
            com.tplink.iot.aclauth.viewmodel.AclAuthViewModel$getOtherBrandThings$1 r0 = (com.tplink.iot.aclauth.viewmodel.AclAuthViewModel$getOtherBrandThings$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.iot.aclauth.viewmodel.AclAuthViewModel$getOtherBrandThings$1 r0 = new com.tplink.iot.aclauth.viewmodel.AclAuthViewModel$getOtherBrandThings$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            pf0.g.b(r5)
            goto L4a
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            pf0.g.b(r5)
            com.tplink.libtpnetwork.IoTNetwork.repository.AclAuthRepository r5 = r4.G()
            ze0.q r5 = r5.x()
            java.lang.String r2 = "mAclAuthRepository.otherBrandThings"
            kotlin.jvm.internal.j.g(r5, r2)
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.rx2.RxAwaitKt.b(r5, r0)
            if (r5 != r1) goto L4a
            return r1
        L4a:
            java.lang.String r0 = "mAclAuthRepository.otherBrandThings.awaitFirst()"
            kotlin.jvm.internal.j.g(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.aclauth.viewmodel.AclAuthViewModel.K(kotlin.coroutines.c):java.lang.Object");
    }

    public final LiveData<p20.a<Boolean>> L() {
        return this.shouldShowAclAuthFirstTimePageLiveData;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final ObservableBoolean getIsFirstTimeAclAuth() {
        return this.isFirstTimeAclAuth;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final ObservableBoolean getIsPrivacyPolicyBoxChecked() {
        return this.isPrivacyPolicyBoxChecked;
    }

    public final void O(AclAuthEntry value) {
        kotlin.jvm.internal.j.h(value, "value");
        this.aclAuthEntry = value;
        this.isFirstTimeAclAuth.set(value.isFirstTime());
    }

    public final void v() {
        l.d(ViewModelKt.getViewModelScope(this), null, null, new AclAuthViewModel$cancelAclAuth$1(this, null), 3, null);
    }

    public final void w() {
        if (c.S()) {
            l.d(ViewModelKt.getViewModelScope(this), null, null, new AclAuthViewModel$checkTapoShouldShowFirstTimeAclAuthPageInHome$1(this, null), 3, null);
        }
    }

    public final void y() {
        l.d(ViewModelKt.getViewModelScope(this), null, null, new AclAuthViewModel$doAclAuth$1(this, null), 3, null);
    }
}
