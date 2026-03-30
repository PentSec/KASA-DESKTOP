package o2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import k2.h;
import k2.i;
import k2.j;
import k2.v;
import k2.w;
import r2.k;

/* JADX INFO: compiled from: JpegExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f83825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f83828e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private MotionPhotoMetadata f83830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i f83831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f83832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private k f83833j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f83824a = new d0(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f83829f = -1;

    private void d(i input) throws IOException {
        this.f83824a.L(2);
        input.g(this.f83824a.d(), 0, 2);
        input.k(this.f83824a.J() - 2);
    }

    private void e() {
        h(new Metadata.Entry[0]);
        ((j) com.google.android.exoplayer2.util.a.e(this.f83825b)).l();
        this.f83825b.g(new w.b(-9223372036854775807L));
        this.f83826c = 6;
    }

    @Nullable
    private static MotionPhotoMetadata g(String xmpString, long inputLength) throws IOException {
        b bVarA;
        if (inputLength == -1 || (bVarA = e.a(xmpString)) == null) {
            return null;
        }
        return bVarA.a(inputLength);
    }

    private void h(Metadata.Entry... metadataEntries) {
        ((j) com.google.android.exoplayer2.util.a.e(this.f83825b)).m(1024, 4).d(new Format.b().K("image/jpeg").X(new Metadata(metadataEntries)).E());
    }

    private int i(i input) throws IOException {
        this.f83824a.L(2);
        input.g(this.f83824a.d(), 0, 2);
        return this.f83824a.J();
    }

    private void j(i input) throws IOException {
        this.f83824a.L(2);
        input.readFully(this.f83824a.d(), 0, 2);
        int iJ = this.f83824a.J();
        this.f83827d = iJ;
        if (iJ == 65498) {
            if (this.f83829f != -1) {
                this.f83826c = 4;
                return;
            } else {
                e();
                return;
            }
        }
        if ((iJ < 65488 || iJ > 65497) && iJ != 65281) {
            this.f83826c = 1;
        }
    }

    private void k(i input) throws IOException {
        String strX;
        if (this.f83827d == 65505) {
            d0 d0Var = new d0(this.f83828e);
            input.readFully(d0Var.d(), 0, this.f83828e);
            if (this.f83830g == null && "http://ns.adobe.com/xap/1.0/".equals(d0Var.x()) && (strX = d0Var.x()) != null) {
                MotionPhotoMetadata motionPhotoMetadataG = g(strX, input.getLength());
                this.f83830g = motionPhotoMetadataG;
                if (motionPhotoMetadataG != null) {
                    this.f83829f = motionPhotoMetadataG.f4965d;
                }
            }
        } else {
            input.l(this.f83828e);
        }
        this.f83826c = 0;
    }

    private void l(i input) throws IOException {
        this.f83824a.L(2);
        input.readFully(this.f83824a.d(), 0, 2);
        this.f83828e = this.f83824a.J() - 2;
        this.f83826c = 2;
    }

    private void m(i input) throws IOException {
        if (!input.h(this.f83824a.d(), 0, 1, true)) {
            e();
            return;
        }
        input.i();
        if (this.f83833j == null) {
            this.f83833j = new k();
        }
        c cVar = new c(input, this.f83829f);
        this.f83832i = cVar;
        if (!this.f83833j.c(cVar)) {
            e();
        } else {
            this.f83833j.b(new d(this.f83829f, (j) com.google.android.exoplayer2.util.a.e(this.f83825b)));
            n();
        }
    }

    private void n() {
        h((Metadata.Entry) com.google.android.exoplayer2.util.a.e(this.f83830g));
        this.f83826c = 5;
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        if (position == 0) {
            this.f83826c = 0;
            this.f83833j = null;
        } else if (this.f83826c == 5) {
            ((k) com.google.android.exoplayer2.util.a.e(this.f83833j)).a(position, timeUs);
        }
    }

    @Override // k2.h
    public void b(j output) {
        this.f83825b = output;
    }

    @Override // k2.h
    public boolean c(i input) throws IOException {
        if (i(input) != 65496) {
            return false;
        }
        int i11 = i(input);
        this.f83827d = i11;
        if (i11 == 65504) {
            d(input);
            this.f83827d = i(input);
        }
        if (this.f83827d != 65505) {
            return false;
        }
        input.k(2);
        this.f83824a.L(6);
        input.g(this.f83824a.d(), 0, 6);
        return this.f83824a.F() == 1165519206 && this.f83824a.J() == 0;
    }

    @Override // k2.h
    public int f(i input, v seekPosition) throws IOException {
        int i11 = this.f83826c;
        if (i11 == 0) {
            j(input);
            return 0;
        }
        if (i11 == 1) {
            l(input);
            return 0;
        }
        if (i11 == 2) {
            k(input);
            return 0;
        }
        if (i11 == 4) {
            long position = input.getPosition();
            long j11 = this.f83829f;
            if (position != j11) {
                seekPosition.f80553a = j11;
                return 1;
            }
            m(input);
            return 0;
        }
        if (i11 != 5) {
            if (i11 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f83832i == null || input != this.f83831h) {
            this.f83831h = input;
            this.f83832i = new c(input, this.f83829f);
        }
        int iF = ((k) com.google.android.exoplayer2.util.a.e(this.f83833j)).f(this.f83832i, seekPosition);
        if (iF == 1) {
            seekPosition.f80553a += this.f83829f;
        }
        return iF;
    }

    @Override // k2.h
    public void release() {
        k kVar = this.f83833j;
        if (kVar != null) {
            kVar.release();
        }
    }
}
