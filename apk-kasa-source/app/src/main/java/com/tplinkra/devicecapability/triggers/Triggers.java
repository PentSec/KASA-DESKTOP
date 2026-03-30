package com.tplinkra.devicecapability.triggers;

import com.tplinkra.iot.events.EventConstants;

/* JADX INFO: loaded from: classes7.dex */
public class Triggers {
    public static Trigger A;
    public static Trigger B;
    public static Trigger C;
    public static Trigger D;
    public static Trigger E;
    public static Trigger F;
    public static Trigger G;
    public static Trigger H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Trigger f72577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Trigger f72578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Trigger f72579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Trigger f72580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Trigger f72581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Trigger f72582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Trigger f72583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Trigger f72584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Trigger f72585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Trigger f72586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Trigger f72587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Trigger f72588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Trigger f72589m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Trigger f72590n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Trigger f72591o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Trigger f72592p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Trigger f72593q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Trigger f72594r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Trigger f72595s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Trigger f72596t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Trigger f72597u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static Trigger f72598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Trigger f72599w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Trigger f72600x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Trigger f72601y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static Trigger f72602z;

    static {
        a();
    }

    private static void a() {
        f72577a = Trigger.a().d("trigger.devices.On").e(EventConstants.Device.NAME_ON).c("").b();
        f72578b = Trigger.a().d("trigger.devices.Off").e(EventConstants.Device.NAME_OFF).c("").b();
        f72579c = Trigger.a().d("trigger.devices.DoubleTap").e(EventConstants.Device.NAME_DOUBLE_TAP).c("").b();
        f72580d = Trigger.a().d("trigger.devices.TripleTap").e(EventConstants.Device.NAME_TRIPLE_TAP).c("").b();
        f72581e = Trigger.a().d("trigger.devices.Color").e(EventConstants.Device.NAME_COLOR).c("").b();
        f72582f = Trigger.a().d("trigger.devices.ColorTemperature").e(EventConstants.Device.NAME_COLOR_TEMPERATURE).c("").b();
        f72583g = Trigger.a().d("trigger.devices.Brightness").e(EventConstants.Device.NAME_BRIGHTNESS).c("").b();
        f72584h = Trigger.a().d("trigger.devices.Trigger").e(EventConstants.Device.NAME_TRIGGER).c("").b();
        f72585i = Trigger.a().d("trigger.devices.TriggerStop").e(EventConstants.Device.NAME_TRIGGER_STOP).c("").b();
        f72586j = Trigger.a().d("trigger.devices.Battery").e(EventConstants.Device.NAME_BATTERY).c("").b();
        f72587k = Trigger.a().d("trigger.devices.Tampered").e(EventConstants.Device.NAME_TAMPERED).c("").b();
        f72588l = Trigger.a().d("trigger.devices.Open").e(EventConstants.Device.NAME_OPEN).c("").b();
        f72589m = Trigger.a().d("trigger.devices.Close").e(EventConstants.Device.NAME_CLOSE).c("").b();
        f72590n = Trigger.a().d("trigger.devices.Lock").e(EventConstants.Device.NAME_LOCK).c("").b();
        f72591o = Trigger.a().d("trigger.devices.Unlock").e(EventConstants.Device.NAME_UNLOCK).c("").b();
        f72592p = Trigger.a().d("trigger.devices.Locking").e(EventConstants.Device.NAME_LOCKING).c("").b();
        f72593q = Trigger.a().d("trigger.devices.Unlocking").e(EventConstants.Device.NAME_UNLOCKING).c("").b();
        f72594r = Trigger.a().d("trigger.devices.Unknown").e(EventConstants.Device.NAME_UNKNOWN).c("").b();
        f72595s = Trigger.a().d("trigger.devices.TransactionTimeout").e(EventConstants.Device.NAME_TRANSACTION_TIMEOUT).c("").b();
        f72596t = Trigger.a().d("trigger.devices.ClientConnect").e(EventConstants.Device.NAME_CLIENT_CONNECT).c("").b();
        f72597u = Trigger.a().d("trigger.devices.ClientDisconnect").e(EventConstants.Device.NAME_CLIENT_DISCONNECT).c("").b();
        f72598v = Trigger.a().d("trigger.devices.RuleTriggered").e("RULE_TRIGGERED").c("").b();
        f72599w = Trigger.a().d("trigger.devices.ZDeviceNotCertified").e(EventConstants.Device.NAME_Z_DEVICE_NOT_CERTIFIED).c("").b();
        f72600x = Trigger.a().d("trigger.devices.ZDeviceUnknown").e(EventConstants.Device.NAME_Z_DEVICE_UNKNOWN).c("").b();
        f72601y = Trigger.a().d("trigger.devices.MotionTriggered").e(EventConstants.Device.NAME_MOTION_TRIGGERED).c("").b();
        f72602z = Trigger.a().d("trigger.devices.MotionTriggeredStop").e(EventConstants.Device.NAME_MOTION_TRIGGERED_STOP).c("").b();
        A = Trigger.a().d("trigger.devices.SoundTriggered").e(EventConstants.Device.NAME_SOUND_TRIGGERED).c("").b();
        B = Trigger.a().d("trigger.devices.FactoryReset").e(EventConstants.Device.NAME_FACTORY_RESET).c("").b();
        C = Trigger.a().d("trigger.devices.Vibration").e(EventConstants.Device.NAME_VIBRATION).c("").b();
        D = Trigger.a().d("trigger.devices.DoubleClick").e(EventConstants.Device.NAME_DOUBLE_CLICK).c("").b();
        E = Trigger.a().d("trigger.devices.LongPress").e(EventConstants.Device.NAME_LONG_PRESS).c("").b();
        F = Trigger.a().d("trigger.devices.BlinkStart").e(EventConstants.Device.NAME_BLINK_START).c("").b();
        G = Trigger.a().d("trigger.devices.BlinkEnd").e(EventConstants.Device.NAME_BLINK_END).c("").b();
        H = Trigger.a().d("trigger.devices.ManualRecording").e(EventConstants.Device.NAME_MANUAL_RECORDING).c("").b();
    }
}
