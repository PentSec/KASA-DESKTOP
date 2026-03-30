package com.tplinkra.notifications.impl;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.common.Request;
import com.tplinkra.notifications.model.DeviceSetting;
import com.tplinkra.notifications.model.EventSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteNotificationSettingsRequest extends Request {
    private Long accountId;
    private Boolean channelSettings;
    private Boolean deleteAll;
    private DeviceSetting device;
    private EventSetting event;
    private List<String> ids;
    private Boolean throttleSettings;

    public static Builder builder() {
        return new Builder();
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public Boolean getChannelSettings() {
        return this.channelSettings;
    }

    public Boolean getDeleteAll() {
        return this.deleteAll;
    }

    public DeviceSetting getDevice() {
        return this.device;
    }

    public EventSetting getEvent() {
        return this.event;
    }

    public List<String> getIds() {
        return this.ids;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteNotificationSettings";
    }

    public Boolean getThrottleSettings() {
        return this.throttleSettings;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setChannelSettings(Boolean bool) {
        this.channelSettings = bool;
    }

    public void setDeleteAll(Boolean bool) {
        this.deleteAll = bool;
    }

    public void setDevice(DeviceSetting deviceSetting) {
        this.device = deviceSetting;
    }

    public void setEvent(EventSetting eventSetting) {
        this.event = eventSetting;
    }

    public void setIds(List<String> list) {
        this.ids = list;
    }

    public void setThrottleSettings(Boolean bool) {
        this.throttleSettings = bool;
    }

    public static class Builder {
        private Long accountId;
        private Boolean channelSettings;
        private Boolean deleteAll;
        private DeviceSetting device;
        private EventSetting event;
        private List<String> ids;
        private Boolean throttleSettings;

        public Builder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public DeleteNotificationSettingsRequest build() {
            DeleteNotificationSettingsRequest deleteNotificationSettingsRequest = new DeleteNotificationSettingsRequest();
            deleteNotificationSettingsRequest.setAccountId(this.accountId);
            deleteNotificationSettingsRequest.setChannelSettings(this.channelSettings);
            deleteNotificationSettingsRequest.setThrottleSettings(this.throttleSettings);
            deleteNotificationSettingsRequest.setIds(this.ids);
            deleteNotificationSettingsRequest.setDevice(this.device);
            deleteNotificationSettingsRequest.setEvent(this.event);
            deleteNotificationSettingsRequest.setDeleteAll(this.deleteAll);
            return deleteNotificationSettingsRequest;
        }

        public Builder channelSettings(Boolean bool) {
            this.channelSettings = bool;
            return this;
        }

        public Builder deleteAll(Boolean bool) {
            this.deleteAll = bool;
            return this;
        }

        public Builder device(DeviceSetting deviceSetting) {
            this.device = deviceSetting;
            return this;
        }

        public Builder event(EventSetting eventSetting) {
            this.event = eventSetting;
            return this;
        }

        public Builder id(String str) {
            if (Utils.h0(str)) {
                return this;
            }
            if (this.ids == null) {
                this.ids = new ArrayList();
            }
            String strTrim = str.trim();
            if (this.ids.contains(strTrim)) {
                return this;
            }
            this.ids.add(strTrim);
            return this;
        }

        public Builder ids(String... strArr) {
            if (strArr != null && strArr.length != 0) {
                for (String str : strArr) {
                    id(str);
                }
            }
            return this;
        }

        public Builder throttleSettings(Boolean bool) {
            this.throttleSettings = bool;
            return this;
        }

        public Builder ids(List<String> list) {
            if (list != null && list.size() != 0) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    id(it.next());
                }
            }
            return this;
        }
    }
}
