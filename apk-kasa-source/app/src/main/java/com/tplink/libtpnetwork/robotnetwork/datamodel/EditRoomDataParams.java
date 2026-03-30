package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EditRoomDataParams;", "", "mapId", "", "operation", "", "extra", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EditRoomDataExtraParam;", "roomId", "(ILjava/lang/String;Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EditRoomDataExtraParam;I)V", "getExtra", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EditRoomDataExtraParam;", "getMapId", "()I", "getOperation", "()Ljava/lang/String;", "getRoomId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EditRoomDataParams {
    public static final String OPERATION_MERGE_ROOM = "merge";
    public static final String OPERATION_SPLIT_ROOM = "split";

    @c("extra")
    private final EditRoomDataExtraParam extra;

    @c("map_id")
    private final int mapId;

    @c("operation")
    private final String operation;

    @c("auto_area_id")
    private final int roomId;

    public EditRoomDataParams(int i11, String operation, EditRoomDataExtraParam extra, int i12) {
        j.h(operation, "operation");
        j.h(extra, "extra");
        this.mapId = i11;
        this.operation = operation;
        this.extra = extra;
        this.roomId = i12;
    }

    public static /* synthetic */ EditRoomDataParams copy$default(EditRoomDataParams editRoomDataParams, int i11, String str, EditRoomDataExtraParam editRoomDataExtraParam, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = editRoomDataParams.mapId;
        }
        if ((i13 & 2) != 0) {
            str = editRoomDataParams.operation;
        }
        if ((i13 & 4) != 0) {
            editRoomDataExtraParam = editRoomDataParams.extra;
        }
        if ((i13 & 8) != 0) {
            i12 = editRoomDataParams.roomId;
        }
        return editRoomDataParams.copy(i11, str, editRoomDataExtraParam, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EditRoomDataExtraParam getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRoomId() {
        return this.roomId;
    }

    public final EditRoomDataParams copy(int mapId, String operation, EditRoomDataExtraParam extra, int roomId) {
        j.h(operation, "operation");
        j.h(extra, "extra");
        return new EditRoomDataParams(mapId, operation, extra, roomId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditRoomDataParams)) {
            return false;
        }
        EditRoomDataParams editRoomDataParams = (EditRoomDataParams) other;
        return this.mapId == editRoomDataParams.mapId && j.c(this.operation, editRoomDataParams.operation) && j.c(this.extra, editRoomDataParams.extra) && this.roomId == editRoomDataParams.roomId;
    }

    public final EditRoomDataExtraParam getExtra() {
        return this.extra;
    }

    public final int getMapId() {
        return this.mapId;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final int getRoomId() {
        return this.roomId;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.mapId) * 31) + this.operation.hashCode()) * 31) + this.extra.hashCode()) * 31) + Integer.hashCode(this.roomId);
    }

    public String toString() {
        return "EditRoomDataParams(mapId=" + this.mapId + ", operation=" + this.operation + ", extra=" + this.extra + ", roomId=" + this.roomId + ')';
    }

    public /* synthetic */ EditRoomDataParams(int i11, String str, EditRoomDataExtraParam editRoomDataExtraParam, int i12, int i13, f fVar) {
        this(i11, str, editRoomDataExtraParam, (i13 & 8) != 0 ? 1 : i12);
    }
}
