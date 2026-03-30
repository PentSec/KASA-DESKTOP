package i3;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import h3.a;
import h3.h;
import h3.i;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Cea608Decoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f77682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f77683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f77684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f77685k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private List<h3.a> f77688n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private List<h3.a> f77689o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f77690p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f77691q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f77692r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f77693s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte f77694t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte f77695u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f77697w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f77698x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int[] f77679y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f77680z = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] A = {-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, InputDeviceCompat.SOURCE_ANY, -65281};
    private static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, BR.visibleOfFloodLight, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, BR.wirelessInfo, 247, BR.tip, 241, 9632};
    private static final int[] C = {BR.richNotificationStatus, BR.robotSetupViewModel, BR.sortable, BR.speedTagLiveData, 8482, BR.positionName, BR.presenter, 9834, BR.visible, 32, 232, BR.visibleSmartHqLq, 234, 238, 244, 251};
    private static final int[] D = {BR.speedTagVisible, BR.supportLanguage, BR.tvEndTime, BR.viewChangeEventSubject, BR.viewListener, 252, 8216, BR.position, 42, 39, 8212, BR.recommendVisible, 8480, 8226, 8220, 8221, BR.speedTagValue, BR.ssid, BR.summary, 200, BR.supportMap, BR.tabIndex, 235, BR.text, BR.textWatcher, 239, BR.tvStartTime, BR.videoResolution, 249, BR.viewHolder, BR.relayEventSubject, BR.smartInfo};
    private static final int[] E = {BR.step, BR.f785vm, BR.talkViewModel, BR.talkVM, 236, BR.turnOnMFAClickListener, 242, BR.type, 245, 123, BR.listener, 92, 94, 95, 124, BR.liveTagLiveData, BR.stopTrackingListener, BR.vodViewModel, BR.untrustDeviceClickListener, 246, BR.viewmodel, BR.previewCoverVisibility, BR.previewCoverEvent, 9474, BR.streamBitrateEventSubject, BR.volumeHintProgress, BR.videoPlayViewModel, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f77681g = new d0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList<C0518a> f77686l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C0518a f77687m = new C0518a(0, 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f77696v = 0;

    /* JADX INFO: renamed from: i3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea608Decoder.java */
    private static final class C0518a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<C0519a> f77699a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<SpannableString> f77700b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f77701c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f77702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f77703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f77704f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f77705g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f77706h;

        /* JADX INFO: renamed from: i3.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Cea608Decoder.java */
        private static class C0519a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f77707a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f77708b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f77709c;

            public C0519a(int style, boolean underline, int start) {
                this.f77707a = style;
                this.f77708b = underline;
                this.f77709c = start;
            }
        }

        public C0518a(int captionMode, int captionRowCount) {
            j(captionMode);
            this.f77706h = captionRowCount;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f77701c);
            int length = spannableStringBuilder.length();
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = 0;
            int i16 = 0;
            boolean z11 = false;
            while (i15 < this.f77699a.size()) {
                C0519a c0519a = this.f77699a.get(i15);
                boolean z12 = c0519a.f77708b;
                int i17 = c0519a.f77707a;
                if (i17 != 8) {
                    boolean z13 = i17 == 7;
                    if (i17 != 7) {
                        i14 = a.A[i17];
                    }
                    z11 = z13;
                }
                int i18 = c0519a.f77709c;
                i15++;
                if (i18 != (i15 < this.f77699a.size() ? this.f77699a.get(i15).f77709c : length)) {
                    if (i11 != -1 && !z12) {
                        q(spannableStringBuilder, i11, i18);
                        i11 = -1;
                    } else if (i11 == -1 && z12) {
                        i11 = i18;
                    }
                    if (i12 != -1 && !z11) {
                        o(spannableStringBuilder, i12, i18);
                        i12 = -1;
                    } else if (i12 == -1 && z11) {
                        i12 = i18;
                    }
                    if (i14 != i13) {
                        n(spannableStringBuilder, i16, i18, i13);
                        i13 = i14;
                        i16 = i18;
                    }
                }
            }
            if (i11 != -1 && i11 != length) {
                q(spannableStringBuilder, i11, length);
            }
            if (i12 != -1 && i12 != length) {
                o(spannableStringBuilder, i12, length);
            }
            if (i16 != length) {
                n(spannableStringBuilder, i16, length, i13);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder builder, int start, int end, int color) {
            if (color == -1) {
                return;
            }
            builder.setSpan(new ForegroundColorSpan(color), start, end, 33);
        }

        private static void o(SpannableStringBuilder builder, int start, int end) {
            builder.setSpan(new StyleSpan(2), start, end, 33);
        }

        private static void q(SpannableStringBuilder builder, int start, int end) {
            builder.setSpan(new UnderlineSpan(), start, end, 33);
        }

        public void e(char text) {
            if (this.f77701c.length() < 32) {
                this.f77701c.append(text);
            }
        }

        public void f() {
            int length = this.f77701c.length();
            if (length > 0) {
                this.f77701c.delete(length - 1, length);
                for (int size = this.f77699a.size() - 1; size >= 0; size--) {
                    C0519a c0519a = this.f77699a.get(size);
                    int i11 = c0519a.f77709c;
                    if (i11 != length) {
                        return;
                    }
                    c0519a.f77709c = i11 - 1;
                }
            }
        }

        @Nullable
        public h3.a g(int forcedPositionAnchor) {
            float f11;
            int i11 = this.f77703e + this.f77704f;
            int i12 = 32 - i11;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i13 = 0; i13 < this.f77700b.size(); i13++) {
                spannableStringBuilder.append(s0.R0(this.f77700b.get(i13), i12));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(s0.R0(h(), i12));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i12 - spannableStringBuilder.length();
            int i14 = i11 - length;
            if (forcedPositionAnchor == Integer.MIN_VALUE) {
                forcedPositionAnchor = (this.f77705g != 2 || (Math.abs(i14) >= 3 && length >= 0)) ? (this.f77705g != 2 || i14 <= 0) ? 0 : 2 : 1;
            }
            if (forcedPositionAnchor != 1) {
                if (forcedPositionAnchor == 2) {
                    i11 = 32 - length;
                }
                f11 = ((i11 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f11 = 0.5f;
            }
            int i15 = this.f77702d;
            if (i15 > 7) {
                i15 = (i15 - 15) - 2;
            } else if (this.f77705g == 1) {
                i15 -= this.f77706h - 1;
            }
            return new a.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i15, 1).k(f11).l(forcedPositionAnchor).a();
        }

        public boolean i() {
            return this.f77699a.isEmpty() && this.f77700b.isEmpty() && this.f77701c.length() == 0;
        }

        public void j(int captionMode) {
            this.f77705g = captionMode;
            this.f77699a.clear();
            this.f77700b.clear();
            this.f77701c.setLength(0);
            this.f77702d = 15;
            this.f77703e = 0;
            this.f77704f = 0;
        }

        public void k() {
            this.f77700b.add(h());
            this.f77701c.setLength(0);
            this.f77699a.clear();
            int iMin = Math.min(this.f77706h, this.f77702d);
            while (this.f77700b.size() >= iMin) {
                this.f77700b.remove(0);
            }
        }

        public void l(int captionMode) {
            this.f77705g = captionMode;
        }

        public void m(int captionRowCount) {
            this.f77706h = captionRowCount;
        }

        public void p(int style, boolean underline) {
            this.f77699a.add(new C0519a(style, underline, this.f77701c.length()));
        }
    }

    public a(String mimeType, int accessibilityChannel, long validDataChannelTimeoutMs) {
        this.f77685k = validDataChannelTimeoutMs > 0 ? validDataChannelTimeoutMs * 1000 : -9223372036854775807L;
        this.f77682h = "application/x-mp4-cea-608".equals(mimeType) ? 2 : 3;
        if (accessibilityChannel == 1) {
            this.f77684j = 0;
            this.f77683i = 0;
        } else if (accessibilityChannel == 2) {
            this.f77684j = 1;
            this.f77683i = 0;
        } else if (accessibilityChannel == 3) {
            this.f77684j = 0;
            this.f77683i = 1;
        } else if (accessibilityChannel != 4) {
            s.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f77684j = 0;
            this.f77683i = 0;
        } else {
            this.f77684j = 1;
            this.f77683i = 1;
        }
        M(0);
        L();
        this.f77697w = true;
        this.f77698x = -9223372036854775807L;
    }

    private static boolean A(byte cc1, byte cc2) {
        return (cc1 & 246) == 18 && (cc2 & 224) == 32;
    }

    private static boolean B(byte cc1, byte cc2) {
        return (cc1 & 247) == 17 && (cc2 & 240) == 32;
    }

    private static boolean C(byte cc1, byte cc2) {
        return (cc1 & 246) == 20 && (cc2 & 240) == 32;
    }

    private static boolean D(byte cc1, byte cc2) {
        return (cc1 & 240) == 16 && (cc2 & 192) == 64;
    }

    private static boolean E(byte cc1) {
        return (cc1 & 240) == 16;
    }

    private boolean F(boolean captionValid, byte cc1, byte cc2) {
        if (!captionValid || !E(cc1)) {
            this.f77693s = false;
        } else {
            if (this.f77693s && this.f77694t == cc1 && this.f77695u == cc2) {
                this.f77693s = false;
                return true;
            }
            this.f77693s = true;
            this.f77694t = cc1;
            this.f77695u = cc2;
        }
        return false;
    }

    private static boolean G(byte cc1) {
        return (cc1 & 247) == 20;
    }

    private static boolean H(byte cc1, byte cc2) {
        return (cc1 & 247) == 17 && (cc2 & 240) == 48;
    }

    private static boolean I(byte cc1, byte cc2) {
        return (cc1 & 247) == 23 && cc2 >= 33 && cc2 <= 35;
    }

    private static boolean J(byte cc1) {
        return 1 <= cc1 && cc1 <= 15;
    }

    private void K(byte cc1, byte cc2) {
        if (J(cc1)) {
            this.f77697w = false;
            return;
        }
        if (G(cc1)) {
            if (cc2 != 32 && cc2 != 47) {
                switch (cc2) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (cc2) {
                            case 42:
                            case 43:
                                this.f77697w = false;
                                break;
                        }
                }
            }
            this.f77697w = true;
        }
    }

    private void L() {
        this.f77687m.j(this.f77690p);
        this.f77686l.clear();
        this.f77686l.add(this.f77687m);
    }

    private void M(int captionMode) {
        int i11 = this.f77690p;
        if (i11 == captionMode) {
            return;
        }
        this.f77690p = captionMode;
        if (captionMode == 3) {
            for (int i12 = 0; i12 < this.f77686l.size(); i12++) {
                this.f77686l.get(i12).l(captionMode);
            }
            return;
        }
        L();
        if (i11 == 3 || captionMode == 1 || captionMode == 0) {
            this.f77688n = Collections.emptyList();
        }
    }

    private void N(int captionRowCount) {
        this.f77691q = captionRowCount;
        this.f77687m.m(captionRowCount);
    }

    private boolean O() {
        return (this.f77685k == -9223372036854775807L || this.f77698x == -9223372036854775807L || j() - this.f77698x < this.f77685k) ? false : true;
    }

    private boolean P(byte cc1) {
        if (z(cc1)) {
            this.f77696v = q(cc1);
        }
        return this.f77696v == this.f77684j;
    }

    private static char p(byte ccData) {
        return (char) B[(ccData & 127) - 32];
    }

    private static int q(byte cc1) {
        return (cc1 >> 3) & 1;
    }

    private List<h3.a> r() {
        int size = this.f77686l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i11 = 0; i11 < size; i11++) {
            h3.a aVarG = this.f77686l.get(i11).g(Integer.MIN_VALUE);
            arrayList.add(aVarG);
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.f76990i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            h3.a aVar = (h3.a) arrayList.get(i12);
            if (aVar != null) {
                if (aVar.f76990i != iMin) {
                    aVar = (h3.a) com.google.android.exoplayer2.util.a.e(this.f77686l.get(i12).g(iMin));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private static char s(byte ccData) {
        return (char) D[ccData & 31];
    }

    private static char t(byte ccData) {
        return (char) E[ccData & 31];
    }

    private static char u(byte cc1, byte cc2) {
        return (cc1 & 1) == 0 ? s(cc2) : t(cc2);
    }

    private static char v(byte ccData) {
        return (char) C[ccData & BinaryMemcacheOpcodes.PREPEND];
    }

    private void w(byte cc2) {
        this.f77687m.e(' ');
        this.f77687m.p((cc2 >> 1) & 7, (cc2 & 1) == 1);
    }

    private void x(byte cc2) {
        if (cc2 == 32) {
            M(2);
            return;
        }
        if (cc2 == 41) {
            M(3);
            return;
        }
        switch (cc2) {
            case 37:
                M(1);
                N(2);
                break;
            case 38:
                M(1);
                N(3);
                break;
            case 39:
                M(1);
                N(4);
                break;
            default:
                int i11 = this.f77690p;
                if (i11 != 0) {
                    if (cc2 != 33) {
                        switch (cc2) {
                            case 44:
                                this.f77688n = Collections.emptyList();
                                int i12 = this.f77690p;
                                if (i12 == 1 || i12 == 3) {
                                    L();
                                }
                                break;
                            case 45:
                                if (i11 == 1 && !this.f77687m.i()) {
                                    this.f77687m.k();
                                    break;
                                }
                                break;
                            case 46:
                                L();
                                break;
                            case 47:
                                this.f77688n = r();
                                L();
                                break;
                        }
                    } else {
                        this.f77687m.f();
                        break;
                    }
                }
                break;
        }
    }

    private void y(byte cc1, byte cc2) {
        int i11 = f77679y[cc1 & 7];
        if ((cc2 & 32) != 0) {
            i11++;
        }
        if (i11 != this.f77687m.f77702d) {
            if (this.f77690p != 1 && !this.f77687m.i()) {
                C0518a c0518a = new C0518a(this.f77690p, this.f77691q);
                this.f77687m = c0518a;
                this.f77686l.add(c0518a);
            }
            this.f77687m.f77702d = i11;
        }
        boolean z11 = (cc2 & 16) == 16;
        boolean z12 = (cc2 & 1) == 1;
        int i12 = (cc2 >> 1) & 7;
        this.f77687m.p(z11 ? 8 : i12, z12);
        if (z11) {
            this.f77687m.f77703e = f77680z[i12];
        }
    }

    private static boolean z(byte cc1) {
        return (cc1 & 224) == 0;
    }

    @Override // i3.e, h3.f
    public /* bridge */ /* synthetic */ void b(long positionUs) {
        super.b(positionUs);
    }

    @Override // i3.e
    protected h3.e e() {
        List<h3.a> list = this.f77688n;
        this.f77689o = list;
        return new f((List) com.google.android.exoplayer2.util.a.e(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    @Override // i3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void f(h3.h r10) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.a.f(h3.h):void");
    }

    @Override // i3.e, com.google.android.exoplayer2.decoder.c
    public void flush() {
        super.flush();
        this.f77688n = null;
        this.f77689o = null;
        M(0);
        N(4);
        L();
        this.f77692r = false;
        this.f77693s = false;
        this.f77694t = (byte) 0;
        this.f77695u = (byte) 0;
        this.f77696v = 0;
        this.f77697w = true;
        this.f77698x = -9223372036854775807L;
    }

    @Override // i3.e
    @Nullable
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ h a() throws SubtitleDecoderException {
        return super.a();
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public String getName() {
        return "Cea608Decoder";
    }

    @Override // i3.e, com.google.android.exoplayer2.decoder.c
    @Nullable
    /* JADX INFO: renamed from: h */
    public i c() throws SubtitleDecoderException {
        i iVarI;
        i iVarC = super.c();
        if (iVarC != null) {
            return iVarC;
        }
        if (!O() || (iVarI = i()) == null) {
            return null;
        }
        this.f77688n = Collections.emptyList();
        this.f77698x = -9223372036854775807L;
        iVarI.f(j(), e(), LocationRequestCompat.PASSIVE_INTERVAL);
        return iVarI;
    }

    @Override // i3.e
    protected boolean k() {
        return this.f77688n != this.f77689o;
    }

    @Override // i3.e
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ void d(h inputBuffer) throws SubtitleDecoderException {
        super.d(inputBuffer);
    }

    @Override // i3.e, com.google.android.exoplayer2.decoder.c
    public void release() {
    }
}
