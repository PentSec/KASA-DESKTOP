package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PlayUsrDefAudio;", "", "id", "", "force", "(Ljava/lang/String;Ljava/lang/String;)V", "getForce", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PlayUsrDefAudio {
    private final String force;
    private final String id;

    public PlayUsrDefAudio(String id2, String force) {
        j.h(id2, "id");
        j.h(force, "force");
        this.id = id2;
        this.force = force;
    }

    public static /* synthetic */ PlayUsrDefAudio copy$default(PlayUsrDefAudio playUsrDefAudio, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = playUsrDefAudio.id;
        }
        if ((i11 & 2) != 0) {
            str2 = playUsrDefAudio.force;
        }
        return playUsrDefAudio.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getForce() {
        return this.force;
    }

    public final PlayUsrDefAudio copy(String id2, String force) {
        j.h(id2, "id");
        j.h(force, "force");
        return new PlayUsrDefAudio(id2, force);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayUsrDefAudio)) {
            return false;
        }
        PlayUsrDefAudio playUsrDefAudio = (PlayUsrDefAudio) other;
        return j.c(this.id, playUsrDefAudio.id) && j.c(this.force, playUsrDefAudio.force);
    }

    public final String getForce() {
        return this.force;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.force.hashCode();
    }

    public String toString() {
        return "PlayUsrDefAudio(id=" + this.id + ", force=" + this.force + ')';
    }
}
