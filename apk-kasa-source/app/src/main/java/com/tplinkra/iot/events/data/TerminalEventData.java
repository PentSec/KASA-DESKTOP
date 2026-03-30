package com.tplinkra.iot.events.data;

import com.tplinkra.iot.events.model.useraccount.Terminal;
import com.tplinkra.iot.events.model.useraccount.UserPlace;

/* JADX INFO: loaded from: classes7.dex */
public class TerminalEventData extends EventData {
    private Terminal terminal;
    private UserPlace userPlace;

    public Terminal getTerminal() {
        return this.terminal;
    }

    public UserPlace getUserPlace() {
        return this.userPlace;
    }

    public void setTerminal(Terminal terminal) {
        this.terminal = terminal;
    }

    public void setUserPlace(UserPlace userPlace) {
        this.userPlace = userPlace;
    }
}
