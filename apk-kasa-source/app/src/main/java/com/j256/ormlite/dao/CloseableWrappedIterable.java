package com.j256.ormlite.dao;

import java.sql.SQLException;

/* JADX INFO: loaded from: classes2.dex */
public interface CloseableWrappedIterable<T> extends CloseableIterable<T> {
    void close() throws SQLException;

    @Override // com.j256.ormlite.dao.CloseableIterable
    /* synthetic */ CloseableIterator<T> closeableIterator();
}
