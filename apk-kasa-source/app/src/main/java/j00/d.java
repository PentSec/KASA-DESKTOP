package j00;

import android.content.Context;
import android.os.Handler;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.s;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.mediacodec.n;
import com.google.android.exoplayer2.o;
import java.util.ArrayList;
import u3.x;

/* JADX INFO: compiled from: ExoPlayerRendersFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends o {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f79717l;

    public d(Context context) {
        super(context);
        this.f79717l = false;
    }

    @Override // com.google.android.exoplayer2.o
    protected void b(Context context, int i11, n nVar, boolean z11, AudioSink audioSink, Handler handler, s sVar, ArrayList<m1> arrayList) {
        super.b(context, i11, nVar, z11, audioSink, handler, sVar, arrayList);
        if (i11 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i11 == 2) {
            size = 0;
        }
        arrayList.add(size, new a(handler, sVar, new AudioProcessor[0]));
    }

    @Override // com.google.android.exoplayer2.o
    protected void h(Context context, int i11, n nVar, boolean z11, Handler handler, x xVar, long j11, ArrayList<m1> arrayList) {
        super.h(context, i11, nVar, z11, handler, xVar, j11, arrayList);
        if (i11 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i11 == 2) {
            size = 0;
        }
        if (this.f79717l) {
            arrayList.add(size, new k00.d(j11, handler, xVar, 0));
        }
    }

    public d(Context context, boolean z11) {
        this(context);
        this.f79717l = z11;
    }
}
