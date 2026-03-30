package com.tplink.iot.devicefeature.matter.view;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.tplink.kasa_android.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import yf0.p;

/* JADX INFO: compiled from: MatterBindToMatterFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/graphics/Bitmap;", "bitmap", "", "isSuccess", "Lpf0/j;", "invoke", "(Landroid/graphics/Bitmap;Z)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MatterBindToMatterFragment$saveSetupCodePicture$1 extends Lambda implements p<Bitmap, Boolean, pf0.j> {
    final /* synthetic */ String $filename;
    final /* synthetic */ MatterBindToMatterFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MatterBindToMatterFragment$saveSetupCodePicture$1(MatterBindToMatterFragment matterBindToMatterFragment, String str) {
        super(2);
        this.this$0 = matterBindToMatterFragment;
        this.$filename = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(MatterBindToMatterFragment this$0, Bitmap bitmap, String filename, final ze0.b emitter) throws IOException {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(filename, "$filename");
        kotlin.jvm.internal.j.h(emitter, "emitter");
        Context contextRequireContext = this$0.requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        com.tplink.iot.devicefeature.matter.utils.b.f(contextRequireContext, bitmap, filename, "matter", 0, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment$saveSetupCodePicture$1$1$1
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                emitter.onComplete();
            }
        }, new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment$saveSetupCodePicture$1$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                kotlin.jvm.internal.j.h(it, "it");
                emitter.onError(it);
            }
        }, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(MatterBindToMatterFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.qf(false);
        com.tplink.iot.Utils.extension.l.j();
        String string = this$0.getString(R.string.memory_record_save_success);
        kotlin.jvm.internal.j.g(string, "getString(R.string.memory_record_save_success)");
        this$0.De(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ pf0.j mo6invoke(Bitmap bitmap, Boolean bool) {
        invoke(bitmap, bool.booleanValue());
        return pf0.j.f86523a;
    }

    public final void invoke(final Bitmap bitmap, boolean z11) {
        if (!z11 || bitmap == null) {
            this.this$0.qf(false);
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                com.tplink.iot.Utils.extension.l.t(activity, "", null, 2, null);
                return;
            }
            return;
        }
        final MatterBindToMatterFragment matterBindToMatterFragment = this.this$0;
        final String str = this.$filename;
        ze0.a aVarU = ze0.a.g(new ze0.d() { // from class: com.tplink.iot.devicefeature.matter.view.g
            @Override // ze0.d
            public final void a(ze0.b bVar) throws IOException {
                MatterBindToMatterFragment$saveSetupCodePicture$1.d(matterBindToMatterFragment, bitmap, str, bVar);
            }
        }).G(jf0.a.c()).u(bf0.a.a());
        final MatterBindToMatterFragment matterBindToMatterFragment2 = this.this$0;
        ze0.a aVarL = aVarU.l(new df0.a() { // from class: com.tplink.iot.devicefeature.matter.view.h
            @Override // df0.a
            public final void run() {
                MatterBindToMatterFragment$saveSetupCodePicture$1.e(matterBindToMatterFragment2);
            }
        });
        final MatterBindToMatterFragment matterBindToMatterFragment3 = this.this$0;
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devicefeature.matter.view.MatterBindToMatterFragment$saveSetupCodePicture$1.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                matterBindToMatterFragment3.qf(false);
                FragmentActivity activity2 = matterBindToMatterFragment3.getActivity();
                if (activity2 != null) {
                    com.tplink.iot.Utils.extension.l.t(activity2, "", null, 2, null);
                }
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devicefeature.matter.view.i
            @Override // df0.g
            public final void accept(Object obj) {
                MatterBindToMatterFragment$saveSetupCodePicture$1.f(lVar, obj);
            }
        }).C();
    }
}
