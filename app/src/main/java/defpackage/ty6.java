package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ty6 extends z00 {
    public final PointF i;
    public final PointF j;
    public final g13 k;
    public final g13 l;
    public p00 m;
    public p00 n;

    public ty6(g13 g13Var, g13 g13Var2) {
        super(Collections.EMPTY_LIST);
        this.i = new PointF();
        this.j = new PointF();
        this.k = g13Var;
        this.l = g13Var2;
        i(this.d);
    }

    @Override // defpackage.z00
    public final Object e() {
        return l();
    }

    @Override // defpackage.z00
    public final /* bridge */ /* synthetic */ Object f(l44 l44Var, float f) {
        return l();
    }

    @Override // defpackage.z00
    public final void i(float f) {
        g13 g13Var = this.k;
        g13Var.i(f);
        g13 g13Var2 = this.l;
        g13Var2.i(f);
        this.i.set(((Float) g13Var.e()).floatValue(), ((Float) g13Var2.e()).floatValue());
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

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    public final PointF l() {
        Float f;
        Float f2 = null;
        if (this.m != null) {
            g13 g13Var = this.k;
            l44 l44VarD = g13Var.c.d();
            if (l44VarD != null) {
                Float f3 = l44VarD.h;
                p00 p00Var = this.m;
                float f4 = l44VarD.g;
                f = (Float) p00Var.y(f4, f3 == null ? f4 : f3.floatValue(), (Float) l44VarD.b, (Float) l44VarD.c, g13Var.c(), g13Var.d(), g13Var.d);
            } else {
                f = null;
            }
        } else {
            f = null;
        }
        if (this.n != null) {
            g13 g13Var2 = this.l;
            l44 l44VarD2 = g13Var2.c.d();
            if (l44VarD2 != null) {
                Float f5 = l44VarD2.h;
                p00 p00Var2 = this.n;
                float f6 = l44VarD2.g;
                f2 = (Float) p00Var2.y(f6, f5 == null ? f6 : f5.floatValue(), (Float) l44VarD2.b, (Float) l44VarD2.c, g13Var2.c(), g13Var2.d(), g13Var2.d);
            }
        }
        PointF pointF = this.i;
        PointF pointF2 = this.j;
        if (f == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f.floatValue(), 0.0f);
        }
        if (f2 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f2.floatValue());
        return pointF2;
    }
}
