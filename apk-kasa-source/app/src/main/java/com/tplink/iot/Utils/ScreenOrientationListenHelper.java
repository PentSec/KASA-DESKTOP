package com.tplink.iot.Utils;

import android.content.Context;
import android.provider.Settings;
import android.view.OrientationEventListener;

/* JADX INFO: loaded from: classes3.dex */
public class ScreenOrientationListenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OrientationEventListener f23050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f23051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Orientation f23052c = Orientation.PORTRAIT;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f23053d;

    public enum Orientation {
        PORTRAIT,
        LANDSCAPE,
        REVERSE_LANDSCAPE
    }

    class a extends OrientationEventListener {
        a(Context context, int i11) {
            super(context, i11);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i11) {
            if (ScreenOrientationListenHelper.this.f23051b == null) {
                return;
            }
            if (i11 < 100 && i11 > 80) {
                b bVar = ScreenOrientationListenHelper.this.f23051b;
                Orientation orientation = ScreenOrientationListenHelper.this.f23052c;
                Orientation orientation2 = Orientation.REVERSE_LANDSCAPE;
                bVar.a(orientation != orientation2, orientation2);
                ScreenOrientationListenHelper.this.f23052c = orientation2;
                return;
            }
            if (i11 < 280 && i11 > 260) {
                b bVar2 = ScreenOrientationListenHelper.this.f23051b;
                Orientation orientation3 = ScreenOrientationListenHelper.this.f23052c;
                Orientation orientation4 = Orientation.LANDSCAPE;
                bVar2.a(orientation3 != orientation4, orientation4);
                ScreenOrientationListenHelper.this.f23052c = orientation4;
                return;
            }
            if ((i11 <= 0 || i11 >= 10) && i11 <= 350) {
                return;
            }
            b bVar3 = ScreenOrientationListenHelper.this.f23051b;
            Orientation orientation5 = ScreenOrientationListenHelper.this.f23052c;
            Orientation orientation6 = Orientation.PORTRAIT;
            bVar3.a(orientation5 != orientation6, orientation6);
            ScreenOrientationListenHelper.this.f23052c = orientation6;
        }
    }

    public interface b {
        void a(boolean z11, Orientation orientation);
    }

    public ScreenOrientationListenHelper(Context context) {
        this.f23053d = context.getApplicationContext();
    }

    public static boolean e(Context context) {
        int i11;
        try {
            i11 = Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation");
        } catch (Settings.SettingNotFoundException e11) {
            e11.printStackTrace();
            i11 = 0;
        }
        return i11 == 1;
    }

    public void d() {
        h();
        this.f23050a = null;
    }

    public void f(b bVar) {
        this.f23051b = bVar;
    }

    public void g() {
        if (this.f23050a == null) {
            this.f23050a = new a(this.f23053d, 3);
        }
        this.f23050a.enable();
    }

    public void h() {
        OrientationEventListener orientationEventListener = this.f23050a;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }
}
