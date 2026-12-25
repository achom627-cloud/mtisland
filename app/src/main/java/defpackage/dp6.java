package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dp6 extends a10 {
    public final fo1 C;
    public final jl1 D;
    public final jk2 E;

    public dp6(ti4 ti4Var, w54 w54Var, jl1 jl1Var, ji4 ji4Var) {
        super(ti4Var, w54Var);
        this.D = jl1Var;
        fo1 fo1Var = new fo1(ti4Var, this, new ap6("__container", w54Var.a, false), ji4Var);
        this.C = fo1Var;
        List list = Collections.EMPTY_LIST;
        fo1Var.c(list, list);
        kf1 kf1Var = this.p.x;
        if (kf1Var != null) {
            this.E = new jk2(this, this, kf1Var);
        }
    }

    @Override // defpackage.a10, defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        this.C.a(rectF, this.n, z);
    }

    @Override // defpackage.a10, defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        super.f(p00Var, obj);
        PointF pointF = bj4.a;
        jk2 jk2Var = this.E;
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
        jk2 jk2Var = this.E;
        if (jk2Var != null) {
            gk2Var = jk2Var.a(matrix, i);
        }
        this.C.g(canvas, matrix, i, gk2Var);
    }

    @Override // defpackage.a10
    public final i36 k() {
        i36 i36Var = this.p.w;
        return i36Var != null ? i36Var : this.D.p.w;
    }

    @Override // defpackage.a10
    public final void o(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2) {
        this.C.h(d44Var, i, arrayList, d44Var2);
    }
}
