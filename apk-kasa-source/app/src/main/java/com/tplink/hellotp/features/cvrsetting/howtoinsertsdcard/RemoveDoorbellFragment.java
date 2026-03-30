package com.tplink.hellotp.features.cvrsetting.howtoinsertsdcard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.cvrsetting.howtoinsertsdcard.RemoveDoorbellFragment;
import com.tplink.hellotp.fragment.TPFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pn.d;
import u7.h;
import u7.p;
import xk.a;
import xk.b;

/* JADX INFO: compiled from: RemoveDoorbellFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0002\u001b\u001cB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lpn/d;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "Lpf0/j;", "onViewCreated", "", "onBackPressed", "Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment$b;", "f", "Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment$b;", "getListener", "()Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment$b;", "Dd", "(Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment$b;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "()V", "i", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RemoveDoorbellFragment extends TPFragment implements d {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f12526k = "RemoveDoorbellFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f12528g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.cvrsetting.howtoinsertsdcard.RemoveDoorbellFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RemoveDoorbellFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment$a;", "", "Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment;", "b", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "ANIMATION_PATH", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return RemoveDoorbellFragment.f12526k;
        }

        public final RemoveDoorbellFragment b(b listener) {
            j.h(listener, "listener");
            RemoveDoorbellFragment removeDoorbellFragment = new RemoveDoorbellFragment();
            removeDoorbellFragment.Dd(listener);
            return removeDoorbellFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RemoveDoorbellFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/howtoinsertsdcard/RemoveDoorbellFragment$b;", "", "Lpf0/j;", "v9", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void v9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(RemoveDoorbellFragment this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.v9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(RemoveDoorbellFragment this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public final void Dd(b bVar) {
        this.listener = bVar;
    }

    public void _$_clearFindViewByIdCache() {
        this.f12528g.clear();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(u7.j.fragment_common_page_multi_layer_template, container, false);
        viewInflate.setFocusable(true);
        viewInflate.setClickable(true);
        return viewInflate;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        new a(view).d(new b.C0802b().f0(getString(p.kd_install_guide_remove_doorbell_title)).c0(getString(p.kd_install_guide_remove_doorbell_message)).F("lottie/installguide/camera/doorbell/remove_doorbell.json").V(getString(p.button_next)).T(new View.OnClickListener() { // from class: ta.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RemoveDoorbellFragment.Ad(this.f90039a, view2);
            }
        }).S(h.ic_arrow_back).R(new View.OnClickListener() { // from class: ta.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RemoveDoorbellFragment.Cd(this.f90040a, view2);
            }
        }).E());
    }
}
