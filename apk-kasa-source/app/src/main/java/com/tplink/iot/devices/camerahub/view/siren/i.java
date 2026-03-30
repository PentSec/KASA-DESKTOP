package com.tplink.iot.devices.camerahub.view.siren;

import androidx.lifecycle.LiveData;
import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import io.netty.handler.ssl.ApplicationProtocolNames;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: CameraHubSirenSettingHost.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H&J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H&J4\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000fH&J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H&J\b\u0010\u0018\u001a\u00020\u0017H&R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lcom/tplink/iot/devices/camerahub/view/siren/i;", "", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Lpf0/j;", "Jb", "D3", "U5", "Bb", "volume", "U1", "sirenType", "a7", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lkotlin/Function0;", "onSuccess", "onFailure", "h9", "status", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SetSirenStatusResult;", "Id", "", "Of", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "Ec", "()Landroidx/lifecycle/LiveData;", "sirenConfigLiveData", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", ApplicationProtocolNames.HTTP_2, "sirenTypeListLiveData", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface i {
    void Bb();

    void D3();

    LiveData<SirenConfig> Ec();

    q<SetSirenStatusResult> Id(String status, String sirenType);

    void Jb(String str);

    boolean Of();

    void U1(String str);

    void U5();

    void a7(String str);

    LiveData<SirenTypeList> h2();

    void h9(int i11, yf0.a<pf0.j> aVar, yf0.a<pf0.j> aVar2);
}
