package defpackage;

import android.content.pm.PackageManager;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v49 extends cf8 {
    public final /* synthetic */ qe a;
    public final /* synthetic */ PackageManager b;
    public final /* synthetic */ cy8 c;
    public final /* synthetic */ Executor d;

    public v49(qe qeVar, PackageManager packageManager, cy8 cy8Var, jt4 jt4Var) {
        this.a = qeVar;
        this.b = packageManager;
        this.c = cy8Var;
        this.d = jt4Var;
    }

    @Override // defpackage.cf8
    public final o29 b(int i) {
        z53 z53Var = new z53(i, 2, this.a, this.b, this.c);
        Executor executor = this.d;
        o29 o29Var = new o29();
        o29Var.b0 = new k29(o29Var, z53Var);
        executor.execute(o29Var);
        return o29Var;
    }
}
