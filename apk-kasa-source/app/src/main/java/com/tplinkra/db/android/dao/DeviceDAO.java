package com.tplinkra.db.android.dao;

import android.os.Trace;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.schema.Nullable;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.DBEncryptionUtils;
import com.tplinkra.db.android.DBListener;
import com.tplinkra.db.android.DataAccessObject;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceDAO implements DataAccessObject {
    private static final String TABLE_NAME = "devices";
    private Crypto crypto;
    private Dao<Device, String> deviceDAO;
    private Set<DBListener> listeners = new HashSet();
    private static final SDKLogger logger = SDKLogger.v(DeviceDAO.class);
    private static final Object LOCK = new Object();
    private static volatile DeviceDAO INSTANCE = null;

    private DeviceDAO(ConnectionSource connectionSource, boolean z11, Crypto crypto) {
        this.deviceDAO = null;
        Trace.beginSection("DeviceDAO#<init>");
        try {
            try {
                this.deviceDAO = DaoManager.createDao(connectionSource, Device.class);
                if (z11) {
                    TableUtils.createTable(connectionSource, Device.class);
                }
                this.crypto = crypto;
            } catch (SQLException e11) {
                logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
                throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
            }
        } finally {
            Trace.endSection();
        }
    }

    private void _added(Device device) {
        Iterator<DBListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onAdded(device);
        }
    }

    private boolean _create(Device device) {
        if (exists(device)) {
            return _update(device);
        }
        if (Utils.h0(device.getId())) {
            device.setId(Utils.G());
        }
        try {
            stampInstance(device);
            Device deviceEncryptDevice = encryptDevice(device);
            int iCreate = this.deviceDAO.create(deviceEncryptDevice);
            if (iCreate == 1) {
                _added(deviceEncryptDevice);
            }
            return iCreate == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private void _deleted(Device device) {
        Iterator<DBListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onRemoved(device);
        }
    }

    private void _edited(Device device) {
        Iterator<DBListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onEdit(device);
        }
    }

    private boolean _remove(Device device) {
        try {
            if (exists(device)) {
                int iDelete = this.deviceDAO.delete(device);
                if (iDelete == 1) {
                    _deleted(device);
                }
                return iDelete == 1;
            }
            logger.m("Device: " + device.getId() + " does not exist");
            return false;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private boolean _update(Device device) {
        if (!exists(device)) {
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Device does not exist");
        }
        try {
            stampInstance(device);
            Device deviceEncryptDevice = encryptDevice(device);
            int iUpdate = this.deviceDAO.update(deviceEncryptDevice);
            if (iUpdate == 1) {
                _edited(deviceEncryptDevice);
            }
            return iUpdate == 1;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    private boolean checkById(String str) {
        return getDevice(str) != null;
    }

    private boolean checkDeviceExistByDeviceId(String str) {
        try {
            List<Device> listQuery = this.deviceDAO.query(this.deviceDAO.queryBuilder().where().eq("deviceId", str).prepare());
            if (listQuery != null) {
                return listQuery.size() > 0;
            }
            return false;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    @Nullable
    private Device decryptDevice(Device device) {
        if (device == null) {
            return null;
        }
        if (!TextUtils.a(device.getIpAddress())) {
            device.setIpAddress(DBEncryptionUtils.decryptString(device.getIpAddress(), this.crypto));
        }
        if (!TextUtils.a(device.getUsername())) {
            device.setUsername(DBEncryptionUtils.decryptString(device.getUsername(), this.crypto));
        }
        if (!TextUtils.a(device.getPassword())) {
            device.setPassword(DBEncryptionUtils.decryptString(device.getPassword(), this.crypto));
        }
        return device;
    }

    private List<Device> decryptDevices(List<Device> list) {
        Trace.beginSection("DeviceDAO#decryptDevices");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Device device : list) {
                decryptDevice(device);
                arrayList.add(device);
            }
        }
        Trace.endSection();
        return arrayList;
    }

    @Nullable
    private Device encryptDevice(Device device) {
        if (device == null) {
            return null;
        }
        if (!TextUtils.a(device.getIpAddress())) {
            device.setIpAddress(DBEncryptionUtils.encryptString(device.getIpAddress(), this.crypto));
        }
        if (!TextUtils.a(device.getUsername())) {
            device.setUsername(DBEncryptionUtils.encryptString(device.getUsername(), this.crypto));
        }
        if (!TextUtils.a(device.getPassword())) {
            device.setPassword(DBEncryptionUtils.encryptString(device.getPassword(), this.crypto));
        }
        if (device.getDeviceStateData() != null) {
            DeviceState deviceStateData = device.getDeviceStateData();
            deviceStateData.setLatitude(null);
            deviceStateData.setLongitude(null);
            device.setDeviceState(deviceStateData);
        }
        return device;
    }

    private boolean exists(Device device) {
        boolean zCheckDeviceExistByDeviceId;
        if (Utils.k0(device.getDeviceId())) {
            zCheckDeviceExistByDeviceId = checkDeviceExistByDeviceId(device.getDeviceId());
            if (zCheckDeviceExistByDeviceId && Utils.h0(device.getId())) {
                device.setId(getDeviceByDeviceId(device.getDeviceId()).getId());
            }
        } else {
            zCheckDeviceExistByDeviceId = false;
        }
        return (zCheckDeviceExistByDeviceId || Utils.h0(device.getId())) ? zCheckDeviceExistByDeviceId : checkById(device.getId());
    }

    public static DeviceDAO getInstance() {
        if (INSTANCE != null) {
            return INSTANCE;
        }
        throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_DAO_NOT_INITIALIZED), "Device DAO not initialized");
    }

    public static DeviceDAO init(ConnectionSource connectionSource, boolean z11, Crypto crypto) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new DeviceDAO(connectionSource, z11, crypto);
            }
        }
        return INSTANCE;
    }

    private void stampInstance(Device device) {
        if (device.getCreatedOn() == null) {
            device.setCreatedOn(Long.valueOf(System.currentTimeMillis()));
        }
        device.setUpdatedOn(Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.tplinkra.db.android.DataAccessObject
    public void addListener(DBListener dBListener) {
        if (dBListener == null) {
            return;
        }
        this.listeners.add(dBListener);
    }

    public void create(Device device) {
        _create(device);
    }

    public List<Device> getAllDevices() {
        return decryptDevices(getAllEncryptedDevices());
    }

    public List<Device> getAllEncryptedDevices() {
        Trace.beginSection("DeviceDAO#getAllEncryptedDevices");
        new ArrayList();
        try {
            List<Device> listQuery = this.deviceDAO.query(this.deviceDAO.queryBuilder().prepare());
            Trace.endSection();
            return listQuery;
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public Device getDevice(String str) {
        try {
            Device device = new Device();
            device.setId(str);
            return decryptDevice(this.deviceDAO.queryForSameId(device));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public Device getDeviceByDeviceAddress(String str) {
        try {
            List<Device> listQuery = this.deviceDAO.query(this.deviceDAO.queryBuilder().where().eq("deviceAddress", str).prepare());
            if (listQuery == null || listQuery.size() <= 0) {
                return null;
            }
            return decryptDevice(listQuery.get(0));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public Device getDeviceByDeviceId(String str) {
        try {
            List<Device> listQuery = this.deviceDAO.query(this.deviceDAO.queryBuilder().where().eq("deviceId", str).prepare());
            if (listQuery == null || listQuery.size() <= 0) {
                return null;
            }
            return decryptDevice(listQuery.get(0));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<Device> getDevices(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getDevice(it.next()));
        }
        return decryptDevices(arrayList);
    }

    public List<Device> getDevicesByLocationId(String str) {
        try {
            return decryptDevices(this.deviceDAO.query(this.deviceDAO.queryBuilder().where().eq(Device.LOCATION_ID, str).prepare()));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<Device> getDevicesByOwnerId(String str) {
        try {
            return decryptDevices(this.deviceDAO.query(this.deviceDAO.queryBuilder().where().eq("ownerId", str).prepare()));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public List<Device> getDevicesByParentDeviceId(String str) {
        try {
            return decryptDevices(this.deviceDAO.query(this.deviceDAO.queryBuilder().where().eq("parentDeviceId", str).prepare()));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    protected String getTableName() {
        return TABLE_NAME;
    }

    public List<Device> list(String str) {
        new ArrayList();
        try {
            return decryptDevices(this.deviceDAO.query(this.deviceDAO.queryBuilder().where().eq("ownerId", str).prepare()));
        } catch (SQLException e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_GENERAL_ERROR), e11);
        }
    }

    public boolean remove(Device device) {
        List<Device> devicesByParentDeviceId = getDevicesByParentDeviceId(device.getDeviceId());
        if (devicesByParentDeviceId != null && devicesByParentDeviceId.size() > 0) {
            Iterator<Device> it = devicesByParentDeviceId.iterator();
            while (it.hasNext()) {
                _remove(it.next());
            }
        }
        return _remove(device);
    }

    public boolean update(Device device) throws DBRuntimeException {
        return _update(device);
    }
}
