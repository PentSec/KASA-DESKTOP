package com.tplinkra.db.android.model;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;
import com.tplinkra.common.db.DBObject;
import com.tplinkra.common.db.HasID;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
@DatabaseTable(tableName = "scenes_v2")
public class LocalDBScene implements HasID, DBObject {
    public static final String ACCOUNTID = "accountId";
    public static final String ALIAS = "alias";
    public static final String CONTROLS = "controls";
    public static final String CREATEDON = "createdOn";
    public static final String ID = "id";
    public static final String IMAGEURL = "imageUrl";
    public static final String LASTPLAYED = "lastPlayed";
    public static final String UDPATEDON = "updatedOn";
    public static final String USAGECOUNT = "usageCount";

    @DatabaseField
    private Long accountId;

    @DatabaseField
    private String alias;

    @DatabaseField
    private String controls;

    @DatabaseField(dataType = DataType.DATE_LONG)
    private Date createdOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @DatabaseField(id = true)
    private Long f72541id;

    @DatabaseField
    private String imageUrl;

    @DatabaseField(dataType = DataType.DATE_LONG)
    private Date lastPlayed;

    @DatabaseField(dataType = DataType.DATE_LONG)
    private Date updatedOn;

    @DatabaseField
    private Long usageCount;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getAlias() {
        return this.alias;
    }

    public String getControls() {
        return this.controls;
    }

    @Override // com.tplinkra.common.db.DBObject
    public Date getCreatedOn() {
        return this.createdOn;
    }

    @Override // com.tplinkra.common.db.HasID
    public Long getId() {
        return this.f72541id;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public Date getLastPlayed() {
        return this.lastPlayed;
    }

    @Override // com.tplinkra.common.db.DBObject
    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public Long getUsageCount() {
        return this.usageCount;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setControls(String str) {
        this.controls = str;
    }

    @Override // com.tplinkra.common.db.DBObject
    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    @Override // com.tplinkra.common.db.HasID
    public void setId(Long l11) {
        this.f72541id = l11;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setLastPlayed(Date date) {
        this.lastPlayed = date;
    }

    @Override // com.tplinkra.common.db.DBObject
    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }

    public void setUsageCount(Long l11) {
        this.usageCount = l11;
    }
}
