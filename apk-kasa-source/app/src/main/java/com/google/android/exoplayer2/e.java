package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: AudioFocusManager.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f4566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private b f4568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.audio.e f4569d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4571f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioFocusRequest f4573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4574i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f4572g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4570e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AudioFocusManager.java */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f4575a;

        public a(Handler eventHandler) {
            this.f4575a = eventHandler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i11) {
            e.this.h(i11);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int focusChange) {
            this.f4575a.post(new Runnable() { // from class: com.google.android.exoplayer2.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4379a.b(focusChange);
                }
            });
        }
    }

    /* JADX INFO: compiled from: AudioFocusManager.java */
    public interface b {
        void N(float volumeMultiplier);

        void P(int playerCommand);
    }

    public e(Context context, Handler eventHandler, b playerControl) {
        this.f4566a = (AudioManager) com.google.android.exoplayer2.util.a.e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f4568c = playerControl;
        this.f4567b = new a(eventHandler);
    }

    private void a() {
        this.f4566a.abandonAudioFocus(this.f4567b);
    }

    private void b() {
        if (this.f4570e == 0) {
            return;
        }
        if (com.google.android.exoplayer2.util.s0.f6669a >= 26) {
            c();
        } else {
            a();
        }
        n(0);
    }

    @RequiresApi(26)
    private void c() {
        AudioFocusRequest audioFocusRequest = this.f4573h;
        if (audioFocusRequest != null) {
            this.f4566a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(@Nullable com.google.android.exoplayer2.audio.e audioAttributes) {
        if (audioAttributes == null) {
            return 0;
        }
        int i11 = audioAttributes.f4172c;
        switch (i11) {
            case 0:
                com.google.android.exoplayer2.util.s.h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (audioAttributes.f4170a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Unidentified audio usage: ");
                sb2.append(i11);
                com.google.android.exoplayer2.util.s.h("AudioFocusManager", sb2.toString());
                return 0;
            case 16:
                return com.google.android.exoplayer2.util.s0.f6669a >= 19 ? 4 : 2;
        }
    }

    private void f(int playerCommand) {
        b bVar = this.f4568c;
        if (bVar != null) {
            bVar.P(playerCommand);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int focusChange) {
        if (focusChange == -3 || focusChange == -2) {
            if (focusChange != -2 && !q()) {
                n(3);
                return;
            } else {
                f(0);
                n(2);
                return;
            }
        }
        if (focusChange == -1) {
            f(-1);
            b();
        } else if (focusChange == 1) {
            n(1);
            f(1);
        } else {
            StringBuilder sb2 = new StringBuilder(38);
            sb2.append("Unknown focus change type: ");
            sb2.append(focusChange);
            com.google.android.exoplayer2.util.s.h("AudioFocusManager", sb2.toString());
        }
    }

    private int j() {
        if (this.f4570e == 1) {
            return 1;
        }
        if ((com.google.android.exoplayer2.util.s0.f6669a >= 26 ? l() : k()) == 1) {
            n(1);
            return 1;
        }
        n(0);
        return -1;
    }

    private int k() {
        return this.f4566a.requestAudioFocus(this.f4567b, com.google.android.exoplayer2.util.s0.Z(((com.google.android.exoplayer2.audio.e) com.google.android.exoplayer2.util.a.e(this.f4569d)).f4172c), this.f4571f);
    }

    @RequiresApi(26)
    private int l() {
        AudioFocusRequest audioFocusRequest = this.f4573h;
        if (audioFocusRequest == null || this.f4574i) {
            this.f4573h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f4571f) : new AudioFocusRequest.Builder(this.f4573h)).setAudioAttributes(((com.google.android.exoplayer2.audio.e) com.google.android.exoplayer2.util.a.e(this.f4569d)).a()).setWillPauseWhenDucked(q()).setOnAudioFocusChangeListener(this.f4567b).build();
            this.f4574i = false;
        }
        return this.f4566a.requestAudioFocus(this.f4573h);
    }

    private void n(int audioFocusState) {
        if (this.f4570e == audioFocusState) {
            return;
        }
        this.f4570e = audioFocusState;
        float f11 = audioFocusState == 3 ? 0.2f : 1.0f;
        if (this.f4572g == f11) {
            return;
        }
        this.f4572g = f11;
        b bVar = this.f4568c;
        if (bVar != null) {
            bVar.N(f11);
        }
    }

    private boolean o(int playbackState) {
        return playbackState == 1 || this.f4571f != 1;
    }

    private boolean q() {
        com.google.android.exoplayer2.audio.e eVar = this.f4569d;
        return eVar != null && eVar.f4170a == 1;
    }

    public float g() {
        return this.f4572g;
    }

    public void i() {
        this.f4568c = null;
        b();
    }

    public void m(@Nullable com.google.android.exoplayer2.audio.e audioAttributes) {
        if (com.google.android.exoplayer2.util.s0.c(this.f4569d, audioAttributes)) {
            return;
        }
        this.f4569d = audioAttributes;
        int iE = e(audioAttributes);
        this.f4571f = iE;
        boolean z11 = true;
        if (iE != 1 && iE != 0) {
            z11 = false;
        }
        com.google.android.exoplayer2.util.a.b(z11, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int p(boolean playWhenReady, int playbackState) {
        if (o(playbackState)) {
            b();
            return playWhenReady ? 1 : -1;
        }
        if (playWhenReady) {
            return j();
        }
        return -1;
    }
}
