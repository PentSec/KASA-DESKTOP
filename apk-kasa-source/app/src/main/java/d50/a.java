package d50;

import c50.b;
import c50.d;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;

/* JADX INFO: compiled from: PLAIN.java */
/* JADX INFO: loaded from: classes6.dex */
public class a<T extends AudioProcessFrame> extends d<T> {
    public a(b config) {
        super(config, 7);
        int i11 = config.f1662h;
        if (i11 > 0) {
            this.f1673d = i11;
        } else {
            this.f1673d = 1024;
        }
    }

    @Override // c50.d
    protected int l(byte[] input, byte[] output) {
        if (input != null && output != null && input.length == output.length) {
            System.arraycopy(input, 0, output, 0, input.length);
        }
        return 0;
    }

    @Override // c50.d
    protected boolean p() {
        return false;
    }
}
