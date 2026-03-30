package com.tplink.libtapocameranetwork.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CloudTerraceResetInfo;", "", "idList", "", "", "([Ljava/lang/String;)V", "getIdList", "()[Ljava/lang/String;", "[Ljava/lang/String;", "component1", "copy", "([Ljava/lang/String;)Lcom/tplink/libtapocameranetwork/model/CloudTerraceResetInfo;", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CloudTerraceResetInfo {

    @z3.c("id")
    private final String[] idList;

    public CloudTerraceResetInfo(String[] idList) {
        j.h(idList, "idList");
        this.idList = idList;
    }

    public static /* synthetic */ CloudTerraceResetInfo copy$default(CloudTerraceResetInfo cloudTerraceResetInfo, String[] strArr, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            strArr = cloudTerraceResetInfo.idList;
        }
        return cloudTerraceResetInfo.copy(strArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String[] getIdList() {
        return this.idList;
    }

    public final CloudTerraceResetInfo copy(String[] idList) {
        j.h(idList, "idList");
        return new CloudTerraceResetInfo(idList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!j.c(CloudTerraceResetInfo.class, other != null ? other.getClass() : null)) {
            return false;
        }
        j.f(other, "null cannot be cast to non-null type com.tplink.libtapocameranetwork.model.CloudTerraceResetInfo");
        return Arrays.equals(this.idList, ((CloudTerraceResetInfo) other).idList);
    }

    public final String[] getIdList() {
        return this.idList;
    }

    public int hashCode() {
        return Arrays.hashCode(this.idList);
    }

    public String toString() {
        return "CloudTerraceResetInfo(idList=" + Arrays.toString(this.idList) + ')';
    }
}
