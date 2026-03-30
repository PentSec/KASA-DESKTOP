package com.tplink.iot.dailysummary.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.dailysummary.network.DailySummaryRepository;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClip;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClipVideo;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import com.tplinkra.iot.messagebroker.AbstractMessageBroker;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SummaryClipListViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010S\u001a\u00020R\u0012\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0004J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0004J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0016\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018J\u0006\u0010\u001c\u001a\u00020\nJ\u000e\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0004J\u000e\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010 \u001a\u00020\nJ\u0006\u0010!\u001a\u00020\nJ\u000e\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"J\u0012\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0\u0006J\u000e\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0018J\u0006\u0010*\u001a\u00020\u0018R\u0016\u0010-\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00101\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010,R\u0018\u00104\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010A\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0005\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010:R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010:R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010:R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010:R\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010:R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010:R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010:R\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010:¨\u0006X"}, d2 = {"Lcom/tplink/iot/dailysummary/viewmodel/SummaryClipListViewModel;", "Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryViewModel;", "Landroid/graphics/Bitmap;", "bitmap", "", "Z", "Landroidx/lifecycle/MutableLiveData;", "", "k0", "status", "Lpf0/j;", "y0", "i0", "playable", "x0", "j0", "f0", "loading", "u0", "g0", "error", "v0", "c0", "e0", "", "summaryDate", "summaryUuid", "m0", "n0", "sound", "a0", "Y", "b0", "X", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClipVideo;", "clipVideo", "t0", "", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClip;", "l0", "uuid", "s0", "d0", "g", "Ljava/lang/String;", "mCurrentSummaryDate", "i", "mCurrentSummaryUuid", "k", "mCurrentClipUuid", "o", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClipVideo;", "mCurrentClipVideo", "La00/a;", "p", "La00/a;", "mDownloadTask", "q", "Landroidx/lifecycle/MutableLiveData;", "mSummaryClipList", "r", "h0", "()Z", "w0", "(Z)V", "playerPlayWhenReady", "s", "mStatus", "v", "mPlayerPlayable", "w", "mPlayerPause", "x", "mPlayerSound", "y", "mPlayerLoading", "z", "mPlayerPlayError", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mCaptureSuccess", "B", "mDownloadProgress", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryClipListViewModel extends BaseSummaryViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mCaptureSuccess;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final MutableLiveData<Integer> mDownloadProgress;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mCurrentSummaryDate;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mCurrentSummaryUuid;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mCurrentClipUuid;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SummaryClipVideo mCurrentClipVideo;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private a00.a mDownloadTask;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<SummaryClip>> mSummaryClipList;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean playerPlayWhenReady;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mStatus;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerPlayable;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerPause;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerSound;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerLoading;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mPlayerPlayError;

    /* JADX INFO: compiled from: SummaryClipListViewModel.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/dailysummary/viewmodel/SummaryClipListViewModel$a", "Lze0/s;", "", "Lze0/r;", "emitter", "Lpf0/j;", AbstractMessageBroker.subscribe, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements ze0.s<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bitmap f25241b;

        a(Bitmap bitmap) {
            this.f25241b = bitmap;
        }

        @Override // ze0.s
        public void subscribe(ze0.r<Boolean> emitter) {
            kotlin.jvm.internal.j.h(emitter, "emitter");
            emitter.onNext(Boolean.valueOf(SummaryClipListViewModel.this.Z(this.f25241b)));
            emitter.onComplete();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryClipListViewModel(Application application, ALCameraDevice cameraDevice) {
        super(application, cameraDevice);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        this.mCurrentSummaryDate = "";
        this.mCurrentSummaryUuid = "";
        this.mCurrentClipUuid = "";
        this.mSummaryClipList = new MutableLiveData<>();
        this.playerPlayWhenReady = true;
        this.mStatus = new MutableLiveData<>();
        this.mPlayerPlayable = new MutableLiveData<>();
        this.mPlayerPause = new MutableLiveData<>();
        this.mPlayerSound = new MutableLiveData<>();
        this.mPlayerLoading = new MutableLiveData<>();
        this.mPlayerPlayError = new MutableLiveData<>();
        this.mCaptureSuccess = new MutableLiveData<>();
        this.mDownloadProgress = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Z(Bitmap bitmap) throws IOException {
        if (bitmap.isRecycled()) {
            return false;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str = File.separator;
        sb2.append(str);
        sb2.append("cloudvideo");
        sb2.append(str);
        sb2.append(strValueOf);
        sb2.append(".jpg");
        String string = sb2.toString();
        a80.d.D(getCameraDevice(), strValueOf, string, -1);
        FileOutputStream fileOutputStream = new FileOutputStream(new File(string));
        try {
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                fileOutputStream.close();
                return true;
            } catch (Exception unused) {
                qb0.a.d(PlaySelectAudioParams.TYPE_TEST, "catch (ignored: Exception)! in " + SummaryClipListViewModel.class.getSimpleName());
                fileOutputStream.close();
                return false;
            }
        } catch (Throwable th2) {
            fileOutputStream.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(SummaryClipListViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mPlayerLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void X() {
        a00.a aVar = this.mDownloadTask;
        if (aVar != null) {
            aVar.z();
        }
    }

    public final void Y(Bitmap bitmap) {
        kotlin.jvm.internal.j.h(bitmap, "bitmap");
        ze0.q.o(new a(bitmap)).R0(jf0.a.c()).o0(bf0.a.a()).subscribe(new b());
    }

    public final void a0(boolean z11) {
        this.mPlayerSound.setValue(Boolean.valueOf(z11));
    }

    public final void b0() {
        SummaryClipVideo summaryClipVideo = this.mCurrentClipVideo;
        if (summaryClipVideo != null) {
            String strA = ac0.a.a(summaryClipVideo.getM3u8());
            String uri = summaryClipVideo.getUri();
            DecryptionInfo decryptionInfo = summaryClipVideo.getDecryptionInfo();
            String key = decryptionInfo != null ? decryptionInfo.getKey() : null;
            StringBuilder sb2 = new StringBuilder();
            Long startTimestamp = summaryClipVideo.getStartTimestamp();
            if (startTimestamp == null) {
                startTimestamp = summaryClipVideo.getUriExpiresAt();
            }
            sb2.append(startTimestamp.longValue());
            sb2.append(".mp4");
            String string = sb2.toString();
            a00.a aVar = new a00.a("1000");
            aVar.A(string, strA, uri, key, new c(aVar));
            this.mDownloadTask = aVar;
        }
    }

    public final MutableLiveData<Boolean> c0() {
        return this.mCaptureSuccess;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final String getMCurrentClipUuid() {
        return this.mCurrentClipUuid;
    }

    public final MutableLiveData<Integer> e0() {
        return this.mDownloadProgress;
    }

    public final MutableLiveData<Boolean> f0() {
        return this.mPlayerLoading;
    }

    public final MutableLiveData<Boolean> g0() {
        return this.mPlayerPlayError;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final boolean getPlayerPlayWhenReady() {
        return this.playerPlayWhenReady;
    }

    public final MutableLiveData<Boolean> i0() {
        return this.mPlayerPlayable;
    }

    public final MutableLiveData<Boolean> j0() {
        return this.mPlayerSound;
    }

    public final MutableLiveData<Integer> k0() {
        return this.mStatus;
    }

    public final MutableLiveData<List<SummaryClip>> l0() {
        return this.mSummaryClipList;
    }

    public final void m0(String summaryDate, String summaryUuid) {
        kotlin.jvm.internal.j.h(summaryDate, "summaryDate");
        kotlin.jvm.internal.j.h(summaryUuid, "summaryUuid");
        this.mCurrentSummaryDate = summaryDate;
        this.mCurrentSummaryUuid = summaryUuid;
        this.mPlayerSound.setValue(Boolean.TRUE);
    }

    public final void n0() {
        final DailySummaryRepository mDailySummaryRepository = getMDailySummaryRepository();
        String deviceId = getCameraDevice().getDeviceId();
        kotlin.jvm.internal.j.g(deviceId, "cameraDevice.deviceId");
        ze0.q<Boolean> qVarN0 = mDailySummaryRepository.N0(deviceId, this.mCurrentSummaryDate, this.mCurrentSummaryUuid);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryClipListViewModel$refreshSummaryClipList$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.mPlayerLoading.postValue(Boolean.TRUE);
                this.this$0.mPlayerPlayError.postValue(Boolean.FALSE);
            }
        };
        ze0.q<Boolean> qVarA = qVarN0.H(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.p0
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryClipListViewModel.o0(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.q0
            @Override // df0.a
            public final void run() {
                SummaryClipListViewModel.p0(this.f25328a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryClipListViewModel$refreshSummaryClipList$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    DailySummaryRepository dailySummaryRepository = mDailySummaryRepository;
                    String deviceId2 = this.getCameraDevice().getDeviceId();
                    kotlin.jvm.internal.j.g(deviceId2, "cameraDevice.deviceId");
                    List<SummaryClip> listQ0 = dailySummaryRepository.Q0(deviceId2, this.mCurrentSummaryDate);
                    if (listQ0 != null) {
                        this.mSummaryClipList.postValue(listQ0);
                    }
                }
            }
        };
        ze0.q<Boolean> qVarG = qVarA.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.r0
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryClipListViewModel.q0(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryClipListViewModel$refreshSummaryClipList$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("getSummaryClipInfo failed: " + th2);
                this.this$0.mPlayerPlayError.postValue(Boolean.TRUE);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.s0
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryClipListViewModel.r0(lVar3, obj);
            }
        }).L0();
    }

    public final void s0(String uuid) {
        kotlin.jvm.internal.j.h(uuid, "uuid");
        this.mCurrentClipUuid = uuid;
    }

    public final void t0(SummaryClipVideo clipVideo) {
        kotlin.jvm.internal.j.h(clipVideo, "clipVideo");
        this.mCurrentClipVideo = clipVideo;
    }

    public final void u0(boolean z11) {
        this.mPlayerLoading.setValue(Boolean.valueOf(z11));
        if (z11) {
            this.mPlayerPlayError.setValue(Boolean.FALSE);
        }
    }

    public final void v0(boolean z11) {
        this.mPlayerPlayError.setValue(Boolean.valueOf(z11));
        if (z11) {
            x0(false);
            this.mPlayerLoading.setValue(Boolean.FALSE);
        }
    }

    public final void w0(boolean z11) {
        this.playerPlayWhenReady = z11;
    }

    public final void x0(boolean z11) {
        this.mPlayerPlayable.setValue(Boolean.valueOf(z11));
    }

    public final void y0(int i11) {
        this.mStatus.postValue(Integer.valueOf(i11));
        if (i11 == 5) {
            this.mPlayerPause.postValue(Boolean.FALSE);
        } else {
            if (i11 != 6) {
                return;
            }
            this.mPlayerPause.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: SummaryClipListViewModel.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"com/tplink/iot/dailysummary/viewmodel/SummaryClipListViewModel$b", "Lze0/v;", "", "Lio/reactivex/disposables/b;", "d", "Lpf0/j;", "onSubscribe", "t", "a", "", "e", "onError", "onComplete", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ze0.v<Boolean> {
        b() {
        }

        public void a(boolean z11) {
            SummaryClipListViewModel.this.mCaptureSuccess.setValue(Boolean.valueOf(z11));
        }

        @Override // ze0.v
        public void onError(Throwable e11) {
            kotlin.jvm.internal.j.h(e11, "e");
            qb0.a.d(PlaySelectAudioParams.TYPE_TEST, "capturePic failed: " + e11.getMessage());
            SummaryClipListViewModel.this.mCaptureSuccess.setValue(Boolean.FALSE);
        }

        @Override // ze0.v
        public /* bridge */ /* synthetic */ void onNext(Boolean bool) {
            a(bool.booleanValue());
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b d11) {
            kotlin.jvm.internal.j.h(d11, "d");
        }

        @Override // ze0.v
        public void onComplete() {
        }
    }

    /* JADX INFO: compiled from: SummaryClipListViewModel.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u001a\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¨\u0006\u0013"}, d2 = {"com/tplink/iot/dailysummary/viewmodel/SummaryClipListViewModel$c", "Lc00/b;", "", "reason", "totalDuration", "Lpf0/j;", "d", "", "totalLength", "curLength", "curTs", "a", "", "snapFileName", "c", "onStart", "", "errorMsg", "onError", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements c00.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a00.a f25244b;

        c(a00.a aVar) {
            this.f25244b = aVar;
        }

        @Override // c00.b
        public void a(long j11, long j12, int i11) {
            a00.a aVar = SummaryClipListViewModel.this.mDownloadTask;
            boolean z11 = false;
            if (aVar != null && aVar.H()) {
                z11 = true;
            }
            if (!z11 || j11 <= 0) {
                return;
            }
            SummaryClipListViewModel.this.mDownloadProgress.setValue(Integer.valueOf(Math.min((int) ((((long) 100) * j12) / j11), 99)));
        }

        @Override // c00.b
        public void d(int i11, int i12) {
            a80.d.D(SummaryClipListViewModel.this.getCameraDevice(), String.valueOf(System.currentTimeMillis()), this.f25244b.D(), i12);
            SummaryClipListViewModel.this.mStatus.setValue(i11 == 201 ? 4 : 2);
        }

        @Override // c00.a
        public void onError(Throwable errorMsg) {
            kotlin.jvm.internal.j.h(errorMsg, "errorMsg");
            SummaryClipListViewModel.this.mStatus.setValue(3);
        }

        @Override // c00.a
        public void onStart() {
            SummaryClipListViewModel.this.mStatus.setValue(1);
        }

        @Override // c00.b
        public void c(String str, int i11) {
        }
    }
}
