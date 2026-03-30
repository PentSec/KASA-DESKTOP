package com.tplink.iot.model.smart;

import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartConditionTriggerBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 $2\u00020\u0001:\u0001\u0003B/\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001e\u0010\u001fB\t\b\u0016¢\u0006\u0004\b\u001e\u0010 B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001e\u0010!B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001e\u0010\"B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001e\u0010#R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0011\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006%"}, d2 = {"Lcom/tplink/iot/model/smart/g;", "", "", "a", "I", "()I", "setItemType", "(I)V", "itemType", "Lcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;", "b", "Lcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;", "()Lcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;", "setScheduleSetting", "(Lcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;)V", "scheduleSetting", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "c", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "d", "()Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "setThingTrigger", "(Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;)V", "thingTrigger", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTerminalTrigger;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTerminalTrigger;", "()Lcom/tplink/iot/cloud/bean/smart/common/SmartTerminalTrigger;", "setTerminalTrigger", "(Lcom/tplink/iot/cloud/bean/smart/common/SmartTerminalTrigger;)V", "terminalTrigger", "<init>", "(ILcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;Lcom/tplink/iot/cloud/bean/smart/common/SmartTerminalTrigger;)V", "()V", "(ILcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;)V", "(ILcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;)V", "(ILcom/tplink/iot/cloud/bean/smart/common/SmartTerminalTrigger;)V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int itemType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private SmartScheduleSetting scheduleSetting;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private SmartThingTrigger thingTrigger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private SmartTerminalTrigger terminalTrigger;

    private g(int i11, SmartScheduleSetting smartScheduleSetting, SmartThingTrigger smartThingTrigger, SmartTerminalTrigger smartTerminalTrigger) {
        this.itemType = i11;
        this.scheduleSetting = smartScheduleSetting;
        this.thingTrigger = smartThingTrigger;
        this.terminalTrigger = smartTerminalTrigger;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SmartScheduleSetting getScheduleSetting() {
        return this.scheduleSetting;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SmartTerminalTrigger getTerminalTrigger() {
        return this.terminalTrigger;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SmartThingTrigger getThingTrigger() {
        return this.thingTrigger;
    }

    public g() {
        this(0, null, null, null);
    }

    public g(int i11, SmartScheduleSetting smartScheduleSetting) {
        this(i11, smartScheduleSetting, null, null);
    }

    public g(int i11, SmartThingTrigger smartThingTrigger) {
        this(i11, null, smartThingTrigger, null);
    }

    public g(int i11, SmartTerminalTrigger smartTerminalTrigger) {
        this(i11, null, null, smartTerminalTrigger);
    }
}
