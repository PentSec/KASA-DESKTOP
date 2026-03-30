package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/UsrDefAudio;", "", "action", "", "id", "force", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getForce", "getId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UsrDefAudio {
    private final String action;
    private final String force;
    private final String id;

    public UsrDefAudio(String str, String id2, String force) {
        j.h(id2, "id");
        j.h(force, "force");
        this.action = str;
        this.id = id2;
        this.force = force;
    }

    public static /* synthetic */ UsrDefAudio copy$default(UsrDefAudio usrDefAudio, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = usrDefAudio.action;
        }
        if ((i11 & 2) != 0) {
            str2 = usrDefAudio.id;
        }
        if ((i11 & 4) != 0) {
            str3 = usrDefAudio.force;
        }
        return usrDefAudio.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getForce() {
        return this.force;
    }

    public final UsrDefAudio copy(String action, String id2, String force) {
        j.h(id2, "id");
        j.h(force, "force");
        return new UsrDefAudio(action, id2, force);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsrDefAudio)) {
            return false;
        }
        UsrDefAudio usrDefAudio = (UsrDefAudio) other;
        return j.c(this.action, usrDefAudio.action) && j.c(this.id, usrDefAudio.id) && j.c(this.force, usrDefAudio.force);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getForce() {
        return this.force;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        String str = this.action;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.id.hashCode()) * 31) + this.force.hashCode();
    }

    public String toString() {
        return "UsrDefAudio(action=" + this.action + ", id=" + this.id + ", force=" + this.force + ')';
    }

    public /* synthetic */ UsrDefAudio(String str, String str2, String str3, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : str, str2, str3);
    }
}
