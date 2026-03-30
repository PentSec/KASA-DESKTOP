package com.tplink.hellotp.data.cvr.cvrstatus;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.c;
import l8.b;

/* JADX INFO: compiled from: CameraCVRStatusRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ \u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "Ll8/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "Lcom/tplink/hellotp/data/cvr/cvrstatus/CVRStatus;", "s", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "G", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends b {
    p000do.b<CVRStatus> G(DeviceContext deviceContext, CachePolicy.Type cachePolicyType);

    Object s(DeviceContext deviceContext, CachePolicy.Type type, c<? super CVRStatus> cVar) throws IOTRuntimeException;
}
