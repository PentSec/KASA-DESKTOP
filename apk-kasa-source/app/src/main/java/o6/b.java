package o6;

import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.NClob;
import java.sql.PreparedStatement;
import java.sql.SQLClientInfoException;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Savepoint;
import java.sql.Statement;
import java.sql.Struct;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: FilterConnection.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements Connection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Connection f83940a;

    public b() {
    }

    public b(Connection connection) {
        a(connection);
    }

    private void a(Connection connection) {
        this.f83940a = connection;
    }

    @Override // java.sql.Connection
    public void clearWarnings() throws SQLException {
        this.f83940a.clearWarnings();
    }

    @Override // java.sql.Connection, java.lang.AutoCloseable
    public void close() throws SQLException {
        this.f83940a.close();
    }

    @Override // java.sql.Connection
    public void commit() throws SQLException {
        this.f83940a.commit();
    }

    @Override // java.sql.Connection
    public Array createArrayOf(String str, Object[] objArr) throws SQLException {
        return this.f83940a.createArrayOf(str, objArr);
    }

    @Override // java.sql.Connection
    public Blob createBlob() throws SQLException {
        return this.f83940a.createBlob();
    }

    @Override // java.sql.Connection
    public Clob createClob() throws SQLException {
        return this.f83940a.createClob();
    }

    @Override // java.sql.Connection
    public NClob createNClob() throws SQLException {
        return this.f83940a.createNClob();
    }

    @Override // java.sql.Connection
    public SQLXML createSQLXML() throws SQLException {
        return this.f83940a.createSQLXML();
    }

    @Override // java.sql.Connection
    public Statement createStatement(int i11, int i12, int i13) throws SQLException {
        return this.f83940a.createStatement(i11, i12, i13);
    }

    @Override // java.sql.Connection
    public Struct createStruct(String str, Object[] objArr) throws SQLException {
        return this.f83940a.createStruct(str, objArr);
    }

    @Override // java.sql.Connection
    public boolean getAutoCommit() throws SQLException {
        return this.f83940a.getAutoCommit();
    }

    @Override // java.sql.Connection
    public String getCatalog() throws SQLException {
        return this.f83940a.getCatalog();
    }

    @Override // java.sql.Connection
    public String getClientInfo(String str) throws SQLException {
        return this.f83940a.getClientInfo(str);
    }

    @Override // java.sql.Connection
    public int getHoldability() throws SQLException {
        return this.f83940a.getHoldability();
    }

    @Override // java.sql.Connection
    public DatabaseMetaData getMetaData() throws SQLException {
        return this.f83940a.getMetaData();
    }

    @Override // java.sql.Connection
    public int getTransactionIsolation() throws SQLException {
        return this.f83940a.getTransactionIsolation();
    }

    @Override // java.sql.Connection
    public Map getTypeMap() throws SQLException {
        return this.f83940a.getTypeMap();
    }

    @Override // java.sql.Connection
    public SQLWarning getWarnings() throws SQLException {
        return this.f83940a.getWarnings();
    }

    @Override // java.sql.Connection
    public boolean isClosed() throws SQLException {
        return this.f83940a.isClosed();
    }

    @Override // java.sql.Connection
    public boolean isReadOnly() throws SQLException {
        return this.f83940a.isReadOnly();
    }

    @Override // java.sql.Connection
    public boolean isValid(int i11) throws SQLException {
        return this.f83940a.isValid(i11);
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class cls) throws SQLException {
        return this.f83940a.isWrapperFor(cls);
    }

    @Override // java.sql.Connection
    public String nativeSQL(String str) throws SQLException {
        return this.f83940a.nativeSQL(str);
    }

    @Override // java.sql.Connection
    public CallableStatement prepareCall(String str, int i11, int i12, int i13) throws SQLException {
        return this.f83940a.prepareCall(str, i11, i12, i13);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int i11, int i12, int i13) throws SQLException {
        return this.f83940a.prepareStatement(str, i11, i12, i13);
    }

    @Override // java.sql.Connection
    public void releaseSavepoint(Savepoint savepoint) throws SQLException {
        this.f83940a.releaseSavepoint(savepoint);
    }

    @Override // java.sql.Connection
    public void rollback() throws SQLException {
        this.f83940a.rollback();
    }

    @Override // java.sql.Connection
    public void setAutoCommit(boolean z11) throws SQLException {
        this.f83940a.setAutoCommit(z11);
    }

    @Override // java.sql.Connection
    public void setCatalog(String str) throws SQLException {
        this.f83940a.setCatalog(str);
    }

    @Override // java.sql.Connection
    public void setClientInfo(String str, String str2) throws SQLClientInfoException {
        this.f83940a.setClientInfo(str, str2);
    }

    @Override // java.sql.Connection
    public void setHoldability(int i11) throws SQLException {
        this.f83940a.setHoldability(i11);
    }

    @Override // java.sql.Connection
    public void setReadOnly(boolean z11) throws SQLException {
        this.f83940a.setReadOnly(z11);
    }

    @Override // java.sql.Connection
    public Savepoint setSavepoint() throws SQLException {
        return this.f83940a.setSavepoint();
    }

    @Override // java.sql.Connection
    public void setTransactionIsolation(int i11) throws SQLException {
        this.f83940a.setTransactionIsolation(i11);
    }

    @Override // java.sql.Connection
    public void setTypeMap(Map map) throws SQLException {
        this.f83940a.setTypeMap(map);
    }

    @Override // java.sql.Wrapper
    public Object unwrap(Class cls) throws SQLException {
        return this.f83940a.unwrap(cls);
    }

    @Override // java.sql.Connection
    public Statement createStatement(int i11, int i12) throws SQLException {
        return this.f83940a.createStatement(i11, i12);
    }

    @Override // java.sql.Connection
    public Properties getClientInfo() throws SQLException {
        return this.f83940a.getClientInfo();
    }

    @Override // java.sql.Connection
    public CallableStatement prepareCall(String str, int i11, int i12) throws SQLException {
        return this.f83940a.prepareCall(str, i11, i12);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int i11) throws SQLException {
        return this.f83940a.prepareStatement(str, i11);
    }

    @Override // java.sql.Connection
    public void rollback(Savepoint savepoint) throws SQLException {
        this.f83940a.rollback(savepoint);
    }

    @Override // java.sql.Connection
    public void setClientInfo(Properties properties) throws SQLClientInfoException {
        this.f83940a.setClientInfo(properties);
    }

    @Override // java.sql.Connection
    public Savepoint setSavepoint(String str) throws SQLException {
        return this.f83940a.setSavepoint(str);
    }

    @Override // java.sql.Connection
    public Statement createStatement() throws SQLException {
        return this.f83940a.createStatement();
    }

    @Override // java.sql.Connection
    public CallableStatement prepareCall(String str) throws SQLException {
        return this.f83940a.prepareCall(str);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int[] iArr) throws SQLException {
        return this.f83940a.prepareStatement(str, iArr);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, String[] strArr) throws SQLException {
        return this.f83940a.prepareStatement(str, strArr);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str) throws SQLException {
        return this.f83940a.prepareStatement(str);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int i11, int i12) throws SQLException {
        return this.f83940a.prepareStatement(str, i11, i12);
    }
}
