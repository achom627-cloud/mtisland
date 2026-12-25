package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fn8 extends yd8 {
    public final yd8 a;
    public final /* synthetic */ gn8 b;

    public fn8(gn8 gn8Var, yd8 yd8Var) {
        this.b = gn8Var;
        this.a = yd8Var;
    }

    @Override // defpackage.yd8
    public final pe8 a(ae8 ae8Var) {
        pe8 pe8VarA = this.a.a(ae8Var);
        boolean zF = pe8VarA.f();
        gn8 gn8Var = this.b;
        if (zF) {
            dh8 dh8Var = gn8Var.c;
            we8 we8Var = dh8Var.b;
            we8Var.c();
            we8Var.b(new rc(20, dh8Var));
            we8Var.a();
            return pe8VarA;
        }
        rc rcVar = new rc(gn8Var);
        dh8 dh8Var2 = gn8Var.c;
        we8 we8Var2 = dh8Var2.b;
        we8Var2.c();
        if (dh8Var2.d == null) {
            dh8Var2.d = new ni8();
        }
        i58 i58Var = dh8Var2.c;
        if (i58Var != null) {
            ve8 ve8Var = (ve8) i58Var.U;
            if (!ve8Var.W && !ve8Var.V) {
                return pe8VarA;
            }
        }
        long jA = dh8Var2.d.a();
        dh8Var2.c = we8Var2.d(rcVar, jA, TimeUnit.NANOSECONDS, dh8Var2.a);
        dh8.e.logp(Level.FINE, "io.grpc.internal.BackoffPolicyRetryScheduler", "schedule", "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jA));
        return pe8VarA;
    }
}
