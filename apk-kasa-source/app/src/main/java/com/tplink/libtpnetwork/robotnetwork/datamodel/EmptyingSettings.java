package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EmptyingSettings;", "", "autoDustCollection", "", "dustCollectionMode", "", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getAutoDustCollection", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDustCollectionMode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EmptyingSettings;", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EmptyingSettings {

    @c("auto_dust_collection")
    private final Boolean autoDustCollection;

    @c("dust_collection_mode")
    private final Integer dustCollectionMode;

    public EmptyingSettings() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ EmptyingSettings copy$default(EmptyingSettings emptyingSettings, Boolean bool, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = emptyingSettings.autoDustCollection;
        }
        if ((i11 & 2) != 0) {
            num = emptyingSettings.dustCollectionMode;
        }
        return emptyingSettings.copy(bool, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAutoDustCollection() {
        return this.autoDustCollection;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDustCollectionMode() {
        return this.dustCollectionMode;
    }

    public final EmptyingSettings copy(Boolean autoDustCollection, Integer dustCollectionMode) {
        return new EmptyingSettings(autoDustCollection, dustCollectionMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptyingSettings)) {
            return false;
        }
        EmptyingSettings emptyingSettings = (EmptyingSettings) other;
        return j.c(this.autoDustCollection, emptyingSettings.autoDustCollection) && j.c(this.dustCollectionMode, emptyingSettings.dustCollectionMode);
    }

    public final Boolean getAutoDustCollection() {
        return this.autoDustCollection;
    }

    public final Integer getDustCollectionMode() {
        return this.dustCollectionMode;
    }

    public int hashCode() {
        Boolean bool = this.autoDustCollection;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.dustCollectionMode;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "EmptyingSettings(autoDustCollection=" + this.autoDustCollection + ", dustCollectionMode=" + this.dustCollectionMode + ')';
    }

    public EmptyingSettings(Boolean bool, Integer num) {
        this.autoDustCollection = bool;
        this.dustCollectionMode = num;
    }

    public /* synthetic */ EmptyingSettings(Boolean bool, Integer num, int i11, f fVar) {
        this((i11 & 1) != 0 ? Boolean.TRUE : bool, (i11 & 2) != 0 ? 1 : num);
    }
}
