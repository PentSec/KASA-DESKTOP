package com.tplink.hellotp.features.kasacare.model;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaCareTerm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/model/KasaCareTerm;", "", "key", "", "locKey", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getLocKey", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class KasaCareTerm {
    private final String key;
    private final String locKey;
    private final String title;

    public KasaCareTerm(String key, String locKey, String title) {
        j.h(key, "key");
        j.h(locKey, "locKey");
        j.h(title, "title");
        this.key = key;
        this.locKey = locKey;
        this.title = title;
    }

    public static /* synthetic */ KasaCareTerm copy$default(KasaCareTerm kasaCareTerm, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = kasaCareTerm.key;
        }
        if ((i11 & 2) != 0) {
            str2 = kasaCareTerm.locKey;
        }
        if ((i11 & 4) != 0) {
            str3 = kasaCareTerm.title;
        }
        return kasaCareTerm.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocKey() {
        return this.locKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final KasaCareTerm copy(String key, String locKey, String title) {
        j.h(key, "key");
        j.h(locKey, "locKey");
        j.h(title, "title");
        return new KasaCareTerm(key, locKey, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!j.c(KasaCareTerm.class, other != null ? other.getClass() : null)) {
            return false;
        }
        j.f(other, "null cannot be cast to non-null type com.tplink.hellotp.features.kasacare.model.KasaCareTerm");
        return j.c(this.key, ((KasaCareTerm) other).key);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLocKey() {
        return this.locKey;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.key.hashCode();
    }

    public String toString() {
        return "KasaCareTerm(key=" + this.key + ", locKey=" + this.locKey + ", title=" + this.title + ')';
    }
}
