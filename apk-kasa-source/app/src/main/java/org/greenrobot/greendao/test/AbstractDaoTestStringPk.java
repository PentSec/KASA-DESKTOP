package org.greenrobot.greendao.test;

import org.greenrobot.greendao.AbstractDao;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractDaoTestStringPk<D extends AbstractDao<T, String>, T> extends AbstractDaoTestSinglePk<D, T, String> {
    public AbstractDaoTestStringPk(Class<D> cls) {
        super(cls);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.test.AbstractDaoTestSinglePk
    public String createRandomPk() {
        int iNextInt = this.random.nextInt(30) + 1;
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < iNextInt; i11++) {
            sb2.append((char) (this.random.nextInt(25) + 97));
        }
        return sb2.toString();
    }
}
