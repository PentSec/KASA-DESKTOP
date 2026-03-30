package zm;

import com.tplinkra.iot.authentication.AuthenticationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: zm.b, reason: from toString */
/* JADX INFO: compiled from: OutBoundLinkConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\tB)\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000e\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lzm/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "key", "b", "attribute", AuthenticationConstants.FACET_COUNTRY, "d", "setUtmContent", "(Ljava/lang/String;)V", "utmContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class OutBoundLinkConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String attribute;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String country;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private String utmContent;

    /* JADX INFO: renamed from: zm.b$a */
    /* JADX INFO: compiled from: OutBoundLinkConfig.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\tR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\u000f"}, d2 = {"Lzm/b$a;", "", "", "key", "d", "attribute", "a", AuthenticationConstants.FACET_COUNTRY, "c", "Lzm/b;", "b", "Ljava/lang/String;", "utmContent", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String key;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String attribute;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private String country;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private String utmContent;

        public final a a(String attribute) {
            j.h(attribute, "attribute");
            this.attribute = attribute;
            return this;
        }

        public final OutBoundLinkConfig b() {
            String str = this.key;
            String str2 = null;
            if (str == null) {
                j.y("key");
                str = null;
            }
            String str3 = this.attribute;
            if (str3 == null) {
                j.y("attribute");
                str3 = null;
            }
            String str4 = this.country;
            if (str4 == null) {
                j.y(AuthenticationConstants.FACET_COUNTRY);
            } else {
                str2 = str4;
            }
            return new OutBoundLinkConfig(str, str3, str2, this.utmContent);
        }

        public final a c(String country) {
            j.h(country, "country");
            this.country = country;
            return this;
        }

        public final a d(String key) {
            j.h(key, "key");
            this.key = key;
            return this;
        }
    }

    public OutBoundLinkConfig(String key, String attribute, String country, String str) {
        j.h(key, "key");
        j.h(attribute, "attribute");
        j.h(country, "country");
        this.key = key;
        this.attribute = attribute;
        this.country = country;
        this.utmContent = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAttribute() {
        return this.attribute;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUtmContent() {
        return this.utmContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutBoundLinkConfig)) {
            return false;
        }
        OutBoundLinkConfig outBoundLinkConfig = (OutBoundLinkConfig) other;
        return j.c(this.key, outBoundLinkConfig.key) && j.c(this.attribute, outBoundLinkConfig.attribute) && j.c(this.country, outBoundLinkConfig.country) && j.c(this.utmContent, outBoundLinkConfig.utmContent);
    }

    public int hashCode() {
        int iHashCode = ((((this.key.hashCode() * 31) + this.attribute.hashCode()) * 31) + this.country.hashCode()) * 31;
        String str = this.utmContent;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "OutBoundLinkConfig(key=" + this.key + ", attribute=" + this.attribute + ", country=" + this.country + ", utmContent=" + this.utmContent + ')';
    }
}
