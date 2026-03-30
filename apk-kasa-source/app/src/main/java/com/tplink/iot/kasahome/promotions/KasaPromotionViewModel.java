package com.tplink.iot.kasahome.promotions;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.hellotp.data.appsetting.PromotionLastViewed;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import kotlinx.coroutines.j0;
import ul.c;
import ul.d;
import x7.i;

/* JADX INFO: loaded from: classes4.dex */
public class KasaPromotionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f45733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediatorLiveData<Boolean> f45734b;

    class a extends mo.a {
        a(b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            PromotionLastViewed promotionLastViewed = (PromotionLastViewed) com.tplink.hellotp.data.appsetting.b.b(iOTResponse, PromotionLastViewed.class);
            if (promotionLastViewed != null) {
                KasaPromotionViewModel.this.f45733a.O0(promotionLastViewed.getLastViewed());
            } else {
                KasaPromotionViewModel.this.f45733a.O0(ul.b.f90934f.longValue());
            }
            KasaPromotionViewModel.this.f45734b.postValue(Boolean.TRUE);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            qb0.a.f("KasaPromotionViewModel", r.d(iOTResponse.getException()));
            KasaPromotionViewModel.this.f45733a.O0(ul.b.f90933e.longValue());
            KasaPromotionViewModel.this.f45734b.postValue(Boolean.TRUE);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            qb0.a.f("KasaPromotionViewModel", "onFailed " + iOTResponse.getMsg());
            if (Utils.J(iOTResponse.getErrorCode(), 0) == -99402) {
                KasaPromotionViewModel.this.f45733a.O0(ul.b.f90934f.longValue());
            } else {
                KasaPromotionViewModel.this.f45733a.O0(ul.b.f90933e.longValue());
            }
            KasaPromotionViewModel.this.f45734b.postValue(Boolean.TRUE);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
        }
    }

    public KasaPromotionViewModel(@NonNull Application application) {
        super(application);
        this.f45734b = new MediatorLiveData<>();
        j0 j0VarD = io.b.d(io.b.c());
        c cVar = (c) i.u().h().get(c.class);
        this.f45733a = cVar;
        cVar.c(j0VarD);
    }

    public void q() {
        this.f45733a.N0().c(new a(b.a().f()));
    }

    public MediatorLiveData<Boolean> r() {
        return this.f45734b;
    }

    public boolean s(Context context) {
        return d.b(context);
    }

    public void t() {
        this.f45733a.Q0(System.currentTimeMillis());
    }
}
