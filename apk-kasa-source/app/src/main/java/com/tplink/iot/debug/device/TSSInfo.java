package com.tplink.iot.debug.device;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/debug/device/TSSInfo;", "", "tssSecretPublicKey", "", "tssSecretPrivateKey", "(Ljava/lang/String;Ljava/lang/String;)V", "getTssSecretPrivateKey", "()Ljava/lang/String;", "getTssSecretPublicKey", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TSSInfo {

    @z3.c("TssSecret.pri")
    private final String tssSecretPrivateKey;

    @z3.c("TssSecret.pub")
    private final String tssSecretPublicKey;

    public TSSInfo(String tssSecretPublicKey, String tssSecretPrivateKey) {
        kotlin.jvm.internal.j.h(tssSecretPublicKey, "tssSecretPublicKey");
        kotlin.jvm.internal.j.h(tssSecretPrivateKey, "tssSecretPrivateKey");
        this.tssSecretPublicKey = tssSecretPublicKey;
        this.tssSecretPrivateKey = tssSecretPrivateKey;
    }

    public static /* synthetic */ TSSInfo copy$default(TSSInfo tSSInfo, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tSSInfo.tssSecretPublicKey;
        }
        if ((i11 & 2) != 0) {
            str2 = tSSInfo.tssSecretPrivateKey;
        }
        return tSSInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTssSecretPublicKey() {
        return this.tssSecretPublicKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTssSecretPrivateKey() {
        return this.tssSecretPrivateKey;
    }

    public final TSSInfo copy(String tssSecretPublicKey, String tssSecretPrivateKey) {
        kotlin.jvm.internal.j.h(tssSecretPublicKey, "tssSecretPublicKey");
        kotlin.jvm.internal.j.h(tssSecretPrivateKey, "tssSecretPrivateKey");
        return new TSSInfo(tssSecretPublicKey, tssSecretPrivateKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TSSInfo)) {
            return false;
        }
        TSSInfo tSSInfo = (TSSInfo) other;
        return kotlin.jvm.internal.j.c(this.tssSecretPublicKey, tSSInfo.tssSecretPublicKey) && kotlin.jvm.internal.j.c(this.tssSecretPrivateKey, tSSInfo.tssSecretPrivateKey);
    }

    public final String getTssSecretPrivateKey() {
        return this.tssSecretPrivateKey;
    }

    public final String getTssSecretPublicKey() {
        return this.tssSecretPublicKey;
    }

    public int hashCode() {
        return (this.tssSecretPublicKey.hashCode() * 31) + this.tssSecretPrivateKey.hashCode();
    }

    public String toString() {
        return "TSSInfo(tssSecretPublicKey=" + this.tssSecretPublicKey + ", tssSecretPrivateKey=" + this.tssSecretPrivateKey + ')';
    }
}
