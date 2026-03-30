package com.tplink.hellotp.features.device.detail.base;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.detail.base.a;
import com.tplink.hellotp.features.devicesettings.base.DeviceSettingActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import rb.b;
import rb.c;
import rb.d;
import rb.f;
import u7.i;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDetailFragment<V extends d, P extends c<V>> extends AbstractMvpFragment<V, P> implements f, d, View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected DeviceContext f12739i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected com.tplink.hellotp.features.device.detail.base.a f12740k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f12741o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f12742p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected ImageView f12743q;

    protected static class a extends a.AsyncTaskC0247a {
        a(com.tplink.hellotp.features.device.detail.base.a aVar) {
            super(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(StateListDrawable stateListDrawable) {
            super.onPostExecute(stateListDrawable);
            Fragment fragmentB = b();
            if (fragmentB instanceof AbstractDetailFragment) {
                ((AbstractDetailFragment) fragmentB).Ed(stateListDrawable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed(Drawable drawable) {
        if (drawable != null && this.f21519c) {
            Od();
            this.f12743q.setImageDrawable(drawable);
        }
    }

    private void Gd() {
        TextView textView = this.f12741o;
        if (textView == null) {
            return;
        }
        textView.setText(this.f12739i.getDeviceAlias());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public P i1() {
        return new b(zd0.a.s(getContext()), (com.tplink.hellotp.domain.device.common.c) this.f21517a.h().get(com.tplink.hellotp.domain.device.common.c.class));
    }

    @Override // rb.d
    public void E1(DeviceContext deviceContext) {
        this.f12739i = deviceContext;
        Gd();
    }

    protected void Ld() {
        if (getPresenter() != null) {
            getPresenter().P1(this.f12739i);
        }
    }

    protected abstract void Od();

    @Override // on.b
    public void X() {
        Gd();
        new a(this.f12740k).execute(this.f12739i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.image_nav_action_icon) {
            DeviceSettingActivity.Ah(getActivity(), this.f12739i, q.AppTheme2);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tplink.hellotp.features.device.detail.base.a aVar = new com.tplink.hellotp.features.device.detail.base.a(this);
        this.f12740k = aVar;
        this.f12739i = aVar.d();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Ld();
        X();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(i.image_nav_action_icon);
        this.f12742p = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        ImageView imageView = (ImageView) view.findViewById(i.svg_image_view);
        this.f12743q = imageView;
        if (imageView == null) {
            this.f12743q = (ImageView) view.findViewById(i.image_device_background);
        }
        this.f12741o = (TextView) view.findViewById(i.text_title);
    }
}
