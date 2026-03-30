package tt;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.media.AudioRecord;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.musicphonerhythm.activitys.MusicPhoneRhythmFragment;
import com.tplink.iot.musicphonerhythm.bean.MusicRhythmGlobalConfigBean;
import com.tplink.iot.musicphonerhythm.bean.TUBPColorDbBean;
import com.tplink.iot.musicphonerhythm.bean.TUBPDataBean;
import com.tplink.iot.musicphonerhythm.jniInterface.MusicRhythmJni;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import vt.b;

/* JADX INFO: compiled from: RecordThread.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends Thread implements MusicPhoneRhythmFragment.h {
    private static vt.a B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AudioRecord f90188a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f90190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ut.a f90191d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f90193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f90194g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f90195i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f90196k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    InetSocketAddress f90199q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f90201s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f90202v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f90203w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final AssetManager f90204x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f90186y = AudioRecord.getMinBufferSize(16000, 16, 2);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f90187z = AudioRecord.getMinBufferSize(44000, 16, 2);
    private static final int A = AudioRecord.getMinBufferSize(16000, 16, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f90189b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f90192e = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f90197o = -30;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f90198p = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f90200r = 0;

    public a(String str, String str2, String str3, int i11, MusicPhoneRhythmFragment musicPhoneRhythmFragment, MusicRhythmGlobalConfigBean musicRhythmGlobalConfigBean, int i12, @NonNull AssetManager assetManager, int i13) {
        this.f90193f = 100;
        this.f90194g = false;
        this.f90195i = 0;
        this.f90196k = 0;
        this.f90199q = null;
        this.f90203w = 2;
        Context context = musicPhoneRhythmFragment.getContext();
        this.f90190c = context;
        if (ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0) {
            if (i12 == 1) {
                this.f90188a = new AudioRecord(1, 16000, 2, 2, f90186y);
                this.f90201s = 0;
            } else if (i12 == 2 || i12 == 3) {
                this.f90188a = new AudioRecord(1, 16000, 2, 2, A);
                this.f90201s = 1;
            } else {
                this.f90188a = new AudioRecord(1, 44000, 2, 2, f90187z);
            }
        }
        B = new vt.a(str, str2);
        this.f90202v = i12;
        this.f90199q = new InetSocketAddress(str3, i11);
        musicPhoneRhythmFragment.xe(this);
        boolean zIsSingleColorEnable = musicRhythmGlobalConfigBean.isSingleColorEnable();
        this.f90194g = zIsSingleColorEnable;
        if (zIsSingleColorEnable) {
            this.f90195i = musicRhythmGlobalConfigBean.getHue();
            this.f90196k = musicRhythmGlobalConfigBean.getSaturation();
        }
        this.f90193f = musicRhythmGlobalConfigBean.getBaseBrightness();
        this.f90204x = assetManager;
        this.f90203w = i13;
    }

    private int e(float f11) {
        return Double.valueOf((((double) f11) * 1.8d) + 190.0d).intValue();
    }

    private int f(int i11) {
        return i11 == 0 ? 0 : 50;
    }

    private int h(int i11) {
        if (i11 != 0) {
            this.f90200r++;
        }
        switch (this.f90200r % 8) {
            case 0:
                return Color.rgb(253, 255, 246);
            case 1:
                return Color.rgb(3, 255, BR.tvStartTime);
            case 2:
                return Color.rgb(9, 116, 242);
            case 3:
                return Color.rgb(105, 253, 255);
            case 4:
                return Color.rgb(120, 101, 237);
            case 5:
                return Color.rgb(200, BR.viewState, 246);
            case 6:
                return Color.rgb(255, 60, 109);
            case 7:
                return Color.rgb(255, BR.mapName, 86);
            default:
                return 0;
        }
    }

    public static short i(byte[] bArr, int i11) {
        return (short) ((bArr[i11] & 255) | ((bArr[i11 + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK));
    }

    @Override // com.tplink.iot.musicphonerhythm.activitys.MusicPhoneRhythmFragment.h
    public void a(int i11) {
        if (i11 == 0) {
            this.f90194g = false;
            return;
        }
        this.f90194g = true;
        float[] fArr = new float[3];
        Color.colorToHSV(i11, fArr);
        this.f90195i = (int) fArr[0];
        this.f90196k = (int) (fArr[1] * 100.0f);
        qb0.a.d("onSaveColorModeChange", "onSaveColorMode" + this.f90195i + "  " + this.f90196k);
    }

    @Override // com.tplink.iot.musicphonerhythm.activitys.MusicPhoneRhythmFragment.h
    public void b(int i11) {
        this.f90197o = b.f(i11).getValue()[1];
    }

    @Override // com.tplink.iot.musicphonerhythm.activitys.MusicPhoneRhythmFragment.h
    public void c(int i11) {
        qb0.a.d("onSaveLightPercentModeChange", "onSaveLightPercentMode=" + i11);
        this.f90193f = i11;
    }

    @Override // com.tplink.iot.musicphonerhythm.activitys.MusicPhoneRhythmFragment.h
    public void d(int i11) {
        this.f90203w = i11;
        if (this.f90189b) {
            MusicRhythmJni.setConfig(this.f90201s, this.f90203w);
        }
    }

    public int g(int i11, float f11) {
        if (f11 < -90.0f) {
            return Color.rgb(0, 0, 255);
        }
        switch (i11) {
            case 0:
                return Color.rgb(255, 0, 0);
            case 1:
                return Color.rgb(BR.monthSelectedListener, 0, 255);
            case 2:
                return Color.rgb(255, 255, 0);
            case 3:
                return Color.rgb(BR.settingVM, 70, BR.markPointName);
            case 4:
                return Color.rgb(BR.step, 242, 255);
            case 5:
                return Color.rgb(BR.relayEventSubject, 0, 52);
            case 6:
                return Color.rgb(BR.liveTagVisible, BR.markPointName, 253);
            case 7:
                return Color.rgb(255, BR.liveTagVisible, 0);
            case 8:
                return Color.rgb(BR.smartInfo, 117, 252);
            case 9:
                return Color.rgb(51, BR.talkVM, 51);
            case 10:
                return Color.rgb(BR.rearranging, 103, 124);
            case 11:
                return Color.rgb(BR.memoriesViewModel, BR.supportLanguage, 255);
            default:
                return 0;
        }
    }

    public void j() {
        this.f90189b = false;
    }

    public void k(byte[] bArr) {
        float[] fArr = new float[1024];
        short[] sArr = new short[1024];
        for (int i11 = 0; i11 < 1024; i11++) {
            sArr[i11] = i(bArr, i11 * 2);
        }
        for (int i12 = 0; i12 < 1024; i12++) {
            fArr[i12] = (float) (((double) sArr[i12]) / Math.pow(2.0d, 15.0d));
        }
        float[] audioResult = MusicRhythmJni.getAudioResult(fArr, this.f90201s);
        int i13 = (int) audioResult[0];
        float f11 = audioResult[1];
        int iG = g(i13, f11);
        int iE = e(f11);
        qb0.a.d("getData v1.0", "线程为 " + getId() + "频率： " + i13 + "Hz 能量： " + f11 + "dB颜色： " + iG);
        float[] fArr2 = new float[3];
        Color.colorToHSV(iG, fArr2);
        int i14 = (int) fArr2[0];
        int i15 = (int) (fArr2[1] * 100.0f);
        ArrayList<Integer> arrayList = new ArrayList<>();
        if (this.f90194g) {
            arrayList.add(Integer.valueOf(this.f90195i));
            arrayList.add(Integer.valueOf(this.f90196k));
        } else {
            arrayList.add(Integer.valueOf(i14));
            arrayList.add(Integer.valueOf(i15));
        }
        int i16 = 100;
        int i17 = (iE * this.f90193f) / 100;
        if (i17 < 1) {
            i16 = 1;
        } else if (i17 <= 100) {
            i16 = i17;
        }
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(this.f90192e);
        TUBPColorDbBean tUBPColorDbBean = new TUBPColorDbBean();
        tUBPColorDbBean.setColorState(arrayList);
        tUBPColorDbBean.setDeltaDb((int) (f11 - this.f90197o));
        String strB = B.b(JsonUtils.h(new TUBPDataBean("play_music_rhythm", tUBPColorDbBean)));
        this.f90191d.a(this.f90198p, strB);
        qb0.a.d("getData", "handleTDPSend=decrypt=" + B.a(strB));
        this.f90198p = this.f90198p + 1;
    }

    public void l(byte[] bArr) {
        float[] fArr = new float[1024];
        short[] sArr = new short[1024];
        for (int i11 = 0; i11 < 1024; i11++) {
            sArr[i11] = i(bArr, i11 * 2);
        }
        for (int i12 = 0; i12 < 1024; i12++) {
            fArr[i12] = (float) (((double) sArr[i12]) / Math.pow(2.0d, 15.0d));
        }
        float[] audioResult = MusicRhythmJni.getAudioResult(fArr, this.f90201s);
        int i13 = (int) audioResult[0];
        int i14 = (int) audioResult[1];
        int iH = h(i13);
        int iF = f(i14);
        float[] fArr2 = new float[3];
        Color.colorToHSV(iH, fArr2);
        int i15 = (int) fArr2[0];
        int i16 = (int) (fArr2[1] * 100.0f);
        ArrayList<Integer> arrayList = new ArrayList<>();
        if (this.f90194g) {
            arrayList.add(Integer.valueOf(this.f90195i));
            arrayList.add(Integer.valueOf(this.f90196k));
        } else {
            arrayList.add(Integer.valueOf(i15));
            arrayList.add(Integer.valueOf(i16));
        }
        int i17 = (iF * this.f90193f) / 100;
        if (i17 < 1) {
            i17 = 1;
        } else if (i17 > 100) {
            i17 = 100;
        }
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(this.f90192e);
        TUBPColorDbBean tUBPColorDbBean = new TUBPColorDbBean();
        tUBPColorDbBean.setColorState(arrayList);
        tUBPColorDbBean.setDeltaDb(100);
        String strB = B.b(JsonUtils.h(new TUBPDataBean("play_music_rhythm", tUBPColorDbBean)));
        if (i14 != 0) {
            qb0.a.d("getData v1.1", "线程为 " + getId() + "亮灭=： " + i14 + " 换色= ： " + i13 + "  颜色： " + iH);
            this.f90191d.a(this.f90198p, strB);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("handleTDPSend=decrypt=");
            sb2.append(B.a(strB));
            qb0.a.d("getData", sb2.toString());
        }
        this.f90198p++;
    }

    public void m(byte[] bArr) {
        float[] fArr = new float[1024];
        short[] sArr = new short[1024];
        for (int i11 = 0; i11 < 1024; i11++) {
            sArr[i11] = i(bArr, i11 * 2);
        }
        for (int i12 = 0; i12 < 1024; i12++) {
            fArr[i12] = (float) (((double) sArr[i12]) / Math.pow(2.0d, 15.0d));
        }
        int i13 = (int) MusicRhythmJni.getAudioResult(fArr, this.f90201s)[1];
        int iH = h(i13);
        int iF = f(i13);
        float[] fArr2 = new float[3];
        Color.colorToHSV(iH, fArr2);
        int i14 = (int) fArr2[0];
        int i15 = (int) (fArr2[1] * 100.0f);
        ArrayList<Integer> arrayList = new ArrayList<>();
        if (this.f90194g) {
            arrayList.add(Integer.valueOf(this.f90195i));
            arrayList.add(Integer.valueOf(this.f90196k));
        } else {
            arrayList.add(Integer.valueOf(i14));
            arrayList.add(Integer.valueOf(i15));
        }
        int i16 = (iF * this.f90193f) / 100;
        if (i16 < 1) {
            i16 = 1;
        } else if (i16 > 100) {
            i16 = 100;
        }
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(this.f90192e);
        TUBPColorDbBean tUBPColorDbBean = new TUBPColorDbBean();
        tUBPColorDbBean.setColorState(arrayList);
        tUBPColorDbBean.setDeltaDb(100);
        String strB = B.b(JsonUtils.h(new TUBPDataBean("play_music_rhythm", tUBPColorDbBean)));
        if (i13 != 0) {
            this.f90191d.a(this.f90198p, strB);
        }
        this.f90198p++;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        this.f90191d = new ut.a(this.f90199q);
        MusicRhythmJni.init(this.f90204x, this.f90201s);
        MusicRhythmJni.setConfig(this.f90201s, this.f90203w);
        qb0.a.d("spl", "初始化");
        boolean zQ = b.q(this.f90190c);
        qb0.a.d("spl", "初始化 Availability=" + zQ);
        if (zQ && this.f90188a.getState() == 1) {
            this.f90188a.startRecording();
            this.f90189b = true;
            this.f90191d.b();
        } else {
            this.f90189b = false;
            qb0.a.d("spl", "初始化 麦克风用不了！！！");
        }
        byte[] bArr = new byte[2048];
        int i11 = this.f90202v;
        if (i11 == 1) {
            while (this.f90189b) {
                if (this.f90188a.read(bArr, 0, 2048) == 2048) {
                    k(bArr);
                }
            }
        } else if (i11 == 2) {
            while (this.f90189b) {
                if (this.f90188a.read(bArr, 0, 2048) == 2048) {
                    l(bArr);
                }
            }
        } else if (i11 == 3) {
            while (this.f90189b) {
                if (this.f90188a.read(bArr, 0, 2048) == 2048) {
                    m(bArr);
                }
            }
        }
        this.f90188a.stop();
        MusicRhythmJni.deinit(this.f90201s);
    }

    @Override // java.lang.Thread
    public void start() {
        if (this.f90189b) {
            return;
        }
        super.start();
    }
}
