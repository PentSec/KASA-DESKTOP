package com.tplinkra.iot.activities;

import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.SimpleEvent;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class Activity {
    private Long accountId;
    private List<Activity> childActivities;
    private Date createdOn;
    private DeviceContextImpl device;
    private SimpleEvent event;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72694id;
    private Boolean isNotificationThrottled;
    private Boolean isNotified;
    private Integer level;
    private Long locationId;
    private Activity parentActivity;
    private Set<String> searchTags;
    private Date updatedOn;

    public static class Builder {
        private Long accountId;
        private List<Activity> childActivities;
        private Date createdOn;
        private DeviceContextImpl device;
        private SimpleEvent event;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f72695id;
        private Boolean isNotificationThrottled;
        private Boolean isNotified;
        private Integer level;
        private Long locationId;
        private Activity parentActivity;
        private Set<String> searchTags;
        private Date updatedOn;

        public Builder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public Activity build() {
            Activity activity = new Activity();
            activity.setId(this.f72695id);
            activity.setAccountId(this.accountId);
            activity.setLocationId(this.locationId);
            activity.setNotified(this.isNotified);
            activity.setDevice(this.device);
            activity.setEvent(this.event);
            activity.setLevel(this.level);
            activity.setNotified(this.isNotified);
            Boolean bool = this.isNotificationThrottled;
            if (bool != null && bool.booleanValue()) {
                activity.setNotificationThrottled(this.isNotificationThrottled);
            }
            activity.setCreatedOn(this.createdOn);
            activity.setUpdatedOn(this.updatedOn);
            activity.setSearchTags(this.searchTags);
            activity.setParentActivity(this.parentActivity);
            activity.setChildActivities(this.childActivities);
            return activity;
        }

        public Builder childActivities(List<Activity> list) {
            this.childActivities = list;
            return this;
        }

        public Builder createdOn(Date date) {
            this.createdOn = date;
            return this;
        }

        public Builder device(DeviceContextImpl deviceContextImpl) {
            this.device = deviceContextImpl;
            return this;
        }

        public Builder event(Message message) {
            this.event = message.getEvent();
            this.device = message.getDevice();
            this.accountId = message.extractor().getAccountId();
            this.level = EventConstants.getEventLevel(message, this.device);
            this.searchTags = new HashSet();
            String eventName = message.extractor().getEventName();
            if (eventName != null) {
                this.searchTags.add(eventName);
            }
            return this;
        }

        public Builder id(String str) {
            this.f72695id = str;
            return this;
        }

        public Builder isNotificationThrottled(Boolean bool) {
            this.isNotificationThrottled = bool;
            return this;
        }

        public Builder isNotified(Boolean bool) {
            this.isNotified = bool;
            return this;
        }

        public Builder level(Integer num) {
            this.level = num;
            return this;
        }

        public Builder locationId(Long l11) {
            this.locationId = l11;
            return this;
        }

        public Builder parentActivity(Activity activity) {
            this.parentActivity = activity;
            return this;
        }

        public Builder searchTags(Set<String> set) {
            this.searchTags = set;
            return this;
        }

        public Builder updatedOn(Date date) {
            this.updatedOn = date;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public List<Activity> getChildActivities() {
        return this.childActivities;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public DeviceContextImpl getDevice() {
        return this.device;
    }

    public SimpleEvent getEvent() {
        return this.event;
    }

    public String getId() {
        return this.f72694id;
    }

    public Integer getLevel() {
        return this.level;
    }

    public Long getLocationId() {
        return this.locationId;
    }

    public Boolean getNotificationThrottled() {
        return this.isNotificationThrottled;
    }

    public Boolean getNotified() {
        return this.isNotified;
    }

    public Activity getParentActivity() {
        return this.parentActivity;
    }

    public Set<String> getSearchTags() {
        return this.searchTags;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setChildActivities(List<Activity> list) {
        this.childActivities = list;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.device = deviceContextImpl;
    }

    public void setEvent(SimpleEvent simpleEvent) {
        this.event = simpleEvent;
    }

    public void setId(String str) {
        this.f72694id = str;
    }

    public void setLevel(Integer num) {
        this.level = num;
    }

    public void setLocationId(Long l11) {
        this.locationId = l11;
    }

    public void setNotificationThrottled(Boolean bool) {
        this.isNotificationThrottled = bool;
    }

    public void setNotified(Boolean bool) {
        this.isNotified = bool;
    }

    public void setParentActivity(Activity activity) {
        this.parentActivity = activity;
    }

    public void setSearchTags(Set<String> set) {
        this.searchTags = set;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
