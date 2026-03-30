package com.tplink.iot.view.ipcamera.play;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.MultiScreenSnapHelper;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.FragmentMultiLiveVideoBinding;
import com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment;
import com.tplink.iot.view.ipcamera.widget.scollitem.ScrollPlayRatePicker;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.LensMaskViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VodPlayRate;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameranetwork.model.ACTION;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class MultiLiveBaseFragment extends Fragment implements vv.f, ScrollPlayRatePicker.a {

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    protected static final String f52253p4 = "MultiLiveBaseFragment";
    protected GridLayoutManager A;
    protected int B;
    protected int H;
    protected com.tplink.iot.Utils.g Q;
    protected ImageView V1;
    RelayLimitDialogFragment V2;
    protected int W;
    protected float Z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected VideoPlayViewModel f52255b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    protected View f52257b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected MultiLiveVideoViewModel f52258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected CloudTerraceControlViewModel f52259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected LensMaskViewModel f52260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected TalkViewModel f52261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ArrayList<String> f52262g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected String f52263i;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    protected ImageView f52265i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected Dialog f52266k;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    protected CameraAudioDialogFragment f52268n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected ImageView f52269o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Bitmap f52271p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected int f52272p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Rect f52276q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected FragmentMultiLiveVideoBinding f52278s;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    protected int f52280v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected DataBindingListAdapter f52283w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f52284x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    protected Rect[] f52285x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected boolean f52287y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    protected Dialog f52288y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected View f52290z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f52254a = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Rect f52277r = new Rect();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected MultiScreenSnapHelper f52279v = new MultiScreenSnapHelper();
    final int I = 4;
    final int L = 1;
    final int M = 8;
    final int P = 32;
    protected int X = 1;
    protected int Y = 32;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected Rect f52256b1 = new Rect();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    protected int f52264i1 = -1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    protected int f52273p1 = -1;
    protected Rect M1 = new Rect();

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    final MutableLiveData<x40.f<Pair<Bitmap, String>>> f52274p2 = new MutableLiveData<>();

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    final MutableLiveData<Boolean> f52281v2 = new MutableLiveData<>();

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    final MutableLiveData<Boolean> f52286x2 = new MutableLiveData<>();

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    protected final PublishSubject<Integer> f52289y2 = PublishSubject.x1();

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private boolean f52275p3 = false;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    protected final PublishSubject<String> f52282v3 = PublishSubject.x1();

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    protected final PublishSubject<String> f52267m4 = PublishSubject.x1();

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    io.reactivex.disposables.a f52270o4 = new io.reactivex.disposables.a();

    class a extends GridLayoutManager {
        a(Context context, int i11, int i12, boolean z11) {
            super(context, i11, i12, z11);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            return !MultiLiveBaseFragment.this.f52255b.f59435p0.get();
        }
    }

    class b extends RecyclerView.ItemDecoration {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (childAdapterPosition == -1) {
                return;
            }
            if (MultiLiveBaseFragment.this.f52258c.f59193g.get()) {
                rect.set(MultiLiveBaseFragment.this.f52258c.l0(childAdapterPosition, recyclerView.getScrollState() != 0));
            } else {
                if (childAdapterPosition == 0 || recyclerView.getScrollState() == 0) {
                    return;
                }
                rect.left = 1;
                rect.right = 1;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            super.onDraw(canvas, recyclerView, state);
        }
    }

    class d implements CloudTerraceControlPanel.c {
        d() {
        }

        @Override // com.tplink.libbaseui.base.widget.CloudTerraceControlPanel.c
        public void Y0() {
            MultiLiveBaseFragment.this.Wf();
        }

        @Override // com.tplink.libbaseui.base.widget.CloudTerraceControlPanel.c
        public void Z1() {
            MultiLiveBaseFragment.this.f52259d.I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bf(p20.a aVar) {
        Bitmap bitmap;
        if (this.f52255b.f59439p4.get() || !TextUtils.equals("VideoPlay.VideoControlPanelFragment", this.f52255b.N().peek().b()) || aVar == null || (bitmap = (Bitmap) aVar.a()) == null) {
            return;
        }
        cg(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void De(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int measuredWidth = view.getMeasuredWidth();
        int width = this.f52278s.f33574b.f37136c.getWidth();
        int[] iArr = new int[2];
        this.f52278s.f33574b.f37136c.getLocationOnScreen(iArr);
        int i19 = (iArr[0] - i11) - ((measuredWidth - width) / 2);
        if (i19 != 0) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin += i19 - com.tplink.iot.Utils.j.a(requireContext(), 18.0f);
            com.tplink.iot.Utils.n.c(view);
        }
    }

    private void Ed() {
        RelayLimitDialogFragment relayLimitDialogFragment = this.V2;
        if (relayLimitDialogFragment != null) {
            relayLimitDialogFragment.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fe(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int measuredWidth = view.getMeasuredWidth();
        int width = this.f52278s.f33574b.f37135b.getWidth();
        int[] iArr = new int[2];
        this.f52278s.f33574b.f37135b.getLocationOnScreen(iArr);
        int i19 = (iArr[0] - i11) - ((measuredWidth - width) >> 1);
        if (i19 != 0) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin += i19;
            com.tplink.iot.Utils.n.c(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ff(p20.a aVar) {
        Boolean bool;
        if (aVar == null || (bool = (Boolean) aVar.a()) == null) {
            return;
        }
        this.f52255b.Y.set(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void If(p20.a aVar) {
        if (aVar == null || !org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            return;
        }
        Ld();
        Od();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ke(int i11) {
        this.f52259d.B0(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le(DialogInterface dialogInterface) {
        this.f52275p3 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lf(Integer num) throws Exception {
        if (num.intValue() == LiveMediaAPI.getMultiDeviceTimeoutSeconds()) {
            bg(getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getMultiDeviceTimeoutSeconds() / 60)));
        } else if (num.intValue() == LiveMediaAPI.getSingleDeviceTimeoutSeconds()) {
            bg(getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getSingleDeviceTimeoutSeconds() / 60)));
        }
    }

    private void Pf() {
        uo.f.w(this.f52255b.f59442r);
    }

    private void Sf() {
        uo.f.y(this.f52255b.f59442r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(String str) throws Exception {
        qb0.a.f(f52253p4, "onResolutionChange: " + str);
        BitStreamType bitStreamTypeFromString = BitStreamType.fromString(str);
        if (bitStreamTypeFromString != null) {
            this.f52258c.e0(bitStreamTypeFromString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wf() {
        final int clickedArea = this.f52278s.f33581k.getClickedArea();
        if (clickedArea == -1) {
            return;
        }
        this.f52259d.S(false, new Runnable() { // from class: com.tplink.iot.view.ipcamera.play.s1
            @Override // java.lang.Runnable
            public final void run() {
                this.f52727a.Ke(clickedArea);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ye(String str) throws Exception {
        qb0.a.f(f52253p4, "rssi bitrate change id: " + str);
        this.f52255b.B(str);
        this.f52255b.C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze(p20.a aVar) {
        if (aVar == null || ((String) aVar.a()) == null || !this.f52258c.f59193g.get()) {
            return;
        }
        this.f52258c.f59194i.setValue(Boolean.TRUE);
        this.f52255b.W = this.f52258c.j0();
        Dd();
    }

    private void bg(String str) {
        if (this.f52275p3) {
            return;
        }
        this.f52275p3 = true;
        RelayLimitDialogFragment relayLimitDialogFragment = new RelayLimitDialogFragment();
        this.V2 = relayLimitDialogFragment;
        relayLimitDialogFragment.Yc(new c());
        this.V2.Wc(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.o1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f52696a.Le(dialogInterface);
            }
        });
        this.V2.Vc(str);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.V2.show(activity.getSupportFragmentManager(), "main.RelayLimitDialogFragment");
        }
    }

    private int ce(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            Class.forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class).invoke(defaultDisplay, displayMetrics);
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            return displayMetrics.heightPixels - point.y;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ff(p20.a aVar) {
        if (this.f52255b.f59458x4.get()) {
            CharSequence charSequence = (CharSequence) aVar.a();
            if (TextUtils.isEmpty(charSequence)) {
                this.f52278s.f33582o.k();
                return;
            }
            this.f52278s.f33582o.setCloseBtnImageResId(2131232841);
            if (charSequence instanceof SpannableString) {
                this.f52278s.f33582o.n(charSequence, com.tplink.iot.Utils.x0.d().e());
            } else {
                this.f52278s.f33582o.m(charSequence, 7000L);
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initView() {
        me();
        le();
        de();
        if (getActivity() != null) {
            this.f52290z = getActivity().getWindow().getDecorView();
        }
        a aVar = new a(getContext(), this.f52258c.f59193g.get() ? 2 : 1, 0, false);
        this.A = aVar;
        this.f52278s.f33579g.setLayoutManager(aVar);
        this.f52278s.f33579g.setAdapter(this.f52283w);
        this.f52278s.f33579g.addItemDecoration(new b());
        this.f52279v.attachToRecyclerView(this.f52278s.f33579g);
        this.f52278s.f33579g.setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.g1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f52629a.xe(view, motionEvent);
            }
        });
        this.f52278s.f33577e.f37171a.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tplink.iot.view.ipcamera.play.r1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                this.f52719a.De(view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        });
        this.f52278s.f33576d.f37032a.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tplink.iot.view.ipcamera.play.u1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                this.f52746a.Fe(view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        });
    }

    private void je() {
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        this.f52254a = n00.a.d(getContext());
        VideoPlayViewModel videoPlayViewModel = (VideoPlayViewModel) ViewModelProviders.of(activity).get(VideoPlayViewModel.class);
        this.f52255b = videoPlayViewModel;
        String str = videoPlayViewModel.f59442r;
        this.f52263i = str;
        if (str == null) {
            qb0.a.q(f52253p4, Log.getStackTraceString(new Throwable("persistedDeviceIdMD5 should not be null")));
            this.f52263i = "";
        }
        this.Q = new com.tplink.iot.Utils.g(activity, this.f52263i);
        MultiLiveVideoViewModel multiLiveVideoViewModel = (MultiLiveVideoViewModel) ViewModelProviders.of(activity).get(MultiLiveVideoViewModel.class);
        this.f52258c = multiLiveVideoViewModel;
        multiLiveVideoViewModel.g1(this.f52255b);
        this.f52258c.c1(this.Q.a());
        MultiLiveVideoViewModel multiLiveVideoViewModel2 = this.f52258c;
        ArrayList<String> arrayList = multiLiveVideoViewModel2.f59192f;
        this.f52262g = arrayList;
        multiLiveVideoViewModel2.f59191e.setValue(Integer.valueOf(arrayList.indexOf(this.f52263i)));
        LensMaskViewModel lensMaskViewModel = (LensMaskViewModel) ViewModelProviders.of(activity).get(LensMaskViewModel.class);
        this.f52260e = lensMaskViewModel;
        lensMaskViewModel.R(this.f52258c);
        this.f52261f = (TalkViewModel) ViewModelProviders.of(activity).get(TalkViewModel.class);
        fe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jf(p20.a aVar) {
        if (((Boolean) aVar.a()) != null) {
            this.f52278s.f33582o.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ne(View view) {
        Wf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nf(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f52255b.g0("VideoPlay.VideoControlPanelFragment");
        }
        if (bool != null) {
            this.f52255b.f59433o4.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pe(p20.a aVar) {
        String str;
        if (!this.f52255b.f59439p4.get() || aVar == null || (str = (String) aVar.a()) == null) {
            return;
        }
        TSnackbar.C(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qf(Bitmap bitmap) throws Exception {
        ag();
        this.V1.setImageBitmap(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void re() {
        if (this.f52278s.f33578f.f38478e.isPressed()) {
            this.f52278s.f33578f.f38476c.o();
            this.f52261f.h0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void tf(x40.f fVar) {
        if (fVar == null || g80.i.j(this.f52286x2)) {
            return;
        }
        this.f52286x2.setValue(Boolean.TRUE);
        Pair pair = (Pair) fVar.a();
        if (pair == null) {
            return;
        }
        Bitmap bitmap = (Bitmap) pair.first;
        String str = (String) pair.second;
        if (str != null) {
            this.f52270o4.c(vo.d.c(getContext(), str).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.q1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f52708a.qf((Bitmap) obj);
                }
            }));
        } else if (bitmap != null) {
            ag();
            this.V1.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean ve(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f52278s.f33578f.f38478e.setPressed(true);
            this.f52278s.f33578f.f38476c.o();
            this.f52261f.f59397q.set(true);
            new Handler().postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.play.t1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f52737a.re();
                }
            }, 400L);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f52278s.f33578f.f38478e.setPressed(false);
            this.f52261f.f59397q.set(false);
            this.f52278s.f33578f.f38476c.p();
            this.f52261f.j0();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wf(String str) {
        this.f52259d.E0(str);
        z70.t.f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean xe(View view, MotionEvent motionEvent) {
        return g80.i.j(this.f52258c.f59194i);
    }

    protected void Gd() {
        this.f52261f.D(this.f52255b.f59442r);
    }

    Rect Sd(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        return new Rect(i11, iArr[1], view.getWidth() + i11, iArr[1] + view.getHeight());
    }

    protected void Vf(Dialog dialog) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) dialog.getContext().getApplicationContext().getSystemService("window");
        if (windowManager == null) {
            return;
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int iCe = displayMetrics.heightPixels + ce(dialog.getContext());
        Window window = dialog.getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(-1, iCe);
        window.getDecorView().setSystemUiVisibility(this.f52255b.f59439p4.get() ? 4 : 0);
    }

    protected Bitmap Wd(View view) {
        view.clearFocus();
        view.setPressed(false);
        boolean zWillNotCacheDrawing = view.willNotCacheDrawing();
        view.setWillNotCacheDrawing(false);
        int drawingCacheBackgroundColor = view.getDrawingCacheBackgroundColor();
        view.setDrawingCacheBackgroundColor(0);
        if (drawingCacheBackgroundColor != 0) {
            view.destroyDrawingCache();
        }
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache);
        view.destroyDrawingCache();
        view.setWillNotCacheDrawing(zWillNotCacheDrawing);
        view.setDrawingCacheBackgroundColor(drawingCacheBackgroundColor);
        return bitmapCreateBitmap;
    }

    protected void de() {
        this.f52278s.f33581k.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52702a.ne(view);
            }
        });
        this.f52278s.f33581k.setOnLongPressListener(new d());
    }

    protected void fe() {
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        CloudTerraceControlViewModel cloudTerraceControlViewModel = (CloudTerraceControlViewModel) ViewModelProviders.of(activity).get(CloudTerraceControlViewModel.class);
        this.f52259d = cloudTerraceControlViewModel;
        cloudTerraceControlViewModel.F0(getActivity());
        this.f52259d.B.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.m1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52683a.pe((p20.a) obj);
            }
        });
    }

    protected void lg() {
        this.f52258c.l1(this);
        this.f52255b.j0(this);
        this.f52261f.m0(this);
        this.f52274p2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.v1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52752a.tf((x40.f) obj);
            }
        });
        this.f52255b.f59444s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.y1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52784a.wf((String) obj);
            }
        });
        this.f52258c.f59204p2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.z1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52792a.Bf((p20.a) obj);
            }
        });
        this.f52258c.f59196i2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.a2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52492a.Ff((p20.a) obj);
            }
        });
        this.f52258c.f59211v2.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.b2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52503a.If((p20.a) obj);
            }
        });
        this.f52270o4.c(this.f52289y2.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.h1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52639a.Lf((Integer) obj);
            }
        }));
        this.f52270o4.c(this.f52282v3.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.i1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52648a.Ve((String) obj);
            }
        }));
        this.f52270o4.c(this.f52267m4.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.j1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52657a.Ye((String) obj);
            }
        }));
        this.f52255b.f59423e.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52666a.Ze((p20.a) obj);
            }
        });
        this.f52255b.f59434p.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.l1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52675a.ff((p20.a) obj);
            }
        });
        this.f52255b.f59440q.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.w1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52767a.jf((p20.a) obj);
            }
        });
        this.f52260e.f59109a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.x1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52776a.nf((Boolean) obj);
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    protected void me() {
        this.f52278s.f33578f.f38478e.setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.n1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f52690a.ve(view, motionEvent);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (2 == i11 && i12 == -1) {
            yg(intent.getStringArrayListExtra("incremental_mac_list"), intent.getStringArrayListExtra("reduced_mac_list"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fa  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // vv.f, android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r4) {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment.onClick(android.view.View):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        je();
        lg();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentMultiLiveVideoBinding fragmentMultiLiveVideoBinding = (FragmentMultiLiveVideoBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_multi_live_video, viewGroup, false);
        this.f52278s = fragmentMultiLiveVideoBinding;
        fragmentMultiLiveVideoBinding.setLifecycleOwner(this);
        this.f52278s.h(this);
        this.f52278s.f(this.f52255b);
        this.f52278s.e(this.f52258c);
        this.f52278s.d(this.f52259d);
        this.f52278s.i(this.f52261f);
        initView();
        if (getActivity() != null) {
            getActivity().getWindow().addFlags(128);
        }
        return this.f52278s.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f52258c.f59193g.get()) {
            ng();
        }
        this.Q.c(!this.f52258c.f59193g.get(), this.f52262g);
        this.f52270o4.e();
        Dialog dialog = this.f52266k;
        if (dialog != null && dialog.isShowing()) {
            this.f52266k.dismiss();
        }
        Dialog dialog2 = this.f52288y1;
        if (dialog2 == null || !dialog2.isShowing()) {
            return;
        }
        this.f52288y1.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Ed();
        this.f52258c.f59215x1.set(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.Q.getIsSingleScreen()) {
            this.A.scrollToPosition(((Integer) g80.i.f(this.f52258c.f59191e, 0)).intValue());
        } else {
            Dd();
        }
    }

    protected void sg() {
        if (this.f52261f.f59396p.get()) {
            Gd();
            this.f52255b.g0("VideoPlay.VideoControlPanelFragment");
        } else if (this.f52258c.f59193g.get()) {
            this.f52255b.f59423e.setValue(new p20.a<>("VideoPlay.TalkFragment"));
        } else {
            this.f52255b.g0("VideoPlay.TalkFragment");
        }
    }

    protected void tg() {
        if (this.f52261f.f59396p.get()) {
            Gd();
            this.f52255b.g0("VideoPlay.VideoControlPanelFragment");
        } else if (this.f52258c.f59193g.get()) {
            this.f52255b.f59423e.setValue(new p20.a<>("VideoPlay.VoiceCallFragment"));
        } else {
            this.f52255b.g0("VideoPlay.VoiceCallFragment");
        }
    }

    protected void vg() {
        if (g80.i.j(this.f52255b.f59453w)) {
            Toast.makeText(requireActivity(), R.string.camera_share_tip_no_permission, 0).show();
        } else if (!com.tplink.iot.Utils.iot.m.K(this.f52255b.f59442r)) {
            this.f52258c.r1(requireActivity());
        } else {
            MultiLiveVideoViewModel multiLiveVideoViewModel = this.f52258c;
            multiLiveVideoViewModel.o1(multiLiveVideoViewModel.k0() == 1 ? ACTION.STOP : ACTION.START);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.widget.scollitem.ScrollPlayRatePicker.a
    public void P(VodPlayRate vodPlayRate) {
    }

    protected void cg(Bitmap bitmap) {
    }

    class c implements RelayLimitDialogFragment.a {
        c() {
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void b() {
            MultiLiveBaseFragment.this.f52289y2.onNext(-1);
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void a() {
        }
    }

    protected void Dd() {
    }

    protected void Ld() {
    }

    protected void Od() {
    }

    protected void Xf() {
    }

    protected void ag() {
    }

    protected void dg() {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    protected void le() {
    }

    protected void ng() {
    }

    protected void yg(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
    }
}
