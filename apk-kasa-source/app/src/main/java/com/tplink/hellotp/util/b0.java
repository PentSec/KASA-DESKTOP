package com.tplink.hellotp.util;

import com.tplinkra.network.common.URLBuilder;
import java.net.URI;
import kotlin.Metadata;

/* JADX INFO: compiled from: URIUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/util/b0;", "", "<init>", "()V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f22976b;

    /* JADX INFO: renamed from: com.tplink.hellotp.util.b0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: URIUtil.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/util/b0$a;", "", "", "baseUrl", "token", "Ljava/net/URI;", "b", "a", "TAG", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final URI b(String baseUrl, String token) {
            try {
                URLBuilder uRLBuilder = new URLBuilder(baseUrl);
                uRLBuilder.a("token", token);
                return uRLBuilder.b();
            } catch (Exception e11) {
                r.c(c(), "Get url fail", e11);
                return null;
            }
        }

        public final String a(String baseUrl, String token) {
            kotlin.jvm.internal.j.h(baseUrl, "baseUrl");
            URI uriB = b(baseUrl, token);
            String string = uriB != null ? uriB.toString() : null;
            return string == null ? "" : string;
        }

        public final String c() {
            return b0.f22976b;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = b0.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "URIUtil::class.java.simpleName");
        f22976b = simpleName;
    }
}
