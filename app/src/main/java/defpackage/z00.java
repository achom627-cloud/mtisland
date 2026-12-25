package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z00 {
    public final x00 c;
    public p00 e;
    public final ArrayList a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    public Object f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public z00(List list) {
        x00 xlVar;
        if (list.isEmpty()) {
            xlVar = new sv4(11);
        } else if (list.size() == 1) {
            y00 y00Var = new y00();
            y00Var.U = -1.0f;
            y00Var.V = (l44) list.get(0);
            xlVar = y00Var;
        } else {
            xlVar = new xl(list);
        }
        this.c = xlVar;
    }

    public final void a(w00 w00Var) {
        this.a.add(w00Var);
    }

    public float b() {
        if (this.h == -1.0f) {
            this.h = this.c.a();
        }
        return this.h;
    }

    public final float c() {
        Interpolator interpolator;
        l44 l44VarD = this.c.d();
        if (l44VarD == null || l44VarD.c() || (interpolator = l44VarD.d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(d());
    }

    public final float d() {
        if (this.b) {
            return 0.0f;
        }
        l44 l44VarD = this.c.d();
        if (l44VarD.c()) {
            return 0.0f;
        }
        return (this.d - l44VarD.b()) / (l44VarD.a() - l44VarD.b());
    }

    public Object e() {
        float fD = d();
        p00 p00Var = this.e;
        x00 x00Var = this.c;
        if (p00Var == null && x00Var.b(fD) && !k()) {
            return this.f;
        }
        l44 l44VarD = x00Var.d();
        Interpolator interpolator = l44VarD.e;
        Interpolator interpolator2 = l44VarD.f;
        Object objF = (interpolator == null || interpolator2 == null) ? f(l44VarD, c()) : g(l44VarD, fD, interpolator.getInterpolation(fD), interpolator2.getInterpolation(fD));
        this.f = objF;
        return objF;
    }

    public abstract Object f(l44 l44Var, float f);

    public Object g(l44 l44Var, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void h() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            ((w00) arrayList.get(i)).b();
            i++;
        }
    }

    public void i(float f) {
        x00 x00Var = this.c;
        if (x00Var.isEmpty()) {
            return;
        }
        if (this.g == -1.0f) {
            this.g = x00Var.c();
        }
        float f2 = this.g;
        if (f < f2) {
            if (f2 == -1.0f) {
                this.g = x00Var.c();
            }
            f = this.g;
        } else if (f > b()) {
            f = b();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        if (x00Var.e(f)) {
            h();
        }
    }

    public final void j(p00 p00Var) {
        p00 p00Var2 = this.e;
        if (p00Var2 != null) {
            p00Var2.getClass();
        }
        this.e = p00Var;
    }

    public boolean k() {
        return false;
    }
}
