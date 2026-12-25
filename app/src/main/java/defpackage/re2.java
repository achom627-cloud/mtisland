package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class re2 extends tz2 {
    public final tz2 W;

    public re2(tz2 tz2Var) {
        tz2Var.getClass();
        this.W = tz2Var;
    }

    @Override // defpackage.tz2
    public final List E(aj5 aj5Var) {
        List<aj5> listE = this.W.E(aj5Var);
        ArrayList arrayList = new ArrayList();
        for (aj5 aj5Var2 : listE) {
            aj5Var2.getClass();
            arrayList.add(aj5Var2);
        }
        bf1.s(arrayList);
        return arrayList;
    }

    @Override // defpackage.tz2
    public final kz2 G(aj5 aj5Var) {
        aj5Var.getClass();
        kz2 kz2VarG = this.W.G(aj5Var);
        if (kz2VarG == null) {
            return null;
        }
        aj5 aj5Var2 = (aj5) kz2VarG.d;
        if (aj5Var2 == null) {
            return kz2VarG;
        }
        boolean z = kz2VarG.b;
        boolean z2 = kz2VarG.c;
        Long l = (Long) kz2VarG.e;
        Long l2 = (Long) kz2VarG.f;
        Long l3 = (Long) kz2VarG.g;
        Long l4 = (Long) kz2VarG.h;
        Map map = (Map) kz2VarG.i;
        map.getClass();
        return new kz2(z, z2, aj5Var2, l, l2, l3, l4, map);
    }

    @Override // defpackage.tz2
    public final d34 I(aj5 aj5Var) {
        return this.W.I(aj5Var);
    }

    @Override // defpackage.tz2
    public final d34 Q(aj5 aj5Var) {
        aj5Var.getClass();
        return this.W.Q(aj5Var);
    }

    @Override // defpackage.tz2
    public final ft6 R(aj5 aj5Var, boolean z) {
        aj5 aj5VarC = aj5Var.c();
        if (aj5VarC != null) {
            m(aj5VarC);
        }
        return this.W.R(aj5Var, z);
    }

    @Override // defpackage.tz2
    public final ix6 T(aj5 aj5Var) {
        aj5Var.getClass();
        return this.W.T(aj5Var);
    }

    @Override // defpackage.tz2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.W.close();
    }

    @Override // defpackage.tz2
    public final ft6 g(aj5 aj5Var) {
        aj5Var.getClass();
        return this.W.g(aj5Var);
    }

    @Override // defpackage.tz2
    public final void h(aj5 aj5Var, aj5 aj5Var2) {
        aj5Var.getClass();
        aj5Var2.getClass();
        this.W.h(aj5Var, aj5Var2);
    }

    @Override // defpackage.tz2
    public final void r(aj5 aj5Var) {
        aj5Var.getClass();
        this.W.r(aj5Var);
    }

    public final String toString() {
        return m26.a(re2.class).d() + '(' + this.W + ')';
    }

    @Override // defpackage.tz2
    public final void v(aj5 aj5Var) {
        aj5Var.getClass();
        this.W.v(aj5Var);
    }
}
