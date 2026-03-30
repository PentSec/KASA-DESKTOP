package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.h1;
import com.tplink.libtpmediastatistics.SSLClient;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface AudioSink {

    public static final class InitializationException extends Exception {
        public final int audioTrackState;
        public final Format format;
        public final boolean isRecoverable;

        public InitializationException(int audioTrackState, int sampleRate, int channelConfig, int bufferSize, Format format, boolean isRecoverable, @Nullable Exception audioTrackException) {
            String str = isRecoverable ? " (recoverable)" : "";
            StringBuilder sb2 = new StringBuilder(str.length() + 80);
            sb2.append("AudioTrack init failed ");
            sb2.append(audioTrackState);
            sb2.append(SSLClient.WHITE_SPACE);
            sb2.append("Config(");
            sb2.append(sampleRate);
            sb2.append(", ");
            sb2.append(channelConfig);
            sb2.append(", ");
            sb2.append(bufferSize);
            sb2.append(")");
            sb2.append(str);
            super(sb2.toString(), audioTrackException);
            this.audioTrackState = audioTrackState;
            this.isRecoverable = isRecoverable;
            this.format = format;
        }
    }

    public static final class UnexpectedDiscontinuityException extends Exception {
        public final long actualPresentationTimeUs;
        public final long expectedPresentationTimeUs;

        public UnexpectedDiscontinuityException(long actualPresentationTimeUs, long expectedPresentationTimeUs) {
            StringBuilder sb2 = new StringBuilder(103);
            sb2.append("Unexpected audio track timestamp discontinuity: expected ");
            sb2.append(expectedPresentationTimeUs);
            sb2.append(", got ");
            sb2.append(actualPresentationTimeUs);
            super(sb2.toString());
            this.actualPresentationTimeUs = actualPresentationTimeUs;
            this.expectedPresentationTimeUs = expectedPresentationTimeUs;
        }
    }

    public static final class WriteException extends Exception {
        public final int errorCode;
        public final Format format;
        public final boolean isRecoverable;

        public WriteException(int errorCode, Format format, boolean isRecoverable) {
            StringBuilder sb2 = new StringBuilder(36);
            sb2.append("AudioTrack write failed: ");
            sb2.append(errorCode);
            super(sb2.toString());
            this.isRecoverable = isRecoverable;
            this.errorCode = errorCode;
            this.format = format;
        }
    }

    boolean a(Format format);

    void b();

    boolean c();

    void d(h1 playbackParameters);

    h1 e();

    void f(e audioAttributes);

    void flush();

    void g();

    void h();

    boolean i();

    void j(int audioSessionId);

    boolean k(ByteBuffer buffer, long presentationTimeUs, int encodedAccessUnitCount) throws WriteException, InitializationException;

    void l(a listener);

    int m(Format format);

    void n(v auxEffectInfo);

    void o() throws WriteException;

    long p(boolean sourceEnded);

    void pause();

    void play();

    void q();

    void r(float volume);

    void reset();

    void s(Format inputFormat, int specifiedBufferSize, @Nullable int[] outputChannels) throws ConfigurationException;

    void t(boolean skipSilenceEnabled);

    public static final class ConfigurationException extends Exception {
        public final Format format;

        public ConfigurationException(Throwable cause, Format format) {
            super(cause);
            this.format = format;
        }

        public ConfigurationException(String message, Format format) {
            super(message);
            this.format = format;
        }
    }

    public interface a {
        void a(boolean skipSilenceEnabled);

        void c(int bufferSize, long bufferSizeMs, long elapsedSinceLastFeedMs);

        void f();

        default void g() {
        }

        default void b(long playoutStartSystemTimeMs) {
        }

        default void d(Exception audioSinkError) {
        }

        default void e(long bufferEmptyingDeadlineMs) {
        }
    }
}
