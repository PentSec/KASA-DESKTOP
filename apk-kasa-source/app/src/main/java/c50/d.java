package c50;

import c50.a;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import java.nio.ByteBuffer;
import java.util.Queue;

/* JADX INFO: compiled from: AudioProcessor.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class d<T extends AudioProcessFrame> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f1670a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final b f1671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f1672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f1673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected long f1674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected long f1675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Queue<T> f1676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected Queue<T> f1677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected T f1678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f1679j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected a.b f1680k;

    protected d(b config, int code) {
        this.f1671b = config;
        this.f1672c = code;
    }

    public void a() {
        this.f1678i = null;
        Queue<T> queue = this.f1676g;
        if (queue != null) {
            queue.clear();
        }
        Queue<T> queue2 = this.f1677h;
        if (queue2 != null) {
            queue2.clear();
        }
    }

    protected void b(Queue<T> frameQueue, T dstFrame) {
        ByteBuffer byteBuffer = dstFrame.getByteBuffer();
        T tPeek = frameQueue.peek();
        if (tPeek == null) {
            return;
        }
        ByteBuffer byteBuffer2 = tPeek.getByteBuffer();
        while (byteBuffer.remaining() >= byteBuffer2.remaining()) {
            byteBuffer.put(byteBuffer2.array(), byteBuffer2.position(), byteBuffer2.remaining());
            frameQueue.remove();
            tPeek = frameQueue.peek();
            if (tPeek == null) {
                break;
            } else {
                byteBuffer2 = tPeek.getByteBuffer();
            }
        }
        if (!byteBuffer.hasRemaining() || tPeek == null || byteBuffer.remaining() > byteBuffer2.remaining()) {
            return;
        }
        byteBuffer2.get(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
        byteBuffer.position(byteBuffer.limit());
        if (byteBuffer2.hasRemaining()) {
            return;
        }
        frameQueue.remove();
    }

    public Queue<T> c() {
        return this.f1677h;
    }

    protected long d(AudioProcessFrame inputFrame) {
        return inputFrame.getPtsUs() + (((((long) inputFrame.getByteBuffer().position()) * 1000) / ((long) (inputFrame.getSampleBit() / 8))) / ((long) (inputFrame.getSampleFrequency() / 1000)));
    }

    protected long e(AudioProcessFrame inputFrame) {
        return inputFrame.getTimestamp() + ((long) ((inputFrame.getByteBuffer().position() / (inputFrame.getSampleBit() / 8)) / (inputFrame.getSampleFrequency() / 1000)));
    }

    public boolean f() {
        return this.f1679j;
    }

    protected void g(String msg) {
        c.a(this.f1670a, msg);
    }

    protected void h(String description, String msg) {
        c.b(this.f1670a, description, msg);
    }

    protected boolean j() {
        return true;
    }

    public void k() {
        if (!j()) {
            h("status", "proceed() skip due to preProcess() failed");
            return;
        }
        if (p()) {
            this.f1679j = true;
            return;
        }
        h("status", "proceed()");
        T tPeek = this.f1676g.peek();
        if (tPeek == null) {
            this.f1679j = true;
            return;
        }
        if (this.f1678i == null) {
            this.f1678i = (T) tPeek.copyWithoutData();
            this.f1678i.setByteBuffer(ByteBuffer.wrap(new byte[(this.f1673d * tPeek.getSampleBit()) / 8]));
            this.f1678i.setTimestamp(e(tPeek));
            long jD = d(tPeek);
            this.f1675f = jD;
            this.f1678i.setPtsUs(jD);
        }
        b(this.f1676g, this.f1678i);
        if (this.f1678i.getByteBuffer().hasRemaining()) {
            this.f1679j = true;
            return;
        }
        this.f1674e = this.f1678i.getTimestamp();
        this.f1678i.getByteBuffer().flip();
        AudioProcessFrame audioProcessFrameCopyWithoutData = this.f1678i.copyWithoutData();
        audioProcessFrameCopyWithoutData.setByteBuffer(ByteBuffer.wrap(new byte[this.f1678i.getByteBuffer().capacity()]));
        i(l(this.f1678i.getByteBuffer().array(), audioProcessFrameCopyWithoutData.getByteBuffer().array()), this.f1678i, audioProcessFrameCopyWithoutData);
        this.f1677h.add((T) audioProcessFrameCopyWithoutData);
        this.f1678i = null;
        this.f1679j = false;
    }

    protected abstract int l(byte[] input, byte[] output);

    public void m(Queue<T> inputQueue) {
        this.f1676g = inputQueue;
        g("setInputQueue:" + inputQueue);
    }

    public void n(Queue<T> outputQueue) {
        this.f1677h = outputQueue;
        g("setOutputQueue:" + outputQueue);
    }

    public void o(a.b referenceTimeListener) {
        this.f1680k = referenceTimeListener;
    }

    protected abstract boolean p();

    protected void i(int processRet, T inputFrame, T outputFrame) {
    }
}
