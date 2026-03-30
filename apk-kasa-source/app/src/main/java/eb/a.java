package eb;

import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPLocalSpeakerClient;
import com.tplinkra.camera.network.TPStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;

/* JADX INFO: compiled from: LocalSpeaker.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TPStreamingClient f75063a;

    public a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        this.f75063a = new TPLocalSpeakerClient(tPStreamingContext, iOTContext);
    }

    @Override // eb.d
    public MediaStreamResponse a(byte[] bArr) {
        return this.f75063a.a(bArr);
    }

    @Override // eb.d
    public MediaStreamResponse b() {
        return this.f75063a.b();
    }

    @Override // eb.d
    public void close() {
        this.f75063a.close();
    }

    @Override // eb.d
    public MediaStreamResponse connect() {
        return this.f75063a.connect();
    }
}
