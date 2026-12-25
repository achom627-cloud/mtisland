package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jl1 extends a10 {
    public z00 C;
    public final ArrayList D;
    public final RectF E;
    public final RectF F;
    public final RectF G;
    public final o95 H;
    public final ts8 I;
    public float J;
    public boolean K;
    public final jk2 L;

    public jl1(ti4 ti4Var, w54 w54Var, List list, ji4 ji4Var) {
        a10 a10Var;
        a10 jl1Var;
        String str;
        super(ti4Var, w54Var);
        this.D = new ArrayList();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new o95();
        this.I = new ts8(6, (byte) 0);
        this.K = true;
        nj njVar = w54Var.s;
        if (njVar != null) {
            g13 g13VarE = njVar.e();
            this.C = g13VarE;
            d(g13VarE);
            this.C.a(this);
        } else {
            this.C = null;
        }
        wg4 wg4Var = new wg4(ji4Var.j.size());
        a10 a10Var2 = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            w54 w54Var2 = (w54) list.get(size);
            int iD = uq1.D(w54Var2.e);
            if (iD == 0) {
                jl1Var = new jl1(ti4Var, w54Var2, (List) ji4Var.c.get(w54Var2.g), ji4Var);
            } else if (iD == 1) {
                jl1Var = new fx6(ti4Var, w54Var2);
            } else if (iD == 2) {
                jl1Var = new ms3(ti4Var, w54Var2);
            } else if (iD == 3) {
                jl1Var = new o85(ti4Var, w54Var2);
            } else if (iD == 4) {
                jl1Var = new dp6(ti4Var, w54Var2, this, ji4Var);
            } else if (iD != 5) {
                switch (w54Var2.e) {
                    case 1:
                        str = "PRE_COMP";
                        break;
                    case 2:
                        str = "SOLID";
                        break;
                    case 3:
                        str = "IMAGE";
                        break;
                    case 4:
                        str = "NULL";
                        break;
                    case 5:
                        str = "SHAPE";
                        break;
                    case 6:
                        str = "TEXT";
                        break;
                    case 7:
                        str = "UNKNOWN";
                        break;
                    default:
                        str = "null";
                        break;
                }
                dg4.a("Unknown layer type ".concat(str));
                jl1Var = null;
            } else {
                jl1Var = new pc7(ti4Var, w54Var2);
            }
            if (jl1Var != null) {
                wg4Var.e(jl1Var.p.d, jl1Var);
                if (a10Var2 != null) {
                    a10Var2.s = jl1Var;
                    a10Var2 = null;
                } else {
                    this.D.add(0, jl1Var);
                    int iD2 = uq1.D(w54Var2.u);
                    if (iD2 == 1 || iD2 == 2) {
                        a10Var2 = jl1Var;
                    }
                }
            }
        }
        for (int i = 0; i < wg4Var.g(); i++) {
            a10 a10Var3 = (a10) wg4Var.c(wg4Var.d(i));
            if (a10Var3 != null && (a10Var = (a10) wg4Var.c(a10Var3.p.f)) != null) {
                a10Var3.t = a10Var;
            }
        }
        kf1 kf1Var = this.p.x;
        if (kf1Var != null) {
            this.L = new jk2(this, this, kf1Var);
        }
    }

    @Override // defpackage.a10, defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.E;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((a10) arrayList.get(size)).a(rectF2, this.n, true);
            rectF.union(rectF2);
        }
    }

    @Override // defpackage.a10, defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        super.f(p00Var, obj);
        if (obj == bj4.C) {
            if (p00Var == null) {
                z00 z00Var = this.C;
                if (z00Var != null) {
                    z00Var.j(null);
                    return;
                }
                return;
            }
            er7 er7Var = new er7(p00Var, null);
            this.C = er7Var;
            er7Var.a(this);
            d(this.C);
            return;
        }
        jk2 jk2Var = this.L;
        if (obj == 5 && jk2Var != null) {
            jk2Var.c.j(p00Var);
            return;
        }
        if (obj == bj4.E && jk2Var != null) {
            jk2Var.c(p00Var);
            return;
        }
        if (obj == bj4.F && jk2Var != null) {
            jk2Var.e.j(p00Var);
            return;
        }
        if (obj == bj4.G && jk2Var != null) {
            jk2Var.f.j(p00Var);
        } else {
            if (obj != bj4.H || jk2Var == null) {
                return;
            }
            jk2Var.g.j(p00Var);
        }
    }

    @Override // defpackage.a10
    public final void j(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        Canvas canvasE;
        jk2 jk2Var = this.L;
        int i2 = 0;
        boolean z = (gk2Var == null && jk2Var == null) ? false : true;
        ti4 ti4Var = this.o;
        boolean z2 = ti4Var.h0;
        ArrayList arrayList = this.D;
        boolean z3 = (z2 && arrayList.size() > 1 && i != 255) || (z && ti4Var.i0);
        int i3 = z3 ? 255 : i;
        if (jk2Var != null) {
            gk2Var = jk2Var.a(matrix, i3);
        }
        boolean z4 = this.K;
        w54 w54Var = this.p;
        RectF rectF = this.F;
        if (z4 || !"__container".equals(w54Var.c)) {
            rectF.set(0.0f, 0.0f, w54Var.o, w54Var.p);
            matrix.mapRect(rectF);
        } else {
            rectF.setEmpty();
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                RectF rectF2 = this.G;
                ((a10) obj).a(rectF2, matrix, true);
                rectF.union(rectF2);
            }
        }
        o95 o95Var = this.H;
        if (z3) {
            ts8 ts8Var = this.I;
            ts8Var.c = null;
            ts8Var.b = i;
            if (gk2Var != null) {
                if (Color.alpha(gk2Var.d) > 0) {
                    ts8Var.c = gk2Var;
                } else {
                    ts8Var.c = null;
                }
                gk2Var = null;
            }
            canvasE = o95Var.e(canvas, rectF, ts8Var);
        } else {
            canvasE = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF)) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((a10) arrayList.get(size2)).g(canvasE, matrix, i3, gk2Var);
            }
        }
        if (z3) {
            o95Var.c();
        }
        canvas.restore();
    }

    @Override // defpackage.a10
    public final void o(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.D;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((a10) arrayList2.get(i2)).h(d44Var, i, arrayList, d44Var2);
            i2++;
        }
    }

    @Override // defpackage.a10
    public final void p(boolean z) {
        super.p(z);
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((a10) obj).p(z);
        }
    }

    @Override // defpackage.a10
    public final void q(float f) {
        this.J = f;
        super.q(f);
        z00 z00Var = this.C;
        w54 w54Var = this.p;
        if (z00Var != null) {
            ji4 ji4Var = this.o.U;
            f = ((((Float) z00Var.e()).floatValue() * w54Var.b.n) - w54Var.b.l) / ((ji4Var.m - ji4Var.l) + 0.01f);
        }
        if (this.C == null) {
            float f2 = w54Var.n;
            ji4 ji4Var2 = w54Var.b;
            f -= f2 / (ji4Var2.m - ji4Var2.l);
        }
        if (w54Var.m != 0.0f && !"__container".equals(w54Var.c)) {
            f /= w54Var.m;
        }
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((a10) arrayList.get(size)).q(f);
        }
    }
}
