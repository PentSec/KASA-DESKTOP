package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.util.Arrays;

/* JADX INFO: compiled from: AudioCapabilities.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f4179c = new g(new int[]{2}, 8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g f4180d = new g(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f4181e = {5, 6, 18, 17, 14, 7, 8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f4182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4183b;

    /* JADX INFO: compiled from: AudioCapabilities.java */
    @RequiresApi(29)
    private static final class a {
        @DoNotInline
        public static int[] a() {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i11 : g.f4181e) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i11).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                    aVarBuilder.a(Integer.valueOf(i11));
                }
            }
            aVarBuilder.a(2);
            return Ints.l(aVarBuilder.k());
        }
    }

    public g(@Nullable int[] supportedEncodings, int maxChannelCount) {
        if (supportedEncodings != null) {
            int[] iArrCopyOf = Arrays.copyOf(supportedEncodings, supportedEncodings.length);
            this.f4182a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f4182a = new int[0];
        }
        this.f4183b = maxChannelCount;
    }

    private static boolean b() {
        if (s0.f6669a >= 17) {
            String str = s0.f6671c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static g c(Context context) {
        return d(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    @SuppressLint({"InlinedApi"})
    static g d(Context context, @Nullable Intent intent) {
        return (b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) ? f4180d : (s0.f6669a < 29 || !s0.p0(context)) ? (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f4179c : new g(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : new g(a.a(), 8);
    }

    public int e() {
        return this.f4183b;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof g)) {
            return false;
        }
        g gVar = (g) other;
        return Arrays.equals(this.f4182a, gVar.f4182a) && this.f4183b == gVar.f4183b;
    }

    public boolean f(int encoding) {
        return Arrays.binarySearch(this.f4182a, encoding) >= 0;
    }

    public int hashCode() {
        return this.f4183b + (Arrays.hashCode(this.f4182a) * 31);
    }

    public String toString() {
        int i11 = this.f4183b;
        String string = Arrays.toString(this.f4182a);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 67);
        sb2.append("AudioCapabilities[maxChannelCount=");
        sb2.append(i11);
        sb2.append(", supportedEncodings=");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
