package com.tplinkra.db.android.dao;

import android.os.Trace;
import com.google.gson.e;
import com.google.gson.h;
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
import com.tplinkra.db.android.model.LocalDBGroup;
import com.tplinkra.db.ormlite.adapter.OrmliteUtils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.exceptions.DBGeneralException;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class LocalDBGroupDAO {
    private Dao<LocalDBGroup, String> groupDAO;
    private static final SDKLogger logger = SDKLogger.v(LocalDBGroupDAO.class);
    private static final Object LOCK = new Object();
    private static volatile LocalDBGroupDAO INSTANCE = null;

    private static class LocalDBGroupRawRowMapper implements RawRowMapper<LocalDBGroup> {
        private static final int ID = 0;
        private static final int UPDATEDON = 1;
        private final Map<String, LocalDBGroup> localDBGroupMap;

        private LocalDBGroupRawRowMapper(Map<String, LocalDBGroup> map) {
            this.localDBGroupMap = map;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.j256.ormlite.dao.RawRowMapper
        public LocalDBGroup mapRow(String[] strArr, String[] strArr2) throws SQLException {
            LocalDBGroup localDBGroup = new LocalDBGroup();
            String str = strArr2[0];
            localDBGroup.setId(str);
            String str2 = strArr2[1];
            if (!TextUtils.a(str2)) {
                try {
                    localDBGroup.setUpdatedOn(DateFormat.getDateInstance().parse(str2));
                } catch (ParseException e11) {
                    e11.printStackTrace();
                }
            }
            this.localDBGroupMap.put(str, localDBGroup);
            return localDBGroup;
        }
    }

    private LocalDBGroupDAO(ConnectionSource connectionSource) {
        this.groupDAO = null;
        try {
            this.groupDAO = DaoManager.createDao(connectionSource, LocalDBGroup.class);
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public static LocalDBGroupDAO init(ConnectionSource connectionSource) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                Trace.beginSection("LocalDBGroupDAO.init");
                INSTANCE = new LocalDBGroupDAO(connectionSource);
                try {
                    try {
                        TableUtils.createTableIfNotExists(connectionSource, LocalDBGroup.class);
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

    private void stampInstance(LocalDBGroup localDBGroup) {
        Date date = new Date();
        if (localDBGroup.getCreatedOn() == null) {
            localDBGroup.setCreatedOn(date);
        }
        localDBGroup.setUpdatedOn(date);
    }

    public boolean create(LocalDBGroup localDBGroup) {
        try {
            if (Utils.h0(localDBGroup.getId())) {
                localDBGroup.setId(Utils.G());
            }
            stampInstance(localDBGroup);
            return this.groupDAO.create(localDBGroup) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public void deviceRemoved(Long l11, String str) throws SQLException {
        List<LocalDBGroup> listQuery;
        if (l11 == null || l11.longValue() == 0 || Utils.h0(str) || (listQuery = this.groupDAO.queryBuilder().where().eq("accountId", l11).query()) == null || listQuery.size() == 0) {
            return;
        }
        for (LocalDBGroup localDBGroup : listQuery) {
            String items = localDBGroup.getItems();
            if (!Utils.h0(items)) {
                try {
                    e eVarR0 = Utils.r0(items);
                    e eVar = new e();
                    for (h hVar : eVarR0) {
                        if (!str.equals(Utils.W(hVar.f(), "id"))) {
                            eVar.o(hVar);
                        }
                    }
                    if (eVar.size() != eVarR0.size()) {
                        localDBGroup.setItems(eVar.toString());
                        update(localDBGroup);
                    }
                } catch (Exception e11) {
                    logger.m(e11.getMessage());
                }
            }
        }
    }

    public boolean exists(String str) throws SQLException {
        return this.groupDAO.queryForId(str) != null;
    }

    public LocalDBGroup getGroup(String str) {
        try {
            return this.groupDAO.queryForId(str);
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<LocalDBGroup> list() {
        try {
            return this.groupDAO.queryForAll();
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public Map<String, LocalDBGroup> queryAllGroupIds() {
        HashMap map = new HashMap();
        try {
            GenericRawResults<UO> genericRawResultsQueryRaw = this.groupDAO.queryRaw(this.groupDAO.queryBuilder().selectColumns("id", "updatedOn").prepare().getStatement(), new LocalDBGroupRawRowMapper(map), new String[0]);
            if (genericRawResultsQueryRaw != 0 && genericRawResultsQueryRaw.getResults() != null) {
                logger.k("Successfully queried for group ids");
            }
        } catch (SQLException e11) {
            logger.m(e11.getMessage());
        }
        return map;
    }

    public boolean remove(LocalDBGroup localDBGroup) {
        try {
            if (exists(localDBGroup)) {
                return this.groupDAO.delete(localDBGroup) == 1;
            }
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Group not found.");
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean removeAll() {
        try {
            return this.groupDAO.deleteIds(queryAllGroupIds().keySet()) == 1;
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean update(LocalDBGroup localDBGroup) {
        try {
            if (!exists(localDBGroup)) {
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Group not found.");
            }
            stampInstance(localDBGroup);
            return this.groupDAO.update(localDBGroup) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean exists(LocalDBGroup localDBGroup) throws SQLException {
        return this.groupDAO.queryForId(localDBGroup.getId()) != null;
    }

    public List<LocalDBGroup> list(Paginator paginator) throws SQLException {
        return list(paginator, null, null, null);
    }

    public List<LocalDBGroup> list(Paginator paginator, DateFilter dateFilter, List<Filter> list, SortBy sortBy) throws SQLException {
        QueryBuilder<LocalDBGroup, String> queryBuilder = this.groupDAO.queryBuilder();
        if (dateFilter != null || list != null) {
            OrmliteUtils.applyFilters(queryBuilder, dateFilter, list);
        }
        if (sortBy != null) {
            OrmliteUtils.applySortBy(queryBuilder, sortBy);
        }
        return OrmliteUtils.query(queryBuilder, OrmliteUtils.applyPaginator(this.groupDAO.queryBuilder(), list, paginator));
    }

    public boolean remove(String str) {
        try {
            if (exists(str)) {
                return this.groupDAO.deleteById(str) == 1;
            }
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Group not found.");
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }
}
