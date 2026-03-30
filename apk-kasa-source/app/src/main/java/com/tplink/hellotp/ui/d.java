package com.tplink.hellotp.ui;

import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.ItemTouchHelper;
import io.netty.handler.codec.dns.DnsRecord;
import u7.p;

/* JADX INFO: compiled from: ColorTempConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[][] f22410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int[][] f22411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[][][] f22412c;

    /* JADX INFO: compiled from: ColorTempConfig.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int[][] f22413a = {new int[]{2700, 3500, 4900, 5700, 6500}, new int[]{2900, 3700, 4700, 5500, 6300}, new int[]{3100, 3900, 4500, 5300, 6100}, new int[]{3300, 4100, 4300, 5100, 5900}};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int[][] f22414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int[][][] f22415c;

        static {
            int i11 = p.bulb_candlelight;
            int i12 = p.bulb_color_temp_warm_white;
            int i13 = p.bulb_color_temp_cool_white;
            int i14 = p.bulb_color_temp_natural_daylight;
            int i15 = p.bulb_color_temp_bright_daylight;
            int[] iArr = {i11, i12, i13, i14, i15};
            int i16 = p.bulb_color_temp_neutral_white;
            f22414b = new int[][]{iArr, new int[]{i11, i16, i13, i14, i15}, new int[]{i12, i16, i13, i14, i15}, new int[]{i12, i13, i13, i14, i14}};
            f22415c = new int[][][]{new int[][]{new int[]{253, BR.untrustDeviceClickListener, 111}, new int[]{253, 233, BR.settingEnabled}, new int[]{255, 244, BR.viewChangeEventSubject}, new int[]{241, 252, DnsRecord.CLASS_NONE}, new int[]{BR.timeChangedListener, 245, 253}}, new int[][]{new int[]{253, BR.visible, BR.multiVM}, new int[]{DnsRecord.CLASS_NONE, 238, BR.stopTrackingListener}, new int[]{255, 249, 234}, new int[]{248, 253, 255}, new int[]{BR.vodViewModel, 249, 253}}, new int[][]{new int[]{253, 233, BR.sendClickListener}, new int[]{DnsRecord.CLASS_NONE, 244, BR.viewChangeEventSubject}, new int[]{255, 251, 243}, new int[]{ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, DnsRecord.CLASS_NONE, 255}, new int[]{235, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, DnsRecord.CLASS_NONE}}, new int[][]{new int[]{DnsRecord.CLASS_NONE, 243, BR.type}, new int[]{DnsRecord.CLASS_NONE, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 240}, new int[]{DnsRecord.CLASS_NONE, 253, 249}, new int[]{253, DnsRecord.CLASS_NONE, 255}, new int[]{247, 253, DnsRecord.CLASS_NONE}}};
        }
    }

    /* JADX INFO: compiled from: ColorTempConfig.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int[][] f22416a = a.f22413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int[][] f22417b = a.f22414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int[][][] f22418c = a.f22415c;
    }

    /* JADX INFO: compiled from: ColorTempConfig.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int[][] f22419a = {new int[]{2500, 3500, 4900, 5700, 9000}, new int[]{2800, 3700, 4700, 5500, 8000}, new int[]{3000, 3900, 4500, 5300, 7000}, new int[]{3300, 4100, 4300, 5100, 6100}};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int[][] f22420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int[][][] f22421c;

        static {
            int i11 = p.bulb_candlelight;
            int i12 = p.bulb_color_temp_warm_white;
            int i13 = p.bulb_color_temp_cool_white;
            int i14 = p.bulb_color_temp_natural_daylight;
            int i15 = p.bulb_color_temp_blue_sky;
            int i16 = p.bulb_color_temp_neutral_white;
            f22420b = new int[][]{new int[]{i11, i12, i13, i14, i15}, new int[]{i11, i16, i13, i14, i15}, new int[]{i11, i16, i13, i14, p.bulb_color_temp_overcast_sky}, new int[]{i12, i13, i13, i14, p.bulb_color_temp_bright_daylight}};
            f22421c = new int[][][]{new int[][]{new int[]{253, BR.untrustDeviceClickListener, 111}, new int[]{253, 233, BR.settingEnabled}, new int[]{255, 244, BR.viewChangeEventSubject}, new int[]{241, 252, DnsRecord.CLASS_NONE}, new int[]{BR.timeChangedListener, 245, 253}}, new int[][]{new int[]{253, BR.visible, BR.multiVM}, new int[]{DnsRecord.CLASS_NONE, 238, BR.stopTrackingListener}, new int[]{255, 249, 234}, new int[]{248, 253, 255}, new int[]{BR.vodViewModel, 249, 253}}, new int[][]{new int[]{253, 233, BR.sendClickListener}, new int[]{DnsRecord.CLASS_NONE, 244, BR.viewChangeEventSubject}, new int[]{255, 251, 243}, new int[]{ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, DnsRecord.CLASS_NONE, 255}, new int[]{235, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, DnsRecord.CLASS_NONE}}, new int[][]{new int[]{DnsRecord.CLASS_NONE, 243, BR.type}, new int[]{DnsRecord.CLASS_NONE, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 240}, new int[]{DnsRecord.CLASS_NONE, 253, 249}, new int[]{253, DnsRecord.CLASS_NONE, 255}, new int[]{247, 253, DnsRecord.CLASS_NONE}}};
        }
    }

    private d(int[][] iArr, int[][] iArr2, int[][][] iArr3) {
        this.f22410a = iArr;
        this.f22411b = iArr2;
        this.f22412c = iArr3;
    }

    public static d a(boolean z11) {
        return z11 ? new d(c.f22419a, c.f22420b, c.f22421c) : new d(a.f22413a, a.f22414b, a.f22415c);
    }
}
