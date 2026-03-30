package com.tplinkra.android.db.migration;

import android.database.sqlite.SQLiteDatabase;
import com.j256.ormlite.support.ConnectionSource;

/* JADX INFO: loaded from: classes4.dex */
public interface Migration {
    Integer getVersion();

    void runMigration(SQLiteDatabase sQLiteDatabase, ConnectionSource connectionSource);
}
