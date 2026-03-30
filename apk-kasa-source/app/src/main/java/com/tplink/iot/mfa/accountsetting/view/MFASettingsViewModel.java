package com.tplink.iot.mfa.accountsetting.view;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.cloud.bean.mfa.result.CheckOldMFAEmailResult;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.cloud.define.CloudException;
import com.tplink.libcloud.repository.TCAccountRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: MFASettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0002H\u0007J\b\u0010\b\u001a\u00020\u0002H\u0007J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0007J\b\u0010\u000b\u001a\u00020\u0002H\u0007J\b\u0010\f\u001a\u00020\u0002H\u0007J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u0014\u0010\u0011\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0016\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0004J\u0006\u0010\u0017\u001a\u00020\u0002J\b\u0010\u0018\u001a\u00020\u0002H\u0007J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J \u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u0014\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0 0\u001fJ\u0006\u0010#\u001a\u00020\u0004J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001fJ\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u001fJ\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\u001fJ\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u001fJ\u0018\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0 0\u001fJ\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\u001fJ\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0\u001fJ\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u001fJ\u0018\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0\u001fJ\u0018\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0\u001fJ\u0012\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0 0\u001fJ\f\u00104\u001a\b\u0012\u0004\u0012\u00020$0\u001fJ\u0018\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0\u001fJ\u0012\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060 0\u001fJ\u0018\u00108\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0\u001fJ\u0018\u00109\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0\u001fR\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010A\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0 0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020$0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00040B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010DR \u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010DR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00120>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010@R&\u0010M\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0 0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010@R \u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010DR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020$0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010@R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00120>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010@R&\u0010U\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010@R&\u0010W\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010@R \u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0 0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010DR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020$0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010@R&\u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010@R \u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060 0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010@R&\u0010a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010@R&\u0010c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0 0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010@¨\u0006h"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "S0", "", "password", "z0", "q1", "n1", "code", "D0", "O0", "k1", "z1", "", "Lcom/tplink/cloud/bean/mfa/result/CandidateTerminalInfo;", "candidateTerminalList", "C1", "", "position", "removedTerminalUUID", "t1", "w1", "V0", "c1", "w0", "newEmail", "mfaEmailChangeId", "X0", "email", "t0", "Landroidx/lifecycle/LiveData;", "Lzy/n;", "Lcom/tplink/cloud/bean/account/result/CheckPasswordV2Result;", "f1", "J0", "", "U0", "T0", "", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfo;", "R0", "K0", "M0", "j1", "i1", "h1", "Lcom/tplink/cloud/bean/common/CloudResult;", "Ljava/lang/Void;", "N0", "L0", "G0", "g1", "b1", "Lcom/tplink/cloud/bean/mfa/result/CheckOldMFAEmailResult;", "I0", "a1", "H0", "Lcom/tplink/libcloud/repository/TCAccountRepository;", "a", "Lcom/tplink/libcloud/repository/TCAccountRepository;", "mAccountRepository", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", "mPasswordCheckResultEvent", "Landroidx/lifecycle/MediatorLiveData;", "c", "Landroidx/lifecycle/MediatorLiveData;", "mfaEnabledEvent", "d", "mfaEmailEvent", "e", "mLoginActivityListEvent", "f", "mDeleteLoginRecordEvent", "g", "mEnableMFAEvent", "i", "mTrustedDeviceListEvent", "k", "mTrustedCandidateTerminalListEvent", "o", "mRemoveTrustedDeviceEvent", "p", "mGetEmailMFACode", "q", "mDisableMFAEvent", "r", "accountMfaReachableEvent", "s", "mRemoveTrustedDeviceInLoginActivityEvent", "v", "mGetOldMFAEmailCodeEvent", "w", "mCheckOldMfaEmailVCEvent", "x", "mGetNewMFAEmailCodeEvent", "y", "mChangeMFAEmailEvent", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MFASettingsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TCAccountRepository mAccountRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<CheckPasswordV2Result>> mPasswordCheckResultEvent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> mfaEnabledEvent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<String> mfaEmailEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<TerminalInfo>> mLoginActivityListEvent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mDeleteLoginRecordEvent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<List<CandidateTerminalInfo>>> mEnableMFAEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<TerminalInfo>> mTrustedDeviceListEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mTrustedCandidateTerminalListEvent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mRemoveTrustedDeviceEvent;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<CloudResult<Void>>> mGetEmailMFACode;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<CloudResult<Void>>> mDisableMFAEvent;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<zy.n<Boolean>> accountMfaReachableEvent;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mRemoveTrustedDeviceInLoginActivityEvent;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<CloudResult<Void>>> mGetOldMFAEmailCodeEvent;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<CheckOldMFAEmailResult>> mCheckOldMfaEmailVCEvent;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<CloudResult<Void>>> mGetNewMFAEmailCodeEvent;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<CloudResult<Void>>> mChangeMFAEmailEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFASettingsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        s7.a aVarA = s7.b.a(u10.a.g(), TCAccountRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "create(TPAppCloudContext…ntRepository::class.java)");
        this.mAccountRepository = (TCAccountRepository) aVarA;
        this.mPasswordCheckResultEvent = new MutableLiveData<>();
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.mfaEnabledEvent = mediatorLiveData;
        MediatorLiveData<String> mediatorLiveData2 = new MediatorLiveData<>();
        this.mfaEmailEvent = mediatorLiveData2;
        MediatorLiveData<List<TerminalInfo>> mediatorLiveData3 = new MediatorLiveData<>();
        this.mLoginActivityListEvent = mediatorLiveData3;
        this.mDeleteLoginRecordEvent = new MutableLiveData<>();
        this.mEnableMFAEvent = new MutableLiveData<>();
        MediatorLiveData<List<TerminalInfo>> mediatorLiveData4 = new MediatorLiveData<>();
        this.mTrustedDeviceListEvent = mediatorLiveData4;
        this.mTrustedCandidateTerminalListEvent = new MutableLiveData<>();
        this.mRemoveTrustedDeviceEvent = new MutableLiveData<>();
        this.mGetEmailMFACode = new MutableLiveData<>();
        this.mDisableMFAEvent = new MutableLiveData<>();
        MediatorLiveData<zy.n<Boolean>> mediatorLiveData5 = new MediatorLiveData<>();
        this.accountMfaReachableEvent = mediatorLiveData5;
        this.mRemoveTrustedDeviceInLoginActivityEvent = new MutableLiveData<>();
        this.mGetOldMFAEmailCodeEvent = new MutableLiveData<>();
        this.mCheckOldMfaEmailVCEvent = new MutableLiveData<>();
        this.mGetNewMFAEmailCodeEvent = new MutableLiveData<>();
        this.mChangeMFAEmailEvent = new MutableLiveData<>();
        LiveData liveDataM0 = this.mAccountRepository.m0();
        final yf0.l<r10.b<Boolean>, pf0.j> lVar = new yf0.l<r10.b<Boolean>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(r10.b<Boolean> bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(r10.b<Boolean> bVar) {
                if (bVar.b()) {
                    return;
                }
                MFASettingsViewModel.this.mfaEnabledEvent.setValue(bVar.a());
            }
        };
        mediatorLiveData.addSource(liveDataM0, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MFASettingsViewModel.Y(lVar, obj);
            }
        });
        LiveData liveDataL0 = this.mAccountRepository.l0();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                MFASettingsViewModel.this.mfaEmailEvent.postValue(str);
            }
        };
        mediatorLiveData2.addSource(liveDataL0, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MFASettingsViewModel.Z(lVar2, obj);
            }
        });
        LiveData liveDataV0 = this.mAccountRepository.v0();
        final yf0.l<List<TerminalInfo>, pf0.j> lVar3 = new yf0.l<List<TerminalInfo>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<TerminalInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TerminalInfo> list) {
                MFASettingsViewModel.this.mTrustedDeviceListEvent.setValue(list);
            }
        };
        mediatorLiveData4.addSource(liveDataV0, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MFASettingsViewModel.a0(lVar3, obj);
            }
        });
        LiveData liveDataU = this.mAccountRepository.U();
        final yf0.l<r10.b<Boolean>, pf0.j> lVar4 = new yf0.l<r10.b<Boolean>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(r10.b<Boolean> bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(r10.b<Boolean> bVar) {
                if (bVar.b()) {
                    return;
                }
                MFASettingsViewModel.this.accountMfaReachableEvent.setValue(new zy.n(0, bVar.a()));
            }
        };
        mediatorLiveData5.addSource(liveDataU, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MFASettingsViewModel.b0(lVar4, obj);
            }
        });
        LiveData liveDataI0 = this.mAccountRepository.i0();
        final yf0.l<List<TerminalInfo>, pf0.j> lVar5 = new yf0.l<List<TerminalInfo>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<TerminalInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TerminalInfo> list) {
                MFASettingsViewModel.this.mLoginActivityListEvent.setValue(list);
            }
        };
        mediatorLiveData3.addSource(liveDataI0, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MFASettingsViewModel.c0(lVar5, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(MFASettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mDisableMFAEvent.postValue(new zy.n<>(0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D1(MFASettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mTrustedCandidateTerminalListEvent.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(MFASettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mGetNewMFAEmailCodeEvent.postValue(new zy.n<>(0, new CloudResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(MFASettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mGetOldMFAEmailCodeEvent.postValue(new zy.n<>(0, new CloudResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o1(MFASettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mGetEmailMFACode.postValue(new zy.n<>(0, new CloudResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r1(MFASettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mGetEmailMFACode.postValue(new zy.n<>(0, new CloudResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(MFASettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mChangeMFAEmailEvent.postValue(new zy.n<>(0, new CloudResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(MFASettingsViewModel this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mRemoveTrustedDeviceEvent.postValue(Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x1(MFASettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mRemoveTrustedDeviceInLoginActivityEvent.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void C1(List<? extends CandidateTerminalInfo> candidateTerminalList) {
        kotlin.jvm.internal.j.h(candidateTerminalList, "candidateTerminalList");
        TCAccountRepository tCAccountRepository = this.mAccountRepository;
        ze0.a aVarL = tCAccountRepository.g1(tCAccountRepository.d0().getCloudUserName(), this.mAccountRepository.d0().getPassword(), com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64140b, candidateTerminalList).G(jf0.a.c()).l(new df0.a() { // from class: com.tplink.iot.mfa.accountsetting.view.a0
            @Override // df0.a
            public final void run() {
                MFASettingsViewModel.D1(this.f46227a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$trustCandidateTerminalList$2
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
                this.this$0.mTrustedCandidateTerminalListEvent.postValue(Boolean.FALSE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.c0
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.E1(lVar, obj);
            }
        }).C();
    }

    @SuppressLint({"CheckResult"})
    public final void D0(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        TCAccountRepository tCAccountRepository = this.mAccountRepository;
        ze0.q<List<CandidateTerminalInfo>> qVarR0 = tCAccountRepository.T(tCAccountRepository.d0().getCloudUserName(), this.mAccountRepository.d0().getPassword(), com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64142d, code, com.tplink.libbaseui.base.core.h.f64140b, com.tplink.libbaseui.base.core.h.f64146h, com.tplink.libbaseui.base.core.h.f64147i, Locale.getDefault().toString()).R0(jf0.a.c());
        final yf0.l<List<CandidateTerminalInfo>, pf0.j> lVar = new yf0.l<List<CandidateTerminalInfo>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$enableMFA$1

            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            public static final class a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t11, T t12) {
                    CandidateTerminalInfo candidateTerminalInfo = (CandidateTerminalInfo) t12;
                    boolean zC = kotlin.jvm.internal.j.c(candidateTerminalInfo.getTerminalUUID(), com.tplink.libbaseui.base.core.h.f64140b);
                    Long lValueOf = Long.valueOf(LocationRequestCompat.PASSIVE_INTERVAL);
                    Long lastLoginTimestamp = zC ? lValueOf : candidateTerminalInfo.getLastLoginTimestamp();
                    CandidateTerminalInfo candidateTerminalInfo2 = (CandidateTerminalInfo) t11;
                    if (!kotlin.jvm.internal.j.c(candidateTerminalInfo2.getTerminalUUID(), com.tplink.libbaseui.base.core.h.f64140b)) {
                        lValueOf = candidateTerminalInfo2.getLastLoginTimestamp();
                    }
                    return rf0.b.a(lastLoginTimestamp, lValueOf);
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<CandidateTerminalInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CandidateTerminalInfo> candidateTerminalInfoList) {
                kotlin.jvm.internal.j.g(candidateTerminalInfoList, "candidateTerminalInfoList");
                if (candidateTerminalInfoList.size() > 1) {
                    kotlin.collections.v.w(candidateTerminalInfoList, new a());
                }
                if (candidateTerminalInfoList.size() > 0 && kotlin.jvm.internal.j.c(candidateTerminalInfoList.get(0).getTerminalUUID(), com.tplink.libbaseui.base.core.h.f64140b)) {
                    candidateTerminalInfoList.remove(0);
                }
                this.this$0.mEnableMFAEvent.postValue(new zy.n(0, candidateTerminalInfoList));
            }
        };
        df0.g<? super List<CandidateTerminalInfo>> gVar = new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.w
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.E0(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$enableMFA$2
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
                if (th2 instanceof CloudException) {
                    this.this$0.mEnableMFAEvent.postValue(new zy.n(((CloudException) th2).getErrCode(), null));
                } else {
                    this.this$0.mEnableMFAEvent.postValue(new zy.n(1, null));
                }
            }
        };
        qVarR0.N0(gVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.x
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.F0(lVar2, obj);
            }
        });
    }

    public final LiveData<zy.n<Boolean>> G0() {
        return this.accountMfaReachableEvent;
    }

    public final LiveData<zy.n<CloudResult<Void>>> H0() {
        return this.mChangeMFAEmailEvent;
    }

    public final LiveData<zy.n<CheckOldMFAEmailResult>> I0() {
        return this.mCheckOldMfaEmailVCEvent;
    }

    public final String J0() {
        String cloudUserName = this.mAccountRepository.d0().getCloudUserName();
        kotlin.jvm.internal.j.g(cloudUserName, "mAccountRepository.curAccountInfo.cloudUserName");
        return cloudUserName;
    }

    public final LiveData<Integer> K0() {
        return this.mDeleteLoginRecordEvent;
    }

    public final LiveData<zy.n<CloudResult<Void>>> L0() {
        return this.mDisableMFAEvent;
    }

    public final LiveData<zy.n<List<CandidateTerminalInfo>>> M0() {
        return this.mEnableMFAEvent;
    }

    public final LiveData<zy.n<CloudResult<Void>>> N0() {
        return this.mGetEmailMFACode;
    }

    @SuppressLint({"CheckResult"})
    public final void O0() {
        ze0.q<List<TerminalInfo>> qVarR0 = this.mAccountRepository.h0().R0(jf0.a.c());
        final yf0.l<List<TerminalInfo>, pf0.j> lVar = new yf0.l<List<TerminalInfo>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$getLoginActivities$1

            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            public static final class a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t11, T t12) {
                    TerminalInfo terminalInfo = (TerminalInfo) t12;
                    boolean zC = kotlin.jvm.internal.j.c(terminalInfo.getTerminalUUID(), com.tplink.libbaseui.base.core.h.f64140b);
                    Long lValueOf = Long.valueOf(LocationRequestCompat.PASSIVE_INTERVAL);
                    Long lastLoginTimestamp = zC ? lValueOf : terminalInfo.getLastLoginTimestamp();
                    TerminalInfo terminalInfo2 = (TerminalInfo) t11;
                    if (!kotlin.jvm.internal.j.c(terminalInfo2.getTerminalUUID(), com.tplink.libbaseui.base.core.h.f64140b)) {
                        lValueOf = terminalInfo2.getLastLoginTimestamp();
                    }
                    return rf0.b.a(lastLoginTimestamp, lValueOf);
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<TerminalInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TerminalInfo> terminalInfoList) {
                kotlin.jvm.internal.j.g(terminalInfoList, "terminalInfoList");
                if (terminalInfoList.size() > 1) {
                    kotlin.collections.v.w(terminalInfoList, new a());
                }
                this.this$0.mLoginActivityListEvent.postValue(terminalInfoList);
            }
        };
        df0.g<? super List<TerminalInfo>> gVar = new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.l
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.P0(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$getLoginActivities$2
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
                this.this$0.mLoginActivityListEvent.postValue(new ArrayList());
            }
        };
        qVarR0.N0(gVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.m
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.Q0(lVar2, obj);
            }
        });
    }

    public final LiveData<List<TerminalInfo>> R0() {
        return this.mLoginActivityListEvent;
    }

    @SuppressLint({"CheckResult"})
    public final void S0() {
        this.mAccountRepository.k0().G(jf0.a.c()).C();
    }

    public final LiveData<String> T0() {
        return this.mfaEmailEvent;
    }

    public final LiveData<Boolean> U0() {
        return this.mfaEnabledEvent;
    }

    public final void V0() {
        ze0.a aVarG = this.mAccountRepository.o0(com.tplink.libbaseui.base.core.h.f64139a, "cloudUserName", "MFAStatus").G(jf0.a.c());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$getMfaGrayConfig$1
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
                this.this$0.accountMfaReachableEvent.postValue(new zy.n(1, null));
            }
        };
        aVarG.m(new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.t
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.W0(lVar, obj);
            }
        }).C();
    }

    @SuppressLint({"CheckResult"})
    public final void X0(String newEmail, String mfaEmailChangeId) {
        kotlin.jvm.internal.j.h(newEmail, "newEmail");
        kotlin.jvm.internal.j.h(mfaEmailChangeId, "mfaEmailChangeId");
        ze0.a aVarG = this.mAccountRepository.p0(newEmail, com.tplink.libbaseui.base.core.h.f64139a, mfaEmailChangeId, com.tplink.libbaseui.base.core.h.f64140b, Locale.getDefault().toString()).G(jf0.a.c());
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.mfa.accountsetting.view.m0
            @Override // df0.a
            public final void run() {
                MFASettingsViewModel.Y0(this.f46329a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$getNewMfaEmailVC$2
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
                if (!(th2 instanceof CloudException)) {
                    this.this$0.mGetNewMFAEmailCodeEvent.postValue(new zy.n(1, null));
                    return;
                }
                CloudResult cloudResult = new CloudResult();
                cloudResult.setErrorCode(((CloudException) th2).getErrCode());
                this.this$0.mGetNewMFAEmailCodeEvent.postValue(new zy.n(1, cloudResult));
            }
        };
        aVarG.E(aVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.n0
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.Z0(lVar, obj);
            }
        });
    }

    public final LiveData<zy.n<CloudResult<Void>>> a1() {
        return this.mGetNewMFAEmailCodeEvent;
    }

    public final LiveData<zy.n<CloudResult<Void>>> b1() {
        return this.mGetOldMFAEmailCodeEvent;
    }

    @SuppressLint({"CheckResult"})
    public final void c1() {
        TCAccountRepository tCAccountRepository = this.mAccountRepository;
        ze0.a aVarG = tCAccountRepository.q0(tCAccountRepository.d0().getCloudUserName(), this.mAccountRepository.d0().getPassword(), com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64140b, Locale.getDefault().toString()).G(jf0.a.c());
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.mfa.accountsetting.view.f
            @Override // df0.a
            public final void run() {
                MFASettingsViewModel.d1(this.f46277a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$getOldMfaEmailVC$2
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
                if (!(th2 instanceof CloudException)) {
                    this.this$0.mGetOldMFAEmailCodeEvent.postValue(new zy.n(1, null));
                    return;
                }
                CloudResult cloudResult = new CloudResult();
                cloudResult.setErrorCode(((CloudException) th2).getErrCode());
                this.this$0.mGetOldMFAEmailCodeEvent.postValue(new zy.n(1, cloudResult));
            }
        };
        aVarG.E(aVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.q
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.e1(lVar, obj);
            }
        });
    }

    public final LiveData<zy.n<CheckPasswordV2Result>> f1() {
        return this.mPasswordCheckResultEvent;
    }

    public final LiveData<Boolean> g1() {
        return this.mRemoveTrustedDeviceInLoginActivityEvent;
    }

    public final LiveData<Integer> h1() {
        return this.mRemoveTrustedDeviceEvent;
    }

    public final LiveData<Boolean> i1() {
        return this.mTrustedCandidateTerminalListEvent;
    }

    public final LiveData<List<TerminalInfo>> j1() {
        return this.mTrustedDeviceListEvent;
    }

    @SuppressLint({"CheckResult"})
    public final void k1() {
        ze0.q<List<TerminalInfo>> qVarR0 = this.mAccountRepository.w0().R0(jf0.a.c());
        final yf0.l<List<TerminalInfo>, pf0.j> lVar = new yf0.l<List<TerminalInfo>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$getTrustedDevices$1

            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            public static final class a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t11, T t12) {
                    TerminalInfo terminalInfo = (TerminalInfo) t12;
                    boolean zC = kotlin.jvm.internal.j.c(terminalInfo.getTerminalUUID(), com.tplink.libbaseui.base.core.h.f64140b);
                    Long lValueOf = Long.valueOf(LocationRequestCompat.PASSIVE_INTERVAL);
                    Long lastLoginTimestamp = zC ? lValueOf : terminalInfo.getLastLoginTimestamp();
                    TerminalInfo terminalInfo2 = (TerminalInfo) t11;
                    if (!kotlin.jvm.internal.j.c(terminalInfo2.getTerminalUUID(), com.tplink.libbaseui.base.core.h.f64140b)) {
                        lValueOf = terminalInfo2.getLastLoginTimestamp();
                    }
                    return rf0.b.a(lastLoginTimestamp, lValueOf);
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<TerminalInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TerminalInfo> terminalInfoList) {
                kotlin.jvm.internal.j.g(terminalInfoList, "terminalInfoList");
                if (terminalInfoList.size() > 1) {
                    kotlin.collections.v.w(terminalInfoList, new a());
                }
                this.this$0.mTrustedDeviceListEvent.postValue(terminalInfoList);
            }
        };
        df0.g<? super List<TerminalInfo>> gVar = new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.k0
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.l1(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$getTrustedDevices$2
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
                this.this$0.mTrustedDeviceListEvent.postValue(new ArrayList());
            }
        };
        qVarR0.N0(gVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.l0
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.m1(lVar2, obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public final void n1() {
        TCAccountRepository tCAccountRepository = this.mAccountRepository;
        ze0.a aVarG = tCAccountRepository.x0(tCAccountRepository.d0().getCloudUserName(), this.mAccountRepository.d0().getPassword(), com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64140b, Locale.getDefault().toString()).G(jf0.a.c());
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.mfa.accountsetting.view.u
            @Override // df0.a
            public final void run() {
                MFASettingsViewModel.o1(this.f46435a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$getVC4DisableMFA$2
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
                if (!(th2 instanceof CloudException)) {
                    this.this$0.mGetEmailMFACode.postValue(new zy.n(1, null));
                    return;
                }
                CloudResult cloudResult = new CloudResult();
                cloudResult.setErrorCode(((CloudException) th2).getErrCode());
                this.this$0.mGetEmailMFACode.postValue(new zy.n(1, cloudResult));
            }
        };
        aVarG.E(aVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.v
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.p1(lVar, obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public final void q1() {
        TCAccountRepository tCAccountRepository = this.mAccountRepository;
        ze0.a aVarG = tCAccountRepository.y0(tCAccountRepository.d0().getCloudUserName(), this.mAccountRepository.d0().getPassword(), com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64140b, Locale.getDefault().toString()).G(jf0.a.c());
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.mfa.accountsetting.view.g
            @Override // df0.a
            public final void run() {
                MFASettingsViewModel.r1(this.f46279a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$getVC4EnableMFA$2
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
                if (!(th2 instanceof CloudException)) {
                    this.this$0.mGetEmailMFACode.postValue(new zy.n(1, null));
                    return;
                }
                CloudResult cloudResult = new CloudResult();
                cloudResult.setErrorCode(((CloudException) th2).getErrCode());
                this.this$0.mGetEmailMFACode.postValue(new zy.n(1, cloudResult));
            }
        };
        aVarG.E(aVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.h
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.s1(lVar, obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public final void t0(String email, String mfaEmailChangeId, String code) {
        kotlin.jvm.internal.j.h(email, "email");
        kotlin.jvm.internal.j.h(mfaEmailChangeId, "mfaEmailChangeId");
        kotlin.jvm.internal.j.h(code, "code");
        ze0.a aVarG = this.mAccountRepository.M(email, mfaEmailChangeId, com.tplink.libbaseui.base.core.h.f64139a, code, com.tplink.libbaseui.base.core.h.f64140b).G(jf0.a.c());
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.mfa.accountsetting.view.i0
            @Override // df0.a
            public final void run() {
                MFASettingsViewModel.u0(this.f46284a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$changeMfaEmail$2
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
                if (!(th2 instanceof CloudException)) {
                    this.this$0.mChangeMFAEmailEvent.postValue(new zy.n(1, null));
                    return;
                }
                CloudResult cloudResult = new CloudResult();
                cloudResult.setErrorCode(((CloudException) th2).getErrCode());
                this.this$0.mChangeMFAEmailEvent.postValue(new zy.n(1, cloudResult));
            }
        };
        aVarG.E(aVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.j0
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.v0(lVar, obj);
            }
        });
    }

    public final void t1(final int i11, String removedTerminalUUID) {
        kotlin.jvm.internal.j.h(removedTerminalUUID, "removedTerminalUUID");
        ze0.a aVarL = this.mAccountRepository.a1(com.tplink.libbaseui.base.core.h.f64140b, removedTerminalUUID).G(jf0.a.c()).l(new df0.a() { // from class: com.tplink.iot.mfa.accountsetting.view.d0
            @Override // df0.a
            public final void run() {
                MFASettingsViewModel.u1(this.f46273a, i11);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$removeTrustedDevice$2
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
                this.this$0.mRemoveTrustedDeviceEvent.postValue(-1);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.e0
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.v1(lVar, obj);
            }
        }).C();
    }

    @SuppressLint({"CheckResult"})
    public final void w0(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        TCAccountRepository tCAccountRepository = this.mAccountRepository;
        ze0.q<CheckOldMFAEmailResult> qVarR0 = tCAccountRepository.O(tCAccountRepository.d0().getCloudUserName(), this.mAccountRepository.d0().getPassword(), com.tplink.libbaseui.base.core.h.f64139a, code, com.tplink.libbaseui.base.core.h.f64140b).R0(jf0.a.c());
        final yf0.l<CheckOldMFAEmailResult, pf0.j> lVar = new yf0.l<CheckOldMFAEmailResult, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$checkOldMfaEmailVC$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CheckOldMFAEmailResult checkOldMFAEmailResult) {
                invoke2(checkOldMFAEmailResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CheckOldMFAEmailResult checkOldMFAEmailResult) {
                this.this$0.mCheckOldMfaEmailVCEvent.postValue(new zy.n(0, checkOldMFAEmailResult));
            }
        };
        df0.g<? super CheckOldMFAEmailResult> gVar = new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.b0
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.x0(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$checkOldMfaEmailVC$2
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
                if (th2 instanceof CloudException) {
                    this.this$0.mCheckOldMfaEmailVCEvent.postValue(new zy.n(((CloudException) th2).getErrCode(), null));
                } else {
                    this.this$0.mCheckOldMfaEmailVCEvent.postValue(new zy.n(1, null));
                }
            }
        };
        qVarR0.N0(gVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.h0
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.y0(lVar2, obj);
            }
        });
    }

    public final void w1(String removedTerminalUUID) {
        kotlin.jvm.internal.j.h(removedTerminalUUID, "removedTerminalUUID");
        ze0.a aVarL = this.mAccountRepository.Z0(com.tplink.libbaseui.base.core.h.f64140b, removedTerminalUUID).G(jf0.a.c()).l(new df0.a() { // from class: com.tplink.iot.mfa.accountsetting.view.f0
            @Override // df0.a
            public final void run() {
                MFASettingsViewModel.x1(this.f46278a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$removeTrustedDeviceInLoginActivity$2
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
                this.this$0.mRemoveTrustedDeviceInLoginActivityEvent.postValue(Boolean.FALSE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.g0
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.y1(lVar, obj);
            }
        }).C();
    }

    @SuppressLint({"CheckResult"})
    public final void z0(String password) {
        kotlin.jvm.internal.j.h(password, "password");
        TCAccountRepository tCAccountRepository = this.mAccountRepository;
        ze0.q<CheckPasswordV2Result> qVarP = tCAccountRepository.P(tCAccountRepository.d0().getCloudUserName(), password, com.tplink.libbaseui.base.core.h.f64139a);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$checkPassword$1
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
                this.this$0.mPasswordCheckResultEvent.postValue(null);
            }
        };
        ze0.q<CheckPasswordV2Result> qVarR0 = qVarP.H(new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.i
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.A0(lVar, obj);
            }
        }).R0(jf0.a.c());
        final yf0.l<CheckPasswordV2Result, pf0.j> lVar2 = new yf0.l<CheckPasswordV2Result, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$checkPassword$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CheckPasswordV2Result checkPasswordV2Result) {
                invoke2(checkPasswordV2Result);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CheckPasswordV2Result checkPasswordV2Result) {
                this.this$0.mPasswordCheckResultEvent.postValue(new zy.n(0, checkPasswordV2Result));
            }
        };
        df0.g<? super CheckPasswordV2Result> gVar = new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.j
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.B0(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$checkPassword$3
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
                this.this$0.mPasswordCheckResultEvent.postValue(new zy.n(1, null));
            }
        };
        qVarR0.N0(gVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.k
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.C0(lVar3, obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public final void z1(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        ze0.a aVarG = this.mAccountRepository.e1(com.tplink.libbaseui.base.core.h.f64139a, com.tplink.libbaseui.base.core.h.f64140b, code).G(jf0.a.c());
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.mfa.accountsetting.view.y
            @Override // df0.a
            public final void run() {
                MFASettingsViewModel.A1(this.f46439a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel$secureDisableMFA$2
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
                if (!(th2 instanceof CloudException)) {
                    this.this$0.mDisableMFAEvent.postValue(new zy.n(1, null));
                    return;
                }
                CloudResult cloudResult = new CloudResult();
                cloudResult.setErrorCode(((CloudException) th2).getErrCode());
                this.this$0.mDisableMFAEvent.postValue(new zy.n(1, cloudResult));
            }
        };
        aVarG.E(aVar, new df0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.z
            @Override // df0.g
            public final void accept(Object obj) {
                MFASettingsViewModel.B1(lVar, obj);
            }
        });
    }
}
