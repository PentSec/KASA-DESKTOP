package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackage;", "", "id", "", "avatarUrl", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, AppMeasurementSdk.ConditionalUserProperty.NAME, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvatarUrl", "()Ljava/lang/String;", "getId", "getName", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toCloudModel", "Lcom/tplink/iot/cloud/bean/robot/VoicePackage;", "toString", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VoicePackage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String avatarUrl;
    private final String id;
    private final String name;
    private final String title;

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackage$Companion;", "", "()V", "createFromCloudModel", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackage;", "voicePackage", "Lcom/tplink/iot/cloud/bean/robot/VoicePackage;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final VoicePackage createFromCloudModel(com.tplink.iot.cloud.bean.robot.VoicePackage voicePackage) {
            j.h(voicePackage, "voicePackage");
            return new VoicePackage(voicePackage.getId(), voicePackage.getAvatarUrl(), voicePackage.getTitle(), voicePackage.getName());
        }

        private Companion() {
        }
    }

    public VoicePackage(String id2, String avatarUrl, String title, String name) {
        j.h(id2, "id");
        j.h(avatarUrl, "avatarUrl");
        j.h(title, "title");
        j.h(name, "name");
        this.id = id2;
        this.avatarUrl = avatarUrl;
        this.title = title;
        this.name = name;
    }

    public static /* synthetic */ VoicePackage copy$default(VoicePackage voicePackage, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = voicePackage.id;
        }
        if ((i11 & 2) != 0) {
            str2 = voicePackage.avatarUrl;
        }
        if ((i11 & 4) != 0) {
            str3 = voicePackage.title;
        }
        if ((i11 & 8) != 0) {
            str4 = voicePackage.name;
        }
        return voicePackage.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final VoicePackage copy(String id2, String avatarUrl, String title, String name) {
        j.h(id2, "id");
        j.h(avatarUrl, "avatarUrl");
        j.h(title, "title");
        j.h(name, "name");
        return new VoicePackage(id2, avatarUrl, title, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoicePackage)) {
            return false;
        }
        VoicePackage voicePackage = (VoicePackage) other;
        return j.c(this.id, voicePackage.id) && j.c(this.avatarUrl, voicePackage.avatarUrl) && j.c(this.title, voicePackage.title) && j.c(this.name, voicePackage.name);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.avatarUrl.hashCode()) * 31) + this.title.hashCode()) * 31) + this.name.hashCode();
    }

    public final com.tplink.iot.cloud.bean.robot.VoicePackage toCloudModel() {
        return new com.tplink.iot.cloud.bean.robot.VoicePackage(this.id, this.avatarUrl, this.title, this.name);
    }

    public String toString() {
        return "VoicePackage(id=" + this.id + ", avatarUrl=" + this.avatarUrl + ", title=" + this.title + ", name=" + this.name + ')';
    }
}
