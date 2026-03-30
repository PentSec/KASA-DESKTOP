package com.j256.ormlite.dao;

import com.j256.ormlite.field.FieldType;
import com.j256.ormlite.stmt.PreparedQuery;
import com.j256.ormlite.stmt.QueryBuilder;
import com.j256.ormlite.stmt.SelectArg;
import com.j256.ormlite.stmt.mapped.MappedPreparedStmt;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseForeignCollection<T, ID> implements ForeignCollection<T>, Serializable {
    private static final long serialVersionUID = -5158840898186237589L;
    protected final transient Dao<T, ID> dao;
    private final transient FieldType foreignFieldType;
    private final transient boolean orderAscending;
    private final transient String orderColumn;
    private final transient Object parent;
    private final transient Object parentId;
    private transient PreparedQuery<T> preparedQuery;

    protected BaseForeignCollection(Dao<T, ID> dao, Object obj, Object obj2, FieldType fieldType, String str, boolean z11) {
        this.dao = dao;
        this.foreignFieldType = fieldType;
        this.parentId = obj2;
        this.orderColumn = str;
        this.orderAscending = z11;
        this.parent = obj;
    }

    private boolean addElement(T t11) throws SQLException {
        if (this.dao == null) {
            return false;
        }
        if (this.parent != null && this.foreignFieldType.getFieldValueIfNotDefault(t11) == null) {
            this.foreignFieldType.assignField(t11, this.parent, true, null);
        }
        this.dao.create(t11);
        return true;
    }

    @Override // com.j256.ormlite.dao.ForeignCollection, java.util.Collection
    public boolean add(T t11) {
        try {
            return addElement(t11);
        } catch (SQLException e11) {
            throw new IllegalStateException("Could not create data element in dao", e11);
        }
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        Iterator<? extends T> it = collection.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            try {
                if (addElement(it.next())) {
                    z11 = true;
                }
            } catch (SQLException e11) {
                throw new IllegalStateException("Could not create data elements in dao", e11);
            }
        }
        return z11;
    }

    @Override // java.util.Collection
    public void clear() {
        if (this.dao == null) {
            return;
        }
        CloseableIterator<T> closeableIterator = closeableIterator();
        while (closeableIterator.hasNext()) {
            try {
                closeableIterator.next();
                closeableIterator.remove();
            } finally {
                try {
                    closeableIterator.close();
                } catch (SQLException unused) {
                }
            }
        }
    }

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ void closeLastIterator() throws SQLException;

    @Override // com.j256.ormlite.dao.ForeignCollection, com.j256.ormlite.dao.CloseableIterable
    public abstract /* synthetic */ CloseableIterator<T> closeableIterator();

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ CloseableIterator<T> closeableIterator(int i11);

    protected PreparedQuery<T> getPreparedQuery() throws SQLException {
        if (this.dao == null) {
            return null;
        }
        if (this.preparedQuery == null) {
            SelectArg selectArg = new SelectArg();
            selectArg.setValue(this.parentId);
            QueryBuilder<T, ID> queryBuilder = this.dao.queryBuilder();
            String str = this.orderColumn;
            if (str != null) {
                queryBuilder.orderBy(str, this.orderAscending);
            }
            PreparedQuery<T> preparedQueryPrepare = queryBuilder.where().eq(this.foreignFieldType.getColumnName(), selectArg).prepare();
            this.preparedQuery = preparedQueryPrepare;
            if (preparedQueryPrepare instanceof MappedPreparedStmt) {
                ((MappedPreparedStmt) preparedQueryPrepare).setParentInformation(this.parent, this.parentId);
            }
        }
        return this.preparedQuery;
    }

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ CloseableWrappedIterable<T> getWrappedIterable();

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ CloseableWrappedIterable<T> getWrappedIterable(int i11);

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ boolean isEager();

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ CloseableIterator<T> iterator(int i11);

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ CloseableIterator<T> iteratorThrow() throws SQLException;

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ CloseableIterator<T> iteratorThrow(int i11) throws SQLException;

    @Override // com.j256.ormlite.dao.ForeignCollection
    public int refresh(T t11) throws SQLException {
        Dao<T, ID> dao = this.dao;
        if (dao == null) {
            return 0;
        }
        return dao.refresh(t11);
    }

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ int refreshAll() throws SQLException;

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ int refreshCollection() throws SQLException;

    @Override // java.util.Collection
    public abstract boolean remove(Object obj);

    @Override // java.util.Collection
    public abstract boolean removeAll(Collection<?> collection);

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        boolean z11 = false;
        if (this.dao == null) {
            return false;
        }
        CloseableIterator<T> closeableIterator = closeableIterator();
        while (closeableIterator.hasNext()) {
            try {
                if (!collection.contains(closeableIterator.next())) {
                    closeableIterator.remove();
                    z11 = true;
                }
            } finally {
                try {
                    closeableIterator.close();
                } catch (SQLException unused) {
                }
            }
        }
        return z11;
    }

    @Override // com.j256.ormlite.dao.ForeignCollection
    public int update(T t11) throws SQLException {
        Dao<T, ID> dao = this.dao;
        if (dao == null) {
            return 0;
        }
        return dao.update(t11);
    }

    @Override // com.j256.ormlite.dao.ForeignCollection
    public abstract /* synthetic */ int updateAll() throws SQLException;
}
