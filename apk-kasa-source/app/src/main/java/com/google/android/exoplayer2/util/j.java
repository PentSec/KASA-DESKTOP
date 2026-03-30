package com.google.android.exoplayer2.util;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.c;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.x0;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.messagebroker.model.OperationCategories;
import h2.i1;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: compiled from: EventLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements i1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final NumberFormat f6608f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.trackselection.c f6609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u1.c f6611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u1.b f6612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f6613e;

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f6608f = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public j(@Nullable com.google.android.exoplayer2.trackselection.c trackSelector) {
        this(trackSelector, "EventLogger");
    }

    private static String A0(long timeMs) {
        return timeMs == -9223372036854775807L ? "?" : f6608f.format(timeMs / 1000.0f);
    }

    private static String B0(int reason) {
        return reason != 0 ? reason != 1 ? "?" : "SOURCE_UPDATE" : "PLAYLIST_CHANGED";
    }

    private static String C0(@Nullable r3.f selection, TrackGroup group, int trackIndex) {
        return D0((selection == null || selection.h() != group || selection.g(trackIndex) == -1) ? false : true);
    }

    private static String D0(boolean enabled) {
        return enabled ? "[X]" : "[ ]";
    }

    private void E0(i1.a eventTime, String eventName) {
        G0(t0(eventTime, eventName, null, null));
    }

    private void F0(i1.a eventTime, String eventName, String eventDescription) {
        G0(t0(eventTime, eventName, eventDescription, null));
    }

    private void H0(i1.a eventTime, String eventName, String eventDescription, @Nullable Throwable throwable) {
        J0(t0(eventTime, eventName, eventDescription, throwable));
    }

    private void I0(i1.a eventTime, String eventName, @Nullable Throwable throwable) {
        J0(t0(eventTime, eventName, null, throwable));
    }

    private void K0(i1.a eventTime, String type, Exception e11) {
        H0(eventTime, "internalError", type, e11);
    }

    private void L0(Metadata metadata, String prefix) {
        for (int i11 = 0; i11 < metadata.d(); i11++) {
            String strValueOf = String.valueOf(metadata.c(i11));
            StringBuilder sb2 = new StringBuilder(String.valueOf(prefix).length() + strValueOf.length());
            sb2.append(prefix);
            sb2.append(strValueOf);
            G0(sb2.toString());
        }
    }

    private static String r0(int trackCount, int adaptiveSupport) {
        if (trackCount < 2) {
            return "N/A";
        }
        if (adaptiveSupport == 0) {
            return "NO";
        }
        if (adaptiveSupport == 8) {
            return "YES_NOT_SEAMLESS";
        }
        if (adaptiveSupport == 16) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    private static String s0(int reason) {
        return reason != 0 ? reason != 1 ? reason != 2 ? reason != 3 ? reason != 4 ? reason != 5 ? "?" : "INTERNAL" : OperationCategories.REMOVE : "SKIP" : "SEEK_ADJUSTMENT" : "SEEK" : "AUTO_TRANSITION";
    }

    private String t0(i1.a eventTime, String eventName, @Nullable String eventDescription, @Nullable Throwable throwable) {
        String strU0 = u0(eventTime);
        StringBuilder sb2 = new StringBuilder(String.valueOf(eventName).length() + 2 + String.valueOf(strU0).length());
        sb2.append(eventName);
        sb2.append(" [");
        sb2.append(strU0);
        String string = sb2.toString();
        if (throwable instanceof PlaybackException) {
            String strValueOf = String.valueOf(string);
            String errorCodeName = ((PlaybackException) throwable).getErrorCodeName();
            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 12 + String.valueOf(errorCodeName).length());
            sb3.append(strValueOf);
            sb3.append(", errorCode=");
            sb3.append(errorCodeName);
            string = sb3.toString();
        }
        if (eventDescription != null) {
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 2 + eventDescription.length());
            sb4.append(strValueOf2);
            sb4.append(", ");
            sb4.append(eventDescription);
            string = sb4.toString();
        }
        String strE = s.e(throwable);
        if (!TextUtils.isEmpty(strE)) {
            String strValueOf3 = String.valueOf(string);
            String strReplace = strE.replace("\n", "\n  ");
            StringBuilder sb5 = new StringBuilder(strValueOf3.length() + 4 + String.valueOf(strReplace).length());
            sb5.append(strValueOf3);
            sb5.append("\n  ");
            sb5.append(strReplace);
            sb5.append('\n');
            string = sb5.toString();
        }
        return String.valueOf(string).concat("]");
    }

    private String u0(i1.a eventTime) {
        int i11 = eventTime.f76889c;
        StringBuilder sb2 = new StringBuilder(18);
        sb2.append("window=");
        sb2.append(i11);
        String string = sb2.toString();
        if (eventTime.f76890d != null) {
            String strValueOf = String.valueOf(string);
            int iB = eventTime.f76888b.b(eventTime.f76890d.f74330a);
            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 20);
            sb3.append(strValueOf);
            sb3.append(", period=");
            sb3.append(iB);
            string = sb3.toString();
            if (eventTime.f76890d.b()) {
                String strValueOf2 = String.valueOf(string);
                int i12 = eventTime.f76890d.f74331b;
                StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 21);
                sb4.append(strValueOf2);
                sb4.append(", adGroup=");
                sb4.append(i12);
                String strValueOf3 = String.valueOf(sb4.toString());
                int i13 = eventTime.f76890d.f74332c;
                StringBuilder sb5 = new StringBuilder(strValueOf3.length() + 16);
                sb5.append(strValueOf3);
                sb5.append(", ad=");
                sb5.append(i13);
                string = sb5.toString();
            }
        }
        String strA0 = A0(eventTime.f76887a - this.f6613e);
        String strA02 = A0(eventTime.f76891e);
        StringBuilder sb6 = new StringBuilder(String.valueOf(strA0).length() + 23 + String.valueOf(strA02).length() + String.valueOf(string).length());
        sb6.append("eventTime=");
        sb6.append(strA0);
        sb6.append(", mediaPos=");
        sb6.append(strA02);
        sb6.append(", ");
        sb6.append(string);
        return sb6.toString();
    }

    private static String v0(int reason) {
        return reason != 0 ? reason != 1 ? reason != 2 ? reason != 3 ? "?" : "PLAYLIST_CHANGED" : "SEEK" : "AUTO" : "REPEAT";
    }

    private static String w0(int reason) {
        return reason != 1 ? reason != 2 ? reason != 3 ? reason != 4 ? reason != 5 ? "?" : "END_OF_MEDIA_ITEM" : "REMOTE" : "AUDIO_BECOMING_NOISY" : "AUDIO_FOCUS_LOSS" : "USER_REQUEST";
    }

    private static String x0(int playbackSuppressionReason) {
        return playbackSuppressionReason != 0 ? playbackSuppressionReason != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS" : "NONE";
    }

    private static String y0(int repeatMode) {
        return repeatMode != 0 ? repeatMode != 1 ? repeatMode != 2 ? "?" : "ALL" : "ONE" : EventConstants.Device.NAME_OFF;
    }

    private static String z0(int state) {
        return state != 1 ? state != 2 ? state != 3 ? state != 4 ? "?" : "ENDED" : "READY" : "BUFFERING" : "IDLE";
    }

    @Override // h2.i1
    public void A(i1.a eventTime, String decoderName) {
        F0(eventTime, "audioDecoderReleased", decoderName);
    }

    @Override // h2.i1
    public void B(i1.a eventTime) {
        E0(eventTime, "drmKeysLoaded");
    }

    @Override // h2.i1
    public void C(i1.a eventTime, Metadata metadata) {
        String strValueOf = String.valueOf(u0(eventTime));
        G0(strValueOf.length() != 0 ? "metadata [".concat(strValueOf) : new String("metadata ["));
        L0(metadata, "  ");
        G0("]");
    }

    @Override // h2.i1
    public void D(i1.a eventTime, int droppedFrames, long elapsedMs) {
        F0(eventTime, "droppedFrames", Integer.toString(droppedFrames));
    }

    @Override // h2.i1
    public void G(i1.a eventTime, String decoderName, long initializationDurationMs) {
        F0(eventTime, "videoDecoderInitialized", decoderName);
    }

    protected void G0(String msg) {
        s.b(this.f6610b, msg);
    }

    protected void J0(String msg) {
        s.c(this.f6610b, msg);
    }

    @Override // h2.i1
    public void K(i1.a eventTime, boolean skipSilenceEnabled) {
        F0(eventTime, "skipSilenceEnabled", Boolean.toString(skipSilenceEnabled));
    }

    @Override // h2.i1
    public void L(i1.a eventTime, d3.i mediaLoadData) {
        F0(eventTime, "upstreamDiscarded", Format.e(mediaLoadData.f74325c));
    }

    @Override // h2.i1
    public void N(i1.a eventTime) {
        E0(eventTime, "drmKeysRemoved");
    }

    @Override // h2.i1
    public void O(i1.a eventTime, com.google.android.exoplayer2.decoder.d decoderCounters) {
        E0(eventTime, "audioEnabled");
    }

    @Override // h2.i1
    public void R(i1.a eventTime, d3.i mediaLoadData) {
        F0(eventTime, "downstreamFormat", Format.e(mediaLoadData.f74325c));
    }

    @Override // h2.i1
    public void S(i1.a eventTime, int width, int height) {
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append(width);
        sb2.append(", ");
        sb2.append(height);
        F0(eventTime, "surfaceSize", sb2.toString());
    }

    @Override // h2.i1
    public void T(i1.a eventTime, d3.h loadEventInfo, d3.i mediaLoadData, IOException error, boolean wasCanceled) {
        K0(eventTime, "loadError", error);
    }

    @Override // h2.i1
    public void V(i1.a eventTime, @Nullable x0 mediaItem, int reason) {
        String strU0 = u0(eventTime);
        String strV0 = v0(reason);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strU0).length() + 21 + String.valueOf(strV0).length());
        sb2.append("mediaItem [");
        sb2.append(strU0);
        sb2.append(", reason=");
        sb2.append(strV0);
        sb2.append("]");
        G0(sb2.toString());
    }

    @Override // h2.i1
    public void W(i1.a eventTime, Format format, @Nullable com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
        F0(eventTime, "videoInputFormat", Format.e(format));
    }

    @Override // h2.i1
    public void X(i1.a eventTime, PlaybackException error) {
        I0(eventTime, "playerFailed", error);
    }

    @Override // h2.i1
    public void Y(i1.a eventTime) {
        E0(eventTime, "drmSessionReleased");
    }

    @Override // h2.i1
    public void Z(i1.a eventTime, u3.y videoSize) {
        int i11 = videoSize.f90599a;
        int i12 = videoSize.f90600b;
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(i12);
        F0(eventTime, "videoSize", sb2.toString());
    }

    @Override // h2.i1
    public void a(i1.a eventTime) {
        E0(eventTime, "drmKeysRestored");
    }

    @Override // h2.i1
    public void a0(i1.a eventTime, int reason) {
        int i11 = eventTime.f76888b.i();
        int iP = eventTime.f76888b.p();
        String strU0 = u0(eventTime);
        String strB0 = B0(reason);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strU0).length() + 69 + String.valueOf(strB0).length());
        sb2.append("timeline [");
        sb2.append(strU0);
        sb2.append(", periodCount=");
        sb2.append(i11);
        sb2.append(", windowCount=");
        sb2.append(iP);
        sb2.append(", reason=");
        sb2.append(strB0);
        G0(sb2.toString());
        for (int i12 = 0; i12 < Math.min(i11, 3); i12++) {
            eventTime.f76888b.f(i12, this.f6612d);
            String strA0 = A0(this.f6612d.i());
            StringBuilder sb3 = new StringBuilder(String.valueOf(strA0).length() + 11);
            sb3.append("  period [");
            sb3.append(strA0);
            sb3.append("]");
            G0(sb3.toString());
        }
        if (i11 > 3) {
            G0("  ...");
        }
        for (int i13 = 0; i13 < Math.min(iP, 3); i13++) {
            eventTime.f76888b.n(i13, this.f6611c);
            String strA02 = A0(this.f6611c.d());
            u1.c cVar = this.f6611c;
            boolean z11 = cVar.f5994h;
            boolean z12 = cVar.f5995i;
            StringBuilder sb4 = new StringBuilder(String.valueOf(strA02).length() + 42);
            sb4.append("  window [");
            sb4.append(strA02);
            sb4.append(", seekable=");
            sb4.append(z11);
            sb4.append(", dynamic=");
            sb4.append(z12);
            sb4.append("]");
            G0(sb4.toString());
        }
        if (iP > 3) {
            G0("  ...");
        }
        G0("]");
    }

    @Override // h2.i1
    public void c(i1.a eventTime, int bufferSize, long bufferSizeMs, long elapsedSinceLastFeedMs) {
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append(bufferSize);
        sb2.append(", ");
        sb2.append(bufferSizeMs);
        sb2.append(", ");
        sb2.append(elapsedSinceLastFeedMs);
        H0(eventTime, "audioTrackUnderrun", sb2.toString(), null);
    }

    @Override // h2.i1
    public void c0(i1.a eventTime, i1.f oldPosition, i1.f newPosition, int reason) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("reason=");
        sb2.append(s0(reason));
        sb2.append(", PositionInfo:old [");
        sb2.append("window=");
        sb2.append(oldPosition.f4690b);
        sb2.append(", period=");
        sb2.append(oldPosition.f4692d);
        sb2.append(", pos=");
        sb2.append(oldPosition.f4693e);
        if (oldPosition.f4695g != -1) {
            sb2.append(", contentPos=");
            sb2.append(oldPosition.f4694f);
            sb2.append(", adGroup=");
            sb2.append(oldPosition.f4695g);
            sb2.append(", ad=");
            sb2.append(oldPosition.f4696h);
        }
        sb2.append("], PositionInfo:new [");
        sb2.append("window=");
        sb2.append(newPosition.f4690b);
        sb2.append(", period=");
        sb2.append(newPosition.f4692d);
        sb2.append(", pos=");
        sb2.append(newPosition.f4693e);
        if (newPosition.f4695g != -1) {
            sb2.append(", contentPos=");
            sb2.append(newPosition.f4694f);
            sb2.append(", adGroup=");
            sb2.append(newPosition.f4695g);
            sb2.append(", ad=");
            sb2.append(newPosition.f4696h);
        }
        sb2.append("]");
        F0(eventTime, "positionDiscontinuity", sb2.toString());
    }

    @Override // h2.i1
    public void d(i1.a eventTime, boolean isPlaying) {
        F0(eventTime, "isPlaying", Boolean.toString(isPlaying));
    }

    @Override // h2.i1
    public void f0(i1.a eventTime, int state) {
        F0(eventTime, DefaultStatesBean.KEY_STATE, z0(state));
    }

    @Override // h2.i1
    public void g(i1.a eventTime, TrackGroupArray trackGroups, r3.g trackSelections) {
        com.google.android.exoplayer2.trackselection.c cVar = this.f6609a;
        c.a aVarG = cVar != null ? cVar.g() : null;
        if (aVarG == null) {
            F0(eventTime, "tracks", "[]");
            return;
        }
        String strValueOf = String.valueOf(u0(eventTime));
        G0(strValueOf.length() != 0 ? "tracks [".concat(strValueOf) : new String("tracks ["));
        int iC = aVarG.c();
        int i11 = 0;
        while (true) {
            String str = "    Group:";
            String str2 = " [";
            if (i11 >= iC) {
                break;
            }
            TrackGroupArray trackGroupArrayF = aVarG.f(i11);
            r3.f fVarA = trackSelections.a(i11);
            int i12 = iC;
            if (trackGroupArrayF.f5269a == 0) {
                String strD = aVarG.d(i11);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strD).length() + 5);
                sb2.append("  ");
                sb2.append(strD);
                sb2.append(" []");
                G0(sb2.toString());
            } else {
                String strD2 = aVarG.d(i11);
                StringBuilder sb3 = new StringBuilder(String.valueOf(strD2).length() + 4);
                sb3.append("  ");
                sb3.append(strD2);
                sb3.append(" [");
                G0(sb3.toString());
                int i13 = 0;
                while (i13 < trackGroupArrayF.f5269a) {
                    TrackGroup trackGroupA = trackGroupArrayF.a(i13);
                    TrackGroupArray trackGroupArray = trackGroupArrayF;
                    String strR0 = r0(trackGroupA.f5265a, aVarG.a(i11, i13, false));
                    StringBuilder sb4 = new StringBuilder(String.valueOf(strR0).length() + 44);
                    sb4.append(str);
                    sb4.append(i13);
                    sb4.append(", adaptive_supported=");
                    sb4.append(strR0);
                    sb4.append(str2);
                    G0(sb4.toString());
                    int i14 = 0;
                    while (i14 < trackGroupA.f5265a) {
                        String strC0 = C0(fVarA, trackGroupA, i14);
                        String strC = com.google.android.exoplayer2.i.c(aVarG.g(i11, i13, i14));
                        TrackGroup trackGroup = trackGroupA;
                        String strE = Format.e(trackGroupA.a(i14));
                        String str3 = str;
                        StringBuilder sb5 = new StringBuilder(String.valueOf(strC0).length() + 38 + String.valueOf(strE).length() + String.valueOf(strC).length());
                        sb5.append("      ");
                        sb5.append(strC0);
                        sb5.append(" Track:");
                        sb5.append(i14);
                        sb5.append(", ");
                        sb5.append(strE);
                        sb5.append(", supported=");
                        sb5.append(strC);
                        G0(sb5.toString());
                        i14++;
                        str = str3;
                        trackGroupA = trackGroup;
                        str2 = str2;
                    }
                    G0("    ]");
                    i13++;
                    trackGroupArrayF = trackGroupArray;
                }
                if (fVarA != null) {
                    int i15 = 0;
                    while (true) {
                        if (i15 >= fVarA.length()) {
                            break;
                        }
                        Metadata metadata = fVarA.o(i15).f4035o;
                        if (metadata != null) {
                            G0("    Metadata [");
                            L0(metadata, "      ");
                            G0("    ]");
                            break;
                        }
                        i15++;
                    }
                }
                G0("  ]");
            }
            i11++;
            iC = i12;
        }
        String str4 = "    Group:";
        String str5 = " [";
        TrackGroupArray trackGroupArrayH = aVarG.h();
        if (trackGroupArrayH.f5269a > 0) {
            G0("  Unmapped [");
            int i16 = 0;
            while (i16 < trackGroupArrayH.f5269a) {
                StringBuilder sb6 = new StringBuilder(23);
                String str6 = str4;
                sb6.append(str6);
                sb6.append(i16);
                String str7 = str5;
                sb6.append(str7);
                G0(sb6.toString());
                TrackGroup trackGroupA2 = trackGroupArrayH.a(i16);
                int i17 = 0;
                while (i17 < trackGroupA2.f5265a) {
                    String strD0 = D0(false);
                    String strC2 = com.google.android.exoplayer2.i.c(0);
                    String strE2 = Format.e(trackGroupA2.a(i17));
                    TrackGroup trackGroup2 = trackGroupA2;
                    StringBuilder sb7 = new StringBuilder(String.valueOf(strD0).length() + 38 + String.valueOf(strE2).length() + String.valueOf(strC2).length());
                    sb7.append("      ");
                    sb7.append(strD0);
                    sb7.append(" Track:");
                    sb7.append(i17);
                    sb7.append(", ");
                    sb7.append(strE2);
                    sb7.append(", supported=");
                    sb7.append(strC2);
                    G0(sb7.toString());
                    i17++;
                    trackGroupArrayH = trackGroupArrayH;
                    trackGroupA2 = trackGroup2;
                }
                G0("    ]");
                i16++;
                str4 = str6;
                str5 = str7;
            }
            G0("  ]");
        }
        G0("]");
    }

    @Override // h2.i1
    public void h(i1.a eventTime, String decoderName, long initializationDurationMs) {
        F0(eventTime, "audioDecoderInitialized", decoderName);
    }

    @Override // h2.i1
    public void h0(i1.a eventTime, Object output, long renderTimeMs) {
        F0(eventTime, "renderedFirstFrame", String.valueOf(output));
    }

    @Override // h2.i1
    public void j(i1.a eventTime, com.google.android.exoplayer2.decoder.d decoderCounters) {
        E0(eventTime, "audioDisabled");
    }

    @Override // h2.i1
    public void j0(i1.a eventTime, boolean shuffleModeEnabled) {
        F0(eventTime, "shuffleModeEnabled", Boolean.toString(shuffleModeEnabled));
    }

    @Override // h2.i1
    public void n(i1.a eventTime, com.google.android.exoplayer2.decoder.d decoderCounters) {
        E0(eventTime, "videoEnabled");
    }

    @Override // h2.i1
    public void p(i1.a eventTime, h1 playbackParameters) {
        F0(eventTime, "playbackParameters", playbackParameters.toString());
    }

    @Override // h2.i1
    public void p0(i1.a eventTime, int playbackSuppressionReason) {
        F0(eventTime, "playbackSuppressionReason", x0(playbackSuppressionReason));
    }

    @Override // h2.i1
    public void q(i1.a eventTime, boolean playWhenReady, int reason) {
        String strW0 = w0(reason);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strW0).length() + 7);
        sb2.append(playWhenReady);
        sb2.append(", ");
        sb2.append(strW0);
        F0(eventTime, "playWhenReady", sb2.toString());
    }

    @Override // h2.i1
    public void q0(i1.a eventTime, int state) {
        StringBuilder sb2 = new StringBuilder(17);
        sb2.append("state=");
        sb2.append(state);
        F0(eventTime, "drmSessionAcquired", sb2.toString());
    }

    @Override // h2.i1
    public void r(i1.a eventTime, int repeatMode) {
        F0(eventTime, "repeatMode", y0(repeatMode));
    }

    @Override // h2.i1
    public void s(i1.a eventTime, com.google.android.exoplayer2.decoder.d decoderCounters) {
        E0(eventTime, "videoDisabled");
    }

    @Override // h2.i1
    public void u(i1.a eventTime, boolean isLoading) {
        F0(eventTime, "loading", Boolean.toString(isLoading));
    }

    @Override // h2.i1
    public void w(i1.a eventTime, Format format, @Nullable com.google.android.exoplayer2.decoder.e decoderReuseEvaluation) {
        F0(eventTime, "audioInputFormat", Format.e(format));
    }

    @Override // h2.i1
    public void x(i1.a eventTime, float volume) {
        F0(eventTime, "volume", Float.toString(volume));
    }

    @Override // h2.i1
    public void y(i1.a eventTime, Exception error) {
        K0(eventTime, "drmSessionManagerError", error);
    }

    @Override // h2.i1
    public void z(i1.a eventTime, String decoderName) {
        F0(eventTime, "videoDecoderReleased", decoderName);
    }

    public j(@Nullable com.google.android.exoplayer2.trackselection.c trackSelector, String tag) {
        this.f6609a = trackSelector;
        this.f6610b = tag;
        this.f6611c = new u1.c();
        this.f6612d = new u1.b();
        this.f6613e = SystemClock.elapsedRealtime();
    }

    @Override // h2.i1
    public void H(i1.a eventTime, d3.h loadEventInfo, d3.i mediaLoadData) {
    }

    @Override // h2.i1
    public void d0(i1.a eventTime, d3.h loadEventInfo, d3.i mediaLoadData) {
    }

    @Override // h2.i1
    public void f(i1.a eventTime, d3.h loadEventInfo, d3.i mediaLoadData) {
    }

    @Override // h2.i1
    public void I(i1.a eventTime, int totalLoadTimeMs, long totalBytesLoaded, long bitrateEstimate) {
    }
}
