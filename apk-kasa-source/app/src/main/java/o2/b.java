package o2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* JADX INFO: compiled from: MotionPhotoDescription.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f83834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a> f83835b;

    /* JADX INFO: compiled from: MotionPhotoDescription.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f83836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f83837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f83838c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f83839d;

        public a(String mime, String semantic, long length, long padding) {
            this.f83836a = mime;
            this.f83837b = semantic;
            this.f83838c = length;
            this.f83839d = padding;
        }
    }

    public b(long photoPresentationTimestampUs, List<a> items) {
        this.f83834a = photoPresentationTimestampUs;
        this.f83835b = items;
    }

    @Nullable
    public MotionPhotoMetadata a(long motionPhotoLength) {
        long j11;
        if (this.f83835b.size() < 2) {
            return null;
        }
        long j12 = motionPhotoLength;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z11 = false;
        for (int size = this.f83835b.size() - 1; size >= 0; size--) {
            a aVar = this.f83835b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f83836a) | z11;
            if (size == 0) {
                j12 -= aVar.f83839d;
                j11 = 0;
            } else {
                j11 = j12 - aVar.f83838c;
            }
            long j17 = j12;
            j12 = j11;
            if (!zEquals || j12 == j17) {
                z11 = zEquals;
            } else {
                j16 = j17 - j12;
                j15 = j12;
                z11 = false;
            }
            if (size == 0) {
                j13 = j12;
                j14 = j17;
            }
        }
        if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j13, j14, this.f83834a, j15, j16);
    }
}
