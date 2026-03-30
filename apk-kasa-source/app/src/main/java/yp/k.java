package yp;

import cl0.s;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationResult;
import ze0.q;

/* JADX INFO: compiled from: KasaDataMigrationApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface k {
    @cl0.o("{url}/v2/kasa-data-migrations")
    q<MigrationResult> g(@s(encoded = true, value = "url") String str, @cl0.a MigrationParams migrationParams);

    @cl0.f("{url}/v2/kasa-data-migrations/status")
    q<MigrationResult> g0(@s(encoded = true, value = "url") String str);
}
