package com.mchange.v2.c3p0.impl;

import com.mchange.v2.c3p0.AbstractConnectionTester;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultConnectionTester extends AbstractConnectionTester {
    static final String CONNECTION_TESTING_URL = "http://www.mchange.com/projects/c3p0/#configuring_connection_testing";
    static final Set INVALID_DB_STATES;
    static final int IS_VALID_TIMEOUT;
    private static final String IS_VALID_TIMEOUT_KEY = "com.mchange.v2.c3p0.impl.DefaultConnectionTester.isValidTimeout";
    private static final String PROP_KEY = "com.mchange.v2.c3p0.impl.DefaultConnectionTester.querylessTestRunner";
    private final QuerylessTestRunner querylessTestRunner;
    static final i6.g logger = i6.d.e(DefaultConnectionTester.class);
    static final int HASH_CODE = DefaultConnectionTester.class.getName().hashCode();
    static final QuerylessTestRunner METADATA_TABLESEARCH = new QuerylessTestRunner() { // from class: com.mchange.v2.c3p0.impl.DefaultConnectionTester.1
        @Override // com.mchange.v2.c3p0.impl.DefaultConnectionTester.QuerylessTestRunner
        public int activeCheckConnectionNoQuery(Connection connection, Throwable[] thArr) {
            try {
                try {
                    com.mchange.v1.db.sql.b.a(connection.getMetaData().getTables(null, null, "PROBABLYNOT", new String[]{"TABLE"}));
                    return 0;
                } catch (SQLException e11) {
                    i6.g gVar = DefaultConnectionTester.logger;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "Connection " + connection + " failed default system-table Connection test with an Exception!", e11);
                    }
                    if (thArr != null) {
                        thArr[0] = e11;
                    }
                    String sQLState = e11.getSQLState();
                    if (!DefaultConnectionTester.INVALID_DB_STATES.contains(sQLState)) {
                        com.mchange.v1.db.sql.b.a(null);
                        return -1;
                    }
                    i6.c cVar2 = i6.c.f77867l;
                    if (gVar.f(cVar2)) {
                        gVar.i(cVar2, "SQL State '" + sQLState + "' of Exception which occurred during a Connection test (fallback DatabaseMetaData test) implies that the database is invalid, and the pool should refill itself with fresh Connections.", e11);
                    }
                    com.mchange.v1.db.sql.b.a(null);
                    return -8;
                } catch (Exception e12) {
                    i6.g gVar2 = DefaultConnectionTester.logger;
                    i6.c cVar3 = i6.c.f77861f;
                    if (gVar2.f(cVar3)) {
                        gVar2.i(cVar3, "Connection " + connection + " failed default system-table Connection test with an Exception!", e12);
                    }
                    if (thArr != null) {
                        thArr[0] = e12;
                    }
                    com.mchange.v1.db.sql.b.a(null);
                    return -1;
                }
            } catch (Throwable th2) {
                com.mchange.v1.db.sql.b.a(null);
                throw th2;
            }
        }
    };
    static final QuerylessTestRunner IS_VALID = new QuerylessTestRunner() { // from class: com.mchange.v2.c3p0.impl.DefaultConnectionTester.2
        @Override // com.mchange.v2.c3p0.impl.DefaultConnectionTester.QuerylessTestRunner
        public int activeCheckConnectionNoQuery(Connection connection, Throwable[] thArr) {
            try {
                int i11 = DefaultConnectionTester.IS_VALID_TIMEOUT;
                if (connection.isValid(i11)) {
                    return 0;
                }
                if (thArr != null) {
                    thArr[0] = new SQLException("Connection.isValid(" + i11 + ") returned false.");
                }
                return -1;
            } catch (SQLException e11) {
                if (thArr != null) {
                    thArr[0] = e11;
                }
                String sQLState = e11.getSQLState();
                if (!DefaultConnectionTester.INVALID_DB_STATES.contains(sQLState)) {
                    return -1;
                }
                i6.g gVar = DefaultConnectionTester.logger;
                i6.c cVar = i6.c.f77867l;
                if (!gVar.f(cVar)) {
                    return -8;
                }
                gVar.i(cVar, "SQL State '" + sQLState + "' of Exception which occurred during a Connection test (fallback DatabaseMetaData test) implies that the database is invalid, and the pool should refill itself with fresh Connections.", e11);
                return -8;
            } catch (Exception e12) {
                if (thArr != null) {
                    thArr[0] = e12;
                }
                return -1;
            }
        }
    };
    static final QuerylessTestRunner SWITCH = new QuerylessTestRunner() { // from class: com.mchange.v2.c3p0.impl.DefaultConnectionTester.3
        @Override // com.mchange.v2.c3p0.impl.DefaultConnectionTester.QuerylessTestRunner
        public int activeCheckConnectionNoQuery(Connection connection, Throwable[] thArr) {
            try {
                return DefaultConnectionTester.IS_VALID.activeCheckConnectionNoQuery(connection, thArr);
            } catch (AbstractMethodError unused) {
                return DefaultConnectionTester.METADATA_TABLESEARCH.activeCheckConnectionNoQuery(connection, thArr);
            }
        }
    };
    static final QuerylessTestRunner THREAD_LOCAL = new ThreadLocalQuerylessTestRunner();

    public interface QuerylessTestRunner extends Serializable {
        int activeCheckConnectionNoQuery(Connection connection, Throwable[] thArr);
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("08001");
        hashSet.add("08007");
        INVALID_DB_STATES = Collections.unmodifiableSet(hashSet);
        String strE = b6.a.m().e(IS_VALID_TIMEOUT_KEY);
        int i11 = -1;
        if (strE != null) {
            try {
                i11 = Integer.parseInt(strE);
            } catch (NumberFormatException e11) {
                if (logger.f(i6.c.f77867l)) {
                    logger.i(i6.c.f77867l, "Could not parse value set for com.mchange.v2.c3p0.impl.DefaultConnectionTester.isValidTimeout ['" + strE + "'] into int.", e11);
                }
            }
        }
        if (i11 <= 0) {
            i11 = 0;
        } else {
            i6.g gVar = logger;
            i6.c cVar = i6.c.f77864i;
            if (gVar.f(cVar)) {
                gVar.h(cVar, "Connection.isValid(...) based Connection tests will timeout and fail after " + i11 + " seconds.");
            }
        }
        IS_VALID_TIMEOUT = i11;
    }

    public DefaultConnectionTester() {
        QuerylessTestRunner querylessTestRunner = SWITCH;
        String strE = b6.a.m().e(PROP_KEY);
        if (strE == null) {
            this.querylessTestRunner = querylessTestRunner;
        } else {
            QuerylessTestRunner querylessTestRunnerReflectTestRunner = reflectTestRunner(strE.trim());
            this.querylessTestRunner = querylessTestRunnerReflectTestRunner != null ? querylessTestRunnerReflectTestRunner : querylessTestRunner;
        }
    }

    public static boolean probableInvalidDb(SQLException sQLException) {
        return INVALID_DB_STATES.contains(sQLException.getSQLState());
    }

    private static String queryInfo(String str) {
        if (str == null) {
            return "[using Connection.isValid(...) if supported, or else traditional default query]";
        }
        return "[query=" + str + "]";
    }

    private static QuerylessTestRunner reflectTestRunner(String str) {
        try {
            return str.indexOf(46) >= 0 ? (QuerylessTestRunner) Class.forName(str).newInstance() : (QuerylessTestRunner) DefaultConnectionTester.class.getDeclaredField(str).get(null);
        } catch (Exception e11) {
            i6.g gVar = logger;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Specified QuerylessTestRunner '" + str + "' could not be found or instantiated. Reverting to default 'SWITCH'", e11);
            }
            return null;
        }
    }

    @Override // com.mchange.v2.c3p0.AbstractConnectionTester, com.mchange.v2.c3p0.UnifiedConnectionTester
    public int activeCheckConnection(Connection connection, String str, Throwable[] thArr) throws Throwable {
        Statement statementCreateStatement;
        if (str == null) {
            return this.querylessTestRunner.activeCheckConnectionNoQuery(connection, thArr);
        }
        try {
            try {
                statementCreateStatement = connection.createStatement();
            } catch (SQLException e11) {
                e = e11;
                statementCreateStatement = null;
            } catch (Exception e12) {
                e = e12;
                statementCreateStatement = null;
            } catch (Throwable th2) {
                th = th2;
                com.mchange.v1.db.sql.b.a(null);
                com.mchange.v1.db.sql.c.a(null);
                throw th;
            }
            try {
                com.mchange.v1.db.sql.b.a(statementCreateStatement.executeQuery(str));
                com.mchange.v1.db.sql.c.a(statementCreateStatement);
                return 0;
            } catch (SQLException e13) {
                e = e13;
                i6.g gVar = logger;
                i6.c cVar = i6.c.f77861f;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "Connection " + connection + " failed Connection test with an Exception! [query=" + str + "]", e);
                }
                if (thArr != null) {
                    thArr[0] = e;
                }
                String sQLState = e.getSQLState();
                if (INVALID_DB_STATES.contains(sQLState)) {
                    i6.c cVar2 = i6.c.f77867l;
                    if (gVar.f(cVar2)) {
                        gVar.i(cVar2, "SQL State '" + sQLState + "' of Exception which occurred during a Connection test (test with query '" + str + "') implies that the database is invalid, and the pool should refill itself with fresh Connections.", e);
                    }
                    com.mchange.v1.db.sql.b.a(null);
                    com.mchange.v1.db.sql.c.a(statementCreateStatement);
                    return -8;
                }
                com.mchange.v1.db.sql.b.a(null);
                com.mchange.v1.db.sql.c.a(statementCreateStatement);
                return -1;
            } catch (Exception e14) {
                e = e14;
                i6.g gVar2 = logger;
                i6.c cVar3 = i6.c.f77861f;
                if (gVar2.f(cVar3)) {
                    gVar2.i(cVar3, "Connection " + connection + " failed Connection test with an Exception!", e);
                }
                if (thArr != null) {
                    thArr[0] = e;
                }
                com.mchange.v1.db.sql.b.a(null);
                com.mchange.v1.db.sql.c.a(statementCreateStatement);
                return -1;
            }
        } catch (Throwable th3) {
            th = th3;
            com.mchange.v1.db.sql.b.a(null);
            com.mchange.v1.db.sql.c.a(null);
            throw th;
        }
    }

    @Override // com.mchange.v2.c3p0.UnifiedConnectionTester, com.mchange.v2.c3p0.ConnectionTester
    public boolean equals(Object obj) {
        return obj != null && obj.getClass() == DefaultConnectionTester.class;
    }

    @Override // com.mchange.v2.c3p0.UnifiedConnectionTester, com.mchange.v2.c3p0.ConnectionTester
    public int hashCode() {
        return HASH_CODE;
    }

    @Override // com.mchange.v2.c3p0.AbstractConnectionTester, com.mchange.v2.c3p0.UnifiedConnectionTester
    public int statusOnException(Connection connection, Throwable th2, String str, Throwable[] thArr) {
        i6.g gVar = logger;
        i6.c cVar = i6.c.f77862g;
        if (gVar.f(cVar)) {
            gVar.i(cVar, "Testing a Connection in response to an Exception:", th2);
        }
        try {
            if (!(th2 instanceof SQLException)) {
                i6.c cVar2 = i6.c.f77861f;
                if (gVar.f(cVar2)) {
                    gVar.i(cVar2, "Connection test failed because test-provoking Throwable is an unexpected, non-SQLException.", th2);
                }
                if (thArr != null) {
                    thArr[0] = th2;
                }
                return -1;
            }
            String sQLState = ((SQLException) th2).getSQLState();
            if (!INVALID_DB_STATES.contains(sQLState)) {
                return activeCheckConnection(connection, str, thArr);
            }
            i6.c cVar3 = i6.c.f77867l;
            if (!gVar.f(cVar3)) {
                return -8;
            }
            gVar.i(cVar3, "SQL State '" + sQLState + "' of Exception tested by statusOnException() implies that the database is invalid, and the pool should refill itself with fresh Connections.", th2);
            return -8;
        } catch (Exception e11) {
            i6.g gVar2 = logger;
            i6.c cVar4 = i6.c.f77861f;
            if (gVar2.f(cVar4)) {
                gVar2.i(cVar4, "Connection " + connection + " failed Connection test with an Exception!", e11);
            }
            if (thArr != null) {
                thArr[0] = e11;
            }
            return -1;
        }
    }
}
