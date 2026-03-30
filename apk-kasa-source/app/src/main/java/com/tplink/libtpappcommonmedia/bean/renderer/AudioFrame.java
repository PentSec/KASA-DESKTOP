package com.tplink.libtpappcommonmedia.bean.renderer;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class AudioFrame implements AudioProcessFrame {
    private ByteBuffer byteBuffer;
    private long ptsUs;
    private byte[] raw;
    private int sampleBit;
    private int sampleFrequency;
    private long timestamp;
    private boolean vadMark;
    private boolean watermark;

    public AudioFrame() {
        this.sampleFrequency = 8000;
        this.sampleBit = 16;
        this.timestamp = 0L;
        this.ptsUs = 0L;
        this.raw = null;
    }

    public int duration() {
        return duration(this.sampleFrequency, this.sampleBit);
    }

    public void fillData(byte value) {
        byte[] bArr = this.raw;
        if (bArr != null) {
            Arrays.fill(bArr, value);
        }
        ByteBuffer byteBuffer = this.byteBuffer;
        if (byteBuffer != null) {
            Arrays.fill(byteBuffer.array(), value);
        }
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public ByteBuffer getByteBuffer() {
        if (this.byteBuffer == null) {
            byte[] bArr = this.raw;
            if (bArr == null) {
                return null;
            }
            this.byteBuffer = ByteBuffer.wrap(bArr);
        }
        return this.byteBuffer;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public long getPtsUs() {
        return this.ptsUs;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public byte[] getRaw() {
        return this.raw;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public int getSampleBit() {
        return this.sampleBit;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public int getSampleFrequency() {
        return this.sampleFrequency;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public long getTimestamp() {
        return this.timestamp;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public boolean isVad() {
        return this.vadMark;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public boolean isWatermark() {
        return this.watermark;
    }

    public int rate() {
        return rate(this.sampleFrequency, this.sampleBit);
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public void setByteBuffer(ByteBuffer byteBuffer) {
        this.byteBuffer = byteBuffer;
        this.raw = byteBuffer.array();
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public void setPtsUs(long ptsUs) {
        this.ptsUs = ptsUs;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public void setSampleBit(int sampleBit) {
        this.sampleBit = sampleBit;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public void setSampleFrequency(int sampleFrequency) {
        this.sampleFrequency = sampleFrequency;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public void setVad(boolean vad) {
        this.vadMark = vad;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public void setWatermark(boolean watermark) {
        this.watermark = watermark;
    }

    public int size() {
        byte[] bArr = this.raw;
        if (bArr != null) {
            return bArr.length;
        }
        return 0;
    }

    @NonNull
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AudioFrame m104clone() {
        AudioFrame audioFrame = new AudioFrame();
        audioFrame.timestamp = this.timestamp;
        audioFrame.ptsUs = this.ptsUs;
        audioFrame.sampleBit = this.sampleBit;
        audioFrame.sampleFrequency = this.sampleFrequency;
        audioFrame.watermark = this.watermark;
        audioFrame.vadMark = this.vadMark;
        byte[] bArr = this.raw;
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            audioFrame.raw = bArr2;
        }
        return audioFrame;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public AudioFrame copyWithoutData() {
        AudioFrame audioFrame = new AudioFrame();
        audioFrame.timestamp = this.timestamp;
        audioFrame.ptsUs = this.ptsUs;
        audioFrame.sampleBit = this.sampleBit;
        audioFrame.sampleFrequency = this.sampleFrequency;
        audioFrame.watermark = this.watermark;
        audioFrame.vadMark = this.vadMark;
        return audioFrame;
    }

    public int duration(int sampleRate, int bit) {
        return size() / rate(sampleRate, bit);
    }

    public int rate(int sampleRate, int bit) {
        return (sampleRate * (bit / 8)) / 1000;
    }

    public AudioFrame(long timestamp, byte[] raw) {
        this.sampleFrequency = 8000;
        this.sampleBit = 16;
        this.timestamp = timestamp;
        this.raw = raw;
    }

    public AudioFrame(long timestamp, ByteBuffer byteBuffer) {
        this.sampleFrequency = 8000;
        this.sampleBit = 16;
        this.timestamp = timestamp;
        this.byteBuffer = byteBuffer;
        this.raw = byteBuffer.array();
    }

    public AudioFrame(long timestamp, long ptsUs, byte[] raw) {
        this.sampleFrequency = 8000;
        this.sampleBit = 16;
        this.timestamp = timestamp;
        this.ptsUs = ptsUs;
        this.raw = raw;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame
    public void zip() {
    }
}
