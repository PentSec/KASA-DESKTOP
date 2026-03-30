package v2;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: MetadataDecoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f91130a = new a();

    /* JADX INFO: compiled from: MetadataDecoderFactory.java */
    class a implements b {
        a() {
        }

        @Override // v2.b
        public boolean a(Format format) {
            String str = format.f4038q;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // v2.b
        public v2.a b(Format format) {
            String str = format.f4038q;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new w2.a();
                    case "application/x-icy":
                        return new y2.a();
                    case "application/id3":
                        return new z2.b();
                    case "application/x-emsg":
                        return new x2.a();
                    case "application/x-scte35":
                        return new com.google.android.exoplayer2.metadata.scte35.a();
                }
            }
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    boolean a(Format format);

    v2.a b(Format format);
}
