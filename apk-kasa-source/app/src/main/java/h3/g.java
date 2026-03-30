package h3;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: SubtitleDecoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f77019a = new a();

    /* JADX INFO: compiled from: SubtitleDecoderFactory.java */
    class a implements g {
        a() {
        }

        @Override // h3.g
        public boolean a(Format format) {
            String str = format.f4038q;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str);
        }

        @Override // h3.g
        public f b(Format format) {
            String str = format.f4038q;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new j3.a(format.f4040s);
                    case "application/pgs":
                        return new k3.a();
                    case "application/x-mp4-vtt":
                        return new q3.a();
                    case "text/vtt":
                        return new q3.h();
                    case "application/x-quicktime-tx3g":
                        return new p3.a(format.f4040s);
                    case "text/x-ssa":
                        return new m3.a(format.f4040s);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new i3.a(str, format.Y, 16000L);
                    case "application/cea-708":
                        return new i3.c(format.Y, format.f4040s);
                    case "application/x-subrip":
                        return new n3.a();
                    case "application/ttml+xml":
                        return new o3.c();
                }
            }
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    boolean a(Format format);

    f b(Format format);
}
