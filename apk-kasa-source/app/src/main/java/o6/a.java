package o6;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Date;
import java.sql.NClob;
import java.sql.ParameterMetaData;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Map;

/* JADX INFO: compiled from: FilterCallableStatement.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements CallableStatement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected CallableStatement f83939a;

    public a(CallableStatement callableStatement) {
        a(callableStatement);
    }

    private void a(CallableStatement callableStatement) {
        this.f83939a = callableStatement;
    }

    @Override // java.sql.PreparedStatement
    public void addBatch() throws SQLException {
        this.f83939a.addBatch();
    }

    @Override // java.sql.Statement
    public void cancel() throws SQLException {
        this.f83939a.cancel();
    }

    @Override // java.sql.Statement
    public void clearBatch() throws SQLException {
        this.f83939a.clearBatch();
    }

    @Override // java.sql.PreparedStatement
    public void clearParameters() throws SQLException {
        this.f83939a.clearParameters();
    }

    @Override // java.sql.Statement
    public void clearWarnings() throws SQLException {
        this.f83939a.clearWarnings();
    }

    @Override // java.sql.PreparedStatement
    public boolean execute() throws SQLException {
        return this.f83939a.execute();
    }

    @Override // java.sql.Statement
    public int[] executeBatch() throws SQLException {
        return this.f83939a.executeBatch();
    }

    @Override // java.sql.PreparedStatement
    public ResultSet executeQuery() throws SQLException {
        return this.f83939a.executeQuery();
    }

    @Override // java.sql.PreparedStatement
    public int executeUpdate() throws SQLException {
        return this.f83939a.executeUpdate();
    }

    @Override // java.sql.CallableStatement
    public Array getArray(int i11) throws SQLException {
        return this.f83939a.getArray(i11);
    }

    @Override // java.sql.CallableStatement
    public BigDecimal getBigDecimal(int i11, int i12) throws SQLException {
        return this.f83939a.getBigDecimal(i11, i12);
    }

    @Override // java.sql.CallableStatement
    public Blob getBlob(int i11) throws SQLException {
        return this.f83939a.getBlob(i11);
    }

    @Override // java.sql.CallableStatement
    public boolean getBoolean(String str) throws SQLException {
        return this.f83939a.getBoolean(str);
    }

    @Override // java.sql.CallableStatement
    public byte getByte(String str) throws SQLException {
        return this.f83939a.getByte(str);
    }

    @Override // java.sql.CallableStatement
    public byte[] getBytes(int i11) throws SQLException {
        return this.f83939a.getBytes(i11);
    }

    @Override // java.sql.CallableStatement
    public Reader getCharacterStream(int i11) throws SQLException {
        return this.f83939a.getCharacterStream(i11);
    }

    @Override // java.sql.CallableStatement
    public Clob getClob(int i11) throws SQLException {
        return this.f83939a.getClob(i11);
    }

    @Override // java.sql.CallableStatement
    public Date getDate(int i11, Calendar calendar) throws SQLException {
        return this.f83939a.getDate(i11, calendar);
    }

    @Override // java.sql.CallableStatement
    public double getDouble(String str) throws SQLException {
        return this.f83939a.getDouble(str);
    }

    @Override // java.sql.Statement
    public int getFetchDirection() throws SQLException {
        return this.f83939a.getFetchDirection();
    }

    @Override // java.sql.Statement
    public int getFetchSize() throws SQLException {
        return this.f83939a.getFetchSize();
    }

    @Override // java.sql.CallableStatement
    public float getFloat(int i11) throws SQLException {
        return this.f83939a.getFloat(i11);
    }

    @Override // java.sql.Statement
    public ResultSet getGeneratedKeys() throws SQLException {
        return this.f83939a.getGeneratedKeys();
    }

    @Override // java.sql.CallableStatement
    public int getInt(int i11) throws SQLException {
        return this.f83939a.getInt(i11);
    }

    @Override // java.sql.CallableStatement
    public long getLong(int i11) throws SQLException {
        return this.f83939a.getLong(i11);
    }

    @Override // java.sql.Statement
    public int getMaxFieldSize() throws SQLException {
        return this.f83939a.getMaxFieldSize();
    }

    @Override // java.sql.Statement
    public int getMaxRows() throws SQLException {
        return this.f83939a.getMaxRows();
    }

    @Override // java.sql.PreparedStatement
    public ResultSetMetaData getMetaData() throws SQLException {
        return this.f83939a.getMetaData();
    }

    @Override // java.sql.Statement
    public boolean getMoreResults() throws SQLException {
        return this.f83939a.getMoreResults();
    }

    @Override // java.sql.CallableStatement
    public Reader getNCharacterStream(int i11) throws SQLException {
        return this.f83939a.getNCharacterStream(i11);
    }

    @Override // java.sql.CallableStatement
    public NClob getNClob(String str) throws SQLException {
        return this.f83939a.getNClob(str);
    }

    @Override // java.sql.CallableStatement
    public String getNString(int i11) throws SQLException {
        return this.f83939a.getNString(i11);
    }

    @Override // java.sql.CallableStatement
    public Object getObject(String str) throws SQLException {
        return this.f83939a.getObject(str);
    }

    @Override // java.sql.PreparedStatement
    public ParameterMetaData getParameterMetaData() throws SQLException {
        return this.f83939a.getParameterMetaData();
    }

    @Override // java.sql.Statement
    public int getQueryTimeout() throws SQLException {
        return this.f83939a.getQueryTimeout();
    }

    @Override // java.sql.CallableStatement
    public Ref getRef(int i11) throws SQLException {
        return this.f83939a.getRef(i11);
    }

    @Override // java.sql.Statement
    public ResultSet getResultSet() throws SQLException {
        return this.f83939a.getResultSet();
    }

    @Override // java.sql.Statement
    public int getResultSetConcurrency() throws SQLException {
        return this.f83939a.getResultSetConcurrency();
    }

    @Override // java.sql.Statement
    public int getResultSetHoldability() throws SQLException {
        return this.f83939a.getResultSetHoldability();
    }

    @Override // java.sql.Statement
    public int getResultSetType() throws SQLException {
        return this.f83939a.getResultSetType();
    }

    @Override // java.sql.CallableStatement
    public RowId getRowId(String str) throws SQLException {
        return this.f83939a.getRowId(str);
    }

    @Override // java.sql.CallableStatement
    public SQLXML getSQLXML(String str) throws SQLException {
        return this.f83939a.getSQLXML(str);
    }

    @Override // java.sql.CallableStatement
    public short getShort(String str) throws SQLException {
        return this.f83939a.getShort(str);
    }

    @Override // java.sql.CallableStatement
    public String getString(String str) throws SQLException {
        return this.f83939a.getString(str);
    }

    @Override // java.sql.CallableStatement
    public Time getTime(String str) throws SQLException {
        return this.f83939a.getTime(str);
    }

    @Override // java.sql.CallableStatement
    public Timestamp getTimestamp(String str, Calendar calendar) throws SQLException {
        return this.f83939a.getTimestamp(str, calendar);
    }

    @Override // java.sql.CallableStatement
    public URL getURL(int i11) throws SQLException {
        return this.f83939a.getURL(i11);
    }

    @Override // java.sql.Statement
    public int getUpdateCount() throws SQLException {
        return this.f83939a.getUpdateCount();
    }

    @Override // java.sql.Statement
    public SQLWarning getWarnings() throws SQLException {
        return this.f83939a.getWarnings();
    }

    @Override // java.sql.Statement
    public boolean isClosed() throws SQLException {
        return this.f83939a.isClosed();
    }

    @Override // java.sql.Statement
    public boolean isPoolable() throws SQLException {
        return this.f83939a.isPoolable();
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class cls) throws SQLException {
        return this.f83939a.isWrapperFor(cls);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(String str, int i11, String str2) throws SQLException {
        this.f83939a.registerOutParameter(str, i11, str2);
    }

    @Override // java.sql.PreparedStatement
    public void setArray(int i11, Array array) throws SQLException {
        this.f83939a.setArray(i11, array);
    }

    @Override // java.sql.CallableStatement
    public void setAsciiStream(String str, InputStream inputStream) throws SQLException {
        this.f83939a.setAsciiStream(str, inputStream);
    }

    @Override // java.sql.CallableStatement
    public void setBigDecimal(String str, BigDecimal bigDecimal) throws SQLException {
        this.f83939a.setBigDecimal(str, bigDecimal);
    }

    @Override // java.sql.CallableStatement
    public void setBinaryStream(String str, InputStream inputStream) throws SQLException {
        this.f83939a.setBinaryStream(str, inputStream);
    }

    @Override // java.sql.CallableStatement
    public void setBlob(String str, Blob blob) throws SQLException {
        this.f83939a.setBlob(str, blob);
    }

    @Override // java.sql.CallableStatement
    public void setBoolean(String str, boolean z11) throws SQLException {
        this.f83939a.setBoolean(str, z11);
    }

    @Override // java.sql.CallableStatement
    public void setByte(String str, byte b11) throws SQLException {
        this.f83939a.setByte(str, b11);
    }

    @Override // java.sql.CallableStatement
    public void setBytes(String str, byte[] bArr) throws SQLException {
        this.f83939a.setBytes(str, bArr);
    }

    @Override // java.sql.CallableStatement
    public void setCharacterStream(String str, Reader reader, long j11) throws SQLException {
        this.f83939a.setCharacterStream(str, reader, j11);
    }

    @Override // java.sql.CallableStatement
    public void setClob(String str, Reader reader) throws SQLException {
        this.f83939a.setClob(str, reader);
    }

    @Override // java.sql.Statement
    public void setCursorName(String str) throws SQLException {
        this.f83939a.setCursorName(str);
    }

    @Override // java.sql.CallableStatement
    public void setDate(String str, Date date, Calendar calendar) throws SQLException {
        this.f83939a.setDate(str, date, calendar);
    }

    @Override // java.sql.CallableStatement
    public void setDouble(String str, double d11) throws SQLException {
        this.f83939a.setDouble(str, d11);
    }

    @Override // java.sql.Statement
    public void setEscapeProcessing(boolean z11) throws SQLException {
        this.f83939a.setEscapeProcessing(z11);
    }

    @Override // java.sql.Statement
    public void setFetchDirection(int i11) throws SQLException {
        this.f83939a.setFetchDirection(i11);
    }

    @Override // java.sql.Statement
    public void setFetchSize(int i11) throws SQLException {
        this.f83939a.setFetchSize(i11);
    }

    @Override // java.sql.CallableStatement
    public void setFloat(String str, float f11) throws SQLException {
        this.f83939a.setFloat(str, f11);
    }

    @Override // java.sql.CallableStatement
    public void setInt(String str, int i11) throws SQLException {
        this.f83939a.setInt(str, i11);
    }

    @Override // java.sql.CallableStatement
    public void setLong(String str, long j11) throws SQLException {
        this.f83939a.setLong(str, j11);
    }

    @Override // java.sql.Statement
    public void setMaxFieldSize(int i11) throws SQLException {
        this.f83939a.setMaxFieldSize(i11);
    }

    @Override // java.sql.Statement
    public void setMaxRows(int i11) throws SQLException {
        this.f83939a.setMaxRows(i11);
    }

    @Override // java.sql.CallableStatement
    public void setNCharacterStream(String str, Reader reader) throws SQLException {
        this.f83939a.setNCharacterStream(str, reader);
    }

    @Override // java.sql.CallableStatement
    public void setNClob(String str, Reader reader, long j11) throws SQLException {
        this.f83939a.setNClob(str, reader, j11);
    }

    @Override // java.sql.CallableStatement
    public void setNString(String str, String str2) throws SQLException {
        this.f83939a.setNString(str, str2);
    }

    @Override // java.sql.CallableStatement
    public void setNull(String str, int i11, String str2) throws SQLException {
        this.f83939a.setNull(str, i11, str2);
    }

    @Override // java.sql.CallableStatement
    public void setObject(String str, Object obj) throws SQLException {
        this.f83939a.setObject(str, obj);
    }

    @Override // java.sql.Statement
    public void setPoolable(boolean z11) throws SQLException {
        this.f83939a.setPoolable(z11);
    }

    @Override // java.sql.Statement
    public void setQueryTimeout(int i11) throws SQLException {
        this.f83939a.setQueryTimeout(i11);
    }

    @Override // java.sql.PreparedStatement
    public void setRef(int i11, Ref ref) throws SQLException {
        this.f83939a.setRef(i11, ref);
    }

    @Override // java.sql.CallableStatement
    public void setRowId(String str, RowId rowId) throws SQLException {
        this.f83939a.setRowId(str, rowId);
    }

    @Override // java.sql.CallableStatement
    public void setSQLXML(String str, SQLXML sqlxml) throws SQLException {
        this.f83939a.setSQLXML(str, sqlxml);
    }

    @Override // java.sql.CallableStatement
    public void setShort(String str, short s11) throws SQLException {
        this.f83939a.setShort(str, s11);
    }

    @Override // java.sql.CallableStatement
    public void setString(String str, String str2) throws SQLException {
        this.f83939a.setString(str, str2);
    }

    @Override // java.sql.CallableStatement
    public void setTime(String str, Time time, Calendar calendar) throws SQLException {
        this.f83939a.setTime(str, time, calendar);
    }

    @Override // java.sql.CallableStatement
    public void setTimestamp(String str, Timestamp timestamp) throws SQLException {
        this.f83939a.setTimestamp(str, timestamp);
    }

    @Override // java.sql.CallableStatement
    public void setURL(String str, URL url) throws SQLException {
        this.f83939a.setURL(str, url);
    }

    @Override // java.sql.PreparedStatement
    public void setUnicodeStream(int i11, InputStream inputStream, int i12) throws SQLException {
        this.f83939a.setUnicodeStream(i11, inputStream, i12);
    }

    @Override // java.sql.Wrapper
    public Object unwrap(Class cls) throws SQLException {
        return this.f83939a.unwrap(cls);
    }

    @Override // java.sql.CallableStatement
    public boolean wasNull() throws SQLException {
        return this.f83939a.wasNull();
    }

    @Override // java.sql.Statement
    public void addBatch(String str) throws SQLException {
        this.f83939a.addBatch(str);
    }

    @Override // java.sql.Statement
    public boolean execute(String str, int i11) throws SQLException {
        return this.f83939a.execute(str, i11);
    }

    @Override // java.sql.Statement
    public ResultSet executeQuery(String str) throws SQLException {
        return this.f83939a.executeQuery(str);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, int[] iArr) throws SQLException {
        return this.f83939a.executeUpdate(str, iArr);
    }

    @Override // java.sql.CallableStatement
    public Array getArray(String str) throws SQLException {
        return this.f83939a.getArray(str);
    }

    @Override // java.sql.CallableStatement
    public BigDecimal getBigDecimal(String str) throws SQLException {
        return this.f83939a.getBigDecimal(str);
    }

    @Override // java.sql.CallableStatement
    public Blob getBlob(String str) throws SQLException {
        return this.f83939a.getBlob(str);
    }

    @Override // java.sql.CallableStatement
    public boolean getBoolean(int i11) throws SQLException {
        return this.f83939a.getBoolean(i11);
    }

    @Override // java.sql.CallableStatement
    public byte getByte(int i11) throws SQLException {
        return this.f83939a.getByte(i11);
    }

    @Override // java.sql.CallableStatement
    public byte[] getBytes(String str) throws SQLException {
        return this.f83939a.getBytes(str);
    }

    @Override // java.sql.CallableStatement
    public Reader getCharacterStream(String str) throws SQLException {
        return this.f83939a.getCharacterStream(str);
    }

    @Override // java.sql.CallableStatement
    public Clob getClob(String str) throws SQLException {
        return this.f83939a.getClob(str);
    }

    @Override // java.sql.CallableStatement
    public Date getDate(int i11) throws SQLException {
        return this.f83939a.getDate(i11);
    }

    @Override // java.sql.CallableStatement
    public double getDouble(int i11) throws SQLException {
        return this.f83939a.getDouble(i11);
    }

    @Override // java.sql.CallableStatement
    public float getFloat(String str) throws SQLException {
        return this.f83939a.getFloat(str);
    }

    @Override // java.sql.CallableStatement
    public int getInt(String str) throws SQLException {
        return this.f83939a.getInt(str);
    }

    @Override // java.sql.CallableStatement
    public long getLong(String str) throws SQLException {
        return this.f83939a.getLong(str);
    }

    @Override // java.sql.Statement
    public boolean getMoreResults(int i11) throws SQLException {
        return this.f83939a.getMoreResults(i11);
    }

    @Override // java.sql.CallableStatement
    public Reader getNCharacterStream(String str) throws SQLException {
        return this.f83939a.getNCharacterStream(str);
    }

    @Override // java.sql.CallableStatement
    public NClob getNClob(int i11) throws SQLException {
        return this.f83939a.getNClob(i11);
    }

    @Override // java.sql.CallableStatement
    public String getNString(String str) throws SQLException {
        return this.f83939a.getNString(str);
    }

    @Override // java.sql.CallableStatement
    public Object getObject(String str, Map map) throws SQLException {
        return this.f83939a.getObject(str, (Map<String, Class<?>>) map);
    }

    @Override // java.sql.CallableStatement
    public Ref getRef(String str) throws SQLException {
        return this.f83939a.getRef(str);
    }

    @Override // java.sql.CallableStatement
    public RowId getRowId(int i11) throws SQLException {
        return this.f83939a.getRowId(i11);
    }

    @Override // java.sql.CallableStatement
    public SQLXML getSQLXML(int i11) throws SQLException {
        return this.f83939a.getSQLXML(i11);
    }

    @Override // java.sql.CallableStatement
    public short getShort(int i11) throws SQLException {
        return this.f83939a.getShort(i11);
    }

    @Override // java.sql.CallableStatement
    public String getString(int i11) throws SQLException {
        return this.f83939a.getString(i11);
    }

    @Override // java.sql.CallableStatement
    public Time getTime(int i11) throws SQLException {
        return this.f83939a.getTime(i11);
    }

    @Override // java.sql.CallableStatement
    public Timestamp getTimestamp(int i11) throws SQLException {
        return this.f83939a.getTimestamp(i11);
    }

    @Override // java.sql.CallableStatement
    public URL getURL(String str) throws SQLException {
        return this.f83939a.getURL(str);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(int i11, int i12) throws SQLException {
        this.f83939a.registerOutParameter(i11, i12);
    }

    @Override // java.sql.CallableStatement
    public void setAsciiStream(String str, InputStream inputStream, long j11) throws SQLException {
        this.f83939a.setAsciiStream(str, inputStream, j11);
    }

    @Override // java.sql.PreparedStatement
    public void setBigDecimal(int i11, BigDecimal bigDecimal) throws SQLException {
        this.f83939a.setBigDecimal(i11, bigDecimal);
    }

    @Override // java.sql.CallableStatement
    public void setBinaryStream(String str, InputStream inputStream, int i11) throws SQLException {
        this.f83939a.setBinaryStream(str, inputStream, i11);
    }

    @Override // java.sql.CallableStatement
    public void setBlob(String str, InputStream inputStream, long j11) throws SQLException {
        this.f83939a.setBlob(str, inputStream, j11);
    }

    @Override // java.sql.PreparedStatement
    public void setBoolean(int i11, boolean z11) throws SQLException {
        this.f83939a.setBoolean(i11, z11);
    }

    @Override // java.sql.PreparedStatement
    public void setByte(int i11, byte b11) throws SQLException {
        this.f83939a.setByte(i11, b11);
    }

    @Override // java.sql.PreparedStatement
    public void setBytes(int i11, byte[] bArr) throws SQLException {
        this.f83939a.setBytes(i11, bArr);
    }

    @Override // java.sql.CallableStatement
    public void setCharacterStream(String str, Reader reader) throws SQLException {
        this.f83939a.setCharacterStream(str, reader);
    }

    @Override // java.sql.CallableStatement
    public void setClob(String str, Clob clob) throws SQLException {
        this.f83939a.setClob(str, clob);
    }

    @Override // java.sql.CallableStatement
    public void setDate(String str, Date date) throws SQLException {
        this.f83939a.setDate(str, date);
    }

    @Override // java.sql.PreparedStatement
    public void setDouble(int i11, double d11) throws SQLException {
        this.f83939a.setDouble(i11, d11);
    }

    @Override // java.sql.PreparedStatement
    public void setFloat(int i11, float f11) throws SQLException {
        this.f83939a.setFloat(i11, f11);
    }

    @Override // java.sql.PreparedStatement
    public void setInt(int i11, int i12) throws SQLException {
        this.f83939a.setInt(i11, i12);
    }

    @Override // java.sql.PreparedStatement
    public void setLong(int i11, long j11) throws SQLException {
        this.f83939a.setLong(i11, j11);
    }

    @Override // java.sql.CallableStatement
    public void setNCharacterStream(String str, Reader reader, long j11) throws SQLException {
        this.f83939a.setNCharacterStream(str, reader, j11);
    }

    @Override // java.sql.CallableStatement
    public void setNClob(String str, NClob nClob) throws SQLException {
        this.f83939a.setNClob(str, nClob);
    }

    @Override // java.sql.PreparedStatement
    public void setNString(int i11, String str) throws SQLException {
        this.f83939a.setNString(i11, str);
    }

    @Override // java.sql.CallableStatement
    public void setNull(String str, int i11) throws SQLException {
        this.f83939a.setNull(str, i11);
    }

    @Override // java.sql.CallableStatement
    public void setObject(String str, Object obj, int i11, int i12) throws SQLException {
        this.f83939a.setObject(str, obj, i11, i12);
    }

    @Override // java.sql.PreparedStatement
    public void setRowId(int i11, RowId rowId) throws SQLException {
        this.f83939a.setRowId(i11, rowId);
    }

    @Override // java.sql.PreparedStatement
    public void setSQLXML(int i11, SQLXML sqlxml) throws SQLException {
        this.f83939a.setSQLXML(i11, sqlxml);
    }

    @Override // java.sql.PreparedStatement
    public void setShort(int i11, short s11) throws SQLException {
        this.f83939a.setShort(i11, s11);
    }

    @Override // java.sql.PreparedStatement
    public void setString(int i11, String str) throws SQLException {
        this.f83939a.setString(i11, str);
    }

    @Override // java.sql.CallableStatement
    public void setTime(String str, Time time) throws SQLException {
        this.f83939a.setTime(str, time);
    }

    @Override // java.sql.CallableStatement
    public void setTimestamp(String str, Timestamp timestamp, Calendar calendar) throws SQLException {
        this.f83939a.setTimestamp(str, timestamp, calendar);
    }

    @Override // java.sql.PreparedStatement
    public void setURL(int i11, URL url) throws SQLException {
        this.f83939a.setURL(i11, url);
    }

    @Override // java.sql.Statement
    public boolean execute(String str, String[] strArr) throws SQLException {
        return this.f83939a.execute(str, strArr);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, String[] strArr) throws SQLException {
        return this.f83939a.executeUpdate(str, strArr);
    }

    @Override // java.sql.CallableStatement
    public BigDecimal getBigDecimal(int i11) throws SQLException {
        return this.f83939a.getBigDecimal(i11);
    }

    @Override // java.sql.CallableStatement
    public Date getDate(String str, Calendar calendar) throws SQLException {
        return this.f83939a.getDate(str, calendar);
    }

    @Override // java.sql.CallableStatement
    public Object getObject(int i11) throws SQLException {
        return this.f83939a.getObject(i11);
    }

    @Override // java.sql.CallableStatement
    public Time getTime(String str, Calendar calendar) throws SQLException {
        return this.f83939a.getTime(str, calendar);
    }

    @Override // java.sql.CallableStatement
    public Timestamp getTimestamp(String str) throws SQLException {
        return this.f83939a.getTimestamp(str);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(int i11, int i12, String str) throws SQLException {
        this.f83939a.registerOutParameter(i11, i12, str);
    }

    @Override // java.sql.CallableStatement
    public void setAsciiStream(String str, InputStream inputStream, int i11) throws SQLException {
        this.f83939a.setAsciiStream(str, inputStream, i11);
    }

    @Override // java.sql.CallableStatement
    public void setBinaryStream(String str, InputStream inputStream, long j11) throws SQLException {
        this.f83939a.setBinaryStream(str, inputStream, j11);
    }

    @Override // java.sql.CallableStatement
    public void setBlob(String str, InputStream inputStream) throws SQLException {
        this.f83939a.setBlob(str, inputStream);
    }

    @Override // java.sql.CallableStatement
    public void setCharacterStream(String str, Reader reader, int i11) throws SQLException {
        this.f83939a.setCharacterStream(str, reader, i11);
    }

    @Override // java.sql.CallableStatement
    public void setClob(String str, Reader reader, long j11) throws SQLException {
        this.f83939a.setClob(str, reader, j11);
    }

    @Override // java.sql.PreparedStatement
    public void setDate(int i11, Date date) throws SQLException {
        this.f83939a.setDate(i11, date);
    }

    @Override // java.sql.PreparedStatement
    public void setNCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        this.f83939a.setNCharacterStream(i11, reader, j11);
    }

    @Override // java.sql.CallableStatement
    public void setNClob(String str, Reader reader) throws SQLException {
        this.f83939a.setNClob(str, reader);
    }

    @Override // java.sql.PreparedStatement
    public void setNull(int i11, int i12) throws SQLException {
        this.f83939a.setNull(i11, i12);
    }

    @Override // java.sql.CallableStatement
    public void setObject(String str, Object obj, int i11) throws SQLException {
        this.f83939a.setObject(str, obj, i11);
    }

    @Override // java.sql.PreparedStatement
    public void setTime(int i11, Time time, Calendar calendar) throws SQLException {
        this.f83939a.setTime(i11, time, calendar);
    }

    @Override // java.sql.PreparedStatement
    public void setTimestamp(int i11, Timestamp timestamp, Calendar calendar) throws SQLException {
        this.f83939a.setTimestamp(i11, timestamp, calendar);
    }

    @Override // java.sql.Statement
    public boolean execute(String str) throws SQLException {
        return this.f83939a.execute(str);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str) throws SQLException {
        return this.f83939a.executeUpdate(str);
    }

    @Override // java.sql.CallableStatement
    public Date getDate(String str) throws SQLException {
        return this.f83939a.getDate(str);
    }

    @Override // java.sql.CallableStatement
    public Object getObject(int i11, Map map) throws SQLException {
        return this.f83939a.getObject(i11, (Map<String, Class<?>>) map);
    }

    @Override // java.sql.CallableStatement
    public Time getTime(int i11, Calendar calendar) throws SQLException {
        return this.f83939a.getTime(i11, calendar);
    }

    @Override // java.sql.CallableStatement
    public Timestamp getTimestamp(int i11, Calendar calendar) throws SQLException {
        return this.f83939a.getTimestamp(i11, calendar);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(String str, int i11, int i12) throws SQLException {
        this.f83939a.registerOutParameter(str, i11, i12);
    }

    @Override // java.sql.PreparedStatement
    public void setAsciiStream(int i11, InputStream inputStream, long j11) throws SQLException {
        this.f83939a.setAsciiStream(i11, inputStream, j11);
    }

    @Override // java.sql.PreparedStatement
    public void setBinaryStream(int i11, InputStream inputStream, int i12) throws SQLException {
        this.f83939a.setBinaryStream(i11, inputStream, i12);
    }

    @Override // java.sql.PreparedStatement
    public void setBlob(int i11, InputStream inputStream, long j11) throws SQLException {
        this.f83939a.setBlob(i11, inputStream, j11);
    }

    @Override // java.sql.PreparedStatement
    public void setCharacterStream(int i11, Reader reader) throws SQLException {
        this.f83939a.setCharacterStream(i11, reader);
    }

    @Override // java.sql.PreparedStatement
    public void setClob(int i11, Reader reader, long j11) throws SQLException {
        this.f83939a.setClob(i11, reader, j11);
    }

    @Override // java.sql.PreparedStatement
    public void setDate(int i11, Date date, Calendar calendar) throws SQLException {
        this.f83939a.setDate(i11, date, calendar);
    }

    @Override // java.sql.PreparedStatement
    public void setNCharacterStream(int i11, Reader reader) throws SQLException {
        this.f83939a.setNCharacterStream(i11, reader);
    }

    @Override // java.sql.PreparedStatement
    public void setNClob(int i11, Reader reader) throws SQLException {
        this.f83939a.setNClob(i11, reader);
    }

    @Override // java.sql.PreparedStatement
    public void setNull(int i11, int i12, String str) throws SQLException {
        this.f83939a.setNull(i11, i12, str);
    }

    @Override // java.sql.PreparedStatement
    public void setObject(int i11, Object obj, int i12) throws SQLException {
        this.f83939a.setObject(i11, obj, i12);
    }

    @Override // java.sql.PreparedStatement
    public void setTime(int i11, Time time) throws SQLException {
        this.f83939a.setTime(i11, time);
    }

    @Override // java.sql.PreparedStatement
    public void setTimestamp(int i11, Timestamp timestamp) throws SQLException {
        this.f83939a.setTimestamp(i11, timestamp);
    }

    @Override // java.sql.Statement
    public boolean execute(String str, int[] iArr) throws SQLException {
        return this.f83939a.execute(str, iArr);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, int i11) throws SQLException {
        return this.f83939a.executeUpdate(str, i11);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(String str, int i11) throws SQLException {
        this.f83939a.registerOutParameter(str, i11);
    }

    @Override // java.sql.PreparedStatement
    public void setAsciiStream(int i11, InputStream inputStream) throws SQLException {
        this.f83939a.setAsciiStream(i11, inputStream);
    }

    @Override // java.sql.PreparedStatement
    public void setBinaryStream(int i11, InputStream inputStream, long j11) throws SQLException {
        this.f83939a.setBinaryStream(i11, inputStream, j11);
    }

    @Override // java.sql.PreparedStatement
    public void setBlob(int i11, Blob blob) throws SQLException {
        this.f83939a.setBlob(i11, blob);
    }

    @Override // java.sql.PreparedStatement
    public void setCharacterStream(int i11, Reader reader, int i12) throws SQLException {
        this.f83939a.setCharacterStream(i11, reader, i12);
    }

    @Override // java.sql.PreparedStatement
    public void setClob(int i11, Reader reader) throws SQLException {
        this.f83939a.setClob(i11, reader);
    }

    @Override // java.sql.PreparedStatement
    public void setNClob(int i11, Reader reader, long j11) throws SQLException {
        this.f83939a.setNClob(i11, reader, j11);
    }

    @Override // java.sql.PreparedStatement
    public void setObject(int i11, Object obj, int i12, int i13) throws SQLException {
        this.f83939a.setObject(i11, obj, i12, i13);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(int i11, int i12, int i13) throws SQLException {
        this.f83939a.registerOutParameter(i11, i12, i13);
    }

    @Override // java.sql.PreparedStatement
    public void setAsciiStream(int i11, InputStream inputStream, int i12) throws SQLException {
        this.f83939a.setAsciiStream(i11, inputStream, i12);
    }

    @Override // java.sql.PreparedStatement
    public void setBinaryStream(int i11, InputStream inputStream) throws SQLException {
        this.f83939a.setBinaryStream(i11, inputStream);
    }

    @Override // java.sql.PreparedStatement
    public void setBlob(int i11, InputStream inputStream) throws SQLException {
        this.f83939a.setBlob(i11, inputStream);
    }

    @Override // java.sql.PreparedStatement
    public void setCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        this.f83939a.setCharacterStream(i11, reader, j11);
    }

    @Override // java.sql.PreparedStatement
    public void setClob(int i11, Clob clob) throws SQLException {
        this.f83939a.setClob(i11, clob);
    }

    @Override // java.sql.PreparedStatement
    public void setNClob(int i11, NClob nClob) throws SQLException {
        this.f83939a.setNClob(i11, nClob);
    }

    @Override // java.sql.PreparedStatement
    public void setObject(int i11, Object obj) throws SQLException {
        this.f83939a.setObject(i11, obj);
    }
}
