package r2;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import io.netty.handler.codec.http.HttpHeaders;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: MetadataUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    static final String[] f87522a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", HttpHeaders.Names.TRAILER, "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    @Nullable
    private static CommentFrame a(int type, d0 data) {
        int iN = data.n();
        if (data.n() == 1684108385) {
            data.Q(8);
            String strY = data.y(iN - 16);
            return new CommentFrame("und", strY, strY);
        }
        String strValueOf = String.valueOf(a.a(type));
        s.h("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    @Nullable
    private static ApicFrame b(d0 data) {
        int iN = data.n();
        if (data.n() != 1684108385) {
            s.h("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iB = a.b(data.n());
        String str = iB == 13 ? "image/jpeg" : iB == 14 ? "image/png" : null;
        if (str == null) {
            StringBuilder sb2 = new StringBuilder(41);
            sb2.append("Unrecognized cover art flags: ");
            sb2.append(iB);
            s.h("MetadataUtil", sb2.toString());
            return null;
        }
        data.Q(4);
        int i11 = iN - 16;
        byte[] bArr = new byte[i11];
        data.j(bArr, 0, i11);
        return new ApicFrame(str, null, 3, bArr);
    }

    @Nullable
    public static Metadata.Entry c(d0 ilst) {
        int iE = ilst.e() + ilst.n();
        int iN = ilst.n();
        int i11 = (iN >> 24) & 255;
        try {
            if (i11 == 169 || i11 == 253) {
                int i12 = 16777215 & iN;
                if (i12 == 6516084) {
                    return a(iN, ilst);
                }
                if (i12 == 7233901 || i12 == 7631467) {
                    return h(iN, "TIT2", ilst);
                }
                if (i12 == 6516589 || i12 == 7828084) {
                    return h(iN, "TCOM", ilst);
                }
                if (i12 == 6578553) {
                    return h(iN, "TDRC", ilst);
                }
                if (i12 == 4280916) {
                    return h(iN, "TPE1", ilst);
                }
                if (i12 == 7630703) {
                    return h(iN, "TSSE", ilst);
                }
                if (i12 == 6384738) {
                    return h(iN, "TALB", ilst);
                }
                if (i12 == 7108978) {
                    return h(iN, "USLT", ilst);
                }
                if (i12 == 6776174) {
                    return h(iN, "TCON", ilst);
                }
                if (i12 == 6779504) {
                    return h(iN, "TIT1", ilst);
                }
            } else {
                if (iN == 1735291493) {
                    return g(ilst);
                }
                if (iN == 1684632427) {
                    return d(iN, "TPOS", ilst);
                }
                if (iN == 1953655662) {
                    return d(iN, "TRCK", ilst);
                }
                if (iN == 1953329263) {
                    return i(iN, "TBPM", ilst, true, false);
                }
                if (iN == 1668311404) {
                    return i(iN, "TCMP", ilst, true, true);
                }
                if (iN == 1668249202) {
                    return b(ilst);
                }
                if (iN == 1631670868) {
                    return h(iN, "TPE2", ilst);
                }
                if (iN == 1936682605) {
                    return h(iN, "TSOT", ilst);
                }
                if (iN == 1936679276) {
                    return h(iN, "TSO2", ilst);
                }
                if (iN == 1936679282) {
                    return h(iN, "TSOA", ilst);
                }
                if (iN == 1936679265) {
                    return h(iN, "TSOP", ilst);
                }
                if (iN == 1936679791) {
                    return h(iN, "TSOC", ilst);
                }
                if (iN == 1920233063) {
                    return i(iN, "ITUNESADVISORY", ilst, false, false);
                }
                if (iN == 1885823344) {
                    return i(iN, "ITUNESGAPLESS", ilst, false, true);
                }
                if (iN == 1936683886) {
                    return h(iN, "TVSHOWSORT", ilst);
                }
                if (iN == 1953919848) {
                    return h(iN, "TVSHOW", ilst);
                }
                if (iN == 757935405) {
                    return e(ilst, iE);
                }
            }
            String strValueOf = String.valueOf(a.a(iN));
            s.b("MetadataUtil", strValueOf.length() != 0 ? "Skipped unknown metadata entry: ".concat(strValueOf) : new String("Skipped unknown metadata entry: "));
            ilst.P(iE);
            return null;
        } finally {
            ilst.P(iE);
        }
    }

    @Nullable
    private static TextInformationFrame d(int type, String attributeName, d0 data) {
        int iN = data.n();
        if (data.n() == 1684108385 && iN >= 22) {
            data.Q(10);
            int iJ = data.J();
            if (iJ > 0) {
                StringBuilder sb2 = new StringBuilder(11);
                sb2.append(iJ);
                String string = sb2.toString();
                int iJ2 = data.J();
                if (iJ2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb3 = new StringBuilder(strValueOf.length() + 12);
                    sb3.append(strValueOf);
                    sb3.append(MqttTopic.TOPIC_LEVEL_SEPARATOR);
                    sb3.append(iJ2);
                    string = sb3.toString();
                }
                return new TextInformationFrame(attributeName, null, string);
            }
        }
        String strValueOf2 = String.valueOf(a.a(type));
        s.h("MetadataUtil", strValueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(strValueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    @Nullable
    private static Id3Frame e(d0 data, int endPosition) {
        String strY = null;
        String strY2 = null;
        int i11 = -1;
        int i12 = -1;
        while (data.e() < endPosition) {
            int iE = data.e();
            int iN = data.n();
            int iN2 = data.n();
            data.Q(4);
            if (iN2 == 1835360622) {
                strY = data.y(iN - 12);
            } else if (iN2 == 1851878757) {
                strY2 = data.y(iN - 12);
            } else {
                if (iN2 == 1684108385) {
                    i11 = iE;
                    i12 = iN;
                }
                data.Q(iN - 12);
            }
        }
        if (strY == null || strY2 == null || i11 == -1) {
            return null;
        }
        data.P(i11);
        data.Q(16);
        return new InternalFrame(strY, strY2, data.y(i12 - 16));
    }

    @Nullable
    public static MdtaMetadataEntry f(d0 ilst, int endPosition, String key) {
        while (true) {
            int iE = ilst.e();
            if (iE >= endPosition) {
                return null;
            }
            int iN = ilst.n();
            if (ilst.n() == 1684108385) {
                int iN2 = ilst.n();
                int iN3 = ilst.n();
                int i11 = iN - 16;
                byte[] bArr = new byte[i11];
                ilst.j(bArr, 0, i11);
                return new MdtaMetadataEntry(key, bArr, iN3, iN2);
            }
            ilst.P(iE + iN);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame g(com.google.android.exoplayer2.util.d0 r3) {
        /*
            int r3 = j(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = r2.h.f87522a
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            com.google.android.exoplayer2.util.s.h(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.h.g(com.google.android.exoplayer2.util.d0):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    @Nullable
    private static TextInformationFrame h(int type, String id2, d0 data) {
        int iN = data.n();
        if (data.n() == 1684108385) {
            data.Q(8);
            return new TextInformationFrame(id2, null, data.y(iN - 16));
        }
        String strValueOf = String.valueOf(a.a(type));
        s.h("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    @Nullable
    private static Id3Frame i(int type, String id2, d0 data, boolean isTextInformationFrame, boolean isBoolean) {
        int iJ = j(data);
        if (isBoolean) {
            iJ = Math.min(1, iJ);
        }
        if (iJ >= 0) {
            return isTextInformationFrame ? new TextInformationFrame(id2, null, Integer.toString(iJ)) : new CommentFrame("und", id2, Integer.toString(iJ));
        }
        String strValueOf = String.valueOf(a.a(type));
        s.h("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    private static int j(d0 data) {
        data.Q(4);
        if (data.n() == 1684108385) {
            data.Q(8);
            return data.D();
        }
        s.h("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    public static void k(int trackType, k2.s gaplessInfoHolder, Format.b formatBuilder) {
        if (trackType == 1 && gaplessInfoHolder.a()) {
            formatBuilder.M(gaplessInfoHolder.f80546a).N(gaplessInfoHolder.f80547b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l(int r5, @androidx.annotation.Nullable com.google.android.exoplayer2.metadata.Metadata r6, @androidx.annotation.Nullable com.google.android.exoplayer2.metadata.Metadata r7, com.google.android.exoplayer2.Format.b r8, com.google.android.exoplayer2.metadata.Metadata... r9) {
        /*
            com.google.android.exoplayer2.metadata.Metadata r0 = new com.google.android.exoplayer2.metadata.Metadata
            r1 = 0
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r0.<init>(r2)
            r2 = 1
            if (r5 != r2) goto Le
            if (r6 == 0) goto L3c
            goto L3d
        Le:
            r6 = 2
            if (r5 != r6) goto L3c
            if (r7 == 0) goto L3c
            r5 = r1
        L14:
            int r6 = r7.d()
            if (r5 >= r6) goto L3c
            com.google.android.exoplayer2.metadata.Metadata$Entry r6 = r7.c(r5)
            boolean r3 = r6 instanceof com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry r6 = (com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry) r6
            java.lang.String r3 = r6.f4958a
            java.lang.String r4 = "com.android.capture.fps"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.Metadata r5 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r7 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r2]
            r7[r1] = r6
            r5.<init>(r7)
            r6 = r5
            goto L3d
        L39:
            int r5 = r5 + 1
            goto L14
        L3c:
            r6 = r0
        L3d:
            int r5 = r9.length
        L3e:
            if (r1 >= r5) goto L49
            r7 = r9[r1]
            com.google.android.exoplayer2.metadata.Metadata r6 = r6.b(r7)
            int r1 = r1 + 1
            goto L3e
        L49:
            int r5 = r6.d()
            if (r5 <= 0) goto L52
            r8.X(r6)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.h.l(int, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.Format$b, com.google.android.exoplayer2.metadata.Metadata[]):void");
    }
}
