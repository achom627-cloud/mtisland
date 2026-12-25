package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zs5 extends to7 {
    public static final xs5 x = new xs5();
    public static final ii3 y = faa.g();
    public ys5 q;
    public Executor r;
    public fm6 s;
    public tt3 t;
    public g57 u;
    public t57 v;
    public gm6 w;

    @Override // defpackage.to7
    public final void B(Rect rect) {
        this.k = rect;
        oi0 oi0VarD = d();
        g57 g57Var = this.u;
        if (oi0VarD == null || g57Var == null) {
            return;
        }
        saa.e(new e57(g57Var, i(oi0VarD, n(oi0VarD)), ((Integer) ((os3) this.h).c(os3.p, -1)).intValue()));
    }

    public final void F() {
        gm6 gm6Var = this.w;
        if (gm6Var != null) {
            gm6Var.b();
            this.w = null;
        }
        tt3 tt3Var = this.t;
        if (tt3Var != null) {
            tt3Var.a();
            this.t = null;
        }
        g57 g57Var = this.u;
        if (g57Var != null) {
            g57Var.b();
            this.u = null;
        }
        t57 t57Var = this.v;
        if (t57Var != null) {
            synchronized (t57Var.a) {
                t57Var.m = null;
                t57Var.n = null;
            }
        }
        this.v = null;
    }

    public final void G(ys5 ys5Var) {
        saa.a();
        if (ys5Var == null) {
            this.q = null;
            this.d = 2;
            r();
        } else {
            this.q = ys5Var;
            this.r = y;
            if (c() != null) {
                H((kt5) this.h, this.i);
                q();
            }
            p();
        }
    }

    public final void H(kt5 kt5Var, gx gxVar) {
        Rect rect;
        saa.a();
        oi0 oi0VarD = d();
        Objects.requireNonNull(oi0VarD);
        F();
        int i = 1;
        bj9.f(null, this.u == null);
        Matrix matrix = this.l;
        boolean zK = oi0VarD.k();
        Size size = gxVar.a;
        Rect rect2 = this.k;
        if (rect2 != null) {
            rect = rect2;
        } else {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        int i2 = i(oi0VarD, n(oi0VarD));
        os3 os3Var = (os3) this.h;
        fw fwVar = os3.p;
        g57 g57Var = new g57(1, 34, gxVar, matrix, zK, rect, i2, ((Integer) os3Var.c(fwVar, -1)).intValue(), oi0VarD.k() && n(oi0VarD));
        this.u = g57Var;
        b0 b0Var = new b0(21, this);
        saa.a();
        g57Var.a();
        g57Var.m.add(b0Var);
        t57 t57VarC = this.u.c(oi0VarD, true);
        this.v = t57VarC;
        this.t = t57VarC.k;
        if (this.q != null) {
            oi0 oi0VarD2 = d();
            g57 g57Var2 = this.u;
            if (oi0VarD2 != null && g57Var2 != null) {
                saa.e(new e57(g57Var2, i(oi0VarD2, n(oi0VarD2)), ((Integer) ((os3) this.h).c(fwVar, -1)).intValue()));
            }
            ys5 ys5Var = this.q;
            ys5Var.getClass();
            t57 t57Var = this.v;
            t57Var.getClass();
            this.r.execute(new kd(27, ys5Var, t57Var));
        }
        fm6 fm6VarD = fm6.d(kt5Var, gxVar.a);
        p01 p01Var = fm6VarD.b;
        fm6VarD.h = gxVar.d;
        a(fm6VarD, gxVar);
        int iV = kt5Var.v();
        if (iV != 0) {
            p01Var.getClass();
            if (iV != 0) {
                ((zx4) p01Var.d).r(qp7.O, Integer.valueOf(iV));
            }
        }
        zl1 zl1Var = gxVar.f;
        if (zl1Var != null) {
            p01Var.e(zl1Var);
        }
        if (this.q != null) {
            fm6VarD.b(this.t, gxVar.c, ((Integer) ((os3) this.h).c(os3.q, -1)).intValue());
        }
        gm6 gm6Var = this.w;
        if (gm6Var != null) {
            gm6Var.b();
        }
        gm6 gm6Var2 = new gm6(new as3(i, this));
        this.w = gm6Var2;
        fm6VarD.f = gm6Var2;
        this.s = fm6VarD;
        D(List.of(fm6VarD.c()));
    }

    @Override // defpackage.to7
    public final qp7 g(boolean z, tp7 tp7Var) {
        x.getClass();
        kt5 kt5Var = xs5.a;
        zl1 zl1VarA = tp7Var.a(kt5Var.m(), 1);
        if (z) {
            zl1VarA = zl1.A(zl1VarA, kt5Var);
        }
        if (zl1VarA == null) {
            return null;
        }
        return new kt5(td5.d(((e11) l(zl1VarA)).V));
    }

    @Override // defpackage.to7
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // defpackage.to7
    public final pp7 l(zl1 zl1Var) {
        return new e11(zx4.g(zl1Var), 2);
    }

    public final String toString() {
        return "Preview:".concat(h());
    }

    @Override // defpackage.to7
    public final qp7 u(mi0 mi0Var, pp7 pp7Var) {
        pp7Var.d().r(ks3.k, 34);
        return pp7Var.l();
    }

    @Override // defpackage.to7
    public final gx x(zl1 zl1Var) {
        this.s.a(zl1Var);
        D(List.of(this.s.c()));
        uw uwVarB = this.i.b();
        uwVarB.g = zl1Var;
        return uwVarB.a();
    }

    @Override // defpackage.to7
    public final gx y(gx gxVar, gx gxVar2) {
        cba.b("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + gxVar + ", secondaryStreamSpec " + gxVar2);
        H((kt5) this.h, gxVar);
        return gxVar;
    }

    @Override // defpackage.to7
    public final void z() {
        F();
    }
}
