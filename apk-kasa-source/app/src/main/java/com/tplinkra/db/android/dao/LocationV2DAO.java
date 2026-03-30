package com.tplinkra.db.android.dao;

import android.os.Trace;
import com.j256.ormlite.dao.RawRowMapper;
import com.j256.ormlite.stmt.UpdateBuilder;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.db.android.DBEncryptionUtils;
import com.tplinkra.db.android.model.LocalDBLocation;
import com.tplinkra.db.ormlite.adapter.AbstractDataAccessObject;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.exceptions.DBGeneralException;
import com.tplinkra.iot.exceptions.DBRuntimeException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class LocationV2DAO extends AbstractDataAccessObject<LocalDBLocation> {
    private Crypto crypto;
    private static final SDKLogger logger = SDKLogger.v(LocationV2DAO.class);
    private static final Object LOCK = new Object();
    private static volatile LocationV2DAO INSTANCE = null;

    private LocationV2DAO(ConnectionSource connectionSource, Crypto crypto) {
        super(connectionSource, LocalDBLocation.class);
        this.crypto = crypto;
    }

    private LocalDBLocation decryptLocalDBLocation(LocalDBLocation localDBLocation) {
        if (!TextUtils.a(localDBLocation.getLongitude())) {
            localDBLocation.setLongitude(DBEncryptionUtils.decryptString(localDBLocation.getLongitude(), this.crypto));
        }
        if (!TextUtils.a(localDBLocation.getLatitude())) {
            localDBLocation.setLatitude(DBEncryptionUtils.decryptString(localDBLocation.getLatitude(), this.crypto));
        }
        return localDBLocation;
    }

    private List<LocalDBLocation> decryptLocations(List<LocalDBLocation> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<LocalDBLocation> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(decryptLocalDBLocation(it.next()));
            }
        }
        return arrayList;
    }

    private LocalDBLocation encryptLocalDBLocation(LocalDBLocation localDBLocation) {
        if (!TextUtils.a(localDBLocation.getLongitude())) {
            localDBLocation.setLongitude(DBEncryptionUtils.encryptString(localDBLocation.getLongitude(), this.crypto));
        }
        if (!TextUtils.a(localDBLocation.getLatitude())) {
            localDBLocation.setLatitude(DBEncryptionUtils.encryptString(localDBLocation.getLatitude(), this.crypto));
        }
        return localDBLocation;
    }

    public static LocationV2DAO getInstance() {
        if (INSTANCE != null) {
            return INSTANCE;
        }
        throw new DBRuntimeException(Integer.valueOf(ErrorConstants.DB_DAO_NOT_INITIALIZED), "SceneV2DAO not initialized");
    }

    public static LocationV2DAO init(ConnectionSource connectionSource, Crypto crypto) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                Trace.beginSection("LocationV2DAO.init");
                INSTANCE = new LocationV2DAO(connectionSource, crypto);
                try {
                    try {
                        TableUtils.createTableIfNotExists(connectionSource, LocalDBLocation.class);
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

    public void deleteAll() {
        try {
            List results = getWriteableDao().queryRaw(getWriteableDao().queryBuilder().selectColumns("id").prepare().getStatement(), new RawRowMapper<Long>() { // from class: com.tplinkra.db.android.dao.LocationV2DAO.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.j256.ormlite.dao.RawRowMapper
                public Long mapRow(String[] strArr, String[] strArr2) throws SQLException {
                    return Long.valueOf(Long.parseLong(strArr2[0]));
                }
            }, new String[0]).getResults();
            if (results == null || results.isEmpty()) {
                return;
            }
            getWriteableDao().deleteIds(results);
        } catch (SQLException e11) {
            logger.m(e11.getMessage());
        }
    }

    public void deleteAwayHomeSettings(LocalDBLocation localDBLocation, boolean z11, boolean z12, boolean z13) throws SQLException {
        UpdateBuilder<LocalDBLocation, Long> updateBuilder = getWriteableDao().updateBuilder();
        updateBuilder.where().idEq(localDBLocation.getId());
        if (z11) {
            updateBuilder.updateColumnValue(LocalDBLocation.AWAYSETTINGS, null);
        }
        if (z12) {
            updateBuilder.updateColumnValue(LocalDBLocation.HOMESETTINGS, null);
        }
        if (z13) {
            updateBuilder.updateColumnValue(LocalDBLocation.AWAYHOMESTATUS, null);
            updateBuilder.updateColumnValue(LocalDBLocation.AWAYHOMESTATUSUPDATEDON, null);
            updateBuilder.updateColumnValue(LocalDBLocation.AWAYHOMESTATUSSOURCE, null);
        }
        updateBuilder.updateColumnValue("updatedOn", new Date());
        updateBuilder.update();
    }

    public LocalDBLocation getByAccountId(Long l11) throws SQLException {
        return decryptLocalDBLocation(getReadableDao().queryBuilder().where().eq("accountId", l11).and().eq(LocalDBLocation.LOCATIONINDEX, 0L).queryForFirst());
    }

    @Override // com.tplinkra.db.ormlite.adapter.AbstractDataAccessObject
    public List<LocalDBLocation> list(Paginator paginator, List<Filter> list, SortBy sortBy) throws SQLException {
        return decryptLocations(super.list(paginator, list, sortBy));
    }

    public List<LocalDBLocation> listAllEncryptedLocations() throws SQLException {
        return super.list();
    }

    @Override // com.tplinkra.db.ormlite.adapter.AbstractDataAccessObject
    public void create(LocalDBLocation localDBLocation) throws SQLException {
        if (localDBLocation != null) {
            localDBLocation = encryptLocalDBLocation(localDBLocation);
        }
        super.create(localDBLocation);
    }

    @Override // com.tplinkra.db.ormlite.adapter.AbstractDataAccessObject
    public LocalDBLocation get(Long l11) throws SQLException {
        LocalDBLocation localDBLocation = (LocalDBLocation) super.get(l11);
        return localDBLocation != null ? decryptLocalDBLocation(localDBLocation) : localDBLocation;
    }

    @Override // com.tplinkra.db.ormlite.adapter.AbstractDataAccessObject
    public List<LocalDBLocation> list() throws SQLException {
        return decryptLocations(super.list());
    }

    @Override // com.tplinkra.db.ormlite.adapter.AbstractDataAccessObject
    public void update(LocalDBLocation localDBLocation) throws SQLException {
        update(localDBLocation, false, false, false);
    }

    public void update(LocalDBLocation localDBLocation, boolean z11, boolean z12, boolean z13) throws SQLException {
        LocalDBLocation localDBLocationEncryptLocalDBLocation = encryptLocalDBLocation(localDBLocation);
        UpdateBuilder<LocalDBLocation, Long> updateBuilder = getWriteableDao().updateBuilder();
        updateBuilder.where().idEq(localDBLocationEncryptLocalDBLocation.getId());
        if (localDBLocationEncryptLocalDBLocation.getAccountId() != null) {
            updateBuilder.updateColumnValue("accountId", localDBLocationEncryptLocalDBLocation.getAccountId());
        }
        if (localDBLocationEncryptLocalDBLocation.getLocationIndex() != null) {
            updateBuilder.updateColumnValue(LocalDBLocation.LOCATIONINDEX, localDBLocationEncryptLocalDBLocation.getLocationIndex());
        }
        if (localDBLocationEncryptLocalDBLocation.getAlias() != null) {
            updateBuilder.updateColumnValue("alias", localDBLocationEncryptLocalDBLocation.getAlias());
        }
        if (localDBLocationEncryptLocalDBLocation.getTimezoneId() != null) {
            updateBuilder.updateColumnValue(LocalDBLocation.TIMEZONEID, localDBLocationEncryptLocalDBLocation.getTimezoneId());
        }
        if (localDBLocationEncryptLocalDBLocation.getLatitude() != null) {
            updateBuilder.updateColumnValue("latitude", localDBLocationEncryptLocalDBLocation.getLatitude());
        }
        if (localDBLocationEncryptLocalDBLocation.getLongitude() != null) {
            updateBuilder.updateColumnValue("longitude", localDBLocationEncryptLocalDBLocation.getLongitude());
        }
        if (z11) {
            updateBuilder.updateColumnValue(LocalDBLocation.AWAYSETTINGS, null);
        } else if (localDBLocationEncryptLocalDBLocation.getAwaySettings() != null) {
            updateBuilder.updateColumnValue(LocalDBLocation.AWAYSETTINGS, localDBLocationEncryptLocalDBLocation.getAwaySettings());
        }
        if (z12) {
            updateBuilder.updateColumnValue(LocalDBLocation.HOMESETTINGS, null);
        } else if (localDBLocationEncryptLocalDBLocation.getHomeSettings() != null) {
            updateBuilder.updateColumnValue(LocalDBLocation.HOMESETTINGS, localDBLocationEncryptLocalDBLocation.getHomeSettings());
        }
        if (z13) {
            updateBuilder.updateColumnValue(LocalDBLocation.AWAYHOMESTATUS, null);
            updateBuilder.updateColumnValue(LocalDBLocation.AWAYHOMESTATUSUPDATEDON, null);
            updateBuilder.updateColumnValue(LocalDBLocation.AWAYHOMESTATUSSOURCE, null);
        } else {
            if (localDBLocationEncryptLocalDBLocation.getAwayHomeStatus() != null) {
                updateBuilder.updateColumnValue(LocalDBLocation.AWAYHOMESTATUS, localDBLocationEncryptLocalDBLocation.getAwayHomeStatus());
            }
            if (localDBLocationEncryptLocalDBLocation.getAwayHomeStatusUpdatedOn() != null) {
                updateBuilder.updateColumnValue(LocalDBLocation.AWAYHOMESTATUSUPDATEDON, localDBLocationEncryptLocalDBLocation.getAwayHomeStatusUpdatedOn());
            }
            if (localDBLocationEncryptLocalDBLocation.getAwayHomeStatusSource() != null) {
                updateBuilder.updateColumnValue(LocalDBLocation.AWAYHOMESTATUSSOURCE, localDBLocationEncryptLocalDBLocation.getAwayHomeStatusSource());
            }
        }
        if (localDBLocationEncryptLocalDBLocation.getUpdatedOn() != null) {
            updateBuilder.updateColumnValue("updatedOn", localDBLocationEncryptLocalDBLocation.getUpdatedOn());
        } else {
            updateBuilder.updateColumnValue("updatedOn", new Date());
        }
        updateBuilder.update();
    }

    public LocalDBLocation getByAccountId(Long l11, Long l12) throws SQLException {
        return decryptLocalDBLocation(getReadableDao().queryBuilder().where().eq("accountId", l11).and().eq(LocalDBLocation.LOCATIONINDEX, l12).queryForFirst());
    }
}
