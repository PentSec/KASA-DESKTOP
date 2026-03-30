package com.tplink.iot.debug.floatingwindow;

import com.tplink.iot.debug.floatingwindow.DebugInfoItemManager;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugItemModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u0003\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/j;", "", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;", "a", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;", "b", "()Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;", "itemType", "", "Ljava/lang/String;", "c", "()Ljava/lang/String;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "", "Z", "()Z", "setEnabled", "(Z)V", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "<init>", "(Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;Ljava/lang/String;Z)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DebugInfoItemManager.ItemType itemType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    public j(DebugInfoItemManager.ItemType itemType, String title, boolean z11) {
        kotlin.jvm.internal.j.h(itemType, "itemType");
        kotlin.jvm.internal.j.h(title, "title");
        this.itemType = itemType;
        this.title = title;
        this.enabled = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DebugInfoItemManager.ItemType getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }
}
