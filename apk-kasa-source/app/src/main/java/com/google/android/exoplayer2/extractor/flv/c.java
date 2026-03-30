package com.google.android.exoplayer2.extractor.flv;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.d0;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k2.g;

/* JADX INFO: compiled from: ScriptTagPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f4602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f4603d;

    public c() {
        super(new g());
        this.f4601b = -9223372036854775807L;
        this.f4602c = new long[0];
        this.f4603d = new long[0];
    }

    private static Boolean g(d0 data) {
        return Boolean.valueOf(data.D() == 1);
    }

    @Nullable
    private static Object h(d0 data, int type) {
        if (type == 0) {
            return j(data);
        }
        if (type == 1) {
            return g(data);
        }
        if (type == 2) {
            return n(data);
        }
        if (type == 3) {
            return l(data);
        }
        if (type == 8) {
            return k(data);
        }
        if (type == 10) {
            return m(data);
        }
        if (type != 11) {
            return null;
        }
        return i(data);
    }

    private static Date i(d0 data) {
        Date date = new Date((long) j(data).doubleValue());
        data.Q(2);
        return date;
    }

    private static Double j(d0 data) {
        return Double.valueOf(Double.longBitsToDouble(data.w()));
    }

    private static HashMap<String, Object> k(d0 data) {
        int iH = data.H();
        HashMap<String, Object> map = new HashMap<>(iH);
        for (int i11 = 0; i11 < iH; i11++) {
            String strN = n(data);
            Object objH = h(data, o(data));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    private static HashMap<String, Object> l(d0 data) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strN = n(data);
            int iO = o(data);
            if (iO == 9) {
                return map;
            }
            Object objH = h(data, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    private static ArrayList<Object> m(d0 data) {
        int iH = data.H();
        ArrayList<Object> arrayList = new ArrayList<>(iH);
        for (int i11 = 0; i11 < iH; i11++) {
            Object objH = h(data, o(data));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    private static String n(d0 data) {
        int iJ = data.J();
        int iE = data.e();
        data.Q(iJ);
        return new String(data.d(), iE, iJ);
    }

    private static int o(d0 data) {
        return data.D();
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean b(d0 data) {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean c(d0 data, long timeUs) {
        if (o(data) != 2 || !"onMetaData".equals(n(data)) || o(data) != 8) {
            return false;
        }
        HashMap<String, Object> mapK = k(data);
        Object obj = mapK.get(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION);
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f4601b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapK.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f4602c = new long[size];
                this.f4603d = new long[size];
                for (int i11 = 0; i11 < size; i11++) {
                    Object obj5 = list.get(i11);
                    Object obj6 = list2.get(i11);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f4602c = new long[0];
                        this.f4603d = new long[0];
                        break;
                    }
                    this.f4602c[i11] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f4603d[i11] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f4601b;
    }

    public long[] e() {
        return this.f4603d;
    }

    public long[] f() {
        return this.f4602c;
    }
}
