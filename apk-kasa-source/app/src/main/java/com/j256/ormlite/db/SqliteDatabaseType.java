package com.j256.ormlite.db;

import com.j256.ormlite.logger.Logger;
import com.j256.ormlite.logger.LoggerFactory;
import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes2.dex */
public class SqliteDatabaseType extends BaseSqliteDatabaseType {
    private static final String DATABASE_NAME = "SQLite";
    private static final String DATABASE_URL_PORTION = "sqlite";
    private static final String DRIVER_CLASS_NAME = "org.sqlite.JDBC";
    private static final String XERIAL_DRIVER_CLASS = "org.ibex.nestedvm.Interpreter";
    private static final Logger logger = LoggerFactory.getLogger((Class<?>) SqliteDatabaseType.class);

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public void appendLimitValue(StringBuilder sb2, long j11, Long l11) {
        sb2.append("LIMIT ");
        if (l11 != null) {
            sb2.append(l11);
            sb2.append(StringUtil.COMMA);
        }
        sb2.append(j11);
        sb2.append(' ');
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public void appendOffsetValue(StringBuilder sb2, long j11) {
        throw new IllegalStateException("Offset is part of the LIMIT in database type " + getClass());
    }

    @Override // com.j256.ormlite.db.BaseSqliteDatabaseType, com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public String getDatabaseName() {
        return DATABASE_NAME;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected String getDriverClassName() {
        try {
            Class.forName(XERIAL_DRIVER_CLASS);
            return DRIVER_CLASS_NAME;
        } catch (Exception unused) {
            logger.error("WARNING: you seem to not be using the Xerial SQLite driver.  See ORMLite docs on SQLite: http://ormlite.com/docs/sqlite");
            return DRIVER_CLASS_NAME;
        }
    }

    @Override // com.j256.ormlite.db.BaseSqliteDatabaseType, com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isDatabaseUrlThisType(String str, String str2) {
        return DATABASE_URL_PORTION.equals(str2);
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isNestedSavePointsSupported() {
        return false;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isOffsetLimitArgument() {
        return true;
    }
}
