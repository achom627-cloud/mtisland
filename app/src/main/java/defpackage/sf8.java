package defpackage;

import android.content.Context;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sf8 implements th8 {
    public final Context U;
    public final Executor V;
    public final th7 W;
    public final hl8 X;
    public final jf8 Y;
    public final df8 Z;
    public final gf8 a0;
    public ScheduledExecutorService b0;
    public Executor c0;
    public boolean d0;

    public sf8(rf8 rf8Var) {
        Context context = rf8Var.a;
        context.getClass();
        this.U = context;
        rf8Var.c.getClass();
        this.V = context.getMainExecutor();
        th7 th7Var = rf8Var.d;
        this.W = th7Var;
        hl8 hl8Var = rf8Var.b;
        hl8Var.getClass();
        this.X = hl8Var;
        jf8 jf8Var = rf8Var.e;
        jf8Var.getClass();
        this.Y = jf8Var;
        df8 df8Var = rf8Var.f;
        df8Var.getClass();
        this.Z = df8Var;
        gf8 gf8Var = rf8Var.g;
        gf8Var.getClass();
        this.a0 = gf8Var;
        this.b0 = (ScheduledExecutorService) th7Var.zza();
        this.c0 = (Executor) hl8Var.zza();
    }

    @Override // defpackage.th8
    public final /* bridge */ /* synthetic */ vh8 O(SocketAddress socketAddress, sh8 sh8Var, qj8 qj8Var) {
        if (!this.d0) {
            return new qf8(this, (bf8) socketAddress, sh8Var);
        }
        ev2.r("The transport factory is closed.");
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.d0) {
            return;
        }
        this.d0 = true;
        this.W.b(this.b0);
        this.b0 = null;
        this.X.b(this.c0);
        this.c0 = null;
    }
}
