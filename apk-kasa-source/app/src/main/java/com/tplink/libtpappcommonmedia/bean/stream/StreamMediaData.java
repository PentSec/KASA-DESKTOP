package com.tplink.libtpappcommonmedia.bean.stream;

/* JADX INFO: loaded from: classes6.dex */
public class StreamMediaData implements ESBuffer {
    private static final long PTS_TIME_SCALE = 90000;
    public int bitRate;
    public int channels;
    public long dtsUs;
    public int flags;
    public DataFormat format;
    public int frameSize;
    public boolean hasConfigInfo;
    public int height;
    public boolean isKeyFrame;
    public String mimeType;
    public int offset;
    public long playTimeMs;
    public long ptsUs;
    public byte[] rawData;
    public int samplesRate;
    public byte[] sei;
    public int size;
    public int width;
    public boolean lastElement = false;
    public int panoramaIndex = -1;

    public static StreamMediaData factorLastItem() {
        StreamMediaData streamMediaData = new StreamMediaData();
        streamMediaData.lastElement = true;
        return streamMediaData;
    }

    public static long parseToUs(long pts) {
        return (pts * 1000000) / PTS_TIME_SCALE;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.stream.ESBuffer
    public long getPtsUs() {
        return this.ptsUs;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.stream.ESBuffer
    public boolean isLastElement() {
        return this.lastElement;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.stream.ESBuffer
    public boolean isVideo() {
        return DataFormat.VIDEO_MP2T == this.format;
    }

    @Override // com.tplink.libtpappcommonmedia.bean.stream.ESBuffer
    public void setPtsUs(long ptsUs) {
        this.ptsUs = ptsUs;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public StreamMediaData m105clone() {
        StreamMediaData streamMediaData = new StreamMediaData();
        streamMediaData.width = this.width;
        streamMediaData.height = this.height;
        streamMediaData.format = this.format;
        streamMediaData.mimeType = this.mimeType;
        streamMediaData.playTimeMs = this.playTimeMs;
        streamMediaData.ptsUs = this.ptsUs;
        streamMediaData.dtsUs = this.dtsUs;
        streamMediaData.isKeyFrame = this.isKeyFrame;
        streamMediaData.hasConfigInfo = this.hasConfigInfo;
        streamMediaData.channels = this.channels;
        streamMediaData.samplesRate = this.samplesRate;
        streamMediaData.frameSize = this.frameSize;
        streamMediaData.bitRate = this.bitRate;
        streamMediaData.flags = this.flags;
        streamMediaData.offset = this.offset;
        streamMediaData.size = this.size;
        streamMediaData.lastElement = this.lastElement;
        streamMediaData.panoramaIndex = this.panoramaIndex;
        byte[] bArr = this.rawData;
        if (bArr != null) {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            streamMediaData.rawData = bArr2;
        }
        byte[] bArr3 = this.sei;
        if (bArr3 != null) {
            byte[] bArr4 = new byte[bArr3.length];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            streamMediaData.sei = bArr4;
        }
        return streamMediaData;
    }
}
