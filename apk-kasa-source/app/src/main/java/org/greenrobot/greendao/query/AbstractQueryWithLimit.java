package org.greenrobot.greendao.query;

import org.greenrobot.greendao.AbstractDao;

/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractQueryWithLimit<T> extends AbstractQuery<T> {
    protected final int limitPosition;
    protected final int offsetPosition;

    protected AbstractQueryWithLimit(AbstractDao<T, ?> abstractDao, String str, String[] strArr, int i11, int i12) {
        super(abstractDao, str, strArr);
        this.limitPosition = i11;
        this.offsetPosition = i12;
    }

    public void setLimit(int i11) {
        checkThread();
        int i12 = this.limitPosition;
        if (i12 == -1) {
            throw new IllegalStateException("Limit must be set with QueryBuilder before it can be used here");
        }
        this.parameters[i12] = Integer.toString(i11);
    }

    public void setOffset(int i11) {
        checkThread();
        int i12 = this.offsetPosition;
        if (i12 == -1) {
            throw new IllegalStateException("Offset must be set with QueryBuilder before it can be used here");
        }
        this.parameters[i12] = Integer.toString(i11);
    }

    @Override // org.greenrobot.greendao.query.AbstractQuery
    public AbstractQueryWithLimit<T> setParameter(int i11, Object obj) {
        if (i11 < 0 || !(i11 == this.limitPosition || i11 == this.offsetPosition)) {
            return (AbstractQueryWithLimit) super.setParameter(i11, obj);
        }
        throw new IllegalArgumentException("Illegal parameter index: " + i11);
    }
}
