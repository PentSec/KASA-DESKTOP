package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SmartAction;", "", "action", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Action;", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Action;)V", "getAction", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Action;", "setAction", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SmartAction {
    public static final int WORK_MODE_CLEAN = 1;
    public static final int WORK_MODE_RECALL = 2;
    private Action action;

    public SmartAction(Action action) {
        j.h(action, "action");
        this.action = action;
    }

    public final Action getAction() {
        return this.action;
    }

    public final void setAction(Action action) {
        j.h(action, "<set-?>");
        this.action = action;
    }
}
