package com.tplink.iot.view.ipcamera.play;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerConstraintLayout;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class CameraAudioDialogFragment extends AppCompatDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f52132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f52133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected DialogInterface.OnDismissListener f52134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f52135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected View.OnTouchListener f52136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected TouchListenerConstraintLayout f52137f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected TalkViewModel f52141o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected io.reactivex.disposables.b f52142p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f52138g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f52139i = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f52140k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @SuppressLint({"ClickableViewAccessibility"})
    protected View.OnTouchListener f52143q = new View.OnTouchListener() { // from class: com.tplink.iot.view.ipcamera.play.a
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.f52488a.Wc(view, motionEvent);
        }
    };

    private void Vc(Window window) {
        window.setFlags(1024, 1024);
        window.getDecorView().setSystemUiVisibility(2566);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Wc(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
            return false;
        }
        cd();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yc(Window window, DialogInterface dialogInterface) {
        window.clearFlags(8);
        Vc(window);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(Long l11) throws Exception {
        TalkViewModel talkViewModel = this.f52141o;
        if (talkViewModel != null) {
            talkViewModel.Z();
        }
    }

    public void Rc(View view, int i11, int i12) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f52139i = iArr[0] + i11 + view.getWidth();
        this.f52140k = iArr[1] + i12;
    }

    public void Tc(View view, int i11, int i12) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f52139i = iArr[0] + i11 + view.getWidth();
        this.f52138g = iArr[1] + i12;
    }

    public void Uc(boolean z11) {
        if (this.f52135d) {
            return;
        }
        this.f52133b = z11;
        dismissAllowingStateLoss();
    }

    protected void cd() {
        io.reactivex.disposables.b bVar = this.f52142p;
        if (bVar != null && !bVar.isDisposed()) {
            this.f52142p.dispose();
        }
        this.f52142p = ze0.q.f1(1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52509a.Zc((Long) obj);
            }
        });
    }

    public void gd(View.OnTouchListener onTouchListener) {
        this.f52136e = onTouchListener;
        TouchListenerConstraintLayout touchListenerConstraintLayout = this.f52137f;
        if (touchListenerConstraintLayout != null) {
            touchListenerConstraintLayout.setDispatchEventListener(onTouchListener);
        }
    }

    public void jd(DialogInterface.OnDismissListener onDismissListener) {
        this.f52134c = onDismissListener;
    }

    protected void kd(TouchListenerConstraintLayout touchListenerConstraintLayout) {
        this.f52137f = touchListenerConstraintLayout;
        View.OnTouchListener onTouchListener = this.f52136e;
        if (onTouchListener != null) {
            touchListenerConstraintLayout.setDispatchEventListener(onTouchListener);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            this.f52141o = (TalkViewModel) ViewModelProviders.of(getActivity()).get(TalkViewModel.class);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        io.reactivex.disposables.b bVar;
        super.onDestroyView();
        if (!this.f52133b && (bVar = this.f52142p) != null && !bVar.isDisposed()) {
            this.f52142p.dispose();
        }
        TalkViewModel talkViewModel = this.f52141o;
        if (talkViewModel != null) {
            talkViewModel.Z();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f52135d) {
            return;
        }
        this.f52135d = true;
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f52134c;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        final Window window;
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        Objects.requireNonNull(arguments);
        this.f52132a = arguments.getBoolean("isFullScreen");
        if (getDialog() == null || !this.f52132a || (window = getDialog().getWindow()) == null) {
            return;
        }
        window.addFlags(8);
        getDialog().setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.tplink.iot.view.ipcamera.play.b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f52498a.Yc(window, dialogInterface);
            }
        });
    }
}
