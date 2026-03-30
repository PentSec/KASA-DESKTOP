package com.tplinkra.iot.events.data;

import com.tplinkra.iot.events.model.useraccount.Terminal;
import com.tplinkra.iot.events.model.useraccount.UserPlace;

/* JADX INFO: loaded from: classes7.dex */
public class LocationEventData extends EventData {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72897id;
    private Terminal terminal;
    private UserPlace userPlace;

    public Long getId() {
        return this.f72897id;
    }

    public Terminal getTerminal() {
        return this.terminal;
    }

    public UserPlace getUserPlace() {
        return this.userPlace;
    }

    public void setId(Long l11) {
        this.f72897id = l11;
    }

    public void setTerminal(Terminal terminal) {
        this.terminal = terminal;
    }

    public void setUserPlace(UserPlace userPlace) {
        this.userPlace = userPlace;
    }
}
