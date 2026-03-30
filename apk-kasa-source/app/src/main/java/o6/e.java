package o6;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Date;
import java.sql.NClob;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Map;

/* JADX INFO: compiled from: FilterResultSet.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e implements ResultSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ResultSet f83943a;

    public e() {
    }

    public e(ResultSet resultSet) {
        a(resultSet);
    }

    private void a(ResultSet resultSet) {
        this.f83943a = resultSet;
    }

    @Override // java.sql.ResultSet
    public boolean absolute(int i11) throws SQLException {
        return this.f83943a.absolute(i11);
    }

    @Override // java.sql.ResultSet
    public void afterLast() throws SQLException {
        this.f83943a.afterLast();
    }

    public ResultSet b() {
        return this.f83943a;
    }

    @Override // java.sql.ResultSet
    public void beforeFirst() throws SQLException {
        this.f83943a.beforeFirst();
    }

    @Override // java.sql.ResultSet
    public void cancelRowUpdates() throws SQLException {
        this.f83943a.cancelRowUpdates();
    }

    @Override // java.sql.ResultSet
    public void clearWarnings() throws SQLException {
        this.f83943a.clearWarnings();
    }

    @Override // java.sql.ResultSet
    public void deleteRow() throws SQLException {
        this.f83943a.deleteRow();
    }

    @Override // java.sql.ResultSet
    public int findColumn(String str) throws SQLException {
        return this.f83943a.findColumn(str);
    }

    @Override // java.sql.ResultSet
    public boolean first() throws SQLException {
        return this.f83943a.first();
    }

    @Override // java.sql.ResultSet
    public Array getArray(int i11) throws SQLException {
        return this.f83943a.getArray(i11);
    }

    @Override // java.sql.ResultSet
    public InputStream getAsciiStream(int i11) throws SQLException {
        return this.f83943a.getAsciiStream(i11);
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(String str, int i11) throws SQLException {
        return this.f83943a.getBigDecimal(str, i11);
    }

    @Override // java.sql.ResultSet
    public InputStream getBinaryStream(String str) throws SQLException {
        return this.f83943a.getBinaryStream(str);
    }

    @Override // java.sql.ResultSet
    public Blob getBlob(String str) throws SQLException {
        return this.f83943a.getBlob(str);
    }

    @Override // java.sql.ResultSet
    public boolean getBoolean(String str) throws SQLException {
        return this.f83943a.getBoolean(str);
    }

    @Override // java.sql.ResultSet
    public byte getByte(int i11) throws SQLException {
        return this.f83943a.getByte(i11);
    }

    @Override // java.sql.ResultSet
    public byte[] getBytes(String str) throws SQLException {
        return this.f83943a.getBytes(str);
    }

    @Override // java.sql.ResultSet
    public Reader getCharacterStream(int i11) throws SQLException {
        return this.f83943a.getCharacterStream(i11);
    }

    @Override // java.sql.ResultSet
    public Clob getClob(int i11) throws SQLException {
        return this.f83943a.getClob(i11);
    }

    @Override // java.sql.ResultSet
    public int getConcurrency() throws SQLException {
        return this.f83943a.getConcurrency();
    }

    @Override // java.sql.ResultSet
    public String getCursorName() throws SQLException {
        return this.f83943a.getCursorName();
    }

    @Override // java.sql.ResultSet
    public Date getDate(int i11, Calendar calendar) throws SQLException {
        return this.f83943a.getDate(i11, calendar);
    }

    @Override // java.sql.ResultSet
    public double getDouble(int i11) throws SQLException {
        return this.f83943a.getDouble(i11);
    }

    @Override // java.sql.ResultSet
    public int getFetchDirection() throws SQLException {
        return this.f83943a.getFetchDirection();
    }

    @Override // java.sql.ResultSet
    public int getFetchSize() throws SQLException {
        return this.f83943a.getFetchSize();
    }

    @Override // java.sql.ResultSet
    public float getFloat(int i11) throws SQLException {
        return this.f83943a.getFloat(i11);
    }

    @Override // java.sql.ResultSet
    public int getHoldability() throws SQLException {
        return this.f83943a.getHoldability();
    }

    @Override // java.sql.ResultSet
    public int getInt(String str) throws SQLException {
        return this.f83943a.getInt(str);
    }

    @Override // java.sql.ResultSet
    public long getLong(String str) throws SQLException {
        return this.f83943a.getLong(str);
    }

    @Override // java.sql.ResultSet
    public ResultSetMetaData getMetaData() throws SQLException {
        return this.f83943a.getMetaData();
    }

    @Override // java.sql.ResultSet
    public Reader getNCharacterStream(int i11) throws SQLException {
        return this.f83943a.getNCharacterStream(i11);
    }

    @Override // java.sql.ResultSet
    public NClob getNClob(String str) throws SQLException {
        return this.f83943a.getNClob(str);
    }

    @Override // java.sql.ResultSet
    public String getNString(int i11) throws SQLException {
        return this.f83943a.getNString(i11);
    }

    @Override // java.sql.ResultSet
    public Object getObject(String str) throws SQLException {
        return this.f83943a.getObject(str);
    }

    @Override // java.sql.ResultSet
    public Ref getRef(String str) throws SQLException {
        return this.f83943a.getRef(str);
    }

    @Override // java.sql.ResultSet
    public int getRow() throws SQLException {
        return this.f83943a.getRow();
    }

    @Override // java.sql.ResultSet
    public RowId getRowId(int i11) throws SQLException {
        return this.f83943a.getRowId(i11);
    }

    @Override // java.sql.ResultSet
    public SQLXML getSQLXML(String str) throws SQLException {
        return this.f83943a.getSQLXML(str);
    }

    @Override // java.sql.ResultSet
    public short getShort(String str) throws SQLException {
        return this.f83943a.getShort(str);
    }

    @Override // java.sql.ResultSet
    public Statement getStatement() throws SQLException {
        return this.f83943a.getStatement();
    }

    @Override // java.sql.ResultSet
    public String getString(int i11) throws SQLException {
        return this.f83943a.getString(i11);
    }

    @Override // java.sql.ResultSet
    public Time getTime(int i11) throws SQLException {
        return this.f83943a.getTime(i11);
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(int i11) throws SQLException {
        return this.f83943a.getTimestamp(i11);
    }

    @Override // java.sql.ResultSet
    public int getType() throws SQLException {
        return this.f83943a.getType();
    }

    @Override // java.sql.ResultSet
    public URL getURL(int i11) throws SQLException {
        return this.f83943a.getURL(i11);
    }

    @Override // java.sql.ResultSet
    public InputStream getUnicodeStream(int i11) throws SQLException {
        return this.f83943a.getUnicodeStream(i11);
    }

    @Override // java.sql.ResultSet
    public SQLWarning getWarnings() throws SQLException {
        return this.f83943a.getWarnings();
    }

    @Override // java.sql.ResultSet
    public void insertRow() throws SQLException {
        this.f83943a.insertRow();
    }

    @Override // java.sql.ResultSet
    public boolean isAfterLast() throws SQLException {
        return this.f83943a.isAfterLast();
    }

    @Override // java.sql.ResultSet
    public boolean isBeforeFirst() throws SQLException {
        return this.f83943a.isBeforeFirst();
    }

    @Override // java.sql.ResultSet
    public boolean isClosed() throws SQLException {
        return this.f83943a.isClosed();
    }

    @Override // java.sql.ResultSet
    public boolean isFirst() throws SQLException {
        return this.f83943a.isFirst();
    }

    @Override // java.sql.ResultSet
    public boolean isLast() throws SQLException {
        return this.f83943a.isLast();
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class cls) throws SQLException {
        return this.f83943a.isWrapperFor(cls);
    }

    @Override // java.sql.ResultSet
    public boolean last() throws SQLException {
        return this.f83943a.last();
    }

    @Override // java.sql.ResultSet
    public void moveToCurrentRow() throws SQLException {
        this.f83943a.moveToCurrentRow();
    }

    @Override // java.sql.ResultSet
    public void moveToInsertRow() throws SQLException {
        this.f83943a.moveToInsertRow();
    }

    @Override // java.sql.ResultSet
    public boolean next() throws SQLException {
        return this.f83943a.next();
    }

    @Override // java.sql.ResultSet
    public boolean previous() throws SQLException {
        return this.f83943a.previous();
    }

    @Override // java.sql.ResultSet
    public void refreshRow() throws SQLException {
        this.f83943a.refreshRow();
    }

    @Override // java.sql.ResultSet
    public boolean relative(int i11) throws SQLException {
        return this.f83943a.relative(i11);
    }

    @Override // java.sql.ResultSet
    public boolean rowDeleted() throws SQLException {
        return this.f83943a.rowDeleted();
    }

    @Override // java.sql.ResultSet
    public boolean rowInserted() throws SQLException {
        return this.f83943a.rowInserted();
    }

    @Override // java.sql.ResultSet
    public boolean rowUpdated() throws SQLException {
        return this.f83943a.rowUpdated();
    }

    @Override // java.sql.ResultSet
    public void setFetchDirection(int i11) throws SQLException {
        this.f83943a.setFetchDirection(i11);
    }

    @Override // java.sql.ResultSet
    public void setFetchSize(int i11) throws SQLException {
        this.f83943a.setFetchSize(i11);
    }

    @Override // java.sql.Wrapper
    public Object unwrap(Class cls) throws SQLException {
        return this.f83943a.unwrap(cls);
    }

    @Override // java.sql.ResultSet
    public void updateArray(String str, Array array) throws SQLException {
        this.f83943a.updateArray(str, array);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(int i11, InputStream inputStream) throws SQLException {
        this.f83943a.updateAsciiStream(i11, inputStream);
    }

    @Override // java.sql.ResultSet
    public void updateBigDecimal(int i11, BigDecimal bigDecimal) throws SQLException {
        this.f83943a.updateBigDecimal(i11, bigDecimal);
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(int i11, InputStream inputStream, long j11) throws SQLException {
        this.f83943a.updateBinaryStream(i11, inputStream, j11);
    }

    @Override // java.sql.ResultSet
    public void updateBlob(int i11, Blob blob) throws SQLException {
        this.f83943a.updateBlob(i11, blob);
    }

    @Override // java.sql.ResultSet
    public void updateBoolean(String str, boolean z11) throws SQLException {
        this.f83943a.updateBoolean(str, z11);
    }

    @Override // java.sql.ResultSet
    public void updateByte(String str, byte b11) throws SQLException {
        this.f83943a.updateByte(str, b11);
    }

    @Override // java.sql.ResultSet
    public void updateBytes(String str, byte[] bArr) throws SQLException {
        this.f83943a.updateBytes(str, bArr);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(String str, Reader reader) throws SQLException {
        this.f83943a.updateCharacterStream(str, reader);
    }

    @Override // java.sql.ResultSet
    public void updateClob(String str, Reader reader, long j11) throws SQLException {
        this.f83943a.updateClob(str, reader, j11);
    }

    @Override // java.sql.ResultSet
    public void updateDate(int i11, Date date) throws SQLException {
        this.f83943a.updateDate(i11, date);
    }

    @Override // java.sql.ResultSet
    public void updateDouble(int i11, double d11) throws SQLException {
        this.f83943a.updateDouble(i11, d11);
    }

    @Override // java.sql.ResultSet
    public void updateFloat(String str, float f11) throws SQLException {
        this.f83943a.updateFloat(str, f11);
    }

    @Override // java.sql.ResultSet
    public void updateInt(String str, int i11) throws SQLException {
        this.f83943a.updateInt(str, i11);
    }

    @Override // java.sql.ResultSet
    public void updateLong(String str, long j11) throws SQLException {
        this.f83943a.updateLong(str, j11);
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(int i11, Reader reader) throws SQLException {
        this.f83943a.updateNCharacterStream(i11, reader);
    }

    @Override // java.sql.ResultSet
    public void updateNClob(int i11, Reader reader) throws SQLException {
        this.f83943a.updateNClob(i11, reader);
    }

    @Override // java.sql.ResultSet
    public void updateNString(String str, String str2) throws SQLException {
        this.f83943a.updateNString(str, str2);
    }

    @Override // java.sql.ResultSet
    public void updateNull(int i11) throws SQLException {
        this.f83943a.updateNull(i11);
    }

    @Override // java.sql.ResultSet
    public void updateObject(int i11, Object obj) throws SQLException {
        this.f83943a.updateObject(i11, obj);
    }

    @Override // java.sql.ResultSet
    public void updateRef(int i11, Ref ref) throws SQLException {
        this.f83943a.updateRef(i11, ref);
    }

    @Override // java.sql.ResultSet
    public void updateRow() throws SQLException {
        this.f83943a.updateRow();
    }

    @Override // java.sql.ResultSet
    public void updateRowId(int i11, RowId rowId) throws SQLException {
        this.f83943a.updateRowId(i11, rowId);
    }

    @Override // java.sql.ResultSet
    public void updateSQLXML(int i11, SQLXML sqlxml) throws SQLException {
        this.f83943a.updateSQLXML(i11, sqlxml);
    }

    @Override // java.sql.ResultSet
    public void updateShort(String str, short s11) throws SQLException {
        this.f83943a.updateShort(str, s11);
    }

    @Override // java.sql.ResultSet
    public void updateString(String str, String str2) throws SQLException {
        this.f83943a.updateString(str, str2);
    }

    @Override // java.sql.ResultSet
    public void updateTime(String str, Time time) throws SQLException {
        this.f83943a.updateTime(str, time);
    }

    @Override // java.sql.ResultSet
    public void updateTimestamp(String str, Timestamp timestamp) throws SQLException {
        this.f83943a.updateTimestamp(str, timestamp);
    }

    @Override // java.sql.ResultSet
    public boolean wasNull() throws SQLException {
        return this.f83943a.wasNull();
    }

    @Override // java.sql.ResultSet
    public Array getArray(String str) throws SQLException {
        return this.f83943a.getArray(str);
    }

    @Override // java.sql.ResultSet
    public InputStream getAsciiStream(String str) throws SQLException {
        return this.f83943a.getAsciiStream(str);
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(String str) throws SQLException {
        return this.f83943a.getBigDecimal(str);
    }

    @Override // java.sql.ResultSet
    public InputStream getBinaryStream(int i11) throws SQLException {
        return this.f83943a.getBinaryStream(i11);
    }

    @Override // java.sql.ResultSet
    public Blob getBlob(int i11) throws SQLException {
        return this.f83943a.getBlob(i11);
    }

    @Override // java.sql.ResultSet
    public boolean getBoolean(int i11) throws SQLException {
        return this.f83943a.getBoolean(i11);
    }

    @Override // java.sql.ResultSet
    public byte getByte(String str) throws SQLException {
        return this.f83943a.getByte(str);
    }

    @Override // java.sql.ResultSet
    public byte[] getBytes(int i11) throws SQLException {
        return this.f83943a.getBytes(i11);
    }

    @Override // java.sql.ResultSet
    public Reader getCharacterStream(String str) throws SQLException {
        return this.f83943a.getCharacterStream(str);
    }

    @Override // java.sql.ResultSet
    public Clob getClob(String str) throws SQLException {
        return this.f83943a.getClob(str);
    }

    @Override // java.sql.ResultSet
    public Date getDate(String str, Calendar calendar) throws SQLException {
        return this.f83943a.getDate(str, calendar);
    }

    @Override // java.sql.ResultSet
    public double getDouble(String str) throws SQLException {
        return this.f83943a.getDouble(str);
    }

    @Override // java.sql.ResultSet
    public float getFloat(String str) throws SQLException {
        return this.f83943a.getFloat(str);
    }

    @Override // java.sql.ResultSet
    public int getInt(int i11) throws SQLException {
        return this.f83943a.getInt(i11);
    }

    @Override // java.sql.ResultSet
    public long getLong(int i11) throws SQLException {
        return this.f83943a.getLong(i11);
    }

    @Override // java.sql.ResultSet
    public Reader getNCharacterStream(String str) throws SQLException {
        return this.f83943a.getNCharacterStream(str);
    }

    @Override // java.sql.ResultSet
    public NClob getNClob(int i11) throws SQLException {
        return this.f83943a.getNClob(i11);
    }

    @Override // java.sql.ResultSet
    public String getNString(String str) throws SQLException {
        return this.f83943a.getNString(str);
    }

    @Override // java.sql.ResultSet
    public Object getObject(int i11, Map map) throws SQLException {
        return this.f83943a.getObject(i11, (Map<String, Class<?>>) map);
    }

    @Override // java.sql.ResultSet
    public Ref getRef(int i11) throws SQLException {
        return this.f83943a.getRef(i11);
    }

    @Override // java.sql.ResultSet
    public RowId getRowId(String str) throws SQLException {
        return this.f83943a.getRowId(str);
    }

    @Override // java.sql.ResultSet
    public SQLXML getSQLXML(int i11) throws SQLException {
        return this.f83943a.getSQLXML(i11);
    }

    @Override // java.sql.ResultSet
    public short getShort(int i11) throws SQLException {
        return this.f83943a.getShort(i11);
    }

    @Override // java.sql.ResultSet
    public String getString(String str) throws SQLException {
        return this.f83943a.getString(str);
    }

    @Override // java.sql.ResultSet
    public Time getTime(String str, Calendar calendar) throws SQLException {
        return this.f83943a.getTime(str, calendar);
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(String str) throws SQLException {
        return this.f83943a.getTimestamp(str);
    }

    @Override // java.sql.ResultSet
    public URL getURL(String str) throws SQLException {
        return this.f83943a.getURL(str);
    }

    @Override // java.sql.ResultSet
    public InputStream getUnicodeStream(String str) throws SQLException {
        return this.f83943a.getUnicodeStream(str);
    }

    @Override // java.sql.ResultSet
    public void updateArray(int i11, Array array) throws SQLException {
        this.f83943a.updateArray(i11, array);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(int i11, InputStream inputStream, int i12) throws SQLException {
        this.f83943a.updateAsciiStream(i11, inputStream, i12);
    }

    @Override // java.sql.ResultSet
    public void updateBigDecimal(String str, BigDecimal bigDecimal) throws SQLException {
        this.f83943a.updateBigDecimal(str, bigDecimal);
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(String str, InputStream inputStream) throws SQLException {
        this.f83943a.updateBinaryStream(str, inputStream);
    }

    @Override // java.sql.ResultSet
    public void updateBlob(String str, Blob blob) throws SQLException {
        this.f83943a.updateBlob(str, blob);
    }

    @Override // java.sql.ResultSet
    public void updateBoolean(int i11, boolean z11) throws SQLException {
        this.f83943a.updateBoolean(i11, z11);
    }

    @Override // java.sql.ResultSet
    public void updateByte(int i11, byte b11) throws SQLException {
        this.f83943a.updateByte(i11, b11);
    }

    @Override // java.sql.ResultSet
    public void updateBytes(int i11, byte[] bArr) throws SQLException {
        this.f83943a.updateBytes(i11, bArr);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(String str, Reader reader, int i11) throws SQLException {
        this.f83943a.updateCharacterStream(str, reader, i11);
    }

    @Override // java.sql.ResultSet
    public void updateClob(int i11, Reader reader, long j11) throws SQLException {
        this.f83943a.updateClob(i11, reader, j11);
    }

    @Override // java.sql.ResultSet
    public void updateDate(String str, Date date) throws SQLException {
        this.f83943a.updateDate(str, date);
    }

    @Override // java.sql.ResultSet
    public void updateDouble(String str, double d11) throws SQLException {
        this.f83943a.updateDouble(str, d11);
    }

    @Override // java.sql.ResultSet
    public void updateFloat(int i11, float f11) throws SQLException {
        this.f83943a.updateFloat(i11, f11);
    }

    @Override // java.sql.ResultSet
    public void updateInt(int i11, int i12) throws SQLException {
        this.f83943a.updateInt(i11, i12);
    }

    @Override // java.sql.ResultSet
    public void updateLong(int i11, long j11) throws SQLException {
        this.f83943a.updateLong(i11, j11);
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(String str, Reader reader) throws SQLException {
        this.f83943a.updateNCharacterStream(str, reader);
    }

    @Override // java.sql.ResultSet
    public void updateNClob(String str, Reader reader) throws SQLException {
        this.f83943a.updateNClob(str, reader);
    }

    @Override // java.sql.ResultSet
    public void updateNString(int i11, String str) throws SQLException {
        this.f83943a.updateNString(i11, str);
    }

    @Override // java.sql.ResultSet
    public void updateNull(String str) throws SQLException {
        this.f83943a.updateNull(str);
    }

    @Override // java.sql.ResultSet
    public void updateObject(String str, Object obj) throws SQLException {
        this.f83943a.updateObject(str, obj);
    }

    @Override // java.sql.ResultSet
    public void updateRef(String str, Ref ref) throws SQLException {
        this.f83943a.updateRef(str, ref);
    }

    @Override // java.sql.ResultSet
    public void updateRowId(String str, RowId rowId) throws SQLException {
        this.f83943a.updateRowId(str, rowId);
    }

    @Override // java.sql.ResultSet
    public void updateSQLXML(String str, SQLXML sqlxml) throws SQLException {
        this.f83943a.updateSQLXML(str, sqlxml);
    }

    @Override // java.sql.ResultSet
    public void updateShort(int i11, short s11) throws SQLException {
        this.f83943a.updateShort(i11, s11);
    }

    @Override // java.sql.ResultSet
    public void updateString(int i11, String str) throws SQLException {
        this.f83943a.updateString(i11, str);
    }

    @Override // java.sql.ResultSet
    public void updateTime(int i11, Time time) throws SQLException {
        this.f83943a.updateTime(i11, time);
    }

    @Override // java.sql.ResultSet
    public void updateTimestamp(int i11, Timestamp timestamp) throws SQLException {
        this.f83943a.updateTimestamp(i11, timestamp);
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(int i11) throws SQLException {
        return this.f83943a.getBigDecimal(i11);
    }

    @Override // java.sql.ResultSet
    public Date getDate(String str) throws SQLException {
        return this.f83943a.getDate(str);
    }

    @Override // java.sql.ResultSet
    public Object getObject(String str, Map map) throws SQLException {
        return this.f83943a.getObject(str, (Map<String, Class<?>>) map);
    }

    @Override // java.sql.ResultSet
    public Time getTime(String str) throws SQLException {
        return this.f83943a.getTime(str);
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(String str, Calendar calendar) throws SQLException {
        return this.f83943a.getTimestamp(str, calendar);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(String str, InputStream inputStream) throws SQLException {
        this.f83943a.updateAsciiStream(str, inputStream);
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(int i11, InputStream inputStream) throws SQLException {
        this.f83943a.updateBinaryStream(i11, inputStream);
    }

    @Override // java.sql.ResultSet
    public void updateBlob(String str, InputStream inputStream) throws SQLException {
        this.f83943a.updateBlob(str, inputStream);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        this.f83943a.updateCharacterStream(i11, reader, j11);
    }

    @Override // java.sql.ResultSet
    public void updateClob(String str, Reader reader) throws SQLException {
        this.f83943a.updateClob(str, reader);
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(String str, Reader reader, long j11) throws SQLException {
        this.f83943a.updateNCharacterStream(str, reader, j11);
    }

    @Override // java.sql.ResultSet
    public void updateNClob(int i11, Reader reader, long j11) throws SQLException {
        this.f83943a.updateNClob(i11, reader, j11);
    }

    @Override // java.sql.ResultSet
    public void updateObject(String str, Object obj, int i11) throws SQLException {
        this.f83943a.updateObject(str, obj, i11);
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(int i11, int i12) throws SQLException {
        return this.f83943a.getBigDecimal(i11, i12);
    }

    @Override // java.sql.ResultSet
    public Date getDate(int i11) throws SQLException {
        return this.f83943a.getDate(i11);
    }

    @Override // java.sql.ResultSet
    public Object getObject(int i11) throws SQLException {
        return this.f83943a.getObject(i11);
    }

    @Override // java.sql.ResultSet
    public Time getTime(int i11, Calendar calendar) throws SQLException {
        return this.f83943a.getTime(i11, calendar);
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(int i11, Calendar calendar) throws SQLException {
        return this.f83943a.getTimestamp(i11, calendar);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(String str, InputStream inputStream, long j11) throws SQLException {
        this.f83943a.updateAsciiStream(str, inputStream, j11);
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(String str, InputStream inputStream, long j11) throws SQLException {
        this.f83943a.updateBinaryStream(str, inputStream, j11);
    }

    @Override // java.sql.ResultSet
    public void updateBlob(String str, InputStream inputStream, long j11) throws SQLException {
        this.f83943a.updateBlob(str, inputStream, j11);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(String str, Reader reader, long j11) throws SQLException {
        this.f83943a.updateCharacterStream(str, reader, j11);
    }

    @Override // java.sql.ResultSet
    public void updateClob(int i11, Reader reader) throws SQLException {
        this.f83943a.updateClob(i11, reader);
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(int i11, Reader reader, long j11) throws SQLException {
        this.f83943a.updateNCharacterStream(i11, reader, j11);
    }

    @Override // java.sql.ResultSet
    public void updateNClob(int i11, NClob nClob) throws SQLException {
        this.f83943a.updateNClob(i11, nClob);
    }

    @Override // java.sql.ResultSet
    public void updateObject(int i11, Object obj, int i12) throws SQLException {
        this.f83943a.updateObject(i11, obj, i12);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(String str, InputStream inputStream, int i11) throws SQLException {
        this.f83943a.updateAsciiStream(str, inputStream, i11);
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(int i11, InputStream inputStream, int i12) throws SQLException {
        this.f83943a.updateBinaryStream(i11, inputStream, i12);
    }

    @Override // java.sql.ResultSet
    public void updateBlob(int i11, InputStream inputStream, long j11) throws SQLException {
        this.f83943a.updateBlob(i11, inputStream, j11);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(int i11, Reader reader) throws SQLException {
        this.f83943a.updateCharacterStream(i11, reader);
    }

    @Override // java.sql.ResultSet
    public void updateClob(int i11, Clob clob) throws SQLException {
        this.f83943a.updateClob(i11, clob);
    }

    @Override // java.sql.ResultSet
    public void updateNClob(String str, Reader reader, long j11) throws SQLException {
        this.f83943a.updateNClob(str, reader, j11);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(int i11, InputStream inputStream, long j11) throws SQLException {
        this.f83943a.updateAsciiStream(i11, inputStream, j11);
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(String str, InputStream inputStream, int i11) throws SQLException {
        this.f83943a.updateBinaryStream(str, inputStream, i11);
    }

    @Override // java.sql.ResultSet
    public void updateBlob(int i11, InputStream inputStream) throws SQLException {
        this.f83943a.updateBlob(i11, inputStream);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(int i11, Reader reader, int i12) throws SQLException {
        this.f83943a.updateCharacterStream(i11, reader, i12);
    }

    @Override // java.sql.ResultSet
    public void updateClob(String str, Clob clob) throws SQLException {
        this.f83943a.updateClob(str, clob);
    }

    @Override // java.sql.ResultSet
    public void updateNClob(String str, NClob nClob) throws SQLException {
        this.f83943a.updateNClob(str, nClob);
    }
}
