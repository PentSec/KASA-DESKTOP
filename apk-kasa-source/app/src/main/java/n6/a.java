package n6;

import com.mchange.lang.b;
import h6.e;
import i6.c;
import i6.d;
import i6.g;
import java.sql.ClientInfoStatus;
import java.sql.SQLClientInfoException;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Map;

/* JADX INFO: compiled from: SqlUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g f83188a = d.e(a.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final DateFormat f83189b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSS");

    private a() {
    }

    public static SQLClientInfoException a(Throwable th2) {
        if (th2 instanceof SQLClientInfoException) {
            return (SQLClientInfoException) th2;
        }
        if (th2.getCause() instanceof SQLClientInfoException) {
            return (SQLClientInfoException) th2.getCause();
        }
        if (!(th2 instanceof SQLException)) {
            return new SQLClientInfoException(th2.getMessage(), (Map<String, ClientInfoStatus>) null, th2);
        }
        SQLException sQLException = (SQLException) th2;
        return new SQLClientInfoException(sQLException.getMessage(), sQLException.getSQLState(), sQLException.getErrorCode(), null, th2);
    }

    public static SQLException b(String str, String str2, Throwable th2) {
        if (!(th2 instanceof SQLException)) {
            g gVar = f83188a;
            c cVar = c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Converting Throwable to SQLException...", th2);
            }
            if (str == null) {
                str = "An SQLException was provoked by the following failure: " + th2.toString();
            }
            if (e.c()) {
                SQLException sQLException = new SQLException(str);
                sQLException.initCause(th2);
                return sQLException;
            }
            return new SQLException(str + System.getProperty("line.separator") + "[Cause: " + b.a(th2) + ']', str2);
        }
        g gVar2 = f83188a;
        c cVar2 = c.f77862g;
        if (gVar2.f(cVar2)) {
            SQLException nextException = (SQLException) th2;
            StringBuffer stringBuffer = new StringBuffer(255);
            stringBuffer.append("Attempted to convert SQLException to SQLException. Leaving it alone.");
            stringBuffer.append(" [SQLState: ");
            stringBuffer.append(nextException.getSQLState());
            stringBuffer.append("; errorCode: ");
            stringBuffer.append(nextException.getErrorCode());
            stringBuffer.append(']');
            if (str != null) {
                stringBuffer.append(" Ignoring suggested message: '" + str + "'.");
            }
            gVar2.i(cVar2, stringBuffer.toString(), th2);
            while (true) {
                nextException = nextException.getNextException();
                if (nextException == null) {
                    break;
                }
                f83188a.i(c.f77862g, "Nested SQLException or SQLWarning: ", nextException);
            }
        }
        return (SQLException) th2;
    }

    public static SQLException c(String str, Throwable th2) {
        return b(str, null, th2);
    }

    public static SQLException d(Throwable th2) {
        return c(null, th2);
    }
}
