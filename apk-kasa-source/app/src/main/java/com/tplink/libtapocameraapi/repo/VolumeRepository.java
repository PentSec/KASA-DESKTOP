package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AudioAlgoInfo;
import com.tplink.libtapocameranetwork.model.AudioInfo;
import com.tplink.libtapocameranetwork.model.MicroPhoneInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.SpeakerInfo;
import com.tplink.libtapocameranetwork.net.CameraException;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class VolumeRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<AudioInfo> f66188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<p20.a<CameraException>> f66189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AudioInfo f66190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioAlgoInfo f66191e;

    public VolumeRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66188b = new MutableLiveData<>();
        this.f66189c = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(Throwable th2) {
        if (th2 instanceof CameraException) {
            this.f66189c.postValue(new p20.a<>((CameraException) th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(AudioInfo audioInfo) {
        this.f66190d = audioInfo;
        this.f66188b.postValue(audioInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(AudioAlgoInfo audioAlgoInfo) throws Exception {
        this.f66191e = audioAlgoInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean S(AudioAlgoInfo audioAlgoInfo) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean T(AudioInfo audioInfo) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(MicroPhoneInfo microPhoneInfo, Response response) throws Exception {
        if (response.isSuccess()) {
            this.f66190d.setMicroPhoneInfo(microPhoneInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(SpeakerInfo speakerInfo, Response response) throws Exception {
        if (response.isSuccess()) {
            this.f66190d.setSpeakerInfo(speakerInfo);
        }
    }

    public AudioAlgoInfo G() {
        return this.f66191e;
    }

    public AudioInfo H() {
        return this.f66190d;
    }

    public LiveData<AudioInfo> I() {
        return this.f66188b;
    }

    public int J() {
        AudioInfo audioInfo = this.f66190d;
        if (audioInfo == null) {
            return 0;
        }
        MicroPhoneInfo microPhoneInfo = audioInfo.getMicroPhoneInfo();
        Objects.requireNonNull(microPhoneInfo);
        return Integer.parseInt(microPhoneInfo.getVolume());
    }

    public int K() {
        AudioInfo audioInfo = this.f66190d;
        if (audioInfo == null) {
            return 0;
        }
        SpeakerInfo speakerInfo = audioInfo.getSpeakerInfo();
        Objects.requireNonNull(speakerInfo);
        return Integer.parseInt(speakerInfo.getVolume());
    }

    public int L() {
        if (this.f66190d.getMicroPhoneInfo() != null) {
            try {
                return Integer.parseInt(this.f66190d.getMicroPhoneInfo().getVolume());
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    public int M() {
        if (this.f66190d.getSpeakerInfo() != null) {
            try {
                return Integer.parseInt(this.f66190d.getSpeakerInfo().getVolume());
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    public boolean P(int i11) {
        MicroPhoneInfo microPhoneInfo = this.f66190d.getMicroPhoneInfo();
        return (microPhoneInfo == null || i11 == Integer.parseInt(microPhoneInfo.getVolume())) ? false : true;
    }

    public boolean Q(int i11) {
        return (this.f66190d.getSpeakerInfo() == null || i11 == Integer.parseInt(this.f66190d.getSpeakerInfo().getVolume())) ? false : true;
    }

    public ze0.q<Boolean> W() {
        return t().B2().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ph
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66572a.R((AudioAlgoInfo) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.qh
            @Override // df0.l
            public final Object apply(Object obj) {
                return VolumeRepository.S((AudioAlgoInfo) obj);
            }
        }).E(new rh(this));
    }

    public ze0.q<Boolean> X() {
        return t().C2().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.sh
            @Override // df0.g
            public final void accept(Object obj) {
                this.f66629a.O((AudioInfo) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.th
            @Override // df0.l
            public final Object apply(Object obj) {
                return VolumeRepository.T((AudioInfo) obj);
            }
        }).E(new rh(this));
    }

    public ze0.q<Boolean> Y(int i11) {
        MicroPhoneInfo microPhoneInfo = this.f66190d.getMicroPhoneInfo();
        if (microPhoneInfo == null) {
            return ze0.q.h0(Boolean.FALSE);
        }
        final MicroPhoneInfo microPhoneInfoCopy = microPhoneInfo.copy(Integer.toString(i11), microPhoneInfo.getChannels(), microPhoneInfo.getBitrate(), microPhoneInfo.getEncodeType(), microPhoneInfo.getSamplingRate());
        return t().t8(microPhoneInfoCopy).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.nh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66541a.U(microPhoneInfoCopy, (Response) obj);
            }
        }).i0(new oh());
    }

    public ze0.q<Boolean> Z(int i11) {
        final SpeakerInfo speakerInfo = new SpeakerInfo(Integer.toString(i11));
        return t().T8(speakerInfo).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.uh
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66667a.V(speakerInfo, (Response) obj);
            }
        }).i0(new oh());
    }
}
