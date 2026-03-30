package com.mchange.v2.c3p0;

import java.sql.SQLException;
import javax.sql.DataSource;

/* JADX INFO: compiled from: PooledDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
public interface f extends DataSource {
    void close(boolean z11) throws SQLException;

    String getDataSourceName();

    String getIdentityToken();
}
