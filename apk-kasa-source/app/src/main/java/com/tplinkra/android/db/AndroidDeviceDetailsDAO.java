package com.tplinkra.android.db;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.stmt.QueryBuilder;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.exceptions.DBGeneralException;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidDeviceDetailsDAO {
    private Dao<AndroidDeviceDetails, String> androidDeviceDetailsDAO;
    private Dao<Device, String> deviceDAO;
    private static final SDKLogger logger = SDKLogger.w(AndroidDeviceDetailsDAO.class.getName());
    private static final Object LOCK = new Object();
    private static volatile AndroidDeviceDetailsDAO INSTANCE = null;

    private AndroidDeviceDetailsDAO(ConnectionSource connectionSource, boolean z11) {
        this.androidDeviceDetailsDAO = null;
        this.deviceDAO = null;
        try {
            this.androidDeviceDetailsDAO = DaoManager.createDao(connectionSource, AndroidDeviceDetails.class);
            this.deviceDAO = DaoManager.createDao(connectionSource, Device.class);
            if (z11) {
                TableUtils.createTable(connectionSource, AndroidDeviceDetails.class);
            }
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBGeneralException(e11);
        }
    }

    public static AndroidDeviceDetailsDAO getInstance() {
        if (INSTANCE != null) {
            return INSTANCE;
        }
        throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_DAO_NOT_INITIALIZED), "AndroidDeviceDetails DAO not initialized");
    }

    public static AndroidDeviceDetailsDAO init(ConnectionSource connectionSource, boolean z11) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new AndroidDeviceDetailsDAO(connectionSource, z11);
            }
        }
        return INSTANCE;
    }

    public boolean create(AndroidDeviceDetails androidDeviceDetails) {
        try {
            return this.androidDeviceDetailsDAO.create(androidDeviceDetails) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBGeneralException(e11);
        }
    }

    public List<AndroidDeviceDetails> getAndroidDeviceDetailsByDeviceListType(DeviceListType deviceListType) {
        try {
            return this.androidDeviceDetailsDAO.query(this.androidDeviceDetailsDAO.queryBuilder().where().eq(AndroidDeviceDetails.DEVICE_LIST_TYPE, deviceListType.toString()).prepare());
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBGeneralException(e11);
        }
    }

    public List<Device> getDeviceByDeviceListType(DeviceListType deviceListType) {
        try {
            QueryBuilder<AndroidDeviceDetails, String> queryBuilder = this.androidDeviceDetailsDAO.queryBuilder();
            queryBuilder.where().eq(AndroidDeviceDetails.DEVICE_LIST_TYPE, deviceListType.toString());
            return this.deviceDAO.queryBuilder().join(queryBuilder).query();
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBGeneralException(e11);
        }
    }

    public AndroidDeviceDetails getDeviceDetailByDeviceAddress(String str) {
        try {
            QueryBuilder<Device, String> queryBuilder = this.deviceDAO.queryBuilder();
            queryBuilder.where().eq("deviceAddress", str);
            List<AndroidDeviceDetails> listQuery = this.androidDeviceDetailsDAO.queryBuilder().join(queryBuilder).query();
            if (listQuery == null || listQuery.size() <= 0) {
                return null;
            }
            return listQuery.get(0);
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBGeneralException(e11);
        }
    }

    public boolean remove(AndroidDeviceDetails androidDeviceDetails) {
        try {
            return this.androidDeviceDetailsDAO.delete(androidDeviceDetails) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBGeneralException(e11);
        }
    }

    public boolean update(AndroidDeviceDetails androidDeviceDetails) {
        try {
            return this.androidDeviceDetailsDAO.update(androidDeviceDetails) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBGeneralException(e11);
        }
    }
}
