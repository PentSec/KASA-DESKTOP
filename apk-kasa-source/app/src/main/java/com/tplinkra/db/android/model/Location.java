package com.tplinkra.db.android.model;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

/* JADX INFO: loaded from: classes7.dex */
@DatabaseTable(tableName = "locations")
public class Location {
    public static final String ACCOUNT_ID = "accountId";
    public static final String BIND_TO_CLOUD = "bindToCloud";
    public static final String CREATED_ON = "createdOn";
    public static final String ID = "id";
    public static final String LAST_SYNC_TIME = "lastSyncTime";
    public static final String LATITUDE = "latitude";
    public static final String LOCATION_ALIAS = "locationAlias";
    public static final String LONGITUDE = "longitude";
    public static final String TIMEZONE = "timezone";
    public static final String UPDATED_ON = "updatedOn";

    @DatabaseField
    private String accountId;

    @DatabaseField
    private Boolean bindToCloud;

    @DatabaseField
    private Long createdOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @DatabaseField(id = true, unique = true)
    private String f72542id;

    @DatabaseField
    private Long lastSyncTime;

    @DatabaseField
    private Double latitude;

    @DatabaseField(indexName = "location_locationAlias_idx", unique = false)
    private String locationAlias;

    @DatabaseField
    private Double longitude;

    @DatabaseField
    private String timezone;

    @DatabaseField
    private Long updatedOn;

    public String getAccountId() {
        return this.accountId;
    }

    public Boolean getBindToCloud() {
        return this.bindToCloud;
    }

    public Long getCreatedOn() {
        return this.createdOn;
    }

    public String getId() {
        return this.f72542id;
    }

    public Long getLastSyncTime() {
        return this.lastSyncTime;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public String getLocationAlias() {
        return this.locationAlias;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public Long getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setBindToCloud(Boolean bool) {
        this.bindToCloud = bool;
    }

    public void setCreatedOn(Long l11) {
        this.createdOn = l11;
    }

    public void setId(String str) {
        this.f72542id = str;
    }

    public void setLastSyncTime(Long l11) {
        this.lastSyncTime = l11;
    }

    public void setLatitude(Double d11) {
        this.latitude = d11;
    }

    public void setLocationAlias(String str) {
        this.locationAlias = str;
    }

    public void setLongitude(Double d11) {
        this.longitude = d11;
    }

    public void setTimezone(String str) {
        this.timezone = str;
    }

    public void setUpdatedOn(Long l11) {
        this.updatedOn = l11;
    }
}
