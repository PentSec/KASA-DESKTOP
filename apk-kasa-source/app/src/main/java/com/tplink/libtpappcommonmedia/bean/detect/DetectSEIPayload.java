package com.tplink.libtpappcommonmedia.bean.detect;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DetectSEIPayload {
    public ByteBuffer payload;
    public int size;
    public int version;
    public byte[] UUID = new byte[16];
    public byte[] header = new byte[4];
    public List<DetectUnit> rectUnits = new ArrayList();

    public DetectSEIPayload(byte[] sei, int offset, int length) {
        this.payload = ByteBuffer.wrap(sei, offset, length);
    }

    public void readHeader() {
        this.payload.get(this.header);
        byte[] bArr = this.header;
        this.version = bArr[0] & 255;
        this.size = bArr[1] & 255;
    }

    public void readUUID() {
        this.payload.get(this.UUID);
    }

    public void readUnit() {
        if (this.payload.remaining() >= this.size * 9) {
            for (int i11 = 0; i11 < this.size; i11++) {
                DetectUnit detectUnit = new DetectUnit();
                this.payload.get(detectUnit.rectUnit);
                detectUnit.readDetectUnit();
                this.rectUnits.add(detectUnit);
            }
        }
    }
}
