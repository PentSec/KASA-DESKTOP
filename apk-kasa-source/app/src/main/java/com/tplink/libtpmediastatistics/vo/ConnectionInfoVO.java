package com.tplink.libtpmediastatistics.vo;

/* JADX INFO: loaded from: classes6.dex */
public class ConnectionInfoVO {
    private BasicVO connectionBasicVO;
    private ConnectionVO localConnectionVO;
    private ConnectionVO p2pConnectionVO;
    private ConnectionVO relayConnectionVO;
    private ConnectionVO upnpConnectionVO;

    public BasicVO getConnectionBasicVO() {
        return this.connectionBasicVO;
    }

    public ConnectionVO getLocalConnectionVO() {
        if (this.localConnectionVO == null) {
            this.localConnectionVO = new ConnectionVO();
        }
        return this.localConnectionVO;
    }

    public ConnectionVO getP2pConnectionVO() {
        if (this.p2pConnectionVO == null) {
            this.p2pConnectionVO = new ConnectionVO();
        }
        return this.p2pConnectionVO;
    }

    public ConnectionVO getRelayConnectionVO() {
        if (this.relayConnectionVO == null) {
            this.relayConnectionVO = new ConnectionVO();
        }
        return this.relayConnectionVO;
    }

    public ConnectionVO getUpnpConnectionVO() {
        if (this.upnpConnectionVO == null) {
            this.upnpConnectionVO = new ConnectionVO();
        }
        return this.upnpConnectionVO;
    }

    public void setConnectionBasicVO(BasicVO connectionBasicVO) {
        this.connectionBasicVO = connectionBasicVO;
    }

    public void setLocalConnectionVO(ConnectionVO localConnectionVO) {
        this.localConnectionVO = localConnectionVO;
    }

    public void setP2pConnectionVO(ConnectionVO p2pConnectionVO) {
        this.p2pConnectionVO = p2pConnectionVO;
    }

    public void setRelayConnectionVO(ConnectionVO relayConnectionVO) {
        this.relayConnectionVO = relayConnectionVO;
    }

    public void setUpnpConnectionVO(ConnectionVO upnpConnectionVO) {
        this.upnpConnectionVO = upnpConnectionVO;
    }

    public String toString() {
        return "ConnectionInfoVO{connectionBasicVO=" + this.connectionBasicVO + ", p2pConnectionVO=" + this.p2pConnectionVO + ", relayConnectionVO=" + this.relayConnectionVO + ", localConnectionVO=" + this.localConnectionVO + ", upnpConnectionVO=" + this.upnpConnectionVO + '}';
    }
}
