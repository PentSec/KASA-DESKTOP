package com.tplink.hellotp.features.onboarding;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: OnboardingCriteria.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001\u0016B=\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u000e\u0012\b\b\u0002\u0010 \u001a\u00020\u000e\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b%\u0010&B\u0011\b\u0016\u0012\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b%\u0010(J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003R$\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010 \u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR$\u0010\"\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b!\u0010\u0014R$\u0010$\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b#\u0010\u0014¨\u0006*"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/OnboardingCriteria;", "Landroid/os/Parcelable;", "", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "Lpf0/j;", "writeToParcel", "", "toString", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "setAddDeviceViewTypeVal", "(Ljava/lang/String;)V", "addDeviceViewTypeVal", "b", "Z", "e", "()Z", "setSupportWSSFlow", "(Z)V", "supportWSSFlow", "c", "d", "setSupportGSSFlow", "supportGSSFlow", "setDiscoveredDeviceId", "discoveredDeviceId", "setLinkingAuthorizationUrl", "linkingAuthorizationUrl", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "source", "(Landroid/os/Parcel;)V", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class OnboardingCriteria implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String addDeviceViewTypeVal;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean supportWSSFlow;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean supportGSSFlow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private String discoveredDeviceId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private String linkingAuthorizationUrl;
    public static final Parcelable.Creator<OnboardingCriteria> CREATOR = new a();

    /* JADX INFO: compiled from: OnboardingCriteria.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/tplink/hellotp/features/onboarding/OnboardingCriteria$a", "Landroid/os/Parcelable$Creator;", "Lcom/tplink/hellotp/features/onboarding/OnboardingCriteria;", "Landroid/os/Parcel;", "source", "a", "", "size", "", "b", "(I)[Lcom/tplink/hellotp/features/onboarding/OnboardingCriteria;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Parcelable.Creator<OnboardingCriteria> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public OnboardingCriteria createFromParcel(Parcel source) {
            j.h(source, "source");
            return new OnboardingCriteria(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OnboardingCriteria[] newArray(int size) {
            return new OnboardingCriteria[size];
        }
    }

    public OnboardingCriteria(String str, boolean z11, boolean z12, String str2, String str3) {
        this.addDeviceViewTypeVal = str;
        this.supportWSSFlow = z11;
        this.supportGSSFlow = z12;
        this.discoveredDeviceId = str2;
        this.linkingAuthorizationUrl = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddDeviceViewTypeVal() {
        return this.addDeviceViewTypeVal;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDiscoveredDeviceId() {
        return this.discoveredDeviceId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLinkingAuthorizationUrl() {
        return this.linkingAuthorizationUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getSupportGSSFlow() {
        return this.supportGSSFlow;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getSupportWSSFlow() {
        return this.supportWSSFlow;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingCriteria)) {
            return false;
        }
        OnboardingCriteria onboardingCriteria = (OnboardingCriteria) other;
        return j.c(this.addDeviceViewTypeVal, onboardingCriteria.addDeviceViewTypeVal) && this.supportWSSFlow == onboardingCriteria.supportWSSFlow && this.supportGSSFlow == onboardingCriteria.supportGSSFlow && j.c(this.discoveredDeviceId, onboardingCriteria.discoveredDeviceId) && j.c(this.linkingAuthorizationUrl, onboardingCriteria.linkingAuthorizationUrl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        String str = this.addDeviceViewTypeVal;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z11 = this.supportWSSFlow;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int i11 = (iHashCode + r22) * 31;
        boolean z12 = this.supportGSSFlow;
        int i12 = (i11 + (z12 ? 1 : z12)) * 31;
        String str2 = this.discoveredDeviceId;
        int iHashCode2 = (i12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.linkingAuthorizationUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "OnboardingCriteria(addDeviceViewTypeVal=" + this.addDeviceViewTypeVal + ", supportWSSFlow=" + this.supportWSSFlow + ", supportGSSFlow=" + this.supportGSSFlow + ", discoveredDeviceId=" + this.discoveredDeviceId + ", linkingAuthorizationUrl=" + this.linkingAuthorizationUrl + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i11) {
        j.h(dest, "dest");
        dest.writeString(this.addDeviceViewTypeVal);
        dest.writeInt(this.supportWSSFlow ? 1 : 0);
        dest.writeInt(this.supportGSSFlow ? 1 : 0);
        dest.writeString(this.discoveredDeviceId);
        dest.writeString(this.linkingAuthorizationUrl);
    }

    public /* synthetic */ OnboardingCriteria(String str, boolean z11, boolean z12, String str2, String str3, int i11, f fVar) {
        this(str, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnboardingCriteria(Parcel source) {
        this(source.readString(), 1 == source.readInt(), 1 == source.readInt(), source.readString(), source.readString());
        j.h(source, "source");
    }
}
