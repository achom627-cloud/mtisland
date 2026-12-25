package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rr3 extends to7 {
    public static final pr3 z = new pr3();
    public final Object q;
    public tr3 r;
    public Executor s;
    public nr3 t;
    public Rect u;
    public Matrix v;
    public fm6 w;
    public tt3 x;
    public gm6 y;

    public rr3(vr3 vr3Var) {
        super(vr3Var);
        this.q = new Object();
    }

    @Override // defpackage.to7
    public final void A(Matrix matrix) {
        super.A(matrix);
        synchronized (this.q) {
            try {
                tr3 tr3Var = this.r;
                if (tr3Var != null) {
                    tr3Var.i(matrix);
                }
                this.v = matrix;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.to7
    public final void B(Rect rect) {
        this.k = rect;
        synchronized (this.q) {
            try {
                tr3 tr3Var = this.r;
                if (tr3Var != null) {
                    tr3Var.j(rect);
                }
                this.u = rect;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009a  */
    public final fm6 F(vr3 vr3Var, gx gxVar) {
        tr3 tr3Var;
        boolean z2;
        saa.a();
        Size size = gxVar.a;
        Executor executor = (Executor) vr3Var.c(xd7.A, faa.e());
        executor.getClass();
        int iIntValue = ((Integer) ((vr3) this.h).c(vr3.V, 0)).intValue() == 1 ? ((Integer) ((vr3) this.h).c(vr3.W, 6)).intValue() : 4;
        a16 a16Var = null;
        if (vr3Var.c(vr3.X, null) != null) {
            e83.s();
            return null;
        }
        a16 a16Var2 = new a16(g5a.a(size.getWidth(), size.getHeight(), this.h.t(), iIntValue));
        synchronized (this.q) {
            H();
            tr3Var = this.r;
        }
        if (d() != null) {
            oi0 oi0VarD = d();
            if (!((Boolean) ((vr3) this.h).c(vr3.a0, Boolean.FALSE)).booleanValue() || i(oi0VarD, false) % 180 == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        int height = z2 ? size.getHeight() : size.getWidth();
        int width = z2 ? size.getWidth() : size.getHeight();
        int i = G() == 2 ? 1 : 35;
        boolean z3 = this.h.t() == 35 && G() == 2;
        boolean z4 = this.h.t() == 35 && G() == 3;
        boolean z5 = this.h.t() == 35 && (!(d() == null || i(d(), false) == 0) || Boolean.TRUE.equals((Boolean) ((vr3) this.h).c(vr3.Z, null)));
        if (z3 || (z5 && !z4)) {
            a16Var = new a16(g5a.a(height, width, i, a16Var2.m()));
        }
        if (a16Var != null) {
            synchronized (tr3Var.n0) {
                tr3Var.b0 = a16Var;
            }
        }
        synchronized (this.q) {
            try {
                oi0 oi0VarD2 = d();
                if (oi0VarD2 != null) {
                    this.r.V = i(oi0VarD2, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a16Var2.k(tr3Var, executor);
        fm6 fm6VarD = fm6.d(vr3Var, gxVar.a);
        zl1 zl1Var = gxVar.f;
        if (zl1Var != null) {
            fm6VarD.b.e(zl1Var);
        }
        tt3 tt3Var = this.x;
        if (tt3Var != null) {
            tt3Var.a();
        }
        tt3 tt3Var2 = new tt3(a16Var2.getSurface(), size, this.h.t());
        this.x = tt3Var2;
        d89.g(tt3Var2.e).a(new kd(19, a16Var2, a16Var), faa.g());
        fm6VarD.h = gxVar.d;
        a(fm6VarD, gxVar);
        fm6VarD.b(this.x, gxVar.c, -1);
        gm6 gm6Var = this.y;
        if (gm6Var != null) {
            gm6Var.b();
        }
        gm6 gm6Var2 = new gm6(new mr3(this, tr3Var, 0));
        this.y = gm6Var2;
        fm6VarD.f = gm6Var2;
        return fm6VarD;
    }

    public final int G() {
        return ((Integer) ((vr3) this.h).c(vr3.Y, 1)).intValue();
    }

    public final void H() {
        nr3 nr3Var;
        synchronized (this.q) {
            try {
                vr3 vr3Var = (vr3) this.h;
                if (((Integer) vr3Var.c(vr3.V, 0)).intValue() == 1) {
                    this.r = new ur3();
                } else {
                    this.r = new yr3((Executor) vr3Var.c(xd7.A, faa.e()));
                }
                this.r.X = G();
                this.r.Y = ((Boolean) ((vr3) this.h).c(vr3.a0, Boolean.FALSE)).booleanValue();
                oi0 oi0VarD = d();
                Boolean bool = (Boolean) ((vr3) this.h).c(vr3.Z, null);
                boolean zA = oi0VarD != null ? oi0VarD.m().t().a(OnePixelShiftQuirk.class) : false;
                tr3 tr3Var = this.r;
                if (bool != null) {
                    zA = bool.booleanValue();
                }
                tr3Var.Z = zA;
                if (oi0VarD != null) {
                    this.r.V = i(oi0VarD, false);
                }
                Rect rect = this.u;
                if (rect != null) {
                    this.r.j(rect);
                }
                Matrix matrix = this.v;
                if (matrix != null) {
                    this.r.i(matrix);
                }
                Executor executor = this.s;
                if (executor != null && (nr3Var = this.t) != null) {
                    tr3 tr3Var2 = this.r;
                    synchronized (tr3Var2.n0) {
                        tr3Var2.U = nr3Var;
                        tr3Var2.a0 = executor;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.to7
    public final qp7 g(boolean z2, tp7 tp7Var) {
        z.getClass();
        vr3 vr3Var = pr3.a;
        zl1 zl1VarA = tp7Var.a(vr3Var.m(), 1);
        if (z2) {
            zl1VarA = zl1.A(zl1VarA, vr3Var);
        }
        if (zl1VarA == null) {
            return null;
        }
        return new vr3(td5.d(((ag0) l(zl1VarA)).V));
    }

    @Override // defpackage.to7
    public final pp7 l(zl1 zl1Var) {
        return new ag0(zx4.g(zl1Var));
    }

    public final String toString() {
        return "ImageAnalysis:".concat(h());
    }

    @Override // defpackage.to7
    public final qp7 u(mi0 mi0Var, pp7 pp7Var) {
        synchronized (this.q) {
        }
        return pp7Var.l();
    }

    @Override // defpackage.to7
    public final gx x(zl1 zl1Var) {
        this.w.a(zl1Var);
        D(List.of(this.w.c()));
        uw uwVarB = this.i.b();
        uwVarB.g = zl1Var;
        return uwVarB.a();
    }

    @Override // defpackage.to7
    public final gx y(gx gxVar, gx gxVar2) {
        cba.b("ImageAnalysis", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + gxVar + ", secondaryStreamSpec " + gxVar2);
        vr3 vr3Var = (vr3) this.h;
        f();
        fm6 fm6VarF = F(vr3Var, gxVar);
        this.w = fm6VarF;
        D(List.of(fm6VarF.c()));
        return gxVar;
    }

    @Override // defpackage.to7
    public final void z() {
        saa.a();
        gm6 gm6Var = this.y;
        if (gm6Var != null) {
            gm6Var.b();
            this.y = null;
        }
        tt3 tt3Var = this.x;
        if (tt3Var != null) {
            tt3Var.a();
            this.x = null;
        }
        synchronized (this.q) {
            tr3 tr3Var = this.r;
            tr3Var.o0 = false;
            tr3Var.c();
            this.r = null;
        }
    }
}
