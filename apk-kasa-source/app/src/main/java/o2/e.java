package o2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.t0;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.StringReader;
import o2.b;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: XmpMotionPhotoDescriptionParser.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f83845a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f83846b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f83847c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    @Nullable
    public static b a(String xmpString) throws IOException {
        try {
            return b(xmpString);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            s.h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    @Nullable
    private static b b(String xmpString) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(xmpString));
        xmlPullParserNewPullParser.next();
        if (!t0.e(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.createForMalformedContainer("Couldn't find xmp metadata", null);
        }
        ImmutableList<b.a> immutableListOf = ImmutableList.of();
        long jE = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (t0.e(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jE = e(xmlPullParserNewPullParser);
                immutableListOf = c(xmlPullParserNewPullParser);
            } else if (t0.e(xmlPullParserNewPullParser, "Container:Directory")) {
                immutableListOf = f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (t0.e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                immutableListOf = f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!t0.c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (immutableListOf.isEmpty()) {
            return null;
        }
        return new b(jE, immutableListOf);
    }

    private static ImmutableList<b.a> c(XmlPullParser xpp) {
        for (String str : f83847c) {
            String strA = t0.a(xpp, str);
            if (strA != null) {
                return ImmutableList.of(new b.a("image/jpeg", "Primary", 0L, 0L), new b.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return ImmutableList.of();
    }

    private static boolean d(XmlPullParser xpp) {
        for (String str : f83845a) {
            String strA = t0.a(xpp, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long e(XmlPullParser xpp) {
        for (String str : f83846b) {
            String strA = t0.a(xpp, str);
            if (strA != null) {
                long j11 = Long.parseLong(strA);
                if (j11 == -1) {
                    return -9223372036854775807L;
                }
                return j11;
            }
        }
        return -9223372036854775807L;
    }

    private static ImmutableList<b.a> f(XmlPullParser xpp, String containerNamespacePrefix, String itemNamespacePrefix) throws XmlPullParserException, IOException {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        String strConcat = String.valueOf(containerNamespacePrefix).concat(":Item");
        String strConcat2 = String.valueOf(containerNamespacePrefix).concat(":Directory");
        do {
            xpp.next();
            if (t0.e(xpp, strConcat)) {
                String strConcat3 = String.valueOf(itemNamespacePrefix).concat(":Mime");
                String strConcat4 = String.valueOf(itemNamespacePrefix).concat(":Semantic");
                String strConcat5 = String.valueOf(itemNamespacePrefix).concat(":Length");
                String strConcat6 = String.valueOf(itemNamespacePrefix).concat(":Padding");
                String strA = t0.a(xpp, strConcat3);
                String strA2 = t0.a(xpp, strConcat4);
                String strA3 = t0.a(xpp, strConcat5);
                String strA4 = t0.a(xpp, strConcat6);
                if (strA == null || strA2 == null) {
                    return ImmutableList.of();
                }
                aVarBuilder.a(new b.a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!t0.c(xpp, strConcat2));
        return aVarBuilder.k();
    }
}
