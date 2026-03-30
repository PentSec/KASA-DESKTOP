package o6;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Statement;

/* JADX INFO: compiled from: FilterStatement.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f implements Statement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Statement f83944a;

    public f(Statement statement) {
        a(statement);
    }

    private void a(Statement statement) {
        this.f83944a = statement;
    }

    @Override // java.sql.Statement
    public void addBatch(String str) throws SQLException {
        this.f83944a.addBatch(str);
    }

    @Override // java.sql.Statement
    public void cancel() throws SQLException {
        this.f83944a.cancel();
    }

    @Override // java.sql.Statement
    public void clearBatch() throws SQLException {
        this.f83944a.clearBatch();
    }

    @Override // java.sql.Statement
    public void clearWarnings() throws SQLException {
        this.f83944a.clearWarnings();
    }

    @Override // java.sql.Statement
    public boolean execute(String str, int i11) throws SQLException {
        return this.f83944a.execute(str, i11);
    }

    @Override // java.sql.Statement
    public int[] executeBatch() throws SQLException {
        return this.f83944a.executeBatch();
    }

    @Override // java.sql.Statement
    public ResultSet executeQuery(String str) throws SQLException {
        return this.f83944a.executeQuery(str);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, int[] iArr) throws SQLException {
        return this.f83944a.executeUpdate(str, iArr);
    }

    @Override // java.sql.Statement
    public int getFetchDirection() throws SQLException {
        return this.f83944a.getFetchDirection();
    }

    @Override // java.sql.Statement
    public int getFetchSize() throws SQLException {
        return this.f83944a.getFetchSize();
    }

    @Override // java.sql.Statement
    public ResultSet getGeneratedKeys() throws SQLException {
        return this.f83944a.getGeneratedKeys();
    }

    @Override // java.sql.Statement
    public int getMaxFieldSize() throws SQLException {
        return this.f83944a.getMaxFieldSize();
    }

    @Override // java.sql.Statement
    public int getMaxRows() throws SQLException {
        return this.f83944a.getMaxRows();
    }

    @Override // java.sql.Statement
    public boolean getMoreResults() throws SQLException {
        return this.f83944a.getMoreResults();
    }

    @Override // java.sql.Statement
    public int getQueryTimeout() throws SQLException {
        return this.f83944a.getQueryTimeout();
    }

    @Override // java.sql.Statement
    public ResultSet getResultSet() throws SQLException {
        return this.f83944a.getResultSet();
    }

    @Override // java.sql.Statement
    public int getResultSetConcurrency() throws SQLException {
        return this.f83944a.getResultSetConcurrency();
    }

    @Override // java.sql.Statement
    public int getResultSetHoldability() throws SQLException {
        return this.f83944a.getResultSetHoldability();
    }

    @Override // java.sql.Statement
    public int getResultSetType() throws SQLException {
        return this.f83944a.getResultSetType();
    }

    @Override // java.sql.Statement
    public int getUpdateCount() throws SQLException {
        return this.f83944a.getUpdateCount();
    }

    @Override // java.sql.Statement
    public SQLWarning getWarnings() throws SQLException {
        return this.f83944a.getWarnings();
    }

    @Override // java.sql.Statement
    public boolean isClosed() throws SQLException {
        return this.f83944a.isClosed();
    }

    @Override // java.sql.Statement
    public boolean isPoolable() throws SQLException {
        return this.f83944a.isPoolable();
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class cls) throws SQLException {
        return this.f83944a.isWrapperFor(cls);
    }

    @Override // java.sql.Statement
    public void setCursorName(String str) throws SQLException {
        this.f83944a.setCursorName(str);
    }

    @Override // java.sql.Statement
    public void setEscapeProcessing(boolean z11) throws SQLException {
        this.f83944a.setEscapeProcessing(z11);
    }

    @Override // java.sql.Statement
    public void setFetchDirection(int i11) throws SQLException {
        this.f83944a.setFetchDirection(i11);
    }

    @Override // java.sql.Statement
    public void setFetchSize(int i11) throws SQLException {
        this.f83944a.setFetchSize(i11);
    }

    @Override // java.sql.Statement
    public void setMaxFieldSize(int i11) throws SQLException {
        this.f83944a.setMaxFieldSize(i11);
    }

    @Override // java.sql.Statement
    public void setMaxRows(int i11) throws SQLException {
        this.f83944a.setMaxRows(i11);
    }

    @Override // java.sql.Statement
    public void setPoolable(boolean z11) throws SQLException {
        this.f83944a.setPoolable(z11);
    }

    @Override // java.sql.Statement
    public void setQueryTimeout(int i11) throws SQLException {
        this.f83944a.setQueryTimeout(i11);
    }

    @Override // java.sql.Wrapper
    public Object unwrap(Class cls) throws SQLException {
        return this.f83944a.unwrap(cls);
    }

    @Override // java.sql.Statement
    public boolean execute(String str, String[] strArr) throws SQLException {
        return this.f83944a.execute(str, strArr);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, String[] strArr) throws SQLException {
        return this.f83944a.executeUpdate(str, strArr);
    }

    @Override // java.sql.Statement
    public boolean getMoreResults(int i11) throws SQLException {
        return this.f83944a.getMoreResults(i11);
    }

    @Override // java.sql.Statement
    public boolean execute(String str) throws SQLException {
        return this.f83944a.execute(str);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str) throws SQLException {
        return this.f83944a.executeUpdate(str);
    }

    @Override // java.sql.Statement
    public boolean execute(String str, int[] iArr) throws SQLException {
        return this.f83944a.execute(str, iArr);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, int i11) throws SQLException {
        return this.f83944a.executeUpdate(str, i11);
    }
}
