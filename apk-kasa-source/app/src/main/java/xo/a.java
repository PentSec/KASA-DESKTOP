package xo;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.source.hls.g;
import com.google.android.exoplayer2.source.hls.r;
import com.google.android.exoplayer2.util.k;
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
import k2.h;
import k2.i;
import q2.f;
import t2.e;
import t2.h0;

/* JADX INFO: compiled from: ExoHlsExtractorFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f92857d = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f92858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f92859c;

    public a() {
        this(0, true);
    }

    private static void b(int i11, List<Integer> list) {
        if (Ints.g(f92857d, i11) == -1 || list.contains(Integer.valueOf(i11))) {
            return;
        }
        list.add(Integer.valueOf(i11));
    }

    @Nullable
    @SuppressLint({"SwitchIntDef"})
    private h d(int i11, Format format, @Nullable List<Format> list, o0 o0Var) {
        if (i11 == 0) {
            return new t2.b();
        }
        if (i11 == 1) {
            return new e();
        }
        if (i11 == 2) {
            return new t2.h();
        }
        if (i11 == 7) {
            return new f(0, 0L);
        }
        if (i11 == 8) {
            return e(o0Var, format, list);
        }
        if (i11 == 11) {
            return f(this.f92858b, this.f92859c, format, list, o0Var);
        }
        if (i11 != 13) {
            return null;
        }
        return new r(format.f4028c, o0Var);
    }

    private static r2.g e(o0 o0Var, Format format, @Nullable List<Format> list) {
        int i11 = g(format) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new r2.g(i11, o0Var, null, list);
    }

    private static h0 f(int i11, boolean z11, Format format, @Nullable List<Format> list, o0 o0Var) {
        int i12 = i11 | 16;
        if (list != null) {
            i12 |= 32;
        } else {
            list = z11 ? Collections.singletonList(new Format.b().e0("application/cea-608").E()) : Collections.emptyList();
        }
        String str = format.f4034k;
        if (!TextUtils.isEmpty(str)) {
            if (!w.b(str, MediaMimeType.AUDIO_AAC)) {
                i12 |= 2;
            }
            if (!w.b(str, MediaMimeType.VIDEO_AVC)) {
                i12 |= 4;
            }
        }
        return new h0(2, o0Var, new b(i12, list));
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

    private static boolean h(h hVar, i iVar) throws IOException {
        try {
            boolean zC = hVar.c(iVar);
            iVar.i();
            return zC;
        } catch (EOFException unused) {
            iVar.i();
            return false;
        } catch (Throwable th2) {
            iVar.i();
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.google.android.exoplayer2.source.hls.b a(Uri uri, Format format, @Nullable List<Format> list, o0 o0Var, Map<String, List<String>> map, i iVar) throws IOException {
        int iA = k.a(format.f4038q);
        int iB = k.b(map);
        int iC = k.c(uri);
        int[] iArr = f92857d;
        ArrayList arrayList = new ArrayList(iArr.length);
        b(iA, arrayList);
        b(iB, arrayList);
        b(iC, arrayList);
        for (int i11 : iArr) {
            b(i11, arrayList);
        }
        iVar.i();
        h hVar = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            int iIntValue = ((Integer) arrayList.get(i12)).intValue();
            h hVar2 = (h) com.google.android.exoplayer2.util.a.e(d(iIntValue, format, list, o0Var));
            if (h(hVar2, iVar)) {
                return new com.google.android.exoplayer2.source.hls.b(hVar2, format, o0Var);
            }
            if (hVar == null && (iIntValue == iA || iIntValue == iB || iIntValue == iC || iIntValue == 11)) {
                hVar = hVar2;
            }
        }
        return new com.google.android.exoplayer2.source.hls.b((h) com.google.android.exoplayer2.util.a.e(hVar), format, o0Var);
    }

    public a(int i11, boolean z11) {
        this.f92858b = i11;
        this.f92859c = z11;
    }
}
