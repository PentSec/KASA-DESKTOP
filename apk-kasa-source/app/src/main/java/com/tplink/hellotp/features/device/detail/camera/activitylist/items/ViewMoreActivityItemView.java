package com.tplink.hellotp.features.device.detail.camera.activitylist.items;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.c;
import com.bumptech.glide.load.resource.bitmap.j;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.features.kasacare.planview.KasaCarePlanViewActivity;
import com.tplink.hellotp.ui.ImageTransformation.RoundedCornersTransformation;
import com.tplink.hellotp.ui.dialog.appstyle.AppStyleDialogFragment;
import com.tplink.hellotp.util.a0;
import nf0.b;
import u7.h;
import u7.i;
import u7.p;
import ub.d;

/* JADX INFO: loaded from: classes3.dex */
public class ViewMoreActivityItemView extends ConstraintLayout implements ub.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f12794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f12795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RoundedCornersTransformation f12796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f12797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f12798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ub.b f12799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f12800g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ViewMoreActivityItemView.this.f12798e == null) {
                return;
            }
            if (ViewMoreActivityItemView.this.f12798e.i()) {
                ViewMoreActivityItemView.this.K();
                return;
            }
            Intent intentQh = KasaCarePlanViewActivity.qh(ViewMoreActivityItemView.this.getContext(), ViewMoreActivityItemView.this.f12798e.a(), "CameraStorage");
            if (ViewMoreActivityItemView.this.f12799f != null) {
                ViewMoreActivityItemView.this.f12799f.startActivity(intentQh);
            }
        }
    }

    public ViewMoreActivityItemView(Context context) {
        super(context);
        this.f12800g = new a();
    }

    private void E() {
        d dVar = this.f12798e;
        if (dVar == null) {
            return;
        }
        if (dVar.i()) {
            this.f12795b.setImageResource(h.ic_activity_normal);
        } else {
            this.f12795b.setImageResource(h.ic_view_more_lock);
        }
    }

    private void G() {
        if (this.f12798e == null || getContext() == null) {
            return;
        }
        zd0.a aVarS = zd0.a.s(getContext());
        int iA = m1.a.a(96.0f, getResources());
        c.u(getContext().getApplicationContext()).v(ActivityEventHelper.a(this.f12798e.h(), aVarS.Y())).f0(iA, iA).u0(new j(), this.f12797d, this.f12796c).I0(this.f12794a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        Resources resources = getResources();
        if (resources == null) {
            return;
        }
        AppStyleDialogFragment appStyleDialogFragmentTc = AppStyleDialogFragment.Tc(new com.tplink.hellotp.ui.dialog.appstyle.a().c(resources.getString(p.camera_detail_view_more)).b(resources.getString(p.button_got_it)).e(h.ac_tutorial).f(u7.j.dialog_camera_detail_events_view_more).g(resources.getString(p.camera_detail_view_more_dialog_text)).a());
        ub.b bVar = this.f12799f;
        if (bVar != null) {
            bVar.x(appStyleDialogFragmentTc, appStyleDialogFragmentTc.getTag());
        }
    }

    @Override // ub.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void c(d dVar) {
        this.f12798e = dVar;
        G();
        E();
        setOnClickListener(this.f12800g);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f12794a = (ImageView) findViewById(i.view_more_image_view);
        this.f12795b = (ImageView) findViewById(i.view_more_icon_view);
        getContext();
        this.f12797d = new b(10);
        this.f12796c = new RoundedCornersTransformation(getContext(), a0.e(2), 0);
    }

    @Override // ub.a
    public void setItemViewDelegate(ub.b bVar) {
        this.f12799f = bVar;
    }

    public d getViewModel() {
        return this.f12798e;
    }

    public ViewMoreActivityItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12800g = new a();
    }

    public ViewMoreActivityItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f12800g = new a();
    }
}
