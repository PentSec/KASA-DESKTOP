package com.jcraft.jsch;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DHECN extends KeyExchange {
    private static final int SSH_MSG_KEX_ECDH_INIT = 30;
    private static final int SSH_MSG_KEX_ECDH_REPLY = 31;
    byte[] I_C;
    byte[] I_S;
    byte[] Q_C;
    byte[] V_C;
    byte[] V_S;
    private Buffer buf;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte[] f9667e;
    private ECDH ecdh;
    protected int key_size;
    private Packet packet;
    protected String sha_name;
    private int state;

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
            HASH hash = (HASH) Class.forName(session.getConfig(this.sha_name)).newInstance();
            this.sha = hash;
            hash.init();
        } catch (Exception e11) {
            System.err.println(e11);
        }
        this.buf = new Buffer();
        Packet packet = new Packet(this.buf);
        this.packet = packet;
        packet.reset();
        this.buf.putByte(BinaryMemcacheOpcodes.GATQ);
        try {
            ECDH ecdh = (ECDH) Class.forName(session.getConfig("ecdh-sha2-nistp")).newInstance();
            this.ecdh = ecdh;
            ecdh.init(this.key_size);
            byte[] q11 = this.ecdh.getQ();
            this.Q_C = q11;
            this.buf.putString(q11);
            if (bArr == null) {
                return;
            }
            session.write(this.packet);
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "SSH_MSG_KEX_ECDH_INIT sent");
                JSch.getLogger().log(1, "expecting SSH_MSG_KEX_ECDH_REPLY");
            }
            this.state = 31;
        } catch (Exception e12) {
            throw new JSchException(e12.toString(), e12);
        }
    }

    @Override // com.jcraft.jsch.KeyExchange
    public boolean next(Buffer buffer) throws Exception {
        if (this.state != 31) {
            return false;
        }
        buffer.getInt();
        buffer.getByte();
        int i11 = buffer.getByte();
        if (i11 != 31) {
            System.err.println("type: must be 31 " + i11);
            return false;
        }
        this.K_S = buffer.getString();
        byte[] string = buffer.getString();
        byte[][] bArrFromPoint = KeyPairECDSA.fromPoint(string);
        if (!this.ecdh.validate(bArrFromPoint[0], bArrFromPoint[1])) {
            return false;
        }
        byte[] secret = this.ecdh.getSecret(bArrFromPoint[0], bArrFromPoint[1]);
        this.K = secret;
        this.K = normalize(secret);
        byte[] string2 = buffer.getString();
        this.buf.reset();
        this.buf.putString(this.V_C);
        this.buf.putString(this.V_S);
        this.buf.putString(this.I_C);
        this.buf.putString(this.I_S);
        this.buf.putString(this.K_S);
        this.buf.putString(this.Q_C);
        this.buf.putString(string);
        this.buf.putMPInt(this.K);
        int length = this.buf.getLength();
        byte[] bArr = new byte[length];
        this.buf.getByte(bArr);
        this.sha.update(bArr, 0, length);
        this.H = this.sha.digest();
        byte[] bArr2 = this.K_S;
        int i12 = ((bArr2[0] << BinaryMemcacheOpcodes.FLUSHQ) & ViewCompat.MEASURED_STATE_MASK) | ((bArr2[1] << 16) & 16711680) | ((bArr2[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr2[3] & 255);
        boolean zVerify = verify(Util.byte2str(bArr2, 4, i12), this.K_S, 4 + i12, string2);
        this.state = 0;
        return zVerify;
    }
}
