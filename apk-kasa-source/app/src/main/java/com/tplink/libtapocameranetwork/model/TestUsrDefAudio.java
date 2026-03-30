package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/TestUsrDefAudio;", "", "id", "", "force", "(Ljava/lang/String;Ljava/lang/String;)V", "action", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getForce", "getId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TestUsrDefAudio {
    private final String action;
    private final String force;
    private final String id;

    public TestUsrDefAudio(String str, String str2, String str3) {
        this.id = str;
        this.force = str2;
        this.action = str3;
    }

    public static /* synthetic */ TestUsrDefAudio copy$default(TestUsrDefAudio testUsrDefAudio, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = testUsrDefAudio.id;
        }
        if ((i11 & 2) != 0) {
            str2 = testUsrDefAudio.force;
        }
        if ((i11 & 4) != 0) {
            str3 = testUsrDefAudio.action;
        }
        return testUsrDefAudio.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getForce() {
        return this.force;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    public final TestUsrDefAudio copy(String id2, String force, String action) {
        return new TestUsrDefAudio(id2, force, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestUsrDefAudio)) {
            return false;
        }
        TestUsrDefAudio testUsrDefAudio = (TestUsrDefAudio) other;
        return j.c(this.id, testUsrDefAudio.id) && j.c(this.force, testUsrDefAudio.force) && j.c(this.action, testUsrDefAudio.action);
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
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.force;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.action;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "TestUsrDefAudio(id=" + this.id + ", force=" + this.force + ", action=" + this.action + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TestUsrDefAudio(String id2, String force) {
        this(id2, force, null);
        j.h(id2, "id");
        j.h(force, "force");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TestUsrDefAudio(String action) {
        this(null, null, action);
        j.h(action, "action");
    }
}
