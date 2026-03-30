package com.tplink.libbaseui.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationResult;
import com.tplink.libbaseui.viewmodel.KasaDataMigrationViewModel;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserInfo;
import com.tplink.libtpnetwork.IoTNetwork.repository.KasaDataMigrationRepository;
import df0.g;
import df0.l;
import e70.e;
import java.util.concurrent.TimeUnit;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class KasaDataMigrationViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KasaDataMigrationRepository f65356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<Integer> f65357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<Boolean> f65358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MutableLiveData<Boolean> f65359d;

    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (th2 != null) {
                qb0.a.b("wwww: getDataMigrationsStatus error " + th2.toString());
            }
        }
    }

    class b implements g<MigrationResult> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(MigrationResult migrationResult) throws Exception {
            if (migrationResult == null) {
                return;
            }
            qb0.a.b("wwww: migrationResult.getStatus = " + migrationResult.getStatus());
            w10.c.q0(migrationResult.getStatus());
            KasaDataMigrationViewModel.this.f65357b.postValue(Integer.valueOf(migrationResult.getStatus()));
        }
    }

    class c implements l<Long, t<MigrationResult>> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<MigrationResult> apply(Long l11) throws Exception {
            return KasaDataMigrationViewModel.this.f65356a.k();
        }
    }

    public KasaDataMigrationViewModel(@NonNull Application application) {
        super(application);
        this.f65357b = new MutableLiveData<>();
        this.f65358c = new MutableLiveData<>();
        this.f65359d = new MutableLiveData<>();
        this.f65356a = (KasaDataMigrationRepository) s7.b.a(u10.a.g(), KasaDataMigrationRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(io.reactivex.disposables.b bVar) throws Exception {
        this.f65358c.postValue(Boolean.TRUE);
        qb0.a.d("KasaDataMigrationRepository", "start loading");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(io.reactivex.disposables.b bVar) throws Exception {
        this.f65358c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t J(String str, MigrationResult migrationResult) throws Exception {
        if (migrationResult.getStatus() == 2) {
            this.f65358c.postValue(Boolean.FALSE);
            return q.h0(Boolean.TRUE);
        }
        if (migrationResult.getStatus() != 0) {
            return S(str);
        }
        MutableLiveData<Boolean> mutableLiveData = this.f65358c;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        return q.h0(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f65358c.postValue(Boolean.FALSE);
        if (th2 != null) {
            qb0.a.b("wwww: migrationsDataForKasa error " + th2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(Throwable th2) throws Exception {
        if (th2 != null) {
            qb0.a.b("wwww: getKasaDataMigrationsStatus error " + th2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t M(MigrationResult migrationResult) throws Exception {
        if (migrationResult.getStatus() == 2) {
            MutableLiveData<Boolean> mutableLiveData = this.f65359d;
            Boolean bool = Boolean.TRUE;
            mutableLiveData.postValue(bool);
            this.f65358c.postValue(Boolean.FALSE);
            qb0.a.d("KasaDataMigrationRepository", "stop loading 3 " + migrationResult.getStatus());
            return q.h0(bool);
        }
        if (migrationResult.getStatus() != 0) {
            return q.L(new IoTException(-10086, "retry"));
        }
        MutableLiveData<Boolean> mutableLiveData2 = this.f65358c;
        Boolean bool2 = Boolean.FALSE;
        mutableLiveData2.postValue(bool2);
        qb0.a.d("KasaDataMigrationRepository", "stop loading 4 " + migrationResult.getStatus());
        return q.h0(bool2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t N(long j11, Throwable th2) throws Exception {
        return ((th2 instanceof IoTException) && ((IoTException) th2).getErrCode() == -10086 && System.currentTimeMillis() - j11 < 60000) ? q.h0(Boolean.TRUE) : q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t O(final long j11, q qVar) throws Exception {
        return qVar.P(new l() { // from class: l10.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaDataMigrationViewModel.N(j11, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t P(final long j11, MigrationResult migrationResult) throws Exception {
        if (migrationResult.getStatus() == 2) {
            MutableLiveData<Boolean> mutableLiveData = this.f65359d;
            Boolean bool = Boolean.TRUE;
            mutableLiveData.postValue(bool);
            this.f65358c.postValue(Boolean.FALSE);
            qb0.a.d("KasaDataMigrationRepository", "stop loading 1 " + migrationResult.getStatus());
            return q.h0(bool);
        }
        if (migrationResult.getStatus() != 0) {
            return q.f1(3L, TimeUnit.SECONDS).P(new c()).P(new l() { // from class: l10.h
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f81679a.M((MigrationResult) obj);
                }
            }).D0(new l() { // from class: l10.i
                @Override // df0.l
                public final Object apply(Object obj) {
                    return KasaDataMigrationViewModel.O(j11, (q) obj);
                }
            });
        }
        MutableLiveData<Boolean> mutableLiveData2 = this.f65358c;
        Boolean bool2 = Boolean.FALSE;
        mutableLiveData2.postValue(bool2);
        qb0.a.d("KasaDataMigrationRepository", "stop loading 2 " + migrationResult.getStatus());
        return q.h0(bool2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f65358c.postValue(Boolean.FALSE);
        if (th2 != null) {
            qb0.a.b("wwww: migrationsDataForKasa error " + th2.toString());
        }
    }

    private q<Boolean> S(@MigrationParams.Trait String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        return this.f65356a.o(str).P(new l() { // from class: l10.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f81676a.P(jCurrentTimeMillis, (MigrationResult) obj);
            }
        }).E(new g() { // from class: l10.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f81678a.Q((Throwable) obj);
            }
        });
    }

    public void B(@MigrationParams.Trait final String str) {
        if (this.f65356a.l() == 2) {
            return;
        }
        if (this.f65356a.l() == 0) {
            qb0.a.d("KasaDataMigrationRepository", "checkMigrationsDataForKasa NEVER_MIGRATION");
            S(str).H(new g() { // from class: l10.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f81671a.H((io.reactivex.disposables.b) obj);
                }
            }).L0();
        } else if (this.f65356a.l() == -1) {
            qb0.a.d("KasaDataMigrationRepository", "checkMigrationsDataForKasa UNKNOWN");
            this.f65356a.k().H(new g() { // from class: l10.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f81672a.I((io.reactivex.disposables.b) obj);
                }
            }).P(new l() { // from class: l10.c
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f81673a.J(str, (MigrationResult) obj);
                }
            }).E(new g() { // from class: l10.d
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f81675a.K((Throwable) obj);
                }
            }).o0(bf0.a.a()).L0();
        }
    }

    public void C() {
        this.f65356a.k().G(new b()).E(new a()).o0(bf0.a.a()).L0();
    }

    public void D() {
        this.f65356a.k().E(new g() { // from class: l10.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                KasaDataMigrationViewModel.L((Throwable) obj);
            }
        }).o0(bf0.a.a()).L0();
    }

    public LiveData<Boolean> E() {
        return this.f65358c;
    }

    public MutableLiveData<Integer> F() {
        return this.f65357b;
    }

    public LiveData<Boolean> G() {
        return this.f65359d;
    }

    public void R() {
        e.t().g("TAPO_KASA_CLOUD_MERGE_dFrS6", CanaryUserInfo.EventType.ACTION_SHOW);
    }
}
