package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.s0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public interface AudioProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f4085a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class UnhandledAudioFormatException extends Exception {
        public UnhandledAudioFormatException(a inputAudioFormat) {
            String strValueOf = String.valueOf(inputAudioFormat);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18);
            sb2.append("Unhandled format: ");
            sb2.append(strValueOf);
            super(sb2.toString());
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f4086e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4090d;

        public a(int sampleRate, int channelCount, int encoding) {
            this.f4087a = sampleRate;
            this.f4088b = channelCount;
            this.f4089c = encoding;
            this.f4090d = s0.m0(encoding) ? s0.X(encoding, channelCount) : -1;
        }

        public String toString() {
            int i11 = this.f4087a;
            int i12 = this.f4088b;
            int i13 = this.f4089c;
            StringBuilder sb2 = new StringBuilder(83);
            sb2.append("AudioFormat[sampleRate=");
            sb2.append(i11);
            sb2.append(", channelCount=");
            sb2.append(i12);
            sb2.append(", encoding=");
            sb2.append(i13);
            sb2.append(']');
            return sb2.toString();
        }
    }

    void a(ByteBuffer inputBuffer);

    void b();

    boolean c();

    ByteBuffer d();

    a e(a inputAudioFormat) throws UnhandledAudioFormatException;

    void flush();

    boolean isActive();

    void reset();
}
