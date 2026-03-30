package com.tplinkra.notifications.model;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class EventSetting {
    private static final SDKLogger logger = SDKLogger.v(EventSetting.class);
    private List<String> names;
    private List<String> types;

    public void addName(String str) {
        if (this.names == null) {
            this.names = new ArrayList();
        }
        if (this.names.contains(str)) {
            return;
        }
        this.names.add(str);
    }

    public void addType(String str) {
        if (this.types == null) {
            this.types = new ArrayList();
        }
        if (this.types.contains(str)) {
            return;
        }
        this.types.add(str);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof EventSetting)) {
            return false;
        }
        EventSetting eventSetting = (EventSetting) obj;
        try {
            Utils.i(this.names, eventSetting.names, "names");
            Utils.i(this.types, eventSetting.types, "types");
            return true;
        } catch (RuntimeException e11) {
            logger.l(e11.getMessage(), e11);
            return false;
        }
    }

    public List<String> getNames() {
        return this.names;
    }

    public List<String> getTypes() {
        return this.types;
    }

    public boolean isEmpty() {
        return (nameExists() || typeExists()) ? false : true;
    }

    public boolean nameExists() {
        List<String> list = this.names;
        return list != null && list.size() > 0;
    }

    public void setNames(List<String> list) {
        this.names = list;
    }

    public void setTypes(List<String> list) {
        this.types = list;
    }

    public boolean typeExists() {
        List<String> list = this.types;
        return list != null && list.size() > 0;
    }
}
