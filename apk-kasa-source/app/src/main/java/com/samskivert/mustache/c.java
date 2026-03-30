package com.samskivert.mustache;

import com.j256.ormlite.stmt.query.SimpleComparison;
import com.samskivert.mustache.d;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: Escapers.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d.i f10289a = a(new String[]{"&", "&amp;"}, new String[]{"'", "&#39;"}, new String[]{SSLClient.DOUBLE_QUOTATION, "&quot;"}, new String[]{SimpleComparison.LESS_THAN_OPERATION, "&lt;"}, new String[]{SimpleComparison.GREATER_THAN_OPERATION, "&gt;"}, new String[]{"`", "&#x60;"}, new String[]{"=", "&#x3D;"});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d.i f10290b = new a();

    /* JADX INFO: compiled from: Escapers.java */
    class b implements d.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[][] f10291a;

        b(String[][] strArr) {
            this.f10291a = strArr;
        }

        @Override // com.samskivert.mustache.d.i
        public String a(String str) {
            for (String[] strArr : this.f10291a) {
                str = str.replace(strArr[0], strArr[1]);
            }
            return str;
        }
    }

    public static d.i a(String[]... strArr) {
        return new b(strArr);
    }

    /* JADX INFO: compiled from: Escapers.java */
    class a implements d.i {
        a() {
        }

        @Override // com.samskivert.mustache.d.i
        public String a(String str) {
            return str;
        }
    }
}
