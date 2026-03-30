package o3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.tplinkra.camera.impl.RetrieveActivityRequest;
import h3.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: TtmlNode.java */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f83875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f83876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f83877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f83878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f83879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final g f83880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final String[] f83881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f83882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f83883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final d f83884j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap<String, Integer> f83885k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HashMap<String, Integer> f83886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<d> f83887m;

    private d(@Nullable String tag, @Nullable String text, long startTimeUs, long endTimeUs, @Nullable g style, @Nullable String[] styleIds, String regionId, @Nullable String imageId, @Nullable d parent) {
        this.f83875a = tag;
        this.f83876b = text;
        this.f83883i = imageId;
        this.f83880f = style;
        this.f83881g = styleIds;
        this.f83877c = text != null;
        this.f83878d = startTimeUs;
        this.f83879e = endTimeUs;
        this.f83882h = (String) com.google.android.exoplayer2.util.a.e(regionId);
        this.f83884j = parent;
        this.f83885k = new HashMap<>();
        this.f83886l = new HashMap<>();
    }

    private void b(Map<String, g> globalStyles, a.b regionOutput, int start, int end, int verticalType) {
        g gVarF = f.f(this.f83880f, this.f83881g, globalStyles);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) regionOutput.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            regionOutput.o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (gVarF != null) {
            f.a(spannableStringBuilder2, start, end, gVarF, this.f83884j, globalStyles, verticalType);
            if ("p".equals(this.f83875a)) {
                if (gVarF.k() != Float.MAX_VALUE) {
                    regionOutput.m((gVarF.k() * (-90.0f)) / 100.0f);
                }
                if (gVarF.m() != null) {
                    regionOutput.p(gVarF.m());
                }
                if (gVarF.h() != null) {
                    regionOutput.j(gVarF.h());
                }
            }
        }
    }

    public static d c(@Nullable String tag, long startTimeUs, long endTimeUs, @Nullable g style, @Nullable String[] styleIds, String regionId, @Nullable String imageId, @Nullable d parent) {
        return new d(tag, null, startTimeUs, endTimeUs, style, styleIds, regionId, imageId, parent);
    }

    public static d d(String text) {
        return new d(null, f.b(text), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void e(SpannableStringBuilder builder) {
        for (a aVar : (a[]) builder.getSpans(0, builder.length(), a.class)) {
            builder.replace(builder.getSpanStart(aVar), builder.getSpanEnd(aVar), "");
        }
        for (int i11 = 0; i11 < builder.length(); i11++) {
            if (builder.charAt(i11) == ' ') {
                int i12 = i11 + 1;
                int i13 = i12;
                while (i13 < builder.length() && builder.charAt(i13) == ' ') {
                    i13++;
                }
                int i14 = i13 - i12;
                if (i14 > 0) {
                    builder.delete(i11, i14 + i11);
                }
            }
        }
        if (builder.length() > 0 && builder.charAt(0) == ' ') {
            builder.delete(0, 1);
        }
        for (int i15 = 0; i15 < builder.length() - 1; i15++) {
            if (builder.charAt(i15) == '\n') {
                int i16 = i15 + 1;
                if (builder.charAt(i16) == ' ') {
                    builder.delete(i16, i15 + 2);
                }
            }
        }
        if (builder.length() > 0 && builder.charAt(builder.length() - 1) == ' ') {
            builder.delete(builder.length() - 1, builder.length());
        }
        for (int i17 = 0; i17 < builder.length() - 1; i17++) {
            if (builder.charAt(i17) == ' ') {
                int i18 = i17 + 1;
                if (builder.charAt(i18) == '\n') {
                    builder.delete(i17, i18);
                }
            }
        }
        if (builder.length() <= 0 || builder.charAt(builder.length() - 1) != '\n') {
            return;
        }
        builder.delete(builder.length() - 1, builder.length());
    }

    private void i(TreeSet<Long> out, boolean descendsPNode) {
        boolean zEquals = "p".equals(this.f83875a);
        boolean zEquals2 = "div".equals(this.f83875a);
        if (descendsPNode || zEquals || (zEquals2 && this.f83883i != null)) {
            long j11 = this.f83878d;
            if (j11 != -9223372036854775807L) {
                out.add(Long.valueOf(j11));
            }
            long j12 = this.f83879e;
            if (j12 != -9223372036854775807L) {
                out.add(Long.valueOf(j12));
            }
        }
        if (this.f83887m == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f83887m.size(); i11++) {
            this.f83887m.get(i11).i(out, descendsPNode || zEquals);
        }
    }

    private static SpannableStringBuilder k(String resolvedRegionId, Map<String, a.b> regionOutputs) {
        if (!regionOutputs.containsKey(resolvedRegionId)) {
            a.b bVar = new a.b();
            bVar.o(new SpannableStringBuilder());
            regionOutputs.put(resolvedRegionId, bVar);
        }
        return (SpannableStringBuilder) com.google.android.exoplayer2.util.a.e(regionOutputs.get(resolvedRegionId).e());
    }

    private void n(long timeUs, String inheritedRegion, List<Pair<String, String>> regionImageList) {
        if (!"".equals(this.f83882h)) {
            inheritedRegion = this.f83882h;
        }
        if (m(timeUs) && "div".equals(this.f83875a) && this.f83883i != null) {
            regionImageList.add(new Pair<>(inheritedRegion, this.f83883i));
            return;
        }
        for (int i11 = 0; i11 < g(); i11++) {
            f(i11).n(timeUs, inheritedRegion, regionImageList);
        }
    }

    private void o(long timeUs, Map<String, g> globalStyles, Map<String, e> regionMaps, String inheritedRegion, Map<String, a.b> regionOutputs) {
        int i11;
        if (m(timeUs)) {
            String str = "".equals(this.f83882h) ? inheritedRegion : this.f83882h;
            Iterator<Map.Entry<String, Integer>> it = this.f83886l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f83885k.containsKey(key) ? this.f83885k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    b(globalStyles, (a.b) com.google.android.exoplayer2.util.a.e(regionOutputs.get(key)), iIntValue, iIntValue2, ((e) com.google.android.exoplayer2.util.a.e(regionMaps.get(str))).f83897j);
                }
            }
            while (i11 < g()) {
                f(i11).o(timeUs, globalStyles, regionMaps, str, regionOutputs);
                i11++;
            }
        }
    }

    private void p(long timeUs, boolean descendsPNode, String inheritedRegion, Map<String, a.b> regionOutputs) {
        this.f83885k.clear();
        this.f83886l.clear();
        if (RetrieveActivityRequest.DATA_TYPE_METADATA.equals(this.f83875a)) {
            return;
        }
        if (!"".equals(this.f83882h)) {
            inheritedRegion = this.f83882h;
        }
        if (this.f83877c && descendsPNode) {
            k(inheritedRegion, regionOutputs).append((CharSequence) com.google.android.exoplayer2.util.a.e(this.f83876b));
            return;
        }
        if ("br".equals(this.f83875a) && descendsPNode) {
            k(inheritedRegion, regionOutputs).append('\n');
            return;
        }
        if (m(timeUs)) {
            for (Map.Entry<String, a.b> entry : regionOutputs.entrySet()) {
                this.f83885k.put(entry.getKey(), Integer.valueOf(((CharSequence) com.google.android.exoplayer2.util.a.e(entry.getValue().e())).length()));
            }
            boolean zEquals = "p".equals(this.f83875a);
            for (int i11 = 0; i11 < g(); i11++) {
                f(i11).p(timeUs, descendsPNode || zEquals, inheritedRegion, regionOutputs);
            }
            if (zEquals) {
                f.c(k(inheritedRegion, regionOutputs));
            }
            for (Map.Entry<String, a.b> entry2 : regionOutputs.entrySet()) {
                this.f83886l.put(entry2.getKey(), Integer.valueOf(((CharSequence) com.google.android.exoplayer2.util.a.e(entry2.getValue().e())).length()));
            }
        }
    }

    public void a(d child) {
        if (this.f83887m == null) {
            this.f83887m = new ArrayList();
        }
        this.f83887m.add(child);
    }

    public d f(int index) {
        List<d> list = this.f83887m;
        if (list != null) {
            return list.get(index);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List<d> list = this.f83887m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<h3.a> h(long timeUs, Map<String, g> globalStyles, Map<String, e> regionMap, Map<String, String> imageMap) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        n(timeUs, this.f83882h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(timeUs, false, this.f83882h, treeMap);
        o(timeUs, globalStyles, regionMap, this.f83882h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = imageMap.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = (e) com.google.android.exoplayer2.util.a.e(regionMap.get(pair.first));
                arrayList2.add(new a.b().f(bitmapDecodeByteArray).k(eVar.f83889b).l(0).h(eVar.f83890c, 0).i(eVar.f83892e).n(eVar.f83893f).g(eVar.f83894g).r(eVar.f83897j).a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) com.google.android.exoplayer2.util.a.e(regionMap.get(entry.getKey()));
            a.b bVar = (a.b) entry.getValue();
            e((SpannableStringBuilder) com.google.android.exoplayer2.util.a.e(bVar.e()));
            bVar.h(eVar2.f83890c, eVar2.f83891d);
            bVar.i(eVar2.f83892e);
            bVar.k(eVar2.f83889b);
            bVar.n(eVar2.f83893f);
            bVar.q(eVar2.f83896i, eVar2.f83895h);
            bVar.r(eVar2.f83897j);
            arrayList2.add(bVar.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i11 = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i11] = it.next().longValue();
            i11++;
        }
        return jArr;
    }

    @Nullable
    public String[] l() {
        return this.f83881g;
    }

    public boolean m(long timeUs) {
        long j11 = this.f83878d;
        return (j11 == -9223372036854775807L && this.f83879e == -9223372036854775807L) || (j11 <= timeUs && this.f83879e == -9223372036854775807L) || ((j11 == -9223372036854775807L && timeUs < this.f83879e) || (j11 <= timeUs && timeUs < this.f83879e));
    }
}
