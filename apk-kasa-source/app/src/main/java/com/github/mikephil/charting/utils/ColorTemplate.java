package com.github.mikephil.charting.utils;

import android.content.res.Resources;
import android.graphics.Color;
import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.dns.DnsRecord;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ColorTemplate {
    public static final int COLOR_NONE = 1122867;
    public static final int COLOR_SKIP = 1122868;
    public static final int[] LIBERTY_COLORS = {Color.rgb(BR.textWatcher, 248, 246), Color.rgb(BR.needCleaning, BR.tvStartTime, BR.tvStartTime), Color.rgb(BR.mapNameVisible, 180, BR.smartInfo), Color.rgb(118, BR.richNotificationStatus, BR.rightBtnVisible), Color.rgb(42, 109, BR.longClickListener)};
    public static final int[] JOYFUL_COLORS = {Color.rgb(BR.videoResolution, 80, BR.mapValid), Color.rgb(DnsRecord.CLASS_NONE, BR.nightModeSetting, 7), Color.rgb(DnsRecord.CLASS_NONE, 247, 120), Color.rgb(106, BR.privacyPolicyChecked, BR.maintenanceImgId), Color.rgb(53, BR.ssid, BR.tip)};
    public static final int[] PASTEL_COLORS = {Color.rgb(64, 89, 128), Color.rgb(BR.nightModeSetting, BR.previewCoverVisibility, 124), Color.rgb(BR.videoResolution, BR.showDivider, BR.positionName), Color.rgb(BR.speedTagLiveData, BR.maintenanceImgId, BR.maintenanceImgId), Color.rgb(BR.sendClickListener, 48, 80)};
    public static final int[] COLORFUL_COLORS = {Color.rgb(BR.speedTagVisible, 37, 82), Color.rgb(255, 102, 0), Color.rgb(245, BR.summary, 0), Color.rgb(106, BR.onBoardingViewModel, 31), Color.rgb(BR.sendClickListener, 100, 53)};
    public static final int[] VORDIPLOM_COLORS = {Color.rgb(BR.speedTagValue, 255, BR.maybeLater), Color.rgb(255, 247, BR.maybeLater), Color.rgb(255, BR.timeChangedListener, BR.maybeLater), Color.rgb(BR.maybeLater, 234, 255), Color.rgb(255, BR.maybeLater, BR.openQuestion3)};
    public static final int[] MATERIAL_COLORS = {rgb("#2ecc71"), rgb("#f1c40f"), rgb("#e74c3c"), rgb("#3498db")};

    public static int colorWithAlpha(int i11, int i12) {
        return (i11 & 16777215) | ((i12 & 255) << 24);
    }

    public static List<Integer> createColors(Resources resources, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i11 : iArr) {
            arrayList.add(Integer.valueOf(resources.getColor(i11)));
        }
        return arrayList;
    }

    public static int getHoloBlue() {
        return Color.rgb(51, BR.setting, BR.volumeHintProgress);
    }

    public static int rgb(String str) {
        int i11 = (int) Long.parseLong(str.replace("#", ""), 16);
        return Color.rgb((i11 >> 16) & 255, (i11 >> 8) & 255, (i11 >> 0) & 255);
    }

    public static List<Integer> createColors(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i11 : iArr) {
            arrayList.add(Integer.valueOf(i11));
        }
        return arrayList;
    }
}
