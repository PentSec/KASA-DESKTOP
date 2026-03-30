package com.tplink.libtpappcommonmedia.bean.renderer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public interface AudioProcessFrame {
    public static final int BYTE_BIT = 8;

    <T extends AudioProcessFrame> T copyWithoutData();

    ByteBuffer getByteBuffer();

    long getPtsUs();

    byte[] getRaw();

    int getSampleBit();

    int getSampleFrequency();

    long getTimestamp();

    boolean isVad();

    boolean isWatermark();

    void setByteBuffer(ByteBuffer byteBuffer);

    void setPtsUs(long ptsUs);

    void setSampleBit(int sampleBit);

    void setSampleFrequency(int sampleFrequency);

    void setTimestamp(long timestamp);

    void setVad(boolean vad);

    void setWatermark(boolean watermark);

    void zip();
}
