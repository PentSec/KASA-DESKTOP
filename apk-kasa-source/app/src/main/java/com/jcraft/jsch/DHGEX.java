package com.jcraft.jsch;

import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.j256.ormlite.stmt.query.SimpleComparison;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes2.dex */
public class DHGEX extends KeyExchange {
    private static final int SSH_MSG_KEX_DH_GEX_GROUP = 31;
    private static final int SSH_MSG_KEX_DH_GEX_INIT = 32;
    private static final int SSH_MSG_KEX_DH_GEX_REPLY = 33;
    private static final int SSH_MSG_KEX_DH_GEX_REQUEST = 34;
    static int min = 1024;
    static int preferred = 1024;
    byte[] I_C;
    byte[] I_S;
    byte[] V_C;
    byte[] V_S;
    private Buffer buf;

    /* JADX INFO: renamed from: dh, reason: collision with root package name */
    DH f9676dh;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f9677e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f9678g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f9679p;
    private Packet packet;
    private int state;
    int max = 1024;
    protected String hash = "sha-1";

    protected int check2048(Class cls, int i11) throws Exception {
        DH dh2 = (DH) cls.newInstance();
        dh2.init();
        byte[] bArr = new byte[InputDeviceCompat.SOURCE_KEYBOARD];
        bArr[1] = -35;
        bArr[256] = 115;
        dh2.setP(bArr);
        dh2.setG(new byte[]{2});
        try {
            dh2.getE();
            return 2048;
        } catch (Exception unused) {
            return i11;
        }
    }

    @Override // com.jcraft.jsch.KeyExchange
    public int getState() {
        return this.state;
    }

    @Override // com.jcraft.jsch.KeyExchange
    public void init(Session session, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception {
        this.session = session;
        this.V_S = bArr;
        this.V_C = bArr2;
        this.I_S = bArr3;
        this.I_C = bArr4;
        try {
            HASH hash = (HASH) Class.forName(session.getConfig(this.hash)).newInstance();
            this.sha = hash;
            hash.init();
        } catch (Exception e11) {
            System.err.println(e11);
        }
        this.buf = new Buffer();
        this.packet = new Packet(this.buf);
        try {
            Class<?> cls = Class.forName(session.getConfig("dh"));
            int iCheck2048 = check2048(cls, this.max);
            this.max = iCheck2048;
            preferred = iCheck2048;
            DH dh2 = (DH) cls.newInstance();
            this.f9676dh = dh2;
            dh2.init();
            this.packet.reset();
            this.buf.putByte((byte) 34);
            this.buf.putInt(min);
            this.buf.putInt(preferred);
            this.buf.putInt(this.max);
            session.write(this.packet);
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "SSH_MSG_KEX_DH_GEX_REQUEST(" + min + SimpleComparison.LESS_THAN_OPERATION + preferred + SimpleComparison.LESS_THAN_OPERATION + this.max + ") sent");
                JSch.getLogger().log(1, "expecting SSH_MSG_KEX_DH_GEX_GROUP");
            }
            this.state = 31;
        } catch (Exception e12) {
            throw e12;
        }
    }

    @Override // com.jcraft.jsch.KeyExchange
    public boolean next(Buffer buffer) throws Exception {
        int i11 = this.state;
        if (i11 == 31) {
            buffer.getInt();
            buffer.getByte();
            int i12 = buffer.getByte();
            if (i12 != 31) {
                System.err.println("type: must be SSH_MSG_KEX_DH_GEX_GROUP " + i12);
                return false;
            }
            this.f9679p = buffer.getMPInt();
            this.f9678g = buffer.getMPInt();
            this.f9676dh.setP(this.f9679p);
            this.f9676dh.setG(this.f9678g);
            this.f9677e = this.f9676dh.getE();
            this.packet.reset();
            this.buf.putByte((byte) 32);
            this.buf.putMPInt(this.f9677e);
            this.session.write(this.packet);
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "SSH_MSG_KEX_DH_GEX_INIT sent");
                JSch.getLogger().log(1, "expecting SSH_MSG_KEX_DH_GEX_REPLY");
            }
            this.state = 33;
            return true;
        }
        if (i11 != 33) {
            return false;
        }
        buffer.getInt();
        buffer.getByte();
        int i13 = buffer.getByte();
        if (i13 != 33) {
            System.err.println("type: must be SSH_MSG_KEX_DH_GEX_REPLY " + i13);
            return false;
        }
        this.K_S = buffer.getString();
        byte[] mPInt = buffer.getMPInt();
        byte[] string = buffer.getString();
        this.f9676dh.setF(mPInt);
        this.f9676dh.checkRange();
        this.K = normalize(this.f9676dh.getK());
        this.buf.reset();
        this.buf.putString(this.V_C);
        this.buf.putString(this.V_S);
        this.buf.putString(this.I_C);
        this.buf.putString(this.I_S);
        this.buf.putString(this.K_S);
        this.buf.putInt(min);
        this.buf.putInt(preferred);
        this.buf.putInt(this.max);
        this.buf.putMPInt(this.f9679p);
        this.buf.putMPInt(this.f9678g);
        this.buf.putMPInt(this.f9677e);
        this.buf.putMPInt(mPInt);
        this.buf.putMPInt(this.K);
        int length = this.buf.getLength();
        byte[] bArr = new byte[length];
        this.buf.getByte(bArr);
        this.sha.update(bArr, 0, length);
        this.H = this.sha.digest();
        byte[] bArr2 = this.K_S;
        int i14 = ((bArr2[0] << BinaryMemcacheOpcodes.FLUSHQ) & ViewCompat.MEASURED_STATE_MASK) | ((bArr2[1] << 16) & 16711680) | ((bArr2[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr2[3] & 255);
        boolean zVerify = verify(Util.byte2str(bArr2, 4, i14), this.K_S, 4 + i14, string);
        this.state = 0;
        return zVerify;
    }
}
