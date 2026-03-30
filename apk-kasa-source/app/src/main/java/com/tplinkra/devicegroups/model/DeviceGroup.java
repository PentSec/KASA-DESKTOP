package com.tplinkra.devicegroups.model;

import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceGroup {
    private Long accountId;
    private String alias;
    private Date createdOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72610id;
    private List<GroupItem> items;
    private GroupType type;
    private Date updatedOn;

    public static final class Builder {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f72611id;

        private Builder() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Builder.class != obj.getClass()) {
                return false;
            }
            String str = this.f72611id;
            String str2 = ((Builder) obj).f72611id;
            if (str != null) {
                if (str.equals(str2)) {
                    return true;
                }
            } else if (str2 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            String str = this.f72611id;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public String getAlias() {
        return this.alias;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public String getId() {
        return this.f72610id;
    }

    public List<GroupItem> getItems() {
        return this.items;
    }

    public GroupType getType() {
        return this.type;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setId(String str) {
        this.f72610id = str;
    }

    public void setItems(List<GroupItem> list) {
        this.items = list;
    }

    public void setType(GroupType groupType) {
        this.type = groupType;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
