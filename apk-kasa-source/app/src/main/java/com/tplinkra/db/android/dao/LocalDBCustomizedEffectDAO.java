package com.tplinkra.db.android.dao;

import android.os.Trace;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.dao.GenericRawResults;
import com.j256.ormlite.dao.RawRowMapper;
import com.j256.ormlite.stmt.QueryBuilder;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import com.tplinkra.db.ormlite.adapter.OrmliteUtils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.exceptions.DBGeneralException;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class LocalDBCustomizedEffectDAO {
    private Dao<LocalDBCustomizedLightingEffect, String> customizedEffectDAO;
    private static final SDKLogger logger = SDKLogger.v(LocalDBCustomizedEffectDAO.class);
    private static final Object LOCK = new Object();
    private static volatile LocalDBCustomizedEffectDAO INSTANCE = null;

    private static class LocalDBCustomizedEffectRawRowMapper implements RawRowMapper<LocalDBCustomizedLightingEffect> {
        private static final int ID = 0;
        private static final int UPDATEDON = 1;
        private final Map<String, LocalDBCustomizedLightingEffect> localDBCustomizedEffectMap;

        private LocalDBCustomizedEffectRawRowMapper(Map<String, LocalDBCustomizedLightingEffect> map) {
            this.localDBCustomizedEffectMap = map;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.j256.ormlite.dao.RawRowMapper
        public LocalDBCustomizedLightingEffect mapRow(String[] strArr, String[] strArr2) throws SQLException {
            LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect = new LocalDBCustomizedLightingEffect();
            String str = strArr2[0];
            localDBCustomizedLightingEffect.setId(str);
            String str2 = strArr2[1];
            if (!TextUtils.a(str2)) {
                try {
                    localDBCustomizedLightingEffect.setUpdatedOn(Long.valueOf(new Date(Long.valueOf(str2).longValue()).getTime()));
                } catch (NumberFormatException e11) {
                    LocalDBCustomizedEffectDAO.logger.m(e11.getMessage());
                }
            }
            this.localDBCustomizedEffectMap.put(str, localDBCustomizedLightingEffect);
            return localDBCustomizedLightingEffect;
        }
    }

    private LocalDBCustomizedEffectDAO(ConnectionSource connectionSource) {
        this.customizedEffectDAO = null;
        try {
            this.customizedEffectDAO = DaoManager.createDao(connectionSource, LocalDBCustomizedLightingEffect.class);
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public static LocalDBCustomizedEffectDAO init(ConnectionSource connectionSource) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                Trace.beginSection("LocalDBCustomizedEffectDAO.init");
                INSTANCE = new LocalDBCustomizedEffectDAO(connectionSource);
                try {
                    try {
                        TableUtils.createTableIfNotExists(connectionSource, LocalDBCustomizedLightingEffect.class);
                    } catch (SQLException e11) {
                        throw new DBGeneralException(e11);
                    }
                } finally {
                    Trace.endSection();
                }
            }
        }
        return INSTANCE;
    }

    private void stampInstance(LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect) {
        Date date = new Date();
        if (localDBCustomizedLightingEffect.getCreatedOn() == null) {
            localDBCustomizedLightingEffect.setCreatedOn(Long.valueOf(date.getTime()));
        }
        localDBCustomizedLightingEffect.setUpdatedOn(Long.valueOf(date.getTime()));
    }

    public boolean create(LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect) {
        try {
            if (Utils.h0(localDBCustomizedLightingEffect.getId())) {
                localDBCustomizedLightingEffect.setId(Utils.G());
            }
            stampInstance(localDBCustomizedLightingEffect);
            return this.customizedEffectDAO.create(localDBCustomizedLightingEffect) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean exists(String str) throws SQLException {
        return this.customizedEffectDAO.queryForId(str) != null;
    }

    public LocalDBCustomizedLightingEffect getEffect(String str) {
        try {
            return this.customizedEffectDAO.queryForId(str);
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<LocalDBCustomizedLightingEffect> list() {
        try {
            return this.customizedEffectDAO.queryForAll();
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public Map<String, LocalDBCustomizedLightingEffect> queryAllCustomizedEffectIds() {
        HashMap map = new HashMap();
        try {
            GenericRawResults<UO> genericRawResultsQueryRaw = this.customizedEffectDAO.queryRaw(this.customizedEffectDAO.queryBuilder().selectColumns("id", "updatedOn").prepare().getStatement(), new LocalDBCustomizedEffectRawRowMapper(map), new String[0]);
            if (genericRawResultsQueryRaw != 0 && genericRawResultsQueryRaw.getResults() != null) {
                logger.k("Successfully queried for group ids");
            }
            return map;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean remove(LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect) {
        try {
            if (exists(localDBCustomizedLightingEffect)) {
                return this.customizedEffectDAO.delete(localDBCustomizedLightingEffect) == 1;
            }
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Effect not found.");
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean removeAll() {
        try {
            return this.customizedEffectDAO.deleteIds(queryAllCustomizedEffectIds().keySet()) == 1;
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean update(LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect) {
        try {
            if (!exists(localDBCustomizedLightingEffect)) {
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Effect not found.");
            }
            stampInstance(localDBCustomizedLightingEffect);
            return this.customizedEffectDAO.update(localDBCustomizedLightingEffect) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean exists(LocalDBCustomizedLightingEffect localDBCustomizedLightingEffect) throws SQLException {
        return exists(localDBCustomizedLightingEffect.getId());
    }

    public List<LocalDBCustomizedLightingEffect> list(Paginator paginator) throws SQLException {
        return list(paginator, null, null, null);
    }

    public List<LocalDBCustomizedLightingEffect> list(Paginator paginator, DateFilter dateFilter, List<Filter> list, SortBy sortBy) throws SQLException {
        QueryBuilder<LocalDBCustomizedLightingEffect, String> queryBuilder = this.customizedEffectDAO.queryBuilder();
        if (dateFilter != null || list != null) {
            OrmliteUtils.applyFilters(queryBuilder, dateFilter, list);
        }
        if (sortBy != null) {
            OrmliteUtils.applySortBy(queryBuilder, sortBy);
        }
        return OrmliteUtils.query(queryBuilder, OrmliteUtils.applyPaginator(this.customizedEffectDAO.queryBuilder(), list, paginator));
    }

    public boolean remove(String str) {
        try {
            if (exists(str)) {
                return this.customizedEffectDAO.deleteById(str) == 1;
            }
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Effect not found.");
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }
}
