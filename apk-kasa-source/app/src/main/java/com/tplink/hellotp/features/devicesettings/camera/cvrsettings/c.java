package com.tplink.hellotp.features.devicesettings.camera.cvrsettings;

import com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraCVRSettingContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/c;", "", "<init>", "()V", "a", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/c$a;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class c {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.cvrsettings.c$a, reason: from toString */
    /* JADX INFO: compiled from: CameraCVRSettingContract.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\n\u0010\u001b¨\u0006 "}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/c$a;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "b", "()Z", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "d", "()Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "sdCardStatus", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;", "c", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;", "()Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;", "sdCardDetectStatus", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "totalStorage", "availableStorage", "<init>", "(ZLcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;Ljava/lang/String;Ljava/lang/String;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class CVRSettingViewState extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean enabled;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final SDCardStatus sdCardStatus;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final SDCardDetectStatus sdCardDetectStatus;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String totalStorage;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String availableStorage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CVRSettingViewState(boolean z11, SDCardStatus sdCardStatus, SDCardDetectStatus sDCardDetectStatus, String str, String str2) {
            super(null);
            j.h(sdCardStatus, "sdCardStatus");
            this.enabled = z11;
            this.sdCardStatus = sdCardStatus;
            this.sdCardDetectStatus = sDCardDetectStatus;
            this.totalStorage = str;
            this.availableStorage = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAvailableStorage() {
            return this.availableStorage;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final SDCardDetectStatus getSdCardDetectStatus() {
            return this.sdCardDetectStatus;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final SDCardStatus getSdCardStatus() {
            return this.sdCardStatus;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTotalStorage() {
            return this.totalStorage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CVRSettingViewState)) {
                return false;
            }
            CVRSettingViewState cVRSettingViewState = (CVRSettingViewState) other;
            return this.enabled == cVRSettingViewState.enabled && this.sdCardStatus == cVRSettingViewState.sdCardStatus && this.sdCardDetectStatus == cVRSettingViewState.sdCardDetectStatus && j.c(this.totalStorage, cVRSettingViewState.totalStorage) && j.c(this.availableStorage, cVRSettingViewState.availableStorage);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v11 */
        public int hashCode() {
            boolean z11 = this.enabled;
            ?? r02 = z11;
            if (z11) {
                r02 = 1;
            }
            int iHashCode = ((r02 * 31) + this.sdCardStatus.hashCode()) * 31;
            SDCardDetectStatus sDCardDetectStatus = this.sdCardDetectStatus;
            int iHashCode2 = (iHashCode + (sDCardDetectStatus == null ? 0 : sDCardDetectStatus.hashCode())) * 31;
            String str = this.totalStorage;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.availableStorage;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "CVRSettingViewState(enabled=" + this.enabled + ", sdCardStatus=" + this.sdCardStatus + ", sdCardDetectStatus=" + this.sdCardDetectStatus + ", totalStorage=" + this.totalStorage + ", availableStorage=" + this.availableStorage + ')';
        }
    }

    public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
        this();
    }

    private c() {
    }
}
