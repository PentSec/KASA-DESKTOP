package com.tplink.libtpvideodownloadhelper;

import android.util.Log;
import android.util.Pair;
import androidx.databinding.library.baseAdapters.BR;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpappcommonmedia.bean.stream.DataFormat;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpappcommonmedia.bean.stream.StreamMediaData;
import com.tplink.libtpdemux.tsdemux.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import lc0.c;
import v70.d;
import x40.e;
import y40.f;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: TsToMp4Converter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b8\u00109JN\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J2\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u0010H\u0002J|\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00042\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\t2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u00102\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J\u001a\u0010!\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u0004H\u0016R\u001c\u0010%\u001a\n \"*\u0004\u0018\u00010\u00180\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010,R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010&R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010&R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010&R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/tplink/libtpvideodownloadhelper/TsToMp4Converter;", "Lcom/tplink/libtpdemux/tsdemux/b$b;", "Ljava/io/File;", "file", "", "segmentSize", "Lkotlin/Function0;", "Lpf0/j;", "fileNotFound", "Lkotlin/Function2;", "", "readSuccess", "readEnd", "d", "mp4File", FirebaseAnalytics.Param.SUCCESS, "Lkotlin/Function1;", "Ljava/io/IOException;", "fail", "c", "tsFile", "packetNum", "fileNotFoundCallback", "successCallBack", "", "", "snapCallback", "failCallBack", "finalCallBack", "b", "Lcom/tplink/libtpappcommonmedia/bean/stream/StreamMediaData;", "esBuffer", "programID", "n", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "tag", "I", "tsPacketSize", "Ly40/f;", "Ly40/f;", "mp3Decoder", "Lx40/e;", "Lx40/e;", "mp3HeaderParser", "e", "audioChannel", "f", "audioSampleRate", "g", "audioBitRate", "Lnc0/a;", "i", "Lnc0/a;", "hlsMP4Engine", "<init>", "()V", "libtpvideodownloadhelper_release"}, k = 1, mv = {1, 4, 2})
public final class TsToMp4Converter implements b.InterfaceC0414b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private f mp3Decoder;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String tag = TsToMp4Converter.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int tsPacketSize = BR.sortMode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private e mp3HeaderParser = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int audioChannel = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int audioSampleRate = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int audioBitRate = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final nc0.a hlsMP4Engine = new jc0.b(2);

    /* JADX INFO: compiled from: TsToMp4Converter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "kotlin.jvm.PlatformType", "snapFile", "", "durationUs", "Lpf0/j;", "a", "(Ljava/lang/String;J)V"}, k = 3, mv = {1, 4, 2})
    static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f71385a;

        a(p pVar) {
            this.f71385a = pVar;
        }

        @Override // lc0.c
        public final void a(String snapFile, long j11) {
            p pVar = this.f71385a;
            j.g(snapFile, "snapFile");
            pVar.mo6invoke(snapFile, Long.valueOf(j11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int c(File file, yf0.a<pf0.j> aVar, l<? super IOException, pf0.j> lVar) {
        this.hlsMP4Engine.flush();
        this.hlsMP4Engine.destroy();
        int i11 = (!file.exists() || file.length() == 0) ? -1 : 0;
        if (i11 == 0) {
            aVar.invoke();
        } else {
            lVar.invoke(new IOException("file is empty"));
        }
        return i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte[], java.lang.Object] */
    private final void d(File file, int i11, yf0.a<pf0.j> aVar, p<? super byte[], ? super Integer, pf0.j> pVar, yf0.a<pf0.j> aVar2) throws IOException {
        ?? r02 = new byte[i11];
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int i12 = fileInputStream.read(r02, 0, i11);
            while (i12 != -1) {
                pVar.mo6invoke(r02, Integer.valueOf(i12));
                i12 = fileInputStream.read(r02, 0, i11);
            }
            aVar2.invoke();
        } catch (FileNotFoundException e11) {
            d.e(this.tag, Log.getStackTraceString(e11));
            aVar.invoke();
        }
    }

    public final void b(File tsFile, final File mp4File, int i11, final yf0.a<pf0.j> fileNotFoundCallback, final yf0.a<pf0.j> successCallBack, p<? super String, ? super Long, pf0.j> snapCallback, final l<? super IOException, pf0.j> failCallBack, final yf0.a<pf0.j> finalCallBack) throws IOException {
        j.h(tsFile, "tsFile");
        j.h(mp4File, "mp4File");
        j.h(fileNotFoundCallback, "fileNotFoundCallback");
        j.h(successCallBack, "successCallBack");
        j.h(snapCallback, "snapCallback");
        j.h(failCallBack, "failCallBack");
        j.h(finalCallBack, "finalCallBack");
        yf0.a<pf0.j> aVar = new yf0.a<pf0.j>() { // from class: com.tplink.libtpvideodownloadhelper.TsToMp4Converter$convert$fileNotFoundCallback2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                fileNotFoundCallback.invoke();
                finalCallBack.invoke();
            }
        };
        final yf0.a<pf0.j> aVar2 = new yf0.a<pf0.j>() { // from class: com.tplink.libtpvideodownloadhelper.TsToMp4Converter$convert$successCallBack2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                successCallBack.invoke();
                finalCallBack.invoke();
            }
        };
        final l<IOException, pf0.j> lVar = new l<IOException, pf0.j>() { // from class: com.tplink.libtpvideodownloadhelper.TsToMp4Converter$convert$failCallBack2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IOException iOException) {
                invoke2(iOException);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IOException it) {
                j.h(it, "it");
                failCallBack.invoke(it);
                finalCallBack.invoke();
            }
        };
        final b bVar = new b();
        bVar.E(this);
        if (mp4File.exists()) {
            return;
        }
        if (!mp4File.getParentFile().exists()) {
            mp4File.getParentFile().mkdir();
        }
        this.hlsMP4Engine.f(mp4File.getAbsolutePath());
        this.hlsMP4Engine.g(new a(snapCallback));
        d(tsFile, this.tsPacketSize * i11, aVar, new p<byte[], Integer, pf0.j>() { // from class: com.tplink.libtpvideodownloadhelper.TsToMp4Converter$convert$3
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(byte[] bArr, Integer num) {
                invoke(bArr, num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(byte[] fileData, int i12) {
                j.h(fileData, "fileData");
                bVar.B(fileData, i12);
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.libtpvideodownloadhelper.TsToMp4Converter$convert$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.this$0.c(mp4File, aVar2, lVar) != 0) {
                    mp4File.delete();
                    lVar.invoke(new IOException("generateMP4 failed"));
                }
                bVar.C();
            }
        });
    }

    @Override // com.tplink.libtpdemux.tsdemux.b.InterfaceC0414b
    public void n(StreamMediaData streamMediaData, int i11) throws IOException {
        List<ByteBuffer> list;
        byte[] bArr = streamMediaData != null ? streamMediaData.rawData : null;
        if (bArr != null) {
            int i12 = 0;
            if (bArr.length == 0) {
                return;
            }
            if (streamMediaData.isVideo()) {
                this.hlsMP4Engine.a(streamMediaData);
                return;
            }
            if (MediaMimeType.AUDIO_AAC.equals(streamMediaData.mimeType)) {
                this.hlsMP4Engine.a(streamMediaData);
                return;
            }
            if (this.audioChannel == -1) {
                this.audioChannel = streamMediaData.channels;
            }
            if (this.audioSampleRate == -1) {
                this.audioSampleRate = streamMediaData.samplesRate;
            }
            if (this.audioBitRate == -1) {
                this.audioBitRate = streamMediaData.bitRate;
            }
            if (this.mp3Decoder == null) {
                f fVar = new f();
                this.mp3Decoder = fVar;
                fVar.c(this.audioSampleRate, this.audioBitRate, this.audioChannel);
            }
            List<ByteBuffer> listN = this.mp3HeaderParser.n(new n4.b(streamMediaData.rawData));
            long j11 = 1152000000 / ((long) this.audioSampleRate);
            int size = listN.size();
            long j12 = 0;
            while (i12 < size) {
                ByteBuffer byteBuffer = listN.get(i12);
                j12 = j12 == 0 ? streamMediaData.ptsUs : j12 + j11;
                f fVar2 = this.mp3Decoder;
                Pair<byte[], Long> pairA = fVar2 != null ? fVar2.a(byteBuffer.array(), j12) : null;
                if (pairA == null || pairA.first == null) {
                    list = listN;
                } else {
                    StreamMediaData streamMediaData2 = new StreamMediaData();
                    streamMediaData2.rawData = (byte[]) pairA.first;
                    Object obj = pairA.second;
                    j.g(obj, "pair.second");
                    list = listN;
                    streamMediaData2.ptsUs = ((Number) obj).longValue();
                    Object obj2 = pairA.second;
                    j.g(obj2, "pair.second");
                    streamMediaData2.dtsUs = ((Number) obj2).longValue();
                    streamMediaData2.format = DataFormat.AUDIO_MP2T;
                    streamMediaData2.mimeType = MediaMimeType.AUDIO_RAW;
                    streamMediaData2.samplesRate = this.audioSampleRate;
                    streamMediaData2.bitRate = this.audioBitRate;
                    streamMediaData2.channels = this.audioChannel;
                    this.hlsMP4Engine.a(streamMediaData2);
                }
                i12++;
                listN = list;
            }
        }
    }
}
