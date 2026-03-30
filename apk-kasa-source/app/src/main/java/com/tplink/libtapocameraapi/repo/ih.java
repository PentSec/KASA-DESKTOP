package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameranetwork.model.Timezone;
import com.tplinkra.db.android.model.Location;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimezoneSettingRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH&¨\u0006\r"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/ih;", "", "", "m", Location.TIMEZONE, "zoneId", "Lpf0/j;", "i", "Lze0/q;", "", "e", "Lcom/tplink/libtapocameranetwork/model/Timezone;", AbstractSmartDevice.getTimeZone, "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface ih {
    ze0.q<Boolean> e(String timezone, String zoneId);

    ze0.q<Timezone> getTimeZone();

    void i(String str, String str2);

    String m();
}
