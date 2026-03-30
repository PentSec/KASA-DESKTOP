package com.tplinkra.tpcommon.discovery;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.tpcommon.discovery.tdp.ByteOrderUtils;
import com.tplinkra.tpcommon.discovery.tdp.JsonPayloadParser;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import com.tplinkra.tpcommon.discovery.tdp.TDPDevice;
import com.tplinkra.tpcommon.discovery.tdp.TDPPacket;
import com.tplinkra.tpcommon.discovery.tdp.TDPParams;
import df0.g;
import df0.l;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.zip.CRC32;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes7.dex */
public final class TDPClient {
    private static SDKLogger logger = SDKLogger.v(TDPClient.class);
    private DatagramChannel mDatagramChannel;
    private Selector mSelector;
    private c<TDPDevice> mTDPDeviceListSubject = PublishSubject.x1();
    private a mTDPDisposable = new a();
    private TDPPacket mTDPRequestPacket;
    private InetSocketAddress mTDPServerAddress;
    private String requestId;

    public TDPClient(String str) {
        this.requestId = str;
    }

    private void bindDatagramSocket(DatagramSocket datagramSocket) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls = Class.forName(Configuration.getConfig().getNetwork().getTDPConfig().getTDPSocketProvider());
        cls.getMethod("bindSocketToNetwork", DatagramSocket.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), datagramSocket);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeTDPDataChannel() throws IOException {
        Selector selector = this.mSelector;
        if (selector != null && selector.isOpen()) {
            this.mSelector.close();
        }
        if (this.mDatagramChannel.isOpen()) {
            this.mDatagramChannel.close();
        }
        if (this.mTDPDeviceListSubject.t1() || this.mTDPDeviceListSubject.u1()) {
            return;
        }
        this.mTDPDeviceListSubject.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTDPComplete() {
        if (!this.mTDPDeviceListSubject.t1() && !this.mTDPDeviceListSubject.u1()) {
            this.mTDPDeviceListSubject.onComplete();
        }
        a aVar = this.mTDPDisposable;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTDPException(Throwable th2) {
        if (!this.mTDPDeviceListSubject.t1() && !this.mTDPDeviceListSubject.u1()) {
            this.mTDPDeviceListSubject.onError(th2);
        }
        a aVar = this.mTDPDisposable;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTDPReceive(JsonPayloadParser jsonPayloadParser) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192);
        this.mDatagramChannel.register(this.mSelector, 1);
        while (this.mSelector.select() > 0) {
            Iterator<SelectionKey> it = this.mSelector.selectedKeys().iterator();
            while (it.hasNext()) {
                if (it.next().isReadable()) {
                    parseTdpPkt(byteBufferAllocate, jsonPayloadParser, ((InetSocketAddress) this.mDatagramChannel.receive(byteBufferAllocate)).getAddress().getHostAddress());
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTDPSend() throws IOException {
        this.mDatagramChannel.send(ByteBuffer.wrap(this.mTDPRequestPacket.getData()), this.mTDPServerAddress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends TDPDevice> List<T> mergeTDPDeviceList(List<T> list, T t11) {
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            if (next.getMac() != null && next.getMac().equals(t11.getMac())) {
                list.remove(next);
                break;
            }
        }
        list.add(t11);
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends TDPDevice> void openTDPDataChannel(TDPParams<T> tDPParams, boolean z11) throws IllegalAccessException, NoSuchMethodException, IOException, ClassNotFoundException, InvocationTargetException {
        int i11;
        DatagramChannel datagramChannelOpen = DatagramChannel.open();
        this.mDatagramChannel = datagramChannelOpen;
        datagramChannelOpen.socket().setReuseAddress(true);
        this.mDatagramChannel.socket().setSoTimeout(8000);
        this.mDatagramChannel.configureBlocking(false);
        this.mTDPServerAddress = new InetSocketAddress(tDPParams.getServerIP(), tDPParams.getServerPort());
        if (z11) {
            this.mDatagramChannel.socket().setBroadcast(true);
            i11 = 16;
        } else {
            i11 = 32;
        }
        bindDatagramSocket(this.mDatagramChannel.socket());
        byte version = tDPParams.getVersion();
        JsonPayloadParser jsonPayloadParser = new JsonPayloadParser(tDPParams.getResponseClazz());
        this.mTDPRequestPacket = new TDPPacket(version, (byte) (i11 | 1), tDPParams.getRequestData());
        this.mSelector = Selector.open();
        scheduleTDPReceiveTask(jsonPayloadParser);
    }

    private void parseTdpPkt(ByteBuffer byteBuffer, JsonPayloadParser jsonPayloadParser, String str) {
        byte[] bArrArray = byteBuffer.array();
        byteBuffer.flip();
        int payloadLen = 0;
        while (payloadLen < bArrArray.length) {
            if (byteBuffer.remaining() < 16) {
                byteBuffer.compact();
                return;
            }
            TDPPacket tDPPacket = new TDPPacket(byteBuffer);
            if (!verifyRecPkt(tDPPacket, bArrArray, payloadLen)) {
                byteBuffer.clear();
                return;
            }
            int i11 = payloadLen + 16;
            byte result = tDPPacket.getResult();
            if (tDPPacket.getSn() == this.mTDPRequestPacket.getSn() && tDPPacket.getVersion() == this.mTDPRequestPacket.getVersion() && (result == 0 || result == 1)) {
                byte[] bArr = new byte[tDPPacket.getPayloadLen()];
                byteBuffer.get(bArr);
                TDPDevice tDPDevice = jsonPayloadParser.parse(bArr);
                if (tDPDevice != null) {
                    if (!verifyIP(tDPDevice.getIp()) && verifyIP(str)) {
                        tDPDevice.setIp(str);
                    }
                    if (!this.mTDPDeviceListSubject.t1() && !this.mTDPDeviceListSubject.u1()) {
                        this.mTDPDeviceListSubject.onNext(tDPDevice);
                    }
                }
            }
            payloadLen = i11 + tDPPacket.getPayloadLen();
        }
        byteBuffer.compact();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleTDPCompleteTask(long j11) {
        this.mTDPDisposable.c(q.f1(j11, TimeUnit.MILLISECONDS).M0(new g<Long>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.16
            @Override // df0.g
            public void accept(Long l11) throws Exception {
                TDPClient.this.handleTDPComplete();
            }
        }));
    }

    private void scheduleTDPReceiveTask(JsonPayloadParser jsonPayloadParser) {
        this.mTDPDisposable.c(q.h0(jsonPayloadParser).R0(jf0.a.c()).A(new df0.a() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.15
            @Override // df0.a
            public void run() throws Exception {
                TDPClient.this.closeTDPDataChannel();
            }
        }).N0(new g<JsonPayloadParser>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.13
            @Override // df0.g
            public void accept(JsonPayloadParser jsonPayloadParser2) throws Exception {
                TDPClient.this.handleTDPReceive(jsonPayloadParser2);
            }
        }, new g<Throwable>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.14
            @Override // df0.g
            public void accept(Throwable th2) {
                TDPClient.this.handleTDPException(th2);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends TDPDevice> void scheduleTDPSendTask(final TDPParams<T> tDPParams, final boolean z11) {
        this.mTDPDisposable.c(q.f0(0L, tDPParams.getCount(), 0L, tDPParams.getInterval(), TimeUnit.MILLISECONDS).H(new g<b>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.12
            @Override // df0.g
            public void accept(b bVar) throws Exception {
                TDPClient.this.openTDPDataChannel(tDPParams, z11);
            }
        }).O0(new g<Long>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.9
            @Override // df0.g
            public void accept(Long l11) throws Exception {
                TDPClient.this.handleTDPSend();
            }
        }, new g<Throwable>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.10
            @Override // df0.g
            public void accept(Throwable th2) {
                TDPClient.this.handleTDPException(th2);
            }
        }, new df0.a() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.11
            @Override // df0.a
            public void run() {
                TDPClient.this.scheduleTDPCompleteTask(tDPParams.getEndWaitTimeout());
            }
        }));
    }

    private boolean verifyIP(String str) {
        return (TextUtils.a(str) || "0.0.0.0".equals(str)) ? false : true;
    }

    private boolean verifyRecPkt(TDPPacket tDPPacket, byte[] bArr, int i11) {
        if (tDPPacket.getPayloadLen() <= 0) {
            return false;
        }
        int checksum = tDPPacket.getChecksum();
        System.arraycopy(ByteOrderUtils.htonl(TDPDefine.TDP_CHECKSUM_DEFAULT), 0, bArr, 12, 4);
        int payloadLen = tDPPacket.getPayloadLen() + 16;
        byte[] bArr2 = new byte[payloadLen];
        if (bArr.length < payloadLen) {
            return false;
        }
        System.arraycopy(bArr, i11, bArr2, 0, payloadLen);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr2);
        return checksum == ((int) crc32.getValue());
    }

    public <T extends TDPDevice> q<List<T>> startTDPBroadcast(TDPParams<T> tDPParams) {
        return q.h0(tDPParams).H(new g<b>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.4
            @Override // df0.g
            public void accept(b bVar) {
                TDPClient.this.mTDPDeviceListSubject = PublishSubject.x1();
            }
        }).P(new l<TDPParams<T>, t<TDPDevice>>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.3
            @Override // df0.l
            public t<TDPDevice> apply(TDPParams<T> tDPParams2) {
                TDPClient.this.scheduleTDPSendTask(tDPParams2, true);
                return TDPClient.this.mTDPDeviceListSubject.v1();
            }
        }).f(tDPParams.getResponseClazz()).F0(new ArrayList(), new df0.c<List<T>, T, List<T>>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.2
            /* JADX WARN: Incorrect types in method signature: (Ljava/util/List<TT;>;TT;)Ljava/util/List<TT;>; */
            @Override // df0.c
            public List apply(List list, TDPDevice tDPDevice) {
                return TDPClient.this.mergeTDPDeviceList(list, tDPDevice);
            }
        }).A(new df0.a() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.1
            @Override // df0.a
            public void run() {
                TDPClient.this.handleTDPComplete();
            }
        });
    }

    public q<List<TDPDevice>> startTDPUnicast(TDPParams<TDPDevice> tDPParams) {
        return q.h0(tDPParams).H(new g<b>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.8
            @Override // df0.g
            public void accept(b bVar) {
                TDPClient.this.mTDPDeviceListSubject = PublishSubject.x1();
            }
        }).P(new l<TDPParams<TDPDevice>, t<TDPDevice>>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.7
            @Override // df0.l
            public t<TDPDevice> apply(TDPParams<TDPDevice> tDPParams2) {
                TDPClient.this.scheduleTDPSendTask(tDPParams2, false);
                return TDPClient.this.mTDPDeviceListSubject.v1();
            }
        }).f(tDPParams.getResponseClazz()).F0(new ArrayList(), new df0.c<List<TDPDevice>, TDPDevice, List<TDPDevice>>() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.6
            @Override // df0.c
            public List<TDPDevice> apply(List<TDPDevice> list, TDPDevice tDPDevice) {
                return TDPClient.this.mergeTDPDeviceList(list, tDPDevice);
            }
        }).A(new df0.a() { // from class: com.tplinkra.tpcommon.discovery.TDPClient.5
            @Override // df0.a
            public void run() {
                TDPClient.this.handleTDPComplete();
            }
        });
    }
}
