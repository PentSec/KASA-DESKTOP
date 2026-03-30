package r2;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import k2.v;

/* JADX INFO: compiled from: SefReader.java */
/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.common.base.n f87555d = com.google.common.base.n.d(':');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.common.base.n f87556e = com.google.common.base.n.d('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f87557a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f87558b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f87559c;

    /* JADX INFO: compiled from: SefReader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f87560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f87561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f87562c;

        public a(int dataType, long startOffset, int size) {
            this.f87560a = dataType;
            this.f87561b = startOffset;
            this.f87562c = size;
        }
    }

    private void a(k2.i input, v seekPosition) throws IOException {
        d0 d0Var = new d0(8);
        input.readFully(d0Var.d(), 0, 8);
        this.f87559c = d0Var.q() + 8;
        if (d0Var.n() != 1397048916) {
            seekPosition.f80553a = 0L;
        } else {
            seekPosition.f80553a = input.getPosition() - ((long) (this.f87559c - 12));
            this.f87558b = 2;
        }
    }

    private static int b(String name) throws ParserException {
        name.hashCode();
        switch (name) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ParserException.createForMalformedContainer("Invalid SEF name", null);
        }
    }

    private void d(k2.i input, v seekPosition) throws IOException {
        long length = input.getLength();
        int i11 = (this.f87559c - 12) - 8;
        d0 d0Var = new d0(i11);
        input.readFully(d0Var.d(), 0, i11);
        for (int i12 = 0; i12 < i11 / 12; i12++) {
            d0Var.Q(2);
            short s11 = d0Var.s();
            if (s11 == 2192 || s11 == 2816 || s11 == 2817 || s11 == 2819 || s11 == 2820) {
                this.f87557a.add(new a(s11, (length - ((long) this.f87559c)) - ((long) d0Var.q()), d0Var.q()));
            } else {
                d0Var.Q(8);
            }
        }
        if (this.f87557a.isEmpty()) {
            seekPosition.f80553a = 0L;
        } else {
            this.f87558b = 3;
            seekPosition.f80553a = this.f87557a.get(0).f87561b;
        }
    }

    private void e(k2.i input, List<Metadata.Entry> slowMotionMetadataEntries) throws IOException {
        long position = input.getPosition();
        int length = (int) ((input.getLength() - input.getPosition()) - ((long) this.f87559c));
        d0 d0Var = new d0(length);
        input.readFully(d0Var.d(), 0, length);
        for (int i11 = 0; i11 < this.f87557a.size(); i11++) {
            a aVar = this.f87557a.get(i11);
            d0Var.P((int) (aVar.f87561b - position));
            d0Var.Q(4);
            int iQ = d0Var.q();
            int iB = b(d0Var.A(iQ));
            int i12 = aVar.f87562c - (iQ + 8);
            if (iB == 2192) {
                slowMotionMetadataEntries.add(f(d0Var, i12));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static SlowMotionData f(d0 data, int dataLength) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List<String> listF = f87556e.f(data.A(dataLength));
        for (int i11 = 0; i11 < listF.size(); i11++) {
            List<String> listF2 = f87555d.f(listF.get(i11));
            if (listF2.size() != 3) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong(listF2.get(0)), Long.parseLong(listF2.get(1)), 1 << (Integer.parseInt(listF2.get(2)) - 1)));
            } catch (NumberFormatException e11) {
                throw ParserException.createForMalformedContainer(null, e11);
            }
        }
        return new SlowMotionData(arrayList);
    }

    public int c(k2.i input, v seekPosition, List<Metadata.Entry> slowMotionMetadataEntries) throws IOException {
        int i11 = this.f87558b;
        long j11 = 0;
        if (i11 == 0) {
            long length = input.getLength();
            if (length != -1 && length >= 8) {
                j11 = length - 8;
            }
            seekPosition.f80553a = j11;
            this.f87558b = 1;
        } else if (i11 == 1) {
            a(input, seekPosition);
        } else if (i11 == 2) {
            d(input, seekPosition);
        } else {
            if (i11 != 3) {
                throw new IllegalStateException();
            }
            e(input, slowMotionMetadataEntries);
            seekPosition.f80553a = 0L;
        }
        return 1;
    }

    public void g() {
        this.f87557a.clear();
        this.f87558b = 0;
    }
}
