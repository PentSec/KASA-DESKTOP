package com.mchange.v2.c3p0.impl;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.RowIdLifetime;
import java.sql.SQLException;
import javax.sql.ConnectionEvent;
import javax.sql.ConnectionEventListener;

/* JADX INFO: compiled from: NewProxyDatabaseMetaData.java */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements DatabaseMetaData {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final i6.g f10052e = i6.d.f("com.mchange.v2.c3p0.impl.NewProxyDatabaseMetaData");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected DatabaseMetaData f10053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile o f10054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ConnectionEventListener f10055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    q f10056d;

    r(DatabaseMetaData databaseMetaData) {
        this.f10055c = new a();
        a(databaseMetaData);
    }

    private void a(DatabaseMetaData databaseMetaData) {
        this.f10053a = databaseMetaData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f10054b.removeConnectionEventListener(this.f10055c);
        this.f10054b = null;
    }

    private boolean f(Class cls) {
        return DatabaseMetaData.class == cls || cls.isAssignableFrom(this.f10053a.getClass());
    }

    private boolean g(Class cls) {
        return cls.isAssignableFrom(r.class);
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean allProceduresAreCallable() throws SQLException {
        try {
            return this.f10053a.allProceduresAreCallable();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean allTablesAreSelectable() throws SQLException {
        try {
            return this.f10053a.allTablesAreSelectable();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean autoCommitFailureClosesAllResultSets() throws SQLException {
        try {
            return this.f10053a.autoCommitFailureClosesAllResultSets();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    void c(o oVar) {
        this.f10054b = oVar;
        oVar.addConnectionEventListener(this.f10055c);
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean dataDefinitionCausesTransactionCommit() throws SQLException {
        try {
            return this.f10053a.dataDefinitionCausesTransactionCommit();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean dataDefinitionIgnoredInTransactions() throws SQLException {
        try {
            return this.f10053a.dataDefinitionIgnoredInTransactions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean deletesAreDetected(int i11) throws SQLException {
        try {
            return this.f10053a.deletesAreDetected(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean doesMaxRowSizeIncludeBlobs() throws SQLException {
        try {
            return this.f10053a.doesMaxRowSizeIncludeBlobs();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    boolean e() {
        return this.f10054b == null;
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getAttributes(String str, String str2, String str3, String str4) throws SQLException {
        try {
            ResultSet attributes = this.f10053a.getAttributes(str, str2, str3, str4);
            if (attributes == null) {
                return null;
            }
            return new t(attributes, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getBestRowIdentifier(String str, String str2, String str3, int i11, boolean z11) throws SQLException {
        try {
            ResultSet bestRowIdentifier = this.f10053a.getBestRowIdentifier(str, str2, str3, i11, z11);
            if (bestRowIdentifier == null) {
                return null;
            }
            return new t(bestRowIdentifier, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getCatalogSeparator() throws SQLException {
        try {
            return this.f10053a.getCatalogSeparator();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getCatalogTerm() throws SQLException {
        try {
            return this.f10053a.getCatalogTerm();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getCatalogs() throws SQLException {
        try {
            ResultSet catalogs = this.f10053a.getCatalogs();
            if (catalogs == null) {
                return null;
            }
            return new t(catalogs, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getClientInfoProperties() throws SQLException {
        try {
            ResultSet clientInfoProperties = this.f10053a.getClientInfoProperties();
            if (clientInfoProperties == null) {
                return null;
            }
            return new t(clientInfoProperties, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getColumnPrivileges(String str, String str2, String str3, String str4) throws SQLException {
        try {
            ResultSet columnPrivileges = this.f10053a.getColumnPrivileges(str, str2, str3, str4);
            if (columnPrivileges == null) {
                return null;
            }
            return new t(columnPrivileges, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getColumns(String str, String str2, String str3, String str4) throws SQLException {
        try {
            ResultSet columns = this.f10053a.getColumns(str, str2, str3, str4);
            if (columns == null) {
                return null;
            }
            return new t(columns, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final Connection getConnection() throws SQLException {
        try {
            return this.f10056d;
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getCrossReference(String str, String str2, String str3, String str4, String str5, String str6) throws SQLException {
        try {
            ResultSet crossReference = this.f10053a.getCrossReference(str, str2, str3, str4, str5, str6);
            if (crossReference == null) {
                return null;
            }
            return new t(crossReference, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getDatabaseMajorVersion() throws SQLException {
        try {
            return this.f10053a.getDatabaseMajorVersion();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getDatabaseMinorVersion() throws SQLException {
        try {
            return this.f10053a.getDatabaseMinorVersion();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getDatabaseProductName() throws SQLException {
        try {
            return this.f10053a.getDatabaseProductName();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getDatabaseProductVersion() throws SQLException {
        try {
            return this.f10053a.getDatabaseProductVersion();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getDefaultTransactionIsolation() throws SQLException {
        try {
            return this.f10053a.getDefaultTransactionIsolation();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getDriverMajorVersion() {
        return this.f10053a.getDriverMajorVersion();
    }

    @Override // java.sql.DatabaseMetaData
    public final int getDriverMinorVersion() {
        return this.f10053a.getDriverMinorVersion();
    }

    @Override // java.sql.DatabaseMetaData
    public final String getDriverName() throws SQLException {
        try {
            return this.f10053a.getDriverName();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getDriverVersion() throws SQLException {
        try {
            return this.f10053a.getDriverVersion();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getExportedKeys(String str, String str2, String str3) throws SQLException {
        try {
            ResultSet exportedKeys = this.f10053a.getExportedKeys(str, str2, str3);
            if (exportedKeys == null) {
                return null;
            }
            return new t(exportedKeys, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getExtraNameCharacters() throws SQLException {
        try {
            return this.f10053a.getExtraNameCharacters();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getFunctionColumns(String str, String str2, String str3, String str4) throws SQLException {
        try {
            ResultSet functionColumns = this.f10053a.getFunctionColumns(str, str2, str3, str4);
            if (functionColumns == null) {
                return null;
            }
            return new t(functionColumns, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getFunctions(String str, String str2, String str3) throws SQLException {
        try {
            ResultSet functions = this.f10053a.getFunctions(str, str2, str3);
            if (functions == null) {
                return null;
            }
            return new t(functions, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getIdentifierQuoteString() throws SQLException {
        try {
            return this.f10053a.getIdentifierQuoteString();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getImportedKeys(String str, String str2, String str3) throws SQLException {
        try {
            ResultSet importedKeys = this.f10053a.getImportedKeys(str, str2, str3);
            if (importedKeys == null) {
                return null;
            }
            return new t(importedKeys, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getIndexInfo(String str, String str2, String str3, boolean z11, boolean z12) throws SQLException {
        try {
            ResultSet indexInfo = this.f10053a.getIndexInfo(str, str2, str3, z11, z12);
            if (indexInfo == null) {
                return null;
            }
            return new t(indexInfo, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getJDBCMajorVersion() throws SQLException {
        try {
            return this.f10053a.getJDBCMajorVersion();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getJDBCMinorVersion() throws SQLException {
        try {
            return this.f10053a.getJDBCMinorVersion();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxBinaryLiteralLength() throws SQLException {
        try {
            return this.f10053a.getMaxBinaryLiteralLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxCatalogNameLength() throws SQLException {
        try {
            return this.f10053a.getMaxCatalogNameLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxCharLiteralLength() throws SQLException {
        try {
            return this.f10053a.getMaxCharLiteralLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxColumnNameLength() throws SQLException {
        try {
            return this.f10053a.getMaxColumnNameLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxColumnsInGroupBy() throws SQLException {
        try {
            return this.f10053a.getMaxColumnsInGroupBy();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxColumnsInIndex() throws SQLException {
        try {
            return this.f10053a.getMaxColumnsInIndex();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxColumnsInOrderBy() throws SQLException {
        try {
            return this.f10053a.getMaxColumnsInOrderBy();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxColumnsInSelect() throws SQLException {
        try {
            return this.f10053a.getMaxColumnsInSelect();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxColumnsInTable() throws SQLException {
        try {
            return this.f10053a.getMaxColumnsInTable();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxConnections() throws SQLException {
        try {
            return this.f10053a.getMaxConnections();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxCursorNameLength() throws SQLException {
        try {
            return this.f10053a.getMaxCursorNameLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxIndexLength() throws SQLException {
        try {
            return this.f10053a.getMaxIndexLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxProcedureNameLength() throws SQLException {
        try {
            return this.f10053a.getMaxProcedureNameLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxRowSize() throws SQLException {
        try {
            return this.f10053a.getMaxRowSize();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxSchemaNameLength() throws SQLException {
        try {
            return this.f10053a.getMaxSchemaNameLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxStatementLength() throws SQLException {
        try {
            return this.f10053a.getMaxStatementLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxStatements() throws SQLException {
        try {
            return this.f10053a.getMaxStatements();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxTableNameLength() throws SQLException {
        try {
            return this.f10053a.getMaxTableNameLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxTablesInSelect() throws SQLException {
        try {
            return this.f10053a.getMaxTablesInSelect();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getMaxUserNameLength() throws SQLException {
        try {
            return this.f10053a.getMaxUserNameLength();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getNumericFunctions() throws SQLException {
        try {
            return this.f10053a.getNumericFunctions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getPrimaryKeys(String str, String str2, String str3) throws SQLException {
        try {
            ResultSet primaryKeys = this.f10053a.getPrimaryKeys(str, str2, str3);
            if (primaryKeys == null) {
                return null;
            }
            return new t(primaryKeys, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getProcedureColumns(String str, String str2, String str3, String str4) throws SQLException {
        try {
            ResultSet procedureColumns = this.f10053a.getProcedureColumns(str, str2, str3, str4);
            if (procedureColumns == null) {
                return null;
            }
            return new t(procedureColumns, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getProcedureTerm() throws SQLException {
        try {
            return this.f10053a.getProcedureTerm();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getProcedures(String str, String str2, String str3) throws SQLException {
        try {
            ResultSet procedures = this.f10053a.getProcedures(str, str2, str3);
            if (procedures == null) {
                return null;
            }
            return new t(procedures, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getResultSetHoldability() throws SQLException {
        try {
            return this.f10053a.getResultSetHoldability();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final RowIdLifetime getRowIdLifetime() throws SQLException {
        try {
            return this.f10053a.getRowIdLifetime();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getSQLKeywords() throws SQLException {
        try {
            return this.f10053a.getSQLKeywords();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final int getSQLStateType() throws SQLException {
        try {
            return this.f10053a.getSQLStateType();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getSchemaTerm() throws SQLException {
        try {
            return this.f10053a.getSchemaTerm();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getSchemas(String str, String str2) throws SQLException {
        try {
            ResultSet schemas = this.f10053a.getSchemas(str, str2);
            if (schemas == null) {
                return null;
            }
            return new t(schemas, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getSearchStringEscape() throws SQLException {
        try {
            return this.f10053a.getSearchStringEscape();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getStringFunctions() throws SQLException {
        try {
            return this.f10053a.getStringFunctions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getSuperTables(String str, String str2, String str3) throws SQLException {
        try {
            ResultSet superTables = this.f10053a.getSuperTables(str, str2, str3);
            if (superTables == null) {
                return null;
            }
            return new t(superTables, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getSuperTypes(String str, String str2, String str3) throws SQLException {
        try {
            ResultSet superTypes = this.f10053a.getSuperTypes(str, str2, str3);
            if (superTypes == null) {
                return null;
            }
            return new t(superTypes, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getSystemFunctions() throws SQLException {
        try {
            return this.f10053a.getSystemFunctions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getTablePrivileges(String str, String str2, String str3) throws SQLException {
        try {
            ResultSet tablePrivileges = this.f10053a.getTablePrivileges(str, str2, str3);
            if (tablePrivileges == null) {
                return null;
            }
            return new t(tablePrivileges, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getTableTypes() throws SQLException {
        try {
            ResultSet tableTypes = this.f10053a.getTableTypes();
            if (tableTypes == null) {
                return null;
            }
            return new t(tableTypes, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getTables(String str, String str2, String str3, String[] strArr) throws SQLException {
        try {
            ResultSet tables = this.f10053a.getTables(str, str2, str3, strArr);
            if (tables == null) {
                return null;
            }
            return new t(tables, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getTimeDateFunctions() throws SQLException {
        try {
            return this.f10053a.getTimeDateFunctions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getTypeInfo() throws SQLException {
        try {
            ResultSet typeInfo = this.f10053a.getTypeInfo();
            if (typeInfo == null) {
                return null;
            }
            return new t(typeInfo, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getUDTs(String str, String str2, String str3, int[] iArr) throws SQLException {
        try {
            ResultSet uDTs = this.f10053a.getUDTs(str, str2, str3, iArr);
            if (uDTs == null) {
                return null;
            }
            return new t(uDTs, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getURL() throws SQLException {
        try {
            return this.f10053a.getURL();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final String getUserName() throws SQLException {
        try {
            return this.f10053a.getUserName();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getVersionColumns(String str, String str2, String str3) throws SQLException {
        try {
            ResultSet versionColumns = this.f10053a.getVersionColumns(str, str2, str3);
            if (versionColumns == null) {
                return null;
            }
            return new t(versionColumns, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean insertsAreDetected(int i11) throws SQLException {
        try {
            return this.f10053a.insertsAreDetected(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean isCatalogAtStart() throws SQLException {
        try {
            return this.f10053a.isCatalogAtStart();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean isReadOnly() throws SQLException {
        try {
            return this.f10053a.isReadOnly();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.Wrapper
    public final boolean isWrapperFor(Class cls) throws SQLException {
        return f(cls) || g(cls);
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean locatorsUpdateCopy() throws SQLException {
        try {
            return this.f10053a.locatorsUpdateCopy();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean nullPlusNonNullIsNull() throws SQLException {
        try {
            return this.f10053a.nullPlusNonNullIsNull();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean nullsAreSortedAtEnd() throws SQLException {
        try {
            return this.f10053a.nullsAreSortedAtEnd();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean nullsAreSortedAtStart() throws SQLException {
        try {
            return this.f10053a.nullsAreSortedAtStart();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean nullsAreSortedHigh() throws SQLException {
        try {
            return this.f10053a.nullsAreSortedHigh();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean nullsAreSortedLow() throws SQLException {
        try {
            return this.f10053a.nullsAreSortedLow();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean othersDeletesAreVisible(int i11) throws SQLException {
        try {
            return this.f10053a.othersDeletesAreVisible(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean othersInsertsAreVisible(int i11) throws SQLException {
        try {
            return this.f10053a.othersInsertsAreVisible(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean othersUpdatesAreVisible(int i11) throws SQLException {
        try {
            return this.f10053a.othersUpdatesAreVisible(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean ownDeletesAreVisible(int i11) throws SQLException {
        try {
            return this.f10053a.ownDeletesAreVisible(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean ownInsertsAreVisible(int i11) throws SQLException {
        try {
            return this.f10053a.ownInsertsAreVisible(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean ownUpdatesAreVisible(int i11) throws SQLException {
        try {
            return this.f10053a.ownUpdatesAreVisible(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean storesLowerCaseIdentifiers() throws SQLException {
        try {
            return this.f10053a.storesLowerCaseIdentifiers();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean storesLowerCaseQuotedIdentifiers() throws SQLException {
        try {
            return this.f10053a.storesLowerCaseQuotedIdentifiers();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean storesMixedCaseIdentifiers() throws SQLException {
        try {
            return this.f10053a.storesMixedCaseIdentifiers();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean storesMixedCaseQuotedIdentifiers() throws SQLException {
        try {
            return this.f10053a.storesMixedCaseQuotedIdentifiers();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean storesUpperCaseIdentifiers() throws SQLException {
        try {
            return this.f10053a.storesUpperCaseIdentifiers();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean storesUpperCaseQuotedIdentifiers() throws SQLException {
        try {
            return this.f10053a.storesUpperCaseQuotedIdentifiers();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsANSI92EntryLevelSQL() throws SQLException {
        try {
            return this.f10053a.supportsANSI92EntryLevelSQL();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsANSI92FullSQL() throws SQLException {
        try {
            return this.f10053a.supportsANSI92FullSQL();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsANSI92IntermediateSQL() throws SQLException {
        try {
            return this.f10053a.supportsANSI92IntermediateSQL();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsAlterTableWithAddColumn() throws SQLException {
        try {
            return this.f10053a.supportsAlterTableWithAddColumn();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsAlterTableWithDropColumn() throws SQLException {
        try {
            return this.f10053a.supportsAlterTableWithDropColumn();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsBatchUpdates() throws SQLException {
        try {
            return this.f10053a.supportsBatchUpdates();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsCatalogsInDataManipulation() throws SQLException {
        try {
            return this.f10053a.supportsCatalogsInDataManipulation();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsCatalogsInIndexDefinitions() throws SQLException {
        try {
            return this.f10053a.supportsCatalogsInIndexDefinitions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsCatalogsInPrivilegeDefinitions() throws SQLException {
        try {
            return this.f10053a.supportsCatalogsInPrivilegeDefinitions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsCatalogsInProcedureCalls() throws SQLException {
        try {
            return this.f10053a.supportsCatalogsInProcedureCalls();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsCatalogsInTableDefinitions() throws SQLException {
        try {
            return this.f10053a.supportsCatalogsInTableDefinitions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsColumnAliasing() throws SQLException {
        try {
            return this.f10053a.supportsColumnAliasing();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsConvert(int i11, int i12) throws SQLException {
        try {
            return this.f10053a.supportsConvert(i11, i12);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsCoreSQLGrammar() throws SQLException {
        try {
            return this.f10053a.supportsCoreSQLGrammar();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsCorrelatedSubqueries() throws SQLException {
        try {
            return this.f10053a.supportsCorrelatedSubqueries();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsDataDefinitionAndDataManipulationTransactions() throws SQLException {
        try {
            return this.f10053a.supportsDataDefinitionAndDataManipulationTransactions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsDataManipulationTransactionsOnly() throws SQLException {
        try {
            return this.f10053a.supportsDataManipulationTransactionsOnly();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsDifferentTableCorrelationNames() throws SQLException {
        try {
            return this.f10053a.supportsDifferentTableCorrelationNames();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsExpressionsInOrderBy() throws SQLException {
        try {
            return this.f10053a.supportsExpressionsInOrderBy();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsExtendedSQLGrammar() throws SQLException {
        try {
            return this.f10053a.supportsExtendedSQLGrammar();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsFullOuterJoins() throws SQLException {
        try {
            return this.f10053a.supportsFullOuterJoins();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsGetGeneratedKeys() throws SQLException {
        try {
            return this.f10053a.supportsGetGeneratedKeys();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsGroupBy() throws SQLException {
        try {
            return this.f10053a.supportsGroupBy();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsGroupByBeyondSelect() throws SQLException {
        try {
            return this.f10053a.supportsGroupByBeyondSelect();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsGroupByUnrelated() throws SQLException {
        try {
            return this.f10053a.supportsGroupByUnrelated();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsIntegrityEnhancementFacility() throws SQLException {
        try {
            return this.f10053a.supportsIntegrityEnhancementFacility();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsLikeEscapeClause() throws SQLException {
        try {
            return this.f10053a.supportsLikeEscapeClause();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsLimitedOuterJoins() throws SQLException {
        try {
            return this.f10053a.supportsLimitedOuterJoins();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsMinimumSQLGrammar() throws SQLException {
        try {
            return this.f10053a.supportsMinimumSQLGrammar();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsMixedCaseIdentifiers() throws SQLException {
        try {
            return this.f10053a.supportsMixedCaseIdentifiers();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsMixedCaseQuotedIdentifiers() throws SQLException {
        try {
            return this.f10053a.supportsMixedCaseQuotedIdentifiers();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsMultipleOpenResults() throws SQLException {
        try {
            return this.f10053a.supportsMultipleOpenResults();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsMultipleResultSets() throws SQLException {
        try {
            return this.f10053a.supportsMultipleResultSets();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsMultipleTransactions() throws SQLException {
        try {
            return this.f10053a.supportsMultipleTransactions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsNamedParameters() throws SQLException {
        try {
            return this.f10053a.supportsNamedParameters();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsNonNullableColumns() throws SQLException {
        try {
            return this.f10053a.supportsNonNullableColumns();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsOpenCursorsAcrossCommit() throws SQLException {
        try {
            return this.f10053a.supportsOpenCursorsAcrossCommit();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsOpenCursorsAcrossRollback() throws SQLException {
        try {
            return this.f10053a.supportsOpenCursorsAcrossRollback();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsOpenStatementsAcrossCommit() throws SQLException {
        try {
            return this.f10053a.supportsOpenStatementsAcrossCommit();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsOpenStatementsAcrossRollback() throws SQLException {
        try {
            return this.f10053a.supportsOpenStatementsAcrossRollback();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsOrderByUnrelated() throws SQLException {
        try {
            return this.f10053a.supportsOrderByUnrelated();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsOuterJoins() throws SQLException {
        try {
            return this.f10053a.supportsOuterJoins();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsPositionedDelete() throws SQLException {
        try {
            return this.f10053a.supportsPositionedDelete();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsPositionedUpdate() throws SQLException {
        try {
            return this.f10053a.supportsPositionedUpdate();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsResultSetConcurrency(int i11, int i12) throws SQLException {
        try {
            return this.f10053a.supportsResultSetConcurrency(i11, i12);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsResultSetHoldability(int i11) throws SQLException {
        try {
            return this.f10053a.supportsResultSetHoldability(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsResultSetType(int i11) throws SQLException {
        try {
            return this.f10053a.supportsResultSetType(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSavepoints() throws SQLException {
        try {
            return this.f10053a.supportsSavepoints();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSchemasInDataManipulation() throws SQLException {
        try {
            return this.f10053a.supportsSchemasInDataManipulation();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSchemasInIndexDefinitions() throws SQLException {
        try {
            return this.f10053a.supportsSchemasInIndexDefinitions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSchemasInPrivilegeDefinitions() throws SQLException {
        try {
            return this.f10053a.supportsSchemasInPrivilegeDefinitions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSchemasInProcedureCalls() throws SQLException {
        try {
            return this.f10053a.supportsSchemasInProcedureCalls();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSchemasInTableDefinitions() throws SQLException {
        try {
            return this.f10053a.supportsSchemasInTableDefinitions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSelectForUpdate() throws SQLException {
        try {
            return this.f10053a.supportsSelectForUpdate();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsStatementPooling() throws SQLException {
        try {
            return this.f10053a.supportsStatementPooling();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsStoredFunctionsUsingCallSyntax() throws SQLException {
        try {
            return this.f10053a.supportsStoredFunctionsUsingCallSyntax();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsStoredProcedures() throws SQLException {
        try {
            return this.f10053a.supportsStoredProcedures();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSubqueriesInComparisons() throws SQLException {
        try {
            return this.f10053a.supportsSubqueriesInComparisons();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSubqueriesInExists() throws SQLException {
        try {
            return this.f10053a.supportsSubqueriesInExists();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSubqueriesInIns() throws SQLException {
        try {
            return this.f10053a.supportsSubqueriesInIns();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsSubqueriesInQuantifieds() throws SQLException {
        try {
            return this.f10053a.supportsSubqueriesInQuantifieds();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsTableCorrelationNames() throws SQLException {
        try {
            return this.f10053a.supportsTableCorrelationNames();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsTransactionIsolationLevel(int i11) throws SQLException {
        try {
            return this.f10053a.supportsTransactionIsolationLevel(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsTransactions() throws SQLException {
        try {
            return this.f10053a.supportsTransactions();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsUnion() throws SQLException {
        try {
            return this.f10053a.supportsUnion();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsUnionAll() throws SQLException {
        try {
            return this.f10053a.supportsUnionAll();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    public String toString() {
        return super.toString() + " [wrapping: " + this.f10053a + "]";
    }

    @Override // java.sql.Wrapper
    public final Object unwrap(Class cls) throws SQLException {
        if (f(cls)) {
            return this.f10053a.unwrap(cls);
        }
        if (g(cls)) {
            return this;
        }
        throw new SQLException(this + " is not a wrapper for or implementation of " + cls.getName());
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean updatesAreDetected(int i11) throws SQLException {
        try {
            return this.f10053a.updatesAreDetected(i11);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean usesLocalFilePerTable() throws SQLException {
        try {
            return this.f10053a.usesLocalFilePerTable();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean usesLocalFiles() throws SQLException {
        try {
            return this.f10053a.usesLocalFiles();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (e()) {
                throw n6.a.d(e12);
            }
            throw this.f10054b.u(e12);
        }
    }

    r(DatabaseMetaData databaseMetaData, o oVar) {
        this(databaseMetaData);
        c(oVar);
    }

    r(DatabaseMetaData databaseMetaData, o oVar, q qVar) {
        this(databaseMetaData, oVar);
        this.f10056d = qVar;
    }

    @Override // java.sql.DatabaseMetaData
    public final boolean supportsConvert() throws SQLException {
        try {
            return this.f10053a.supportsConvert();
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10054b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    @Override // java.sql.DatabaseMetaData
    public final ResultSet getSchemas() throws SQLException {
        try {
            ResultSet schemas = this.f10053a.getSchemas();
            if (schemas == null) {
                return null;
            }
            return new t(schemas, this.f10054b, this.f10053a, this);
        } catch (NullPointerException e11) {
            if (e()) {
                throw n6.a.c("You can't operate on a closed DatabaseMetaData!!!", e11);
            }
            throw e11;
        } catch (Exception e12) {
            if (!e()) {
                throw this.f10054b.u(e12);
            }
            throw n6.a.d(e12);
        }
    }

    /* JADX INFO: compiled from: NewProxyDatabaseMetaData.java */
    class a implements ConnectionEventListener {
        a() {
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionClosed(ConnectionEvent connectionEvent) {
            r.this.d();
        }

        @Override // javax.sql.ConnectionEventListener
        public void connectionErrorOccurred(ConnectionEvent connectionEvent) {
        }
    }
}
