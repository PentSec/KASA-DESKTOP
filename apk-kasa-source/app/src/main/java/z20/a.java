package z20;

import cl0.k;
import cl0.o;
import cl0.t;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.PassThroughRequestData;
import com.tplink.libtapocameranetwork.model.PassThroughResponseData;
import com.tplink.libtapocameranetwork.model.Response;
import ze0.q;

/* JADX INFO: compiled from: CloudAccessApi.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @k({"signature-required:true"})
    @o("/api/v2/common/passthrough")
    q<Response<PassThroughResponseData<Response<MultipleResponse>>>> a(@t("token") String str, @cl0.a PassThroughRequestData passThroughRequestData);
}
