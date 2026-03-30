package com.tplinkra.db.ormlite.adapter;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.stmt.QueryBuilder;
import com.j256.ormlite.support.ConnectionSource;
import com.tplinkra.common.db.DataAccessObject;
import com.tplinkra.common.db.HasID;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.ReadWriteStrongConsistencyConfig;
import com.tplinkra.iot.exceptions.DBGeneralException;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDataAccessObject<T extends HasID> implements DataAccessObject {
    private Dao<T, Long> readOnlyDao;
    private Dao<T, Long> readWriteDao;
    private ReadWriteStrongConsistencyConfig readWriteStrongConsistencyConfig;

    public AbstractDataAccessObject(ConnectionSource connectionSource, Class<T> cls) {
        this(connectionSource, null, cls);
    }

    private boolean isStrongConsistencyApplicable() {
        return this.readWriteStrongConsistencyConfig != null;
    }

    private int retryForStrongConsistencyDuringDelete(Long l11) {
        int i11 = 0;
        if (!isStrongConsistencyApplicable() || l11 == null) {
            return 0;
        }
        int retryLimit = this.readWriteStrongConsistencyConfig.getRetryLimit();
        int waitBetweenRetryInMs = this.readWriteStrongConsistencyConfig.getWaitBetweenRetryInMs();
        boolean z11 = false;
        do {
            try {
                Thread.sleep(waitBetweenRetryInMs);
                if (get(l11) != null) {
                    i11++;
                } else {
                    i11++;
                    z11 = true;
                }
                if (z11) {
                    break;
                }
            } catch (Exception e11) {
                throw new DBGeneralException(e11);
            }
        } while (i11 <= retryLimit);
        return z11 ? 1 : -1;
    }

    private T retryForStrongConsistencyDuringRead(Long l11) {
        T t11;
        if (!isStrongConsistencyApplicable() || l11 == null) {
            return null;
        }
        int retryLimit = this.readWriteStrongConsistencyConfig.getRetryLimit();
        int waitBetweenRetryInMs = this.readWriteStrongConsistencyConfig.getWaitBetweenRetryInMs();
        int i11 = 0;
        boolean z11 = false;
        do {
            try {
                Thread.sleep(waitBetweenRetryInMs);
                t11 = (T) get(l11);
                if (t11 == null) {
                    i11++;
                } else {
                    i11++;
                    z11 = true;
                }
                if (z11) {
                    break;
                }
            } catch (Exception e11) {
                throw new DBGeneralException(e11);
            }
        } while (i11 <= retryLimit);
        return t11;
    }

    private int retryForStrongConsistencyDuringWrite(T t11) {
        Long id2;
        int i11 = 0;
        if (!isStrongConsistencyApplicable() || (id2 = t11.getId()) == null) {
            return 0;
        }
        int retryLimit = this.readWriteStrongConsistencyConfig.getRetryLimit();
        int waitBetweenRetryInMs = this.readWriteStrongConsistencyConfig.getWaitBetweenRetryInMs();
        boolean z11 = false;
        do {
            try {
                Thread.sleep(waitBetweenRetryInMs);
                HasID hasID = get(id2);
                if (hasID == null || hasID.getUpdatedOn() == null || Utils.s(hasID.getUpdatedOn(), t11.getUpdatedOn()) < 0) {
                    i11++;
                } else {
                    i11++;
                    z11 = true;
                }
                if (z11) {
                    break;
                }
            } catch (Exception e11) {
                throw new DBGeneralException(e11);
            }
        } while (i11 <= retryLimit);
        return z11 ? 1 : -1;
    }

    public void create(T t11) throws SQLException {
        Date currentDateWithTruncatedSeconds = Utils.getCurrentDateWithTruncatedSeconds();
        t11.setCreatedOn(currentDateWithTruncatedSeconds);
        t11.setUpdatedOn(currentDateWithTruncatedSeconds);
        getWriteableDao().create(t11);
    }

    public int createWithStrongConsistency(T t11) throws SQLException {
        create(t11);
        return retryForStrongConsistencyDuringWrite(t11);
    }

    public void delete(Long l11) throws SQLException {
        getWriteableDao().deleteById(l11);
    }

    public int deleteWithStrongConsistency(Long l11) throws SQLException {
        delete(l11);
        return retryForStrongConsistencyDuringDelete(l11);
    }

    public boolean exists(Long l11) throws SQLException {
        return getReadableDao().idExists(l11);
    }

    public T get(Long l11) throws SQLException {
        return getReadableDao().queryForId(l11);
    }

    protected Dao<T, Long> getReadableDao() {
        Dao<T, Long> dao = this.readOnlyDao;
        if (dao != null) {
            return dao;
        }
        Dao<T, Long> dao2 = this.readWriteDao;
        if (dao2 != null) {
            return dao2;
        }
        throw new DBGeneralException("Readable DAO not found");
    }

    public T getWithStrongConsistency(Long l11) throws SQLException {
        T t11 = (T) get(l11);
        return t11 != null ? t11 : (T) retryForStrongConsistencyDuringRead(l11);
    }

    protected Dao<T, Long> getWriteableDao() {
        Dao<T, Long> dao = this.readWriteDao;
        if (dao != null) {
            return dao;
        }
        throw new DBGeneralException("Writeable DAO not found");
    }

    public List<T> list(Paginator paginator, List<Filter> list, SortBy sortBy) throws SQLException {
        return list(paginator, null, list, sortBy);
    }

    public void update(T t11) throws SQLException {
        t11.setUpdatedOn(Utils.getCurrentDateWithTruncatedSeconds());
        getWriteableDao().update(t11);
    }

    public int updateWithStrongConsistency(T t11) throws SQLException {
        update(t11);
        return retryForStrongConsistencyDuringWrite(t11);
    }

    public AbstractDataAccessObject(ConnectionSource connectionSource, ConnectionSource connectionSource2, Class<T> cls) {
        if (connectionSource != null) {
            try {
                this.readWriteDao = DaoManager.createDao(connectionSource, cls);
            } catch (SQLException e11) {
                throw new DBGeneralException(e11.getMessage(), e11);
            }
        }
        if (connectionSource2 != null) {
            this.readOnlyDao = DaoManager.createDao(connectionSource2, cls);
        }
    }

    public List<T> list(Paginator paginator, DateFilter dateFilter, List<Filter> list, SortBy sortBy) throws SQLException {
        QueryBuilder<T, Long> queryBuilder = getReadableDao().queryBuilder();
        if (dateFilter != null || list != null) {
            OrmliteUtils.applyFilters(queryBuilder, dateFilter, list);
        }
        if (sortBy != null) {
            OrmliteUtils.applySortBy(queryBuilder, sortBy);
        }
        return OrmliteUtils.query(queryBuilder, OrmliteUtils.applyPaginator(getReadableDao().queryBuilder(), list, paginator));
    }

    public AbstractDataAccessObject(ConnectionSource connectionSource, ConnectionSource connectionSource2, ReadWriteStrongConsistencyConfig readWriteStrongConsistencyConfig, Class<T> cls) {
        if (connectionSource != null) {
            try {
                this.readWriteDao = DaoManager.createDao(connectionSource, cls);
            } catch (SQLException e11) {
                throw new DBGeneralException(e11.getMessage(), e11);
            }
        }
        if (connectionSource2 != null) {
            this.readOnlyDao = DaoManager.createDao(connectionSource2, cls);
        }
        this.readWriteStrongConsistencyConfig = readWriteStrongConsistencyConfig;
    }

    public List<T> list() throws SQLException {
        return getReadableDao().queryForAll();
    }
}
