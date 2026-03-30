package com.tplink.iot.view.ipcamera.play;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.DialogMultiLiveDragBinding;
import com.tplink.iot.view.ipcamera.play.SelectDeviceDialogFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class MultiLiveAdvancedFragment extends MultiLiveBaseFragment {

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private final String f52242q4 = MultiLiveAdvancedFragment.class.getSimpleName();

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private final PublishSubject<String> f52243r4 = PublishSubject.x1();

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    protected gp.d f52244s4 = new gp.d() { // from class: com.tplink.iot.view.ipcamera.play.t0
        @Override // gp.d
        public final void c(View view, int i11) {
            this.f52736a.wh(view, i11);
        }
    };

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    protected gp.e f52245t4 = new gp.e() { // from class: com.tplink.iot.view.ipcamera.play.x0
        @Override // gp.e
        public final boolean a(View view, int i11) {
            return this.f52775a.xh(view, i11);
        }
    };

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    protected RecyclerView.OnItemTouchListener f52246u4 = new a();

    class a extends RecyclerView.SimpleOnItemTouchListener {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            MultiLiveAdvancedFragment.this.f52258c.g0();
            Dialog dialog = MultiLiveAdvancedFragment.this.f52288y1;
            if (dialog == null || !dialog.isShowing() || MultiLiveAdvancedFragment.this.V1 == null) {
                return super.onInterceptTouchEvent(recyclerView, motionEvent);
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                MultiLiveAdvancedFragment.this.ih();
                Dialog dialog2 = MultiLiveAdvancedFragment.this.f52288y1;
                if (dialog2 != null && dialog2.isShowing()) {
                    MultiLiveAdvancedFragment.this.f52288y1.dismiss();
                }
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            MultiLiveAdvancedFragment.this.kh(motionEvent);
            super.onTouchEvent(recyclerView, motionEvent);
        }
    }

    class b extends DataBindingListAdapter {
        b(int i11, int[] iArr, int[] iArr2, Object... objArr) {
            super(i11, iArr, iArr2, objArr);
        }

        @Override // com.tplink.iot.adapter.databinding.DataBindingListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: u */
        public void onBindViewHolder(DataBindingListAdapter.ViewHolder viewHolder, int i11) {
            boolean z11 = MultiLiveAdvancedFragment.this.f52258c.f59193g.get();
            MultiLiveAdvancedFragment multiLiveAdvancedFragment = MultiLiveAdvancedFragment.this;
            if (multiLiveAdvancedFragment.H != multiLiveAdvancedFragment.f52290z.getWidth()) {
                MultiLiveAdvancedFragment multiLiveAdvancedFragment2 = MultiLiveAdvancedFragment.this;
                multiLiveAdvancedFragment2.H = multiLiveAdvancedFragment2.f52290z.getWidth();
                MultiLiveAdvancedFragment.this.B = (int) (r1.H / 2.0f);
            }
            viewHolder.itemView.getLayoutParams().width = z11 ? MultiLiveAdvancedFragment.this.B : MultiLiveAdvancedFragment.this.H;
            super.onBindViewHolder(viewHolder, i11);
        }
    }

    class c extends GridLayoutManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f52249a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i11, int i12, boolean z11, int i13) {
            super(context, i11, i12, z11);
            this.f52249a = i13;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            return !MultiLiveAdvancedFragment.this.f52255b.f59435p0.get();
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutCompleted(RecyclerView.State state) {
            MultiLiveAdvancedFragment multiLiveAdvancedFragment;
            int i11;
            super.onLayoutCompleted(state);
            MultiLiveAdvancedFragment multiLiveAdvancedFragment2 = MultiLiveAdvancedFragment.this;
            if (multiLiveAdvancedFragment2.f52287y) {
                if (multiLiveAdvancedFragment2.f52284x < multiLiveAdvancedFragment2.f52283w.getItemCount() && (i11 = (multiLiveAdvancedFragment = MultiLiveAdvancedFragment.this).f52284x) >= 0) {
                    try {
                        multiLiveAdvancedFragment.f52278s.f33579g.smoothScrollToPosition(i11);
                    } catch (IllegalArgumentException e11) {
                        e11.printStackTrace();
                    }
                }
                qb0.a.d(MultiLiveAdvancedFragment.this.f52242q4, "scrollToBrowsingPos:" + MultiLiveAdvancedFragment.this.f52284x);
                MultiLiveAdvancedFragment multiLiveAdvancedFragment3 = MultiLiveAdvancedFragment.this;
                multiLiveAdvancedFragment3.f52287y = false;
                multiLiveAdvancedFragment3.f52258c.Y0();
            }
            if (this.f52249a < 4) {
                MultiLiveAdvancedFragment.this.Fh();
            }
        }
    }

    class d extends RecyclerView.OnScrollListener {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 0) {
                recyclerView.invalidateItemDecorations();
                MultiLiveAdvancedFragment.this.Gh();
                MultiLiveAdvancedFragment.this.Fh();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            super.onScrolled(recyclerView, i11, i12);
            MultiLiveAdvancedFragment.this.Gh();
        }
    }

    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Dialog dialog = MultiLiveAdvancedFragment.this.f52266k;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            MultiLiveAdvancedFragment.this.f52266k.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(DialogInterface dialogInterface) {
        Window window = this.f52288y1.getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.8f;
        window.setAttributes(attributes);
        window.addFlags(2);
        Rect rect = new Rect();
        window.getDecorView().getWindowVisibleDisplayFrame(rect);
        Rect rect2 = this.M1;
        Rect rect3 = this.f52256b1;
        rect2.left = rect3.left - rect.left;
        rect2.top = rect3.top - rect.top;
        rect2.right = (rect.width() + rect.left) - this.f52256b1.right;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.V1.getLayoutParams();
        if (this.f52254a) {
            layoutParams.setMarginStart(this.M1.right);
        } else {
            layoutParams.setMarginStart(this.M1.left);
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.M1.top;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = this.f52256b1.height();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = this.f52256b1.width();
        this.V1.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f52257b2.getLayoutParams();
        if (this.f52254a) {
            layoutParams2.setMarginStart(this.M1.right);
        } else {
            layoutParams2.setMarginStart(this.M1.left);
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = this.M1.top;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.f52256b1.height();
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.f52256b1.width();
        this.f52257b2.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Bh(View view, MotionEvent motionEvent) {
        kh(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(float f11, float f12, float f13, int i11, int i12, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f14 = 1.0f - fFloatValue;
        this.f52269o.setAlpha((f11 * fFloatValue) + f14);
        this.f52269o.setScaleX((f12 * fFloatValue) + f14);
        this.f52269o.setScaleY((f13 * fFloatValue) + f14);
        this.f52269o.setTranslationX(i11 * fFloatValue);
        this.f52269o.setTranslationY(i12 * fFloatValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(int i11, DialogInterface dialogInterface) {
        this.f52269o.setImageBitmap(this.f52271p);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f52269o.getLayoutParams();
        if (this.f52254a) {
            marginLayoutParams.setMarginStart(this.M1.right);
        } else {
            marginLayoutParams.setMarginStart(this.M1.left);
        }
        Rect rect = this.f52277r;
        marginLayoutParams.topMargin = rect.top - i11;
        marginLayoutParams.height = rect.height();
        marginLayoutParams.width = this.f52277r.width();
        this.f52269o.setLayoutParams(marginLayoutParams);
        final int iA = (this.f52276q.top - this.f52277r.top) - wb0.a.a(getContext(), 16.0f);
        final int i12 = this.f52276q.left - this.f52277r.left;
        final float f11 = 0.4f;
        final float fHeight = r8.height() / this.f52277r.height();
        final float fWidth = this.f52276q.width() / this.f52277r.width();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.view.ipcamera.play.w0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f52761a.Ch(f11, fWidth, fHeight, i12, iA, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new e());
        valueAnimatorOfFloat.start();
    }

    private void initView() {
        this.f52278s.f33579g.addOnItemTouchListener(this.f52246u4);
    }

    private void je() {
        MultiLiveVideoViewModel multiLiveVideoViewModel = this.f52258c;
        b bVar = new b(R.layout.item_multi_live, new int[]{37, BR.relayEventSubject, BR.viewChangeEventSubject, BR.resolutionEventSubject, BR.streamBitrateEventSubject, 23, BR.longClickListener, 91, 31, BR.rearranging, 80, 54, BR.videoResolution}, new int[]{37}, this.f52262g, this.f52289y2, this.f52243r4, this.f52282v3, this.f52267m4, this.f52244s4, this.f52245t4, multiLiveVideoViewModel.f59193g, multiLiveVideoViewModel.f59191e, this.f52286x2, multiLiveVideoViewModel.Q, this.f52255b.f59439p4, multiLiveVideoViewModel.f59202p0);
        this.f52283w = bVar;
        bVar.B(this);
    }

    private int jh(Rect rect, Rect rect2) {
        int i11;
        int i12 = rect.left;
        int i13 = rect2.left;
        if (i12 <= i13) {
            i12 = i13;
        }
        int i14 = rect.right;
        int i15 = rect2.right;
        if (i14 >= i15) {
            i14 = i15;
        }
        if (i12 >= i14) {
            return 0;
        }
        int i16 = rect.top;
        int i17 = rect2.top;
        if (i16 <= i17) {
            i16 = i17;
        }
        int i18 = rect.bottom;
        int i19 = rect2.bottom;
        if (i18 >= i19) {
            i18 = i19;
        }
        if (i16 < i18 && (i11 = (i18 - i16) * (i14 - i12)) >= 0) {
            return i11;
        }
        return 0;
    }

    private void lh() {
        if (this.f52268n4 == null || !this.f52261f.A.get()) {
            return;
        }
        this.f52268n4.Uc(true);
        this.f52261f.A.set(false);
    }

    private void mh(GridLayoutManager gridLayoutManager, int i11) {
        int iFindLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
        boolean z11 = false;
        for (int iFindFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition; iFindFirstVisibleItemPosition++) {
            View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null && viewFindViewByPosition.getWidth() != i11) {
                viewFindViewByPosition.getLayoutParams().width = i11;
                z11 = true;
            }
        }
        if (z11) {
            this.A.setInitialPrefetchItemCount(0);
            this.A.setItemPrefetchEnabled(false);
            this.f52278s.f33579g.setItemViewCacheSize(0);
            this.A.setInitialPrefetchItemCount(2);
            this.A.setItemPrefetchEnabled(true);
            this.f52278s.f33579g.setItemViewCacheSize(2);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void ph() {
        this.f52261f.A.set(true);
        this.f52268n4.show(getChildFragmentManager(), "CameraAudioDialog");
        this.f52268n4.jd(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.y0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f52783a.sh(dialogInterface);
            }
        });
        this.f52268n4.gd(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.z0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f52791a.th(view, motionEvent);
            }
        });
        this.f52258c.A.set(false);
        this.f52258c.f59187b1.set(false);
    }

    private void rh(boolean z11) {
        p20.a<String> value = this.f52255b.L().getValue();
        String strC = value == null ? "" : value.c();
        if (z11) {
            if ("VideoPlay.CloudTerraceControlFragment".equals(strC)) {
                this.f52258c.f59206q.set(true);
                return;
            } else {
                if ("VideoPlay.VideoControlPanelFragment".equals(strC)) {
                    this.f52258c.f59206q.set(false);
                    return;
                }
                return;
            }
        }
        if (this.f52261f.f59396p.get()) {
            return;
        }
        if (this.f52258c.f59206q.get()) {
            if ("VideoPlay.VideoControlPanelFragment".equals(strC)) {
                this.f52255b.g0("VideoPlay.CloudTerraceControlFragment");
            }
        } else if ("VideoPlay.CloudTerraceControlFragment".equals(strC)) {
            this.f52255b.g0("VideoPlay.VideoControlPanelFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(DialogInterface dialogInterface) {
        this.f52261f.A.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean th(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            LiveMediaAPI.disableRelayTimer();
            this.f52258c.h0();
        } else if (action == 1 || action == 3) {
            LiveMediaAPI.enableRelayTimer();
            this.f52258c.i0();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean uh(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        this.Z = motionEvent.getX();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void vh(android.view.View r7) {
        /*
            r6 = this;
            com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel r0 = r6.f52258c
            androidx.databinding.ObservableBoolean r0 = r0.f59193g
            boolean r0 = r0.get()
            int r1 = r6.X
            r2 = 1
            int r1 = r1 - r2
            boolean r3 = r6.f52254a
            r4 = 1077936128(0x40400000, float:3.0)
            if (r3 == 0) goto L30
            float r3 = r6.Z
            float r3 = r3 * r4
            int r5 = r7.getWidth()
            float r5 = (float) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L21
        L1e:
            int r1 = r1 + 1
            goto L4e
        L21:
            float r3 = r6.Z
            float r3 = r3 * r4
            int r7 = r7.getWidth()
            int r7 = r7 * 2
            float r7 = (float) r7
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 <= 0) goto L4e
            goto L3c
        L30:
            float r3 = r6.Z
            float r3 = r3 * r4
            int r5 = r7.getWidth()
            float r5 = (float) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L3f
        L3c:
            int r1 = r1 + (-1)
            goto L4e
        L3f:
            float r3 = r6.Z
            float r3 = r3 * r4
            int r7 = r7.getWidth()
            int r7 = r7 * 2
            float r7 = (float) r7
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 <= 0) goto L4e
            goto L1e
        L4e:
            if (r0 == 0) goto L51
            r2 = 4
        L51:
            int r1 = r1 * r2
            if (r1 < 0) goto L6c
            androidx.recyclerview.widget.GridLayoutManager r7 = r6.A
            int r7 = r7.getItemCount()
            if (r1 != r7) goto L5d
            goto L6c
        L5d:
            boolean r7 = r6.f52254a
            if (r7 == 0) goto L65
            if (r0 == 0) goto L65
            int r1 = r1 + 3
        L65:
            com.tplink.iot.databinding.FragmentMultiLiveVideoBinding r7 = r6.f52278s
            androidx.recyclerview.widget.RecyclerView r7 = r7.f33579g
            r7.smoothScrollToPosition(r1)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.play.MultiLiveAdvancedFragment.vh(android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(View view, int i11) {
        if (g80.i.j(this.f52258c.f59194i)) {
            return;
        }
        if (view.getId() != R.id.add_device_btn_small && view.getId() != R.id.add_device_btn_big) {
            if (g80.i.c(this.f52258c.f59191e, Integer.valueOf(i11))) {
                this.f52258c.c0();
                return;
            } else {
                this.f52258c.f59191e.setValue(Integer.valueOf(i11));
                return;
            }
        }
        this.W = i11;
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str : this.f52262g) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        if (!this.f52255b.f59439p4.get()) {
            Intent intent = new Intent(getContext(), (Class<?>) SelectDeviceActivity.class);
            intent.putExtra("added_mac_list", arrayList);
            intent.putExtra("persisted_mac", this.f52263i);
            startActivityForResult(intent, 2);
            return;
        }
        SelectDeviceDialogFragment selectDeviceDialogFragment = new SelectDeviceDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("added_mac_list", arrayList);
        bundle.putString("persisted_mac", this.f52263i);
        selectDeviceDialogFragment.setArguments(bundle);
        selectDeviceDialogFragment.cd(new SelectDeviceDialogFragment.b() { // from class: com.tplink.iot.view.ipcamera.play.c1
            @Override // com.tplink.iot.view.ipcamera.play.SelectDeviceDialogFragment.b
            public final void a(ArrayList arrayList2, ArrayList arrayList3) {
                this.f52511a.yg(arrayList2, arrayList3);
            }
        });
        selectDeviceDialogFragment.show(requireFragmentManager(), SelectDeviceDialogFragment.f52382f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean xh(View view, int i11) {
        String str = this.f52262g.get(i11);
        if (str == null) {
            return true;
        }
        this.f52281v2.setValue(Boolean.valueOf(str.equals(this.f52263i)));
        this.f52272p0 = i11;
        View viewFindViewByPosition = this.A.findViewByPosition(i11);
        if (viewFindViewByPosition == null) {
            return false;
        }
        VideoSurfaceViewLayout videoSurfaceViewLayout = (VideoSurfaceViewLayout) viewFindViewByPosition.findViewById(R.id.video_surface_view);
        if (videoSurfaceViewLayout.f63145x.get() || videoSurfaceViewLayout.f63143w.get()) {
            Bitmap bitmapWd = Wd(videoSurfaceViewLayout);
            if (this.f52258c.f59193g.get() && getContext() != null) {
                int iA = wb0.a.a(getContext(), 1.0f);
                if (bitmapWd != null) {
                    int i12 = iA * 2;
                    bitmapWd = Bitmap.createBitmap(bitmapWd, iA, iA, bitmapWd.getWidth() - i12, bitmapWd.getHeight() - i12);
                }
            }
            this.f52274p2.setValue(new x40.f<>(new Pair(bitmapWd, null)));
        } else {
            LiveMediaAPI.snapshot(str, this.f52274p2);
        }
        videoSurfaceViewLayout.setRearranging();
        if (this.f52258c.f59193g.get()) {
            this.f52280v1 = (view.getWidth() * view.getHeight()) >> 2;
            Rect[] rectArr = new Rect[4];
            this.f52285x1 = rectArr;
            rectArr[0] = Sd(view);
            this.f52258c.n0(this.f52285x1, view.getWidth(), view.getHeight(), i11);
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = this.f52256b1;
        rect.left = iArr[0];
        int i13 = iArr[1];
        rect.top = i13;
        rect.bottom = i13 + view.getHeight();
        this.f52256b1.right = iArr[0] + view.getWidth();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(View view, int i11) {
        if (this.f52255b.f59439p4.get()) {
            view.setSystemUiVisibility(5894);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(DialogInterface dialogInterface) {
        this.f52286x2.setValue(Boolean.FALSE);
        this.V1.setTranslationX(0.0f);
        this.V1.setTranslationY(0.0f);
        this.f52264i1 = -1;
        this.f52273p1 = -1;
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    protected void Dd() {
        if (this.f52255b.f59442r != null) {
            uo.f.e(this.f52258c.j0());
        }
        String str = this.f52255b.f59442r;
        if (str != null) {
            this.f52243r4.onNext(str);
        }
        if (this.f52258c.f0()) {
            TSnackbar tSnackbarB = TSnackbar.B(this, R.string.multi_live_debut_hint, 3000);
            tSnackbarB.K(Color.parseColor("#4CA6FF"));
            if (getContext() != null) {
                tSnackbarB.H(getContext().getResources().getDrawable(R.mipmap.close_white), null);
            }
            tSnackbarB.O();
        }
        LiveMediaAPI.keepDoubleTalk(this.f52258c.j0());
        boolean z11 = this.f52258c.f59193g.get();
        ng();
        this.f52258c.n1();
        this.f52283w.n();
        int i11 = this.X - 1;
        MultiLiveVideoViewModel multiLiveVideoViewModel = this.f52258c;
        this.f52284x = i11 * multiLiveVideoViewModel.f59190d;
        int iIntValue = ((Integer) g80.i.f(multiLiveVideoViewModel.f59191e, 0)).intValue();
        if (z11) {
            int i12 = this.f52284x;
            if (iIntValue > i12 && iIntValue - i12 < 4) {
                this.f52284x = iIntValue;
            }
        }
        boolean z12 = !z11;
        if (z12) {
            if (this.f52254a) {
                this.f52284x = ((this.f52284x / 4) * 4) + 3;
            }
            Iterator<String> it = this.f52262g.iterator();
            while (it.hasNext()) {
                LiveMediaAPI.setDetectRegionOption(it.next(), false);
            }
        }
        MultiLiveVideoViewModel multiLiveVideoViewModel2 = this.f52258c;
        multiLiveVideoViewModel2.f59190d = z12 ? 4 : 1;
        multiLiveVideoViewModel2.f59193g.set(z12);
        this.f52255b.f59444s.postValue(this.f52258c.j0());
        this.f52279v.d(z12 ? 4 : 1);
        this.f52287y = true;
        c cVar = new c(getContext(), z12 ? 2 : 1, 0, false, iIntValue);
        this.A = cVar;
        this.f52278s.f33579g.setLayoutManager(cVar);
    }

    protected void Eh() {
        if (this.f52262g.get(this.f52272p0) != null && !this.f52262g.get(this.f52272p0).equals(this.f52263i) && qh()) {
            if (getContext() != null) {
                this.f52265i2.setBackground(ContextCompat.getDrawable(getContext(), 2131232459));
            }
            this.f52257b2.setVisibility(4);
            return;
        }
        this.f52265i2.setBackground(null);
        this.f52257b2.setVisibility(0);
        if (this.f52258c.f59193g.get()) {
            int iOh = oh();
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f52257b2.getLayoutParams();
            if (iOh == -1) {
                if (this.f52254a) {
                    int marginStart = layoutParams.getMarginStart();
                    Rect rect = this.M1;
                    int i11 = rect.right;
                    if (marginStart == i11 && ((ViewGroup.MarginLayoutParams) layoutParams).topMargin == rect.top) {
                        return;
                    }
                    layoutParams.setMarginStart(i11);
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.M1.top;
                    this.f52257b2.setLayoutParams(layoutParams);
                    return;
                }
                int marginStart2 = layoutParams.getMarginStart();
                Rect rect2 = this.M1;
                int i12 = rect2.left;
                if (marginStart2 == i12 && ((ViewGroup.MarginLayoutParams) layoutParams).topMargin == rect2.top) {
                    return;
                }
                layoutParams.setMarginStart(i12);
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.M1.top;
                this.f52257b2.setLayoutParams(layoutParams);
                return;
            }
            Rect rect3 = this.f52285x1[iOh & 3];
            Rect rect4 = this.M1;
            int i13 = rect4.left;
            int i14 = rect3.left;
            Rect rect5 = this.f52256b1;
            int i15 = i13 + (i14 - rect5.left);
            int i16 = rect4.top + (rect3.top - rect5.top);
            if (this.f52254a) {
                if (layoutParams.getMarginStart() == i15 && ((ViewGroup.MarginLayoutParams) layoutParams).topMargin == i16) {
                    return;
                }
                layoutParams.setMarginStart((rect3.width() * 2) - rect3.right);
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i16;
                this.f52257b2.setLayoutParams(layoutParams);
                return;
            }
            if (layoutParams.getMarginStart() == i15 && ((ViewGroup.MarginLayoutParams) layoutParams).topMargin == i16) {
                return;
            }
            layoutParams.setMarginStart(i15);
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i16;
            this.f52257b2.setLayoutParams(layoutParams);
        }
    }

    protected void Fh() {
        int iFindFirstVisibleItemPosition = this.A.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.A.findLastVisibleItemPosition();
        int iIntValue = ((Integer) g80.i.f(this.f52258c.f59191e, 0)).intValue();
        if (iFindFirstVisibleItemPosition != -1) {
            if (iFindFirstVisibleItemPosition > iIntValue || iIntValue > iFindLastVisibleItemPosition) {
                for (int i11 = iFindFirstVisibleItemPosition; i11 <= iFindLastVisibleItemPosition; i11++) {
                    if (!TextUtils.isEmpty(this.f52258c.f59192f.get(i11))) {
                        this.f52258c.f59191e.setValue(Integer.valueOf(i11));
                        return;
                    }
                }
                if (g80.i.c(this.f52258c.f59191e, Integer.valueOf(iFindFirstVisibleItemPosition))) {
                    return;
                }
                this.f52258c.f59191e.setValue(Integer.valueOf(iFindFirstVisibleItemPosition));
            }
        }
    }

    protected void Gh() {
        boolean z11;
        boolean z12 = this.f52258c.f59193g.get();
        int i11 = z12 ? 8 : 32;
        boolean z13 = true;
        if (this.Y != i11) {
            this.Y = i11;
            z11 = true;
        } else {
            z11 = false;
        }
        int iFindFirstVisibleItemPosition = this.A.findFirstVisibleItemPosition();
        if (!z12 || (iFindFirstVisibleItemPosition & 3) <= 1) {
            int i12 = (iFindFirstVisibleItemPosition / this.f52258c.f59190d) + 1;
            if (this.X != i12) {
                this.X = i12;
            } else {
                z13 = z11;
            }
            if (z13) {
                this.f52278s.f33580i.setText(nh());
            }
        }
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    protected void Ld() {
        lh();
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    protected void Od() {
        lh();
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    @SuppressLint({"ClickableViewAccessibility"})
    protected void Xf() {
        if (this.f52261f.A.get()) {
            return;
        }
        this.f52268n4 = MicrophoneControlDialogFragment.pd(this.f52255b.f59439p4.get());
        Context context = getContext();
        if (context != null) {
            if (this.f52255b.f59439p4.get()) {
                this.f52268n4.Rc(this.f52278s.f33574b.f37137d, wb0.a.a(context, 27.0f), -wb0.a.a(context, 6.0f));
            } else {
                this.f52268n4.Rc(this.f52278s.f33583p.f37616p, wb0.a.a(context, 74.0f), -wb0.a.a(context, 36.0f));
            }
        }
        ph();
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    @SuppressLint({"ClickableViewAccessibility"})
    protected void ag() {
        if (getContext() == null) {
            return;
        }
        Dialog dialog = this.f52288y1;
        if (dialog == null) {
            Dialog dialog2 = new Dialog(getContext(), R.style.LiveDragDialog);
            this.f52288y1 = dialog2;
            dialog2.setContentView(R.layout.dialog_multi_live_drag);
            Vf(this.f52288y1);
            DialogMultiLiveDragBinding dialogMultiLiveDragBinding = (DialogMultiLiveDragBinding) DataBindingUtil.bind(this.f52288y1.findViewById(R.id.container));
            if (dialogMultiLiveDragBinding != null) {
                dialogMultiLiveDragBinding.setLifecycleOwner(this);
                dialogMultiLiveDragBinding.d(this.f52281v2);
            }
            ImageView imageView = (ImageView) this.f52288y1.findViewById(R.id.multi_live_bin);
            this.f52265i2 = imageView;
            imageView.setImageResource(2131232110);
            this.f52288y1.findViewById(R.id.container).setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.f1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f52568a.Bh(view, motionEvent);
                }
            });
            this.f52257b2 = this.f52288y1.findViewById(R.id.position_trend_frame);
            this.V1 = (ImageView) this.f52288y1.findViewById(R.id.image);
            this.f52288y1.setCanceledOnTouchOutside(false);
            this.f52288y1.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.u0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.f52745a.zh(dialogInterface);
                }
            });
            this.f52288y1.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.tplink.iot.view.ipcamera.play.v0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    this.f52751a.Ah(dialogInterface);
                }
            });
        } else {
            Vf(dialog);
        }
        this.f52288y1.show();
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    protected void cg(Bitmap bitmap) {
        View viewFindViewWithTag;
        if (getContext() == null || bitmap == null) {
            return;
        }
        Dialog dialog = this.f52288y1;
        if ((dialog == null || !dialog.isShowing()) && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            this.f52271p = bitmap;
            if (this.f52276q == null) {
                this.f52276q = new Rect();
                View viewFindViewById = requireActivity().findViewById(R.id.video_control_panel_root_view);
                if (viewFindViewById == null || (viewFindViewWithTag = viewFindViewById.findViewWithTag(5)) == null) {
                    return;
                }
                int[] iArr = new int[2];
                viewFindViewWithTag.getLocationOnScreen(iArr);
                Rect rect = this.f52276q;
                int i11 = iArr[0];
                rect.left = i11;
                rect.top = iArr[1];
                rect.right = i11 + viewFindViewWithTag.getWidth();
                Rect rect2 = this.f52276q;
                rect2.bottom = rect2.top + viewFindViewWithTag.getHeight();
            }
            View viewFindViewByPosition = this.A.findViewByPosition(this.f52258c.f59192f.indexOf(this.f52258c.j0()));
            if (viewFindViewByPosition == null) {
                return;
            }
            int[] iArr2 = new int[2];
            viewFindViewByPosition.getLocationOnScreen(iArr2);
            Rect rect3 = this.f52277r;
            int i12 = iArr2[0];
            rect3.left = i12;
            rect3.top = iArr2[1];
            rect3.right = i12 + viewFindViewByPosition.getWidth();
            Rect rect4 = this.f52277r;
            rect4.bottom = rect4.top + viewFindViewByPosition.getHeight();
            if (this.f52266k == null) {
                Dialog dialog2 = new Dialog(getContext(), R.style.LiveDragDialog);
                this.f52266k = dialog2;
                dialog2.setContentView(R.layout.dialog_multi_live_screen_shot);
                Vf(this.f52266k);
                this.f52266k.setCancelable(false);
                ImageView imageView = (ImageView) this.f52266k.findViewById(R.id.screen_shot);
                this.f52269o = imageView;
                imageView.setPivotX(0.0f);
                this.f52269o.setPivotY(0.0f);
                Window window = this.f52266k.getWindow();
                if (window == null) {
                    return;
                }
                window.setDimAmount(0.2f);
                Rect rect5 = new Rect();
                window.getDecorView().getWindowVisibleDisplayFrame(rect5);
                final int i13 = rect5.top;
                this.f52266k.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.tplink.iot.view.ipcamera.play.b1
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        this.f52501a.Dh(i13, dialogInterface);
                    }
                });
            }
            this.f52266k.show();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    protected void dg() {
        if (this.f52261f.A.get()) {
            return;
        }
        this.f52268n4 = VolumeControlDialogFragment.pd(true);
        Context context = getContext();
        if (context != null) {
            this.f52268n4.Rc(this.f52278s.f33574b.f37139f, -wb0.a.a(context, 10.0f), -wb0.a.a(context, 6.0f));
            ph();
        }
    }

    protected void ih() {
        int iOh;
        if (!TextUtils.equals(this.f52262g.get(this.f52272p0), this.f52263i) && qh()) {
            this.f52262g.set(this.f52272p0, null);
            this.f52283w.notifyItemChanged(this.f52272p0);
            if (this.f52258c.f59193g.get()) {
                MultiLiveVideoViewModel multiLiveVideoViewModel = this.f52258c;
                int i11 = multiLiveVideoViewModel.f59200o;
                this.f52284x = i11;
                multiLiveVideoViewModel.f59191e.setValue(Integer.valueOf(i11));
            } else {
                int i12 = this.f52258c.f59200o;
                this.f52284x = i12;
                this.A.scrollToPosition(i12);
            }
            this.f52278s.f33579g.invalidateItemDecorations();
            return;
        }
        if (!this.f52258c.f59193g.get() || (iOh = oh()) == -1) {
            return;
        }
        String str = this.f52262g.get(this.f52272p0);
        String str2 = this.f52262g.get(iOh);
        this.f52262g.set(iOh, str);
        this.f52262g.set(this.f52272p0, str2);
        this.f52284x = this.f52258c.m0(iOh);
        this.f52258c.f59191e.setValue(Integer.valueOf(iOh));
        this.f52283w.s();
        if ((iOh & 3) == 0) {
            this.A.scrollToPositionWithOffset(this.f52284x, 0);
        } else {
            this.A.scrollToPosition(this.f52284x);
        }
        this.f52278s.f33579g.invalidateItemDecorations();
    }

    protected void kh(MotionEvent motionEvent) {
        this.f52258c.g0();
        Dialog dialog = this.f52288y1;
        if (dialog == null || !dialog.isShowing() || this.V1 == null) {
            return;
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                if (this.f52264i1 == -1) {
                    this.f52264i1 = (int) motionEvent.getRawX();
                    this.f52273p1 = (int) motionEvent.getRawY();
                    return;
                }
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int i11 = rawX - this.f52264i1;
                int i12 = rawY - this.f52273p1;
                ImageView imageView = this.V1;
                imageView.setTranslationX(imageView.getTranslationX() + i11);
                ImageView imageView2 = this.V1;
                imageView2.setTranslationY(imageView2.getTranslationY() + i12);
                this.f52264i1 = rawX;
                this.f52273p1 = rawY;
                Eh();
                return;
            }
            if (action != 3) {
                return;
            }
        }
        ih();
        Dialog dialog2 = this.f52288y1;
        if (dialog2 == null || !dialog2.isShowing()) {
            return;
        }
        this.f52288y1.dismiss();
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    @SuppressLint({"ClickableViewAccessibility"})
    protected void le() {
        this.f52278s.f33580i.setText(this.f52254a ? "<   ٠١/٣٢   >" : "<   01/32   >");
        this.f52278s.f33579g.addOnScrollListener(new d());
        this.f52278s.f33580i.setOnTouchListener(new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.d1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f52520a.uh(view, motionEvent);
            }
        });
        this.f52278s.f33580i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52558a.vh(view);
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    protected void ng() {
        for (int i11 = 0; i11 < 32; i11 += 4) {
            int i12 = i11 + 1;
            String str = this.f52262g.get(i12);
            int i13 = i11 + 2;
            String str2 = this.f52262g.get(i13);
            if (str != null || str2 != null) {
                this.f52262g.set(i12, str2);
                this.f52262g.set(i13, str);
            }
        }
    }

    protected String nh() {
        Formatter formatter = new Formatter();
        formatter.format("<   %02d/%02d   >", Integer.valueOf(this.X), Integer.valueOf(this.Y));
        return formatter.toString();
    }

    protected int oh() {
        Rect rectSd = Sd(this.V1);
        int i11 = this.f52280v1;
        int iM0 = this.f52258c.m0(this.f52272p0);
        if (this.f52285x1 == null) {
            return -1;
        }
        int i12 = -1;
        for (int i13 = 0; i13 < 4; i13++) {
            int iJh = jh(this.f52285x1[i13], rectSd);
            if (iJh > i11) {
                i12 = iM0 + i13;
                i11 = iJh;
            }
        }
        if (this.f52272p0 == i12) {
            return -1;
        }
        return i12;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        GridLayoutManager gridLayoutManager;
        super.onConfigurationChanged(configuration);
        if (g80.i.b(this.f52255b.f59424f, R.string.live_video_change_resolutions_tips)) {
            this.f52255b.f59424f.setValue(new p20.a<>(""));
        }
        if (getActivity() != null && (gridLayoutManager = this.A) != null) {
            int iFindLastVisibleItemPosition = this.A.findLastVisibleItemPosition();
            boolean zE = com.tplink.iot.Utils.j.e(getActivity());
            qb0.a.b("CameraScreen hasCutout: " + zE);
            if (configuration.orientation == 2 && zE) {
                this.H = this.f52290z.getHeight() - wb0.a.f(getActivity());
            } else {
                this.H = this.f52290z.getHeight();
            }
            this.B = (int) (this.H / 2.0f);
            boolean z11 = this.f52258c.f59193g.get();
            for (int iFindFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition; iFindFirstVisibleItemPosition++) {
                View viewFindViewByPosition = this.A.findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition != null) {
                    viewFindViewByPosition.getLayoutParams().width = z11 ? this.B : this.H;
                }
            }
            this.A.setInitialPrefetchItemCount(0);
            this.A.setItemPrefetchEnabled(false);
            this.f52278s.f33579g.setItemViewCacheSize(0);
            this.A.setInitialPrefetchItemCount(2);
            this.A.setItemPrefetchEnabled(true);
            this.f52278s.f33579g.setItemViewCacheSize(2);
        }
        rh(configuration.orientation == 2);
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        je();
        if (getActivity() != null) {
            final View decorView = getActivity().getWindow().getDecorView();
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.tplink.iot.view.ipcamera.play.a1
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public final void onSystemUiVisibilityChange(int i11) {
                    this.f52490a.yh(decorView, i11);
                }
            });
        }
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        initView();
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        mh(this.A, this.f52258c.f59193g.get() ? this.B : this.H);
        LiveMediaAPI.bindRecordingVariable(this.f52258c.f59215x1);
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (LiveMediaAPI.getRecordingObservable() == this.f52258c.f59215x1) {
            LiveMediaAPI.bindRecordingVariable(null);
        }
    }

    protected boolean qh() {
        Rect rectSd = Sd(this.f52265i2);
        Rect rectSd2 = Sd(this.V1);
        return rectSd != null && rectSd2 != null && rectSd2.contains(rectSd) && Math.abs(rectSd.top - rectSd2.top) > rectSd.height() / 2;
    }

    @Override // com.tplink.iot.view.ipcamera.play.MultiLiveBaseFragment
    protected void yg(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        if (arrayList.size() > 0 || arrayList2.size() > 0) {
            if (this.f52258c.f59193g.get()) {
                ng();
                int i11 = this.W;
                int i12 = i11 & 3;
                if (i12 == 2) {
                    i11--;
                } else if (i12 == 1) {
                    i11++;
                }
                this.f52258c.t1(arrayList, arrayList2, i11);
                ng();
            } else {
                this.f52258c.t1(arrayList, arrayList2, this.W);
            }
            if (arrayList.size() > 0) {
                this.f52258c.f59191e.setValue(Integer.valueOf(this.W));
            }
            this.f52284x = this.f52258c.m0(this.W);
            this.f52283w.s();
            this.A.scrollToPositionWithOffset(this.f52284x, 0);
        }
    }
}
