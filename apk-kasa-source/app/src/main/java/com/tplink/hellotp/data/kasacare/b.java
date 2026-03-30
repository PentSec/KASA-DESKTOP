package com.tplink.hellotp.data.kasacare;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import java.util.List;
import kotlin.Metadata;
import pf0.j;

/* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&J'\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&J\u0013\u0010\u0010\u001a\u00020\u000fH¦@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\nH&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/b;", "Ll8/b;", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "", "Lcom/tplinkra/camera/impl/IsFreeCloudStorageSupportedResponse;", "m0", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "h0", "", "deviceId", "o", "(Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", ExifInterface.LATITUDE_SOUTH, "Lpf0/j;", "a", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "x0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends l8.b {

    /* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(b bVar, String str, CachePolicy.Type type, kotlin.coroutines.c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeviceFreeCloudStorageInfo");
            }
            if ((i11 & 2) != 0) {
                type = CachePolicy.Type.CACHE_FIRST;
            }
            return bVar.o(str, type, cVar);
        }

        public static /* synthetic */ Object b(b bVar, CachePolicy.Type type, kotlin.coroutines.c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listFreeCloudStorageInfo");
            }
            if ((i11 & 1) != 0) {
                type = CachePolicy.Type.CACHE_FIRST;
            }
            return bVar.m0(type, cVar);
        }
    }

    p000do.b<IsFreeCloudStorageSupportedResponse> S(String deviceId, CachePolicy.Type cachePolicyType);

    Object a(kotlin.coroutines.c<? super j> cVar);

    p000do.b<List<IsFreeCloudStorageSupportedResponse>> h0(CachePolicy.Type cachePolicyType);

    Object m0(CachePolicy.Type type, kotlin.coroutines.c<? super List<? extends IsFreeCloudStorageSupportedResponse>> cVar);

    Object o(String str, CachePolicy.Type type, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse> cVar);

    IsFreeCloudStorageSupportedResponse x0(String deviceId);
}
