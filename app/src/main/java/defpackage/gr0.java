package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gr0 extends er0 {
    public final nv2 a;
    public Integer b;

    public gr0(nv2 nv2Var, Integer num) {
        nv2Var.getClass();
        this.a = nv2Var;
        this.b = num;
    }

    @Override // defpackage.er0
    public final wr0 a(Context context, boolean z, pg1 pg1Var) {
        long jB;
        context.getClass();
        pg1Var.getClass();
        nv2 nv2Var = this.a;
        xr0 xr0Var = nv2Var.u;
        int iOrdinal = nv2Var.v.ordinal();
        if (iOrdinal == 0) {
            jB = nv2Var.b(z, pg1Var);
        } else if (iOrdinal == 1) {
            jB = nv2Var.c(z, pg1Var);
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                ev2.m();
                return null;
            }
            jB = nv2Var.b(z, pg1Var);
        } else {
            jB = nv2Var.d(z, pg1Var);
        }
        return new wr0(xr0Var, jB, nv2Var.b == rv2.f0 ? 1500L : 2500L, 8);
    }

    @Override // defpackage.er0
    public final a01 b(Context context, boolean z, pg1 pg1Var) {
        context.getClass();
        pg1Var.getClass();
        nv2 nv2Var = this.a;
        long jB = nv2Var.b(z, pg1Var);
        gr3 gr3Var = nv2Var.c;
        er3 er3VarF = w4a.f(gr3Var, nv2Var.s);
        dm1 dm1VarE = st9.e(nv2Var);
        iu0 iu0Var = dm1VarE.c;
        pq3 pq3Var = nv2Var.e;
        int i = dm1VarE.d;
        int i2 = dm1VarE.e;
        Integer num = this.b;
        Integer num2 = dm1VarE.f;
        dm1 dm1VarD = st9.d(nv2Var);
        jq3 jq3Var = nv2Var.C;
        return new a01(iu0Var, jB, er3VarF, gr3Var, pq3Var, i, i2, num, num2, q39.e(q39.k(dm1VarD, jq3Var), nv2Var.A), taa.h(dm1VarE.c) && q39.k(st9.d(nv2Var), jq3Var) == jq3.X, q39.m(dm1VarE), dm1VarE.i);
    }

    @Override // defpackage.er0
    public final a01 c(Context context, boolean z, pg1 pg1Var) {
        context.getClass();
        pg1Var.getClass();
        nv2 nv2Var = this.a;
        long jC = nv2Var.c(z, pg1Var);
        jq3 jq3Var = nv2Var.D;
        gr3 gr3Var = nv2Var.d;
        er3 er3VarF = w4a.f(gr3Var, nv2Var.t);
        dm1 dm1VarG = (this.b == null || nv2Var.b != rv2.W) ? st9.g(nv2Var) : new dm1(0L, R.drawable.ic_test_dot_8, iu0.e0, 0, 0, null, null, 4088);
        return new a01(dm1VarG.c, jC, er3VarF, gr3Var, nv2Var.f, dm1VarG.d, dm1VarG.e, this.b, dm1VarG.f, q39.e(q39.k(st9.f(nv2Var), jq3Var), nv2Var.B), taa.h(dm1VarG.c) && q39.k(st9.f(nv2Var), jq3Var) == jq3.X, q39.m(dm1VarG), dm1VarG.i);
    }

    @Override // defpackage.er0
    public final boolean e(boolean z) {
        er3 er3Var = er3.U;
        nv2 nv2Var = this.a;
        if (z) {
            return w4a.f(nv2Var.c, nv2Var.s) != er3Var;
        }
        return w4a.f(nv2Var.d, nv2Var.t) != er3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr0)) {
            return false;
        }
        gr0 gr0Var = (gr0) obj;
        return oz3.d(this.a, gr0Var.a) && oz3.d(this.b, gr0Var.b);
    }

    @Override // defpackage.er0
    public final String f(Resources resources) {
        resources.getClass();
        return taa.k(st9.e(this.a), resources, false, "", "", "", "");
    }

    @Override // defpackage.er0
    public final String g(Resources resources) {
        resources.getClass();
        Integer num = this.b;
        nv2 nv2Var = this.a;
        if (num == null || nv2Var.b != rv2.W) {
            return taa.k(st9.g(nv2Var), resources, false, "", "", "", "");
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "CapsuleContentEvent(event=" + this.a + ", battery=" + this.b + ")";
    }
}
