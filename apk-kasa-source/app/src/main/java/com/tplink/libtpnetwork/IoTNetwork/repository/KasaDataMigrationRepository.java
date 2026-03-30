package com.tplink.libtpnetwork.IoTNetwork.repository;

import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationResult;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class KasaDataMigrationRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private yp.k f70437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f70438k;

    class a implements df0.l<String, t<MigrationResult>> {

        /* JADX INFO: renamed from: com.tplink.libtpnetwork.IoTNetwork.repository.KasaDataMigrationRepository$a$a, reason: collision with other inner class name */
        class C0422a implements df0.g<MigrationResult> {
            C0422a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(MigrationResult migrationResult) throws Exception {
                if (migrationResult == null) {
                    return;
                }
                KasaDataMigrationRepository.this.f70438k = migrationResult.getStatus();
                w10.c.S0(KasaDataMigrationRepository.this.f70438k);
                qb0.a.d("KasaDataMigrationRepository", " migrationStatus " + KasaDataMigrationRepository.this.f70438k);
            }
        }

        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<MigrationResult> apply(String str) {
            return KasaDataMigrationRepository.this.f70437j.g0(str).G(new C0422a()).R0(jf0.a.c());
        }
    }

    public KasaDataMigrationRepository(zp.a aVar) {
        super(aVar);
        this.f70438k = -1;
        this.f70437j = (yp.k) aVar.p().w1(yp.k.class);
        this.f70438k = w10.c.y();
        qb0.a.d("KasaDataMigrationRepository", "migrationStatus " + this.f70438k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(MigrationResult migrationResult) throws Exception {
        if (migrationResult != null) {
            int status = migrationResult.getStatus();
            this.f70438k = status;
            w10.c.S0(status);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t n(String str, String str2) throws Exception {
        MigrationParams migrationParams = new MigrationParams();
        migrationParams.setTrait(str);
        return this.f70437j.g(str2, migrationParams).G(new df0.g() { // from class: f80.f1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75779a.m((MigrationResult) obj);
            }
        }).R0(jf0.a.c());
    }

    public ze0.q<MigrationResult> k() {
        if (this.f70438k == -1) {
            qb0.a.d("KasaDataMigrationRepository", "getDataMigrationsStatus UNKNOWN " + this.f70438k);
            return e().P(new a());
        }
        qb0.a.d("KasaDataMigrationRepository", "getDataMigrationsStatus " + this.f70438k);
        MigrationResult migrationResult = new MigrationResult();
        migrationResult.setStatus(this.f70438k);
        return ze0.q.h0(migrationResult);
    }

    public int l() {
        return this.f70438k;
    }

    public ze0.q<MigrationResult> o(@MigrationParams.Trait final String str) {
        qb0.a.d("KasaDataMigrationRepository", "migrationsDataForKasa trait " + str);
        return e().P(new df0.l() { // from class: f80.e1
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75772a.n(str, (String) obj);
            }
        });
    }
}
