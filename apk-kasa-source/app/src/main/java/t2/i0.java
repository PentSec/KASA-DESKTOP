package t2;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.o0;
import java.util.Collections;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: TsPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
public interface i0 {

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f89634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f89635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f89636c;

        public a(String language, int type, byte[] initializationData) {
            this.f89634a = language;
            this.f89635b = type;
            this.f89636c = initializationData;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f89637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f89638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<a> f89639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f89640d;

        public b(int streamType, @Nullable String language, @Nullable List<a> dvbSubtitleInfos, byte[] descriptorBytes) {
            this.f89637a = streamType;
            this.f89638b = language;
            this.f89639c = dvbSubtitleInfos == null ? Collections.emptyList() : Collections.unmodifiableList(dvbSubtitleInfos);
            this.f89640d = descriptorBytes;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public interface c {
        SparseArray<i0> a();

        @Nullable
        i0 b(int streamType, b esInfo);
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f89642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f89643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f89645e;

        public d(int firstTrackId, int trackIdIncrement) {
            this(Integer.MIN_VALUE, firstTrackId, trackIdIncrement);
        }

        private void d() {
            if (this.f89644d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i11 = this.f89644d;
            int i12 = i11 == Integer.MIN_VALUE ? this.f89642b : i11 + this.f89643c;
            this.f89644d = i12;
            String str = this.f89641a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 11);
            sb2.append(str);
            sb2.append(i12);
            this.f89645e = sb2.toString();
        }

        public String b() {
            d();
            return this.f89645e;
        }

        public int c() {
            d();
            return this.f89644d;
        }

        public d(int programNumber, int firstTrackId, int trackIdIncrement) {
            String string;
            if (programNumber != Integer.MIN_VALUE) {
                StringBuilder sb2 = new StringBuilder(12);
                sb2.append(programNumber);
                sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR);
                string = sb2.toString();
            } else {
                string = "";
            }
            this.f89641a = string;
            this.f89642b = firstTrackId;
            this.f89643c = trackIdIncrement;
            this.f89644d = Integer.MIN_VALUE;
            this.f89645e = "";
        }
    }

    void a();

    void b(o0 timestampAdjuster, k2.j extractorOutput, d idGenerator);

    void c(com.google.android.exoplayer2.util.d0 data, int flags) throws ParserException;
}
