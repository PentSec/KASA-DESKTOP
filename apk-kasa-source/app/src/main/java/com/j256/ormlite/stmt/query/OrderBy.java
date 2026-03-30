package com.j256.ormlite.stmt.query;

/* JADX INFO: loaded from: classes2.dex */
public class OrderBy {
    private final boolean ascending;
    private final String columnName;

    public OrderBy(String str, boolean z11) {
        this.columnName = str;
        this.ascending = z11;
    }

    public String getColumnName() {
        return this.columnName;
    }

    public boolean isAscending() {
        return this.ascending;
    }
}
