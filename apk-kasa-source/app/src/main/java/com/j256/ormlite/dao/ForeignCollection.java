package com.j256.ormlite.dao;

import java.sql.SQLException;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public interface ForeignCollection<T> extends Collection<T>, CloseableIterable<T> {
    @Override // java.util.Collection
    boolean add(T t11);

    void closeLastIterator() throws SQLException;

    /* synthetic */ CloseableIterator<T> closeableIterator();

    CloseableIterator<T> closeableIterator(int i11);

    CloseableWrappedIterable<T> getWrappedIterable();

    CloseableWrappedIterable<T> getWrappedIterable(int i11);

    boolean isEager();

    CloseableIterator<T> iterator(int i11);

    CloseableIterator<T> iteratorThrow() throws SQLException;

    CloseableIterator<T> iteratorThrow(int i11) throws SQLException;

    int refresh(T t11) throws SQLException;

    int refreshAll() throws SQLException;

    int refreshCollection() throws SQLException;

    int update(T t11) throws SQLException;

    int updateAll() throws SQLException;
}
