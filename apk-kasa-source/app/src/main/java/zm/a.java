package zm;

import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.network.common.URLBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: OutBoundLinkBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lzm/a;", "", "", "a", "Lzm/b;", "Lzm/b;", "getConfig", "()Lzm/b;", "config", "<init>", "(Lzm/b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final OutBoundLinkConfig config;

    public a(OutBoundLinkConfig config) {
        j.h(config, "config");
        this.config = config;
    }

    public final String a() {
        String strF = qd0.a.a().f();
        String strA = qd0.a.a().a();
        URLBuilder uRLBuilder = new URLBuilder(strF);
        uRLBuilder.a("key", this.config.getKey());
        uRLBuilder.a("attr", this.config.getAttribute());
        uRLBuilder.a(AuthenticationConstants.FACET_COUNTRY, this.config.getCountry());
        uRLBuilder.a("utm_source", strA);
        uRLBuilder.a("utm_campaign", "KasaAppReferrals");
        if (this.config.getUtmContent() != null) {
            uRLBuilder.a("utm_content", this.config.getUtmContent());
        }
        String string = uRLBuilder.b().toString();
        j.g(string, "urlBuilder.build().toString()");
        return string;
    }
}
