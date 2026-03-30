package com.tplink.iot.devices.iothub.view.alarm;

import androidx.lifecycle.LiveData;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: HubAlarmSettingHost.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH&R \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000f0\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devices/iothub/view/alarm/f;", "", "", "ringtoneType", "volume", "Lze0/a;", "A4", "q9", "Lpf0/j;", "U1", "We", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Pb", "Landroidx/lifecycle/LiveData;", "", "w8", "()Landroidx/lifecycle/LiveData;", "supportAlarmTypeListLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "xf", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "cachedAlarmConfigure", "Zg", "alarmConfigureLiveData", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface f {
    ze0.a A4(String ringtoneType, String volume);

    void Pb(int i11);

    void U1(String str);

    void We(String str);

    LiveData<AlarmConfigure> Zg();

    ze0.a q9();

    LiveData<List<String>> w8();

    AlarmConfigure xf();
}
