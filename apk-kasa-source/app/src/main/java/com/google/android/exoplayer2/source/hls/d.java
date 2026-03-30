package com.google.android.exoplayer2.source.hls;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.w;
import com.google.common.primitives.Ints;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import t2.h0;

/* JADX INFO: compiled from: DefaultHlsExtractorFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f5401d = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5403c;

    public d() {
        this(0, true);
    }

    private static void b(int fileType, List<Integer> fileTypes) {
        if (Ints.g(f5401d, fileType) == -1 || fileTypes.contains(Integer.valueOf(fileType))) {
            return;
        }
        fileTypes.add(Integer.valueOf(fileType));
    }

    @Nullable
    @SuppressLint({"SwitchIntDef"})
    private k2.h d(int fileType, Format format, @Nullable List<Format> muxedCaptionFormats, o0 timestampAdjuster) {
        if (fileType == 0) {
            return new t2.b();
        }
        if (fileType == 1) {
            return new t2.e();
        }
        if (fileType == 2) {
            return new t2.h();
        }
        if (fileType == 7) {
            return new q2.f(0, 0L);
        }
        if (fileType == 8) {
            return e(timestampAdjuster, format, muxedCaptionFormats);
        }
        if (fileType == 11) {
            return f(this.f5402b, this.f5403c, format, muxedCaptionFormats, timestampAdjuster);
        }
        if (fileType != 13) {
            return null;
        }
        return new r(format.f4028c, timestampAdjuster);
    }

    private static r2.g e(o0 timestampAdjuster, Format format, @Nullable List<Format> muxedCaptionFormats) {
        int i11 = g(format) ? 4 : 0;
        if (muxedCaptionFormats == null) {
            muxedCaptionFormats = Collections.emptyList();
        }
        return new r2.g(i11, timestampAdjuster, null, muxedCaptionFormats);
    }

    private static h0 f(int userProvidedPayloadReaderFactoryFlags, boolean exposeCea608WhenMissingDeclarations, Format format, @Nullable List<Format> muxedCaptionFormats, o0 timestampAdjuster) {
        int i11 = userProvidedPayloadReaderFactoryFlags | 16;
        if (muxedCaptionFormats != null) {
            i11 |= 32;
        } else {
            muxedCaptionFormats = exposeCea608WhenMissingDeclarations ? Collections.singletonList(new Format.b().e0("application/cea-608").E()) : Collections.emptyList();
        }
        String str = format.f4034k;
        if (!TextUtils.isEmpty(str)) {
            if (!w.b(str, MediaMimeType.AUDIO_AAC)) {
                i11 |= 2;
            }
            if (!w.b(str, MediaMimeType.VIDEO_AVC)) {
                i11 |= 4;
            }
        }
        return new h0(2, timestampAdjuster, new t2.j(i11, muxedCaptionFormats));
    }

    private static boolean g(Format format) {
        Metadata metadata = format.f4035o;
        if (metadata == null) {
            return false;
        }
        for (int i11 = 0; i11 < metadata.d(); i11++) {
            if (metadata.c(i11) instanceof HlsTrackMetadataEntry) {
                return !((HlsTrackMetadataEntry) r2).f5385c.isEmpty();
            }
        }
        return false;
    }

    private static boolean h(k2.h extractor, k2.i input) throws IOException {
        try {
            boolean zC = extractor.c(input);
            input.i();
            return zC;
        } catch (EOFException unused) {
            input.i();
            return false;
        } catch (Throwable th2) {
            input.i();
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b a(Uri uri, Format format, @Nullable List<Format> muxedCaptionFormats, o0 timestampAdjuster, Map<String, List<String>> responseHeaders, k2.i sniffingExtractorInput) throws IOException {
        int iA = com.google.android.exoplayer2.util.k.a(format.f4038q);
        int iB = com.google.android.exoplayer2.util.k.b(responseHeaders);
        int iC = com.google.android.exoplayer2.util.k.c(uri);
        int[] iArr = f5401d;
        ArrayList arrayList = new ArrayList(iArr.length);
        b(iA, arrayList);
        b(iB, arrayList);
        b(iC, arrayList);
        for (int i11 : iArr) {
            b(i11, arrayList);
        }
        sniffingExtractorInput.i();
        k2.h hVar = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            int iIntValue = ((Integer) arrayList.get(i12)).intValue();
            k2.h hVar2 = (k2.h) com.google.android.exoplayer2.util.a.e(d(iIntValue, format, muxedCaptionFormats, timestampAdjuster));
            if (h(hVar2, sniffingExtractorInput)) {
                return new b(hVar2, format, timestampAdjuster);
            }
            if (hVar == null && (iIntValue == iA || iIntValue == iB || iIntValue == iC || iIntValue == 11)) {
                hVar = hVar2;
            }
        }
        return new b((k2.h) com.google.android.exoplayer2.util.a.e(hVar), format, timestampAdjuster);
    }

    public d(int payloadReaderFactoryFlags, boolean exposeCea608WhenMissingDeclarations) {
        this.f5402b = payloadReaderFactoryFlags;
        this.f5403c = exposeCea608WhenMissingDeclarations;
    }
}
