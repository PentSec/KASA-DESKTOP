package k2;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.flac.VorbisComment;
import com.google.android.exoplayer2.util.c0;
import com.google.android.exoplayer2.util.s0;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlacStreamMetadata.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f80531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f80533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f80534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f80535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f80536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f80537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f80538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f80539j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final a f80540k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private final Metadata f80541l;

    /* JADX INFO: compiled from: FlacStreamMetadata.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f80542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f80543b;

        public a(long[] pointSampleNumbers, long[] pointOffsets) {
            this.f80542a = pointSampleNumbers;
            this.f80543b = pointOffsets;
        }
    }

    public q(byte[] data, int offset) {
        c0 c0Var = new c0(data);
        c0Var.p(offset * 8);
        this.f80530a = c0Var.h(16);
        this.f80531b = c0Var.h(16);
        this.f80532c = c0Var.h(24);
        this.f80533d = c0Var.h(24);
        int iH = c0Var.h(20);
        this.f80534e = iH;
        this.f80535f = k(iH);
        this.f80536g = c0Var.h(3) + 1;
        int iH2 = c0Var.h(5) + 1;
        this.f80537h = iH2;
        this.f80538i = f(iH2);
        this.f80539j = c0Var.j(36);
        this.f80540k = null;
        this.f80541l = null;
    }

    @Nullable
    private static Metadata a(List<String> vorbisComments, List<PictureFrame> pictureFrames) {
        if (vorbisComments.isEmpty() && pictureFrames.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < vorbisComments.size(); i11++) {
            String str = vorbisComments.get(i11);
            String[] strArrJ0 = s0.J0(str, "=");
            if (strArrJ0.length != 2) {
                String strValueOf = String.valueOf(str);
                com.google.android.exoplayer2.util.s.h("FlacStreamMetadata", strValueOf.length() != 0 ? "Failed to parse Vorbis comment: ".concat(strValueOf) : new String("Failed to parse Vorbis comment: "));
            } else {
                arrayList.add(new VorbisComment(strArrJ0[0], strArrJ0[1]));
            }
        }
        arrayList.addAll(pictureFrames);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static int f(int bitsPerSample) {
        if (bitsPerSample == 8) {
            return 1;
        }
        if (bitsPerSample == 12) {
            return 2;
        }
        if (bitsPerSample == 16) {
            return 4;
        }
        if (bitsPerSample != 20) {
            return bitsPerSample != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int k(int sampleRate) {
        switch (sampleRate) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public q b(List<PictureFrame> pictureFrames) {
        return new q(this.f80530a, this.f80531b, this.f80532c, this.f80533d, this.f80534e, this.f80536g, this.f80537h, this.f80539j, this.f80540k, i(a(Collections.emptyList(), pictureFrames)));
    }

    public q c(@Nullable a seekTable) {
        return new q(this.f80530a, this.f80531b, this.f80532c, this.f80533d, this.f80534e, this.f80536g, this.f80537h, this.f80539j, seekTable, this.f80541l);
    }

    public q d(List<String> vorbisComments) {
        return new q(this.f80530a, this.f80531b, this.f80532c, this.f80533d, this.f80534e, this.f80536g, this.f80537h, this.f80539j, this.f80540k, i(a(vorbisComments, Collections.emptyList())));
    }

    public long e() {
        long j11;
        long j12;
        int i11 = this.f80533d;
        if (i11 > 0) {
            j11 = (((long) i11) + ((long) this.f80532c)) / 2;
            j12 = 1;
        } else {
            int i12 = this.f80530a;
            j11 = ((((i12 != this.f80531b || i12 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i12) * ((long) this.f80536g)) * ((long) this.f80537h)) / 8;
            j12 = 64;
        }
        return j11 + j12;
    }

    public long g() {
        long j11 = this.f80539j;
        if (j11 == 0) {
            return -9223372036854775807L;
        }
        return (j11 * 1000000) / ((long) this.f80534e);
    }

    public Format h(byte[] streamMarkerAndInfoBlock, @Nullable Metadata id3Metadata) {
        streamMarkerAndInfoBlock[4] = DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE;
        int i11 = this.f80533d;
        if (i11 <= 0) {
            i11 = -1;
        }
        return new Format.b().e0("audio/flac").W(i11).H(this.f80536g).f0(this.f80534e).T(Collections.singletonList(streamMarkerAndInfoBlock)).X(i(id3Metadata)).E();
    }

    @Nullable
    public Metadata i(@Nullable Metadata other) {
        Metadata metadata = this.f80541l;
        return metadata == null ? other : metadata.b(other);
    }

    public long j(long timeUs) {
        return s0.r((timeUs * ((long) this.f80534e)) / 1000000, 0L, this.f80539j - 1);
    }

    private q(int minBlockSizeSamples, int maxBlockSizeSamples, int minFrameSize, int maxFrameSize, int sampleRate, int channels, int bitsPerSample, long totalSamples, @Nullable a seekTable, @Nullable Metadata metadata) {
        this.f80530a = minBlockSizeSamples;
        this.f80531b = maxBlockSizeSamples;
        this.f80532c = minFrameSize;
        this.f80533d = maxFrameSize;
        this.f80534e = sampleRate;
        this.f80535f = k(sampleRate);
        this.f80536g = channels;
        this.f80537h = bitsPerSample;
        this.f80538i = f(bitsPerSample);
        this.f80539j = totalSamples;
        this.f80540k = seekTable;
        this.f80541l = metadata;
    }
}
