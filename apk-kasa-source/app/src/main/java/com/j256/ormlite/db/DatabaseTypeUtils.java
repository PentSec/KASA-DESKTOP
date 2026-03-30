package com.j256.ormlite.db;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DatabaseTypeUtils {
    private static List<DatabaseType> databaseTypes;

    static {
        ArrayList arrayList = new ArrayList();
        databaseTypes = arrayList;
        arrayList.add(new Db2DatabaseType());
        databaseTypes.add(new DerbyClientServerDatabaseType());
        databaseTypes.add(new DerbyEmbeddedDatabaseType());
        databaseTypes.add(new GenericOdbcDatabaseType());
        databaseTypes.add(new H2DatabaseType());
        databaseTypes.add(new HsqldbDatabaseType());
        databaseTypes.add(new MysqlDatabaseType());
        databaseTypes.add(new NetezzaDatabaseType());
        databaseTypes.add(new OracleDatabaseType());
        databaseTypes.add(new PostgresDatabaseType());
        databaseTypes.add(new SqliteDatabaseType());
        databaseTypes.add(new SqlServerDatabaseType());
        databaseTypes.add(new SqlServerJtdsDatabaseType());
    }

    private DatabaseTypeUtils() {
    }

    public static DatabaseType createDatabaseType(String str) {
        String strExtractDbType = extractDbType(str);
        for (DatabaseType databaseType : databaseTypes) {
            if (databaseType.isDatabaseUrlThisType(str, strExtractDbType)) {
                return databaseType;
            }
        }
        throw new IllegalArgumentException("Unknown database-type url part '" + strExtractDbType + "' in: " + str);
    }

    private static String extractDbType(String str) {
        if (!str.startsWith("jdbc:")) {
            throw new IllegalArgumentException("Database URL was expected to start with jdbc: but was " + str);
        }
        String[] strArrSplit = str.split(SSLClient.COLON);
        if (strArrSplit.length >= 2) {
            return strArrSplit[1];
        }
        throw new IllegalArgumentException("Database URL was expected to be in the form: jdbc:db-type:... but was " + str);
    }
}
