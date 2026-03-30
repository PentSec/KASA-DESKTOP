package com.tplinkra.db.android.dao;

import android.os.Trace;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Account;
import com.tplinkra.db.android.model.Location;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class LocationDAO {
    private static final String TABLE_NAME = "locations";
    private Dao<Account, String> accountDAO;
    private Dao<Location, String> locationDAO;
    private static final SDKLogger logger = SDKLogger.v(LocationDAO.class);
    private static final Object LOCK = new Object();
    private static volatile LocationDAO INSTANCE = null;

    private LocationDAO(UserContext userContext, ConnectionSource connectionSource, boolean z11) {
        this.locationDAO = null;
        this.accountDAO = null;
        Trace.beginSection("LocationDAO#<init>");
        try {
            try {
                this.locationDAO = DaoManager.createDao(connectionSource, Location.class);
                this.accountDAO = DaoManager.createDao(connectionSource, Account.class);
                if (z11) {
                    TableUtils.createTable(connectionSource, Location.class);
                }
            } catch (SQLException e11) {
                logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
            }
        } finally {
            Trace.endSection();
        }
    }

    private boolean exists(Location location) {
        try {
            return this.locationDAO.queryForId(location.getId()) != null;
        } catch (SQLException e11) {
            logger.n(e11.getMessage(), e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public static LocationDAO getInstance() {
        if (INSTANCE != null) {
            return INSTANCE;
        }
        throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_DAO_NOT_INITIALIZED), "Location DAO not initialized");
    }

    public static LocationDAO init(UserContext userContext, ConnectionSource connectionSource, boolean z11) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new LocationDAO(userContext, connectionSource, z11);
            }
        }
        return INSTANCE;
    }

    private void stampInstance(Location location) {
        if (location.getCreatedOn() == null) {
            location.setCreatedOn(Long.valueOf(System.currentTimeMillis()));
        }
        location.setUpdatedOn(Long.valueOf(System.currentTimeMillis()));
    }

    public boolean create(Map map) {
        try {
            Location location = (Location) Utils.C(Utils.A0(map), Location.class);
            return exists(location) ? update(location, false) : create(location, false);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return false;
        }
    }

    public List<Location> getAllLocations() {
        try {
            return this.locationDAO.query(this.locationDAO.queryBuilder().prepare());
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public Location getLocation(String str) {
        try {
            Location location = new Location();
            location.setId(str);
            return this.locationDAO.queryForSameId(location);
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public Location getLocationByLocationAlias(String str) {
        try {
            List<Location> listQuery = this.locationDAO.query(this.locationDAO.queryBuilder().where().eq(Location.LOCATION_ALIAS, str).prepare());
            if (listQuery == null || listQuery.size() <= 0) {
                return null;
            }
            return listQuery.get(0);
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<Location> getLocationsByAccountEmail(String str) {
        try {
            Account accountQueryForFirst = this.accountDAO.queryForFirst(this.accountDAO.queryBuilder().where().eq("email", str).prepare());
            if (accountQueryForFirst == null) {
                return new ArrayList();
            }
            return this.locationDAO.query(this.locationDAO.queryBuilder().where().eq("accountId", accountQueryForFirst.getId()).prepare());
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean remove(Location location) {
        return remove(location, true);
    }

    public void removeAll() {
        try {
            List<Location> listQueryForAll = this.locationDAO.queryForAll();
            if (listQueryForAll == null || listQueryForAll.isEmpty()) {
                return;
            }
            try {
                this.locationDAO.delete(listQueryForAll);
            } catch (SQLException e11) {
                logger.n(e11.getMessage(), e11);
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
            }
        } catch (SQLException e12) {
            logger.n(e12.getMessage(), e12);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e12);
        }
    }

    public boolean update(Location location) {
        return update(location, true);
    }

    private boolean remove(Location location, boolean z11) {
        try {
            if (exists(location)) {
                return this.locationDAO.delete(location) == 1;
            }
            return false;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private boolean update(Location location, boolean z11) {
        if (!exists(location)) {
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Location does not exist");
        }
        try {
            stampInstance(location);
            return this.locationDAO.update(location) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean create(Location location) {
        return create(location, true);
    }

    private boolean create(Location location, boolean z11) {
        if (Utils.h0(location.getId())) {
            location.setId(Utils.G());
        }
        try {
            stampInstance(location);
            return this.locationDAO.create(location) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }
}
