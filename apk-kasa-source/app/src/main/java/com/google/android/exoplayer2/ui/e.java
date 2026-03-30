package com.google.android.exoplayer2.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import java.util.Locale;

/* JADX INFO: compiled from: DefaultTrackNameProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f6261a;

    public e(Resources resources) {
        this.f6261a = (Resources) com.google.android.exoplayer2.util.a.e(resources);
    }

    private String b(Format format) {
        int i11 = format.M;
        return (i11 == -1 || i11 < 1) ? "" : i11 != 1 ? i11 != 2 ? (i11 == 6 || i11 == 7) ? this.f6261a.getString(r.exo_track_surround_5_point_1) : i11 != 8 ? this.f6261a.getString(r.exo_track_surround) : this.f6261a.getString(r.exo_track_surround_7_point_1) : this.f6261a.getString(r.exo_track_stereo) : this.f6261a.getString(r.exo_track_mono);
    }

    private String c(Format format) {
        int i11 = format.f4033i;
        return i11 == -1 ? "" : this.f6261a.getString(r.exo_track_bitrate, Float.valueOf(i11 / 1000000.0f));
    }

    private String d(Format format) {
        return TextUtils.isEmpty(format.f4027b) ? "" : format.f4027b;
    }

    private String e(Format format) {
        String strJ = j(f(format), h(format));
        return TextUtils.isEmpty(strJ) ? d(format) : strJ;
    }

    private String f(Format format) {
        String str = format.f4028c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        return (com.google.android.exoplayer2.util.s0.f6669a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayName();
    }

    private String g(Format format) {
        int i11 = format.f4043x;
        int i12 = format.f4044y;
        return (i11 == -1 || i12 == -1) ? "" : this.f6261a.getString(r.exo_track_resolution, Integer.valueOf(i11), Integer.valueOf(i12));
    }

    private String h(Format format) {
        String string = (format.f4030e & 2) != 0 ? this.f6261a.getString(r.exo_track_role_alternate) : "";
        if ((format.f4030e & 4) != 0) {
            string = j(string, this.f6261a.getString(r.exo_track_role_supplementary));
        }
        if ((format.f4030e & 8) != 0) {
            string = j(string, this.f6261a.getString(r.exo_track_role_commentary));
        }
        return (format.f4030e & 1088) != 0 ? j(string, this.f6261a.getString(r.exo_track_role_closed_captions)) : string;
    }

    private static int i(Format format) {
        int iK = com.google.android.exoplayer2.util.w.k(format.f4038q);
        if (iK != -1) {
            return iK;
        }
        if (com.google.android.exoplayer2.util.w.n(format.f4034k) != null) {
            return 2;
        }
        if (com.google.android.exoplayer2.util.w.c(format.f4034k) != null) {
            return 1;
        }
        if (format.f4043x == -1 && format.f4044y == -1) {
            return (format.M == -1 && format.P == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... items) {
        String string = "";
        for (String str : items) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f6261a.getString(r.exo_item_list, string, str);
            }
        }
        return string;
    }

    @Override // com.google.android.exoplayer2.ui.y0
    public String a(Format format) {
        int i11 = i(format);
        String strJ = i11 == 2 ? j(h(format), g(format), c(format)) : i11 == 1 ? j(e(format), b(format), c(format)) : e(format);
        return strJ.length() == 0 ? this.f6261a.getString(r.exo_track_unknown) : strJ;
    }
}
