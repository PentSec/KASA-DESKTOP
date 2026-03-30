package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HlsMasterPlaylist.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends g3.d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f5582n = new c("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Uri> f5583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<b> f5584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<a> f5585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<a> f5586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<a> f5587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<a> f5588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Format f5589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final List<Format> f5590k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map<String, String> f5591l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<DrmInitData> f5592m;

    /* JADX INFO: compiled from: HlsMasterPlaylist.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Uri f5593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Format f5594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f5596d;

        public a(@Nullable Uri url, Format format, String groupId, String name) {
            this.f5593a = url;
            this.f5594b = format;
            this.f5595c = groupId;
            this.f5596d = name;
        }
    }

    /* JADX INFO: compiled from: HlsMasterPlaylist.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f5597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Format f5598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f5599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f5600d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final String f5601e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final String f5602f;

        public b(Uri url, Format format, @Nullable String videoGroupId, @Nullable String audioGroupId, @Nullable String subtitleGroupId, @Nullable String captionGroupId) {
            this.f5597a = url;
            this.f5598b = format;
            this.f5599c = videoGroupId;
            this.f5600d = audioGroupId;
            this.f5601e = subtitleGroupId;
            this.f5602f = captionGroupId;
        }

        public static b b(Uri url) {
            return new b(url, new Format.b().S("0").K("application/x-mpegURL").E(), null, null, null, null);
        }

        public b a(Format format) {
            return new b(this.f5597a, format, this.f5599c, this.f5600d, this.f5601e, this.f5602f);
        }
    }

    public c(String baseUri, List<String> tags, List<b> variants, List<a> videos, List<a> audios, List<a> subtitles, List<a> closedCaptions, @Nullable Format muxedAudioFormat, @Nullable List<Format> muxedCaptionFormats, boolean hasIndependentSegments, Map<String, String> variableDefinitions, List<DrmInitData> sessionKeyDrmInitData) {
        super(baseUri, tags, hasIndependentSegments);
        this.f5583d = Collections.unmodifiableList(f(variants, videos, audios, subtitles, closedCaptions));
        this.f5584e = Collections.unmodifiableList(variants);
        this.f5585f = Collections.unmodifiableList(videos);
        this.f5586g = Collections.unmodifiableList(audios);
        this.f5587h = Collections.unmodifiableList(subtitles);
        this.f5588i = Collections.unmodifiableList(closedCaptions);
        this.f5589j = muxedAudioFormat;
        this.f5590k = muxedCaptionFormats != null ? Collections.unmodifiableList(muxedCaptionFormats) : null;
        this.f5591l = Collections.unmodifiableMap(variableDefinitions);
        this.f5592m = Collections.unmodifiableList(sessionKeyDrmInitData);
    }

    private static void b(List<a> renditions, List<Uri> out) {
        for (int i11 = 0; i11 < renditions.size(); i11++) {
            Uri uri = renditions.get(i11).f5593a;
            if (uri != null && !out.contains(uri)) {
                out.add(uri);
            }
        }
    }

    private static <T> List<T> d(List<T> streams, int groupIndex, List<StreamKey> streamKeys) {
        ArrayList arrayList = new ArrayList(streamKeys.size());
        for (int i11 = 0; i11 < streams.size(); i11++) {
            T t11 = streams.get(i11);
            int i12 = 0;
            while (true) {
                if (i12 < streamKeys.size()) {
                    StreamKey streamKey = streamKeys.get(i12);
                    if (streamKey.f5059b == groupIndex && streamKey.f5060c == i11) {
                        arrayList.add(t11);
                        break;
                    }
                    i12++;
                }
            }
        }
        return arrayList;
    }

    public static c e(String variantUrl) {
        return new c("", Collections.emptyList(), Collections.singletonList(b.b(Uri.parse(variantUrl))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    private static List<Uri> f(List<b> variants, List<a> videos, List<a> audios, List<a> subtitles, List<a> closedCaptions) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < variants.size(); i11++) {
            Uri uri = variants.get(i11).f5597a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(videos, arrayList);
        b(audios, arrayList);
        b(subtitles, arrayList);
        b(closedCaptions, arrayList);
        return arrayList;
    }

    @Override // b3.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c a(List<StreamKey> streamKeys) {
        return new c(this.f76318a, this.f76319b, d(this.f5584e, 0, streamKeys), Collections.emptyList(), d(this.f5586g, 1, streamKeys), d(this.f5587h, 2, streamKeys), Collections.emptyList(), this.f5589j, this.f5590k, this.f76320c, this.f5591l, this.f5592m);
    }
}
