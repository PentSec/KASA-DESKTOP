package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import org.json.JSONException;

/* JADX INFO: compiled from: ClearKeyUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class a {
    public static byte[] a(byte[] request) {
        return s0.f6669a >= 27 ? request : s0.g0(c(s0.C(request)));
    }

    public static byte[] b(byte[] response) {
        if (s0.f6669a >= 27) {
            return response;
        }
        try {
            org.json.b bVar = new org.json.b(s0.C(response));
            StringBuilder sb2 = new StringBuilder("{\"keys\":[");
            org.json.a jSONArray = bVar.getJSONArray("keys");
            for (int i11 = 0; i11 < jSONArray.g(); i11++) {
                if (i11 != 0) {
                    sb2.append(SSLClient.COMMA);
                }
                org.json.b bVarC = jSONArray.c(i11);
                sb2.append("{\"k\":\"");
                sb2.append(d(bVarC.getString("k")));
                sb2.append("\",\"kid\":\"");
                sb2.append(d(bVarC.getString("kid")));
                sb2.append("\",\"kty\":\"");
                sb2.append(bVarC.getString("kty"));
                sb2.append("\"}");
            }
            sb2.append("]}");
            return s0.g0(sb2.toString());
        } catch (JSONException e11) {
            String strValueOf = String.valueOf(s0.C(response));
            com.google.android.exoplayer2.util.s.d("ClearKeyUtil", strValueOf.length() != 0 ? "Failed to adjust response data: ".concat(strValueOf) : new String("Failed to adjust response data: "), e11);
            return response;
        }
    }

    private static String c(String base64) {
        return base64.replace('+', '-').replace('/', '_');
    }

    private static String d(String base64Url) {
        return base64Url.replace('-', '+').replace('_', '/');
    }
}
