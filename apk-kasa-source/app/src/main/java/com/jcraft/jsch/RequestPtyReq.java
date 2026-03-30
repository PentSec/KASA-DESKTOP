package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
class RequestPtyReq extends Request {
    private String ttype = "vt100";
    private int tcol = 80;
    private int trow = 24;
    private int twp = 640;
    private int thp = 480;
    private byte[] terminal_mode = Util.empty;

    RequestPtyReq() {
    }

    @Override // com.jcraft.jsch.Request
    public void request(Session session, Channel channel) throws Exception {
        super.request(session, channel);
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 98);
        buffer.putInt(channel.getRecipient());
        buffer.putString(Util.str2byte("pty-req"));
        buffer.putByte(waitForReply() ? (byte) 1 : (byte) 0);
        buffer.putString(Util.str2byte(this.ttype));
        buffer.putInt(this.tcol);
        buffer.putInt(this.trow);
        buffer.putInt(this.twp);
        buffer.putInt(this.thp);
        buffer.putString(this.terminal_mode);
        write(packet);
    }

    void setTSize(int i11, int i12, int i13, int i14) {
        this.tcol = i11;
        this.trow = i12;
        this.twp = i13;
        this.thp = i14;
    }

    void setTType(String str) {
        this.ttype = str;
    }

    void setTerminalMode(byte[] bArr) {
        this.terminal_mode = bArr;
    }

    void setCode(String str) {
    }
}
