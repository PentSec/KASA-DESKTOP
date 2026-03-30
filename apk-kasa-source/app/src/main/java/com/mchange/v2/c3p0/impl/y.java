package com.mchange.v2.c3p0.impl;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Set;

/* JADX INFO: compiled from: SetManagedDatabaseMetaData.java */
/* JADX INFO: loaded from: classes3.dex */
final class y extends o6.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Set f10082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Connection f10083c;

    y(DatabaseMetaData databaseMetaData, Set set, Connection connection) {
        super(databaseMetaData);
        this.f10082b = set;
        this.f10083c = connection;
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getBestRowIdentifier(String str, String str2, String str3, int i11, boolean z11) throws SQLException {
        return new v(this.f83941a.getBestRowIdentifier(str, str2, str3, i11, z11), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getCatalogs() throws SQLException {
        return new v(this.f83941a.getCatalogs(), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getColumnPrivileges(String str, String str2, String str3, String str4) throws SQLException {
        return new v(this.f83941a.getColumnPrivileges(str, str2, str3, str4), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getColumns(String str, String str2, String str3, String str4) throws SQLException {
        return new v(this.f83941a.getColumns(str, str2, str3, str4), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public Connection getConnection() throws SQLException {
        return this.f10083c;
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getCrossReference(String str, String str2, String str3, String str4, String str5, String str6) throws SQLException {
        return new v(this.f83941a.getCrossReference(str, str2, str3, str4, str5, str6), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getExportedKeys(String str, String str2, String str3) throws SQLException {
        return new v(this.f83941a.getExportedKeys(str, str2, str3), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getImportedKeys(String str, String str2, String str3) throws SQLException {
        return new v(this.f83941a.getImportedKeys(str, str2, str3), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getIndexInfo(String str, String str2, String str3, boolean z11, boolean z12) throws SQLException {
        return new v(this.f83941a.getIndexInfo(str, str2, str3, z11, z12), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getPrimaryKeys(String str, String str2, String str3) throws SQLException {
        return new v(this.f83941a.getPrimaryKeys(str, str2, str3), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getProcedureColumns(String str, String str2, String str3, String str4) throws SQLException {
        return new v(this.f83941a.getProcedureColumns(str, str2, str3, str4), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getProcedures(String str, String str2, String str3) throws SQLException {
        return new v(this.f83941a.getProcedures(str, str2, str3), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getSchemas() throws SQLException {
        return new v(this.f83941a.getSchemas(), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getTablePrivileges(String str, String str2, String str3) throws SQLException {
        return new v(this.f83941a.getTablePrivileges(str, str2, str3), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getTableTypes() throws SQLException {
        return new v(this.f83941a.getTableTypes(), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getTables(String str, String str2, String str3, String[] strArr) throws SQLException {
        return new v(this.f83941a.getTables(str, str2, str3, strArr), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getTypeInfo() throws SQLException {
        return new v(this.f83941a.getTypeInfo(), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getUDTs(String str, String str2, String str3, int[] iArr) throws SQLException {
        return new v(this.f83941a.getUDTs(str, str2, str3, iArr), this.f10082b);
    }

    @Override // java.sql.DatabaseMetaData
    public ResultSet getVersionColumns(String str, String str2, String str3) throws SQLException {
        return new v(this.f83941a.getVersionColumns(str, str2, str3), this.f10082b);
    }
}
