package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ek8 extends vb8 {
    public final dc8 a;
    public final oa8 b;
    public final Executor c;
    public final ng5 d;
    public final lb8 e;
    public ia8 f;
    public sa8 g;

    public ek8(dc8 dc8Var, ik8 ik8Var, Executor executor, ng5 ng5Var, ia8 ia8Var) {
        this.a = dc8Var;
        this.b = ik8Var;
        this.d = ng5Var;
        Executor executor2 = ia8Var.b;
        executor = executor2 != null ? executor2 : executor;
        this.c = executor;
        ga8 ga8VarD = ia8.d(ia8Var);
        ga8VarD.b = executor;
        this.f = new ia8(ga8VarD);
        Logger logger = lb8.a;
        lb8 lb8VarC = fb8.a.c();
        this.e = lb8VarC == null ? lb8.b : lb8VarC;
    }

    @Override // defpackage.vb8, defpackage.sa8
    public final void a(ra8 ra8Var, od8 od8Var) {
        ia8 ia8Var = this.f;
        ak8 ak8Var = rk8.g0;
        ng5 ng5Var = this.d;
        new vl8(ng5Var, od8Var, ia8Var, ak8Var);
        i58 i58VarA = this.a.a();
        pe8 pe8Var = (pe8) i58VarA.U;
        if (!pe8Var.f()) {
            this.c.execute(new bi8(this, ra8Var, dj8.e(pe8Var)));
            this.g = rk8.h0;
            return;
        }
        al8 al8Var = (al8) i58VarA.V;
        yk8 yk8Var = (yk8) al8Var.b.get((String) ng5Var.X);
        if (yk8Var == null) {
            yk8Var = (yk8) al8Var.c.get((String) ng5Var.Y);
        }
        if (yk8Var == null) {
            yk8Var = al8Var.a;
        }
        if (yk8Var != null) {
            this.f = this.f.a(yk8.g, yk8Var);
        }
        sa8 sa8VarF = this.b.f(ng5Var, this.f);
        this.g = sa8VarF;
        sa8VarF.a(ra8Var, od8Var);
    }

    @Override // defpackage.ie8, defpackage.sa8
    public final void c(String str, Throwable th) {
        sa8 sa8Var = this.g;
        if (sa8Var != null) {
            sa8Var.c(str, th);
        }
    }

    @Override // defpackage.ie8
    public final sa8 g() {
        return this.g;
    }
}
