package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.y;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableMap;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: HttpMediaDrmCallback.java */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpDataSource.b f4520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f4521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, String> f4523d;

    public d0(@Nullable String defaultLicenseUrl, boolean forceDefaultLicenseUrl, HttpDataSource.b dataSourceFactory) {
        com.google.android.exoplayer2.util.a.a((forceDefaultLicenseUrl && TextUtils.isEmpty(defaultLicenseUrl)) ? false : true);
        this.f4520a = dataSourceFactory;
        this.f4521b = defaultLicenseUrl;
        this.f4522c = forceDefaultLicenseUrl;
        this.f4523d = new HashMap();
    }

    private static byte[] c(HttpDataSource.b dataSourceFactory, String url, @Nullable byte[] httpBody, Map<String, String> requestProperties) throws MediaDrmCallbackException {
        s3.p pVar = new s3.p(dataSourceFactory.a());
        com.google.android.exoplayer2.upstream.b bVarA = new b.C0086b().j(url).e(requestProperties).d(2).c(httpBody).b(1).a();
        int i11 = 0;
        com.google.android.exoplayer2.upstream.b bVarA2 = bVarA;
        while (true) {
            try {
                s3.i iVar = new s3.i(pVar, bVarA2);
                try {
                    return s0.O0(iVar);
                } catch (HttpDataSource.InvalidResponseCodeException e11) {
                    String strD = d(e11, i11);
                    if (strD == null) {
                        throw e11;
                    }
                    i11++;
                    bVarA2 = bVarA2.a().j(strD).a();
                } finally {
                    s0.n(iVar);
                }
            } catch (Exception e12) {
                throw new MediaDrmCallbackException(bVarA, (Uri) com.google.android.exoplayer2.util.a.e(pVar.o()), pVar.b(), pVar.n(), e12);
            }
        }
    }

    @Nullable
    private static String d(HttpDataSource.InvalidResponseCodeException exception, int manualRedirectCount) {
        Map<String, List<String>> map;
        List<String> list;
        int i11 = exception.responseCode;
        if (!((i11 == 307 || i11 == 308) && manualRedirectCount < 5) || (map = exception.headerFields) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // com.google.android.exoplayer2.drm.e0
    public byte[] a(UUID uuid, y.a request) throws MediaDrmCallbackException {
        String strB = request.b();
        if (this.f4522c || TextUtils.isEmpty(strB)) {
            strB = this.f4521b;
        }
        if (TextUtils.isEmpty(strB)) {
            throw new MediaDrmCallbackException(new b.C0086b().i(Uri.EMPTY).a(), Uri.EMPTY, ImmutableMap.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = com.google.android.exoplayer2.i.f4679e;
        map.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : com.google.android.exoplayer2.i.f4677c.equals(uuid) ? HttpHeaders.Values.APPLICATION_JSON : HttpPostBodyUtil.DEFAULT_BINARY_CONTENT_TYPE);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f4523d) {
            map.putAll(this.f4523d);
        }
        return c(this.f4520a, strB, request.a(), map);
    }

    @Override // com.google.android.exoplayer2.drm.e0
    public byte[] b(UUID uuid, y.d request) throws MediaDrmCallbackException {
        String strB = request.b();
        String strC = s0.C(request.a());
        StringBuilder sb2 = new StringBuilder(String.valueOf(strB).length() + 15 + String.valueOf(strC).length());
        sb2.append(strB);
        sb2.append("&signedRequest=");
        sb2.append(strC);
        return c(this.f4520a, sb2.toString(), null, Collections.emptyMap());
    }

    public void e(String name, String value) {
        com.google.android.exoplayer2.util.a.e(name);
        com.google.android.exoplayer2.util.a.e(value);
        synchronized (this.f4523d) {
            this.f4523d.put(name, value);
        }
    }
}
