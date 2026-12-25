package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wi8 implements tn8 {
    @Override // defpackage.tn8
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        ((ExecutorService) ((Executor) obj)).shutdown();
    }

    public final String toString() {
        return "grpc-default-executor";
    }

    @Override // defpackage.tn8
    public final /* bridge */ /* synthetic */ Object zzb() {
        return Executors.newCachedThreadPool(dj8.a("grpc-default-executor-%d"));
    }
}
