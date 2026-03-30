package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import java.util.ArrayList;

/* JADX INFO: compiled from: DefaultRenderersFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f5023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.exoplayer2.mediacodec.n f5025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5031k;

    public o(Context context) {
        this.f5021a = context;
        this.f5022b = 0;
        this.f5023c = 5000L;
        this.f5025e = com.google.android.exoplayer2.mediacodec.n.f4875a;
    }

    @Override // com.google.android.exoplayer2.p1
    public m1[] a(Handler eventHandler, u3.x videoRendererEventListener, com.google.android.exoplayer2.audio.s audioRendererEventListener, h3.j textRendererOutput, v2.d metadataRendererOutput) {
        ArrayList<m1> arrayList = new ArrayList<>();
        h(this.f5021a, this.f5022b, this.f5025e, this.f5024d, eventHandler, videoRendererEventListener, this.f5023c, arrayList);
        AudioSink audioSinkC = c(this.f5021a, this.f5029i, this.f5030j, this.f5031k);
        if (audioSinkC != null) {
            b(this.f5021a, this.f5022b, this.f5025e, this.f5024d, audioSinkC, eventHandler, audioRendererEventListener, arrayList);
        }
        g(this.f5021a, textRendererOutput, eventHandler.getLooper(), this.f5022b, arrayList);
        e(this.f5021a, metadataRendererOutput, eventHandler.getLooper(), this.f5022b, arrayList);
        d(this.f5021a, this.f5022b, arrayList);
        f(this.f5021a, eventHandler, this.f5022b, arrayList);
        return (m1[]) arrayList.toArray(new m1[0]);
    }

    protected void b(Context context, int extensionRendererMode, com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, boolean enableDecoderFallback, AudioSink audioSink, Handler eventHandler, com.google.android.exoplayer2.audio.s eventListener, ArrayList<m1> out) {
        int i11;
        int i12;
        com.google.android.exoplayer2.audio.j0 j0Var = new com.google.android.exoplayer2.audio.j0(context, mediaCodecSelector, enableDecoderFallback, eventHandler, eventListener, audioSink);
        j0Var.j0(this.f5026f);
        j0Var.k0(this.f5027g);
        j0Var.l0(this.f5028h);
        out.add(j0Var);
        if (extensionRendererMode == 0) {
            return;
        }
        int size = out.size();
        if (extensionRendererMode == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
                try {
                    out.add(size, (m1) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.s.class, AudioSink.class).newInstance(eventHandler, eventListener, audioSink));
                    com.google.android.exoplayer2.util.s.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i11;
                    i11 = size;
                }
            } catch (Exception e11) {
                throw new RuntimeException("Error instantiating Opus extension", e11);
            }
        } catch (ClassNotFoundException unused2) {
        }
        try {
            try {
                i12 = i11 + 1;
            } catch (ClassNotFoundException unused3) {
            }
            try {
                out.add(i11, (m1) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.s.class, AudioSink.class).newInstance(eventHandler, eventListener, audioSink));
                com.google.android.exoplayer2.util.s.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
            } catch (ClassNotFoundException unused4) {
                i11 = i12;
                i12 = i11;
            }
            try {
                out.add(i12, (m1) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.s.class, AudioSink.class).newInstance(eventHandler, eventListener, audioSink));
                com.google.android.exoplayer2.util.s.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e12) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e12);
            }
        } catch (Exception e13) {
            throw new RuntimeException("Error instantiating FLAC extension", e13);
        }
    }

    @Nullable
    protected AudioSink c(Context context, boolean z11, boolean z12, boolean z13) {
        return new DefaultAudioSink(com.google.android.exoplayer2.audio.g.c(context), new DefaultAudioSink.d(new AudioProcessor[0]), z11, z12, z13 ? 1 : 0);
    }

    protected void d(Context context, int extensionRendererMode, ArrayList<m1> out) {
        out.add(new v3.b());
    }

    protected void e(Context context, v2.d output, Looper outputLooper, int extensionRendererMode, ArrayList<m1> out) {
        out.add(new com.google.android.exoplayer2.metadata.a(output, outputLooper));
    }

    protected void g(Context context, h3.j output, Looper outputLooper, int extensionRendererMode, ArrayList<m1> out) {
        out.add(new h3.k(output, outputLooper));
    }

    protected void h(Context context, int extensionRendererMode, com.google.android.exoplayer2.mediacodec.n mediaCodecSelector, boolean enableDecoderFallback, Handler eventHandler, u3.x eventListener, long allowedVideoJoiningTimeMs, ArrayList<m1> out) {
        int i11;
        u3.f fVar = new u3.f(context, mediaCodecSelector, allowedVideoJoiningTimeMs, enableDecoderFallback, eventHandler, eventListener, 50);
        fVar.j0(this.f5026f);
        fVar.k0(this.f5027g);
        fVar.l0(this.f5028h);
        out.add(fVar);
        if (extensionRendererMode == 0) {
            return;
        }
        int size = out.size();
        if (extensionRendererMode == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
            } catch (Exception e11) {
                throw new RuntimeException("Error instantiating VP9 extension", e11);
            }
        } catch (ClassNotFoundException unused) {
        }
        try {
            out.add(size, (m1) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, u3.x.class, Integer.TYPE).newInstance(Long.valueOf(allowedVideoJoiningTimeMs), eventHandler, eventListener, 50));
            com.google.android.exoplayer2.util.s.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
        } catch (ClassNotFoundException unused2) {
            size = i11;
            i11 = size;
        }
        try {
            out.add(i11, (m1) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, u3.x.class, Integer.TYPE).newInstance(Long.valueOf(allowedVideoJoiningTimeMs), eventHandler, eventListener, 50));
            com.google.android.exoplayer2.util.s.f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
        } catch (ClassNotFoundException unused3) {
        } catch (Exception e12) {
            throw new RuntimeException("Error instantiating AV1 extension", e12);
        }
    }

    public o i(int extensionRendererMode) {
        this.f5022b = extensionRendererMode;
        return this;
    }

    @Deprecated
    public o(Context context, int extensionRendererMode) {
        this(context, extensionRendererMode, 5000L);
    }

    @Deprecated
    public o(Context context, int extensionRendererMode, long allowedVideoJoiningTimeMs) {
        this.f5021a = context;
        this.f5022b = extensionRendererMode;
        this.f5023c = allowedVideoJoiningTimeMs;
        this.f5025e = com.google.android.exoplayer2.mediacodec.n.f4875a;
    }

    protected void f(Context context, Handler eventHandler, int extensionRendererMode, ArrayList<m1> out) {
    }
}
