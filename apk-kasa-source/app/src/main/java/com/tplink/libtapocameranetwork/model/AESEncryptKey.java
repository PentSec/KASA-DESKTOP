package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AESEncryptKey;", "", "aes_key", "", "aes_iv", "(Ljava/lang/String;Ljava/lang/String;)V", "getAes_iv", "()Ljava/lang/String;", "getAes_key", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AESEncryptKey {
    private final String aes_iv;
    private final String aes_key;

    public AESEncryptKey(String aes_key, String aes_iv) {
        j.h(aes_key, "aes_key");
        j.h(aes_iv, "aes_iv");
        this.aes_key = aes_key;
        this.aes_iv = aes_iv;
    }

    public static /* synthetic */ AESEncryptKey copy$default(AESEncryptKey aESEncryptKey, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aESEncryptKey.aes_key;
        }
        if ((i11 & 2) != 0) {
            str2 = aESEncryptKey.aes_iv;
        }
        return aESEncryptKey.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAes_key() {
        return this.aes_key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAes_iv() {
        return this.aes_iv;
    }

    public final AESEncryptKey copy(String aes_key, String aes_iv) {
        j.h(aes_key, "aes_key");
        j.h(aes_iv, "aes_iv");
        return new AESEncryptKey(aes_key, aes_iv);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AESEncryptKey)) {
            return false;
        }
        AESEncryptKey aESEncryptKey = (AESEncryptKey) other;
        return j.c(this.aes_key, aESEncryptKey.aes_key) && j.c(this.aes_iv, aESEncryptKey.aes_iv);
    }

    public final String getAes_iv() {
        return this.aes_iv;
    }

    public final String getAes_key() {
        return this.aes_key;
    }

    public int hashCode() {
        return (this.aes_key.hashCode() * 31) + this.aes_iv.hashCode();
    }

    public String toString() {
        return "AESEncryptKey(aes_key=" + this.aes_key + ", aes_iv=" + this.aes_iv + ')';
    }
}
