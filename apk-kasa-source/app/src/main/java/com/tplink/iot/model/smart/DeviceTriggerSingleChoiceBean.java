package com.tplink.iot.model.smart;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.tplink.iot.model.smart.a, reason: from toString */
/* JADX INFO: compiled from: DeviceTriggerChoiceBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0007\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b'\u0010(BC\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0007\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b'\u0010)J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR$\u0010\u0019\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\t\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0010\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u0014\u0010\f\"\u0004\b \u0010\u000eR\"\u0010&\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\"\u001a\u0004\b\u001a\u0010#\"\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/tplink/iot/model/smart/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setTriggerId", "(Ljava/lang/String;)V", "triggerId", "b", "f", "setTriggerText", "triggerText", "c", "Ljava/lang/Object;", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "data", "d", "Z", "()Z", "setEnabled", "(Z)V", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setSubTitle", "subTitle", "I", "()I", "setTriggerIconId", "(I)V", "triggerIconId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZLjava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;ZLjava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class DeviceTriggerSingleChoiceBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String triggerId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String triggerText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private Object data;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean enabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private String subTitle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int triggerIconId;

    public DeviceTriggerSingleChoiceBean(String triggerId, String triggerText, Object obj, boolean z11, String str) {
        j.h(triggerId, "triggerId");
        j.h(triggerText, "triggerText");
        this.triggerId = triggerId;
        this.triggerText = triggerText;
        this.data = obj;
        this.enabled = z11;
        this.subTitle = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTriggerIconId() {
        return this.triggerIconId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTriggerId() {
        return this.triggerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceTriggerSingleChoiceBean)) {
            return false;
        }
        DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBean = (DeviceTriggerSingleChoiceBean) other;
        return j.c(this.triggerId, deviceTriggerSingleChoiceBean.triggerId) && j.c(this.triggerText, deviceTriggerSingleChoiceBean.triggerText) && j.c(this.data, deviceTriggerSingleChoiceBean.data) && this.enabled == deviceTriggerSingleChoiceBean.enabled && j.c(this.subTitle, deviceTriggerSingleChoiceBean.subTitle);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTriggerText() {
        return this.triggerText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        int iHashCode = ((this.triggerId.hashCode() * 31) + this.triggerText.hashCode()) * 31;
        Object obj = this.data;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        boolean z11 = this.enabled;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode2 + r12) * 31;
        String str = this.subTitle;
        return i11 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "DeviceTriggerSingleChoiceBean(triggerId=" + this.triggerId + ", triggerText=" + this.triggerText + ", data=" + this.data + ", enabled=" + this.enabled + ", subTitle=" + this.subTitle + ')';
    }

    public /* synthetic */ DeviceTriggerSingleChoiceBean(String str, String str2, Object obj, boolean z11, String str3, int i11, kotlin.jvm.internal.f fVar) {
        this(str, str2, (i11 & 4) != 0 ? null : obj, (i11 & 8) != 0 ? true : z11, (i11 & 16) != 0 ? null : str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeviceTriggerSingleChoiceBean(String triggerId, String triggerText, int i11, Object obj, boolean z11, String str) {
        this(triggerId, triggerText, obj, z11, str);
        j.h(triggerId, "triggerId");
        j.h(triggerText, "triggerText");
        this.triggerIconId = i11;
    }
}
