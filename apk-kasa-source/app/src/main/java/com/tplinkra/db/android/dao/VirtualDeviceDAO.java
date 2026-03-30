package com.tplinkra.db.android.dao;

import android.os.Trace;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.db.android.model.VirtualDevice;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.exceptions.DBGeneralException;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class VirtualDeviceDAO {
    private Dao<VirtualDevice, String> virtualDeviceDAO;
    private static final SDKLogger logger = SDKLogger.v(VirtualDeviceDAO.class);
    private static final Object LOCK = new Object();
    private static volatile VirtualDeviceDAO INSTANCE = null;

    private VirtualDeviceDAO(ConnectionSource connectionSource, boolean z11) {
        this.virtualDeviceDAO = null;
        try {
            this.virtualDeviceDAO = DaoManager.createDao(connectionSource, VirtualDevice.class);
            if (z11) {
                TableUtils.createTable(connectionSource, VirtualDevice.class);
            }
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private boolean _create(VirtualDevice virtualDevice) {
        try {
            if (exists(virtualDevice)) {
                return _update(virtualDevice);
            }
            if (Utils.h0(virtualDevice.getId())) {
                virtualDevice.setId(Utils.G());
            }
            stampInstance(virtualDevice);
            cleanLocationInformation(virtualDevice);
            return this.virtualDeviceDAO.create(virtualDevice) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private boolean _remove(VirtualDevice virtualDevice) {
        try {
            if (exists(virtualDevice)) {
                return this.virtualDeviceDAO.delete(virtualDevice) == 1;
            }
            logger.m("Device: " + virtualDevice.getId() + " does not exist");
            return false;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private boolean _update(VirtualDevice virtualDevice) {
        try {
            if (!exists(virtualDevice)) {
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Device does not exist");
            }
            stampInstance(virtualDevice);
            cleanLocationInformation(virtualDevice);
            return this.virtualDeviceDAO.update(virtualDevice) == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private void cleanLocationInformation(VirtualDevice virtualDevice) {
        if (virtualDevice.getDeviceState() == null) {
            return;
        }
        DeviceState deviceState = virtualDevice.getDeviceState();
        deviceState.setLongitude(null);
        deviceState.setLatitude(null);
        virtualDevice.setDeviceState(deviceState);
    }

    public static VirtualDeviceDAO getInstance() {
        if (INSTANCE != null) {
            return INSTANCE;
        }
        throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_DAO_NOT_INITIALIZED), "VirtualDeviceDAO not initialized");
    }

    public static VirtualDeviceDAO init(ConnectionSource connectionSource, boolean z11) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                Trace.beginSection("VirtualDeviceDAO.init");
                INSTANCE = new VirtualDeviceDAO(connectionSource, z11);
                try {
                    try {
                        TableUtils.createTableIfNotExists(connectionSource, VirtualDevice.class);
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

    private void stampInstance(VirtualDevice virtualDevice) {
        if (virtualDevice.getCreatedOn() == null) {
            virtualDevice.setCreatedOn(Long.valueOf(System.currentTimeMillis()));
        }
        virtualDevice.setUpdatedOn(Long.valueOf(System.currentTimeMillis()));
    }

    public void create(VirtualDevice virtualDevice) {
        _create(virtualDevice);
    }

    public boolean exists(VirtualDevice virtualDevice) throws SQLException {
        boolean z11;
        if (Utils.k0(virtualDevice.getDeviceId()) && Utils.k0(virtualDevice.getDeviceKey())) {
            VirtualDevice virtualDevice2 = get(virtualDevice.getDeviceId(), virtualDevice.getDeviceKey());
            z11 = virtualDevice2 != null;
            if (z11 && Utils.h0(virtualDevice.getId())) {
                virtualDevice.setId(virtualDevice2.getId());
            }
        } else {
            z11 = false;
        }
        if (z11 || !Utils.k0(virtualDevice.getId())) {
            return z11;
        }
        return getById(virtualDevice.getId()) != null;
    }

    public VirtualDevice get(String str, String str2) throws SQLException {
        return this.virtualDeviceDAO.queryBuilder().where().eq("deviceId", str).and().eq(VirtualDevice.DEVICE_KEY, str2).queryForFirst();
    }

    public VirtualDevice getById(String str) throws SQLException {
        return this.virtualDeviceDAO.queryBuilder().where().eq("id", str).queryForFirst();
    }

    public List<VirtualDevice> getVirtualDevices(Device device) {
        try {
            return this.virtualDeviceDAO.query(this.virtualDeviceDAO.queryBuilder().where().eq("parentDeviceId", device.getDeviceId()).prepare());
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean remove(VirtualDevice virtualDevice) {
        return _remove(virtualDevice);
    }

    public boolean update(VirtualDevice virtualDevice) throws DBRuntimeException {
        return _update(virtualDevice);
    }
}
