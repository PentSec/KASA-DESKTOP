package com.mchange.v2.c3p0.util;

import com.mchange.v2.c3p0.AbstractConnectionTester;
import com.mchange.v2.c3p0.impl.DefaultConnectionTester;
import i6.c;
import i6.d;
import i6.g;
import java.sql.Connection;
import java.sql.SQLException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class IsValidOnlyConnectionTester extends AbstractConnectionTester {
    static final g logger = d.e(IsValidOnlyConnectionTester.class);
    volatile boolean warned = false;

    private void checkWarn(String str) {
        if (str == null || this.warned) {
            return;
        }
        g gVar = logger;
        c cVar = c.f77867l;
        if (gVar.f(cVar)) {
            gVar.h(cVar, "preferredTestQuery or automaticTestTable has been set, which " + getClass().getSimpleName() + " does not support. preferredTestQuery and/or automaticTestTable will be ignored.");
        }
        this.warned = true;
    }

    @Override // com.mchange.v2.c3p0.AbstractConnectionTester, com.mchange.v2.c3p0.UnifiedConnectionTester
    public int activeCheckConnection(Connection connection, String str, Throwable[] thArr) {
        checkWarn(str);
        try {
            int isValidTimeout = getIsValidTimeout();
            if (connection.isValid(isValidTimeout)) {
                return 0;
            }
            if (thArr != null) {
                thArr[0] = new SQLException("Connection.isValid(" + isValidTimeout + ") returned false.");
            }
            return -1;
        } catch (SQLException e11) {
            if (thArr != null) {
                thArr[0] = e11;
            }
            boolean zProbableInvalidDb = DefaultConnectionTester.probableInvalidDb(e11);
            g gVar = logger;
            c cVar = c.f77867l;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "SQL State '" + e11.getSQLState() + "' of Exception tested by activeCheckConnection(...) implies that the database is invalid, and the pool should refill itself with fresh Connections.", e11);
            }
            return zProbableInvalidDb ? -8 : -1;
        } catch (Exception e12) {
            if (thArr != null) {
                thArr[0] = e12;
            }
            g gVar2 = logger;
            c cVar2 = c.f77867l;
            if (gVar2.f(cVar2)) {
                gVar2.i(cVar2, "Unexpected non-SQLException thrown in Connection test. Reporting Connection invalid.", e12);
            }
            return -1;
        }
    }

    protected abstract int getIsValidTimeout();

    @Override // com.mchange.v2.c3p0.AbstractConnectionTester, com.mchange.v2.c3p0.UnifiedConnectionTester
    public int statusOnException(Connection connection, Throwable th2, String str, Throwable[] thArr) {
        checkWarn(str);
        try {
            if (!(th2 instanceof SQLException)) {
                g gVar = logger;
                c cVar = c.f77861f;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "Connection test failed because test-provoking Throwable is an unexpected, non-SQLException.", th2);
                }
                if (thArr != null) {
                    thArr[0] = th2;
                }
                return -1;
            }
            if (!DefaultConnectionTester.probableInvalidDb((SQLException) th2)) {
                return activeCheckConnection(connection, str, thArr);
            }
            g gVar2 = logger;
            c cVar2 = c.f77867l;
            if (!gVar2.f(cVar2)) {
                return -8;
            }
            gVar2.i(cVar2, "SQL State of SQLException tested by statusOnException() implies that the database is invalid, and the pool should refill itself with fresh Connections.", th2);
            return -8;
        } catch (Exception e11) {
            g gVar3 = logger;
            c cVar3 = c.f77861f;
            if (gVar3.f(cVar3)) {
                gVar3.i(cVar3, "Connection " + connection + " failed Connection test with an Exception!", e11);
            }
            if (thArr != null) {
                thArr[0] = e11;
            }
            return -1;
        }
    }
}
