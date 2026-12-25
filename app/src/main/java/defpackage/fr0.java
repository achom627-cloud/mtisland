package defpackage;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fr0 extends er0 {
    public static final int h;
    public final k21 a;
    public final boolean b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    static {
        g77 g77Var = k21.h1;
        h = 8;
    }

    public fr0(k21 k21Var, boolean z, String str, String str2, String str3, String str4, boolean z2) {
        k21Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = k21Var;
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = z2;
    }

    @Override // defpackage.er0
    public final wr0 a(Context context, boolean z, pg1 pg1Var) {
        context.getClass();
        pg1Var.getClass();
        return new wr0((xr0) null, 0L, 0L, 15);
    }

    @Override // defpackage.er0
    public final a01 b(Context context, boolean z, pg1 pg1Var) {
        context.getClass();
        pg1Var.getClass();
        k21 k21Var = this.a;
        dm1 dm1VarH = ym1.h(k21Var);
        return new a01(dm1VarH.c, ym1.i(k21Var, context, pg1Var, z), w4a.f(k21Var.H0, k21Var.w0 ? k21Var.F0 : er3.Z), k21Var.H0, k21Var.U0, dm1VarH.d, dm1VarH.e, dm1VarH.f, q39.e(q39.k(dm1VarH, k21Var.Z0), k21Var.X0), 7296);
    }

    @Override // defpackage.er0
    public final a01 c(Context context, boolean z, pg1 pg1Var) {
        context.getClass();
        pg1Var.getClass();
        k21 k21Var = this.a;
        dm1 dm1VarK = ym1.k(k21Var);
        return new a01(dm1VarK.c, ym1.j(k21Var, context, pg1Var, z), w4a.f(k21Var.I0, k21Var.w0 ? k21Var.G0 : er3.Z), k21Var.I0, k21Var.V0, dm1VarK.d, dm1VarK.e, dm1VarK.f, q39.e(q39.k(dm1VarK, k21Var.a1), k21Var.Y0), 7296);
    }

    @Override // defpackage.er0
    public final boolean d(boolean z) {
        k21 k21Var = this.a;
        return taa.i((z ? ym1.h(k21Var) : ym1.k(k21Var)).c);
    }

    @Override // defpackage.er0
    public final boolean e(boolean z) {
        er3 er3Var = er3.U;
        er3 er3Var2 = er3.Z;
        k21 k21Var = this.a;
        if (z) {
            gr3 gr3Var = k21Var.H0;
            if (k21Var.w0) {
                er3Var2 = k21Var.F0;
            }
            return w4a.f(gr3Var, er3Var2) != er3Var;
        }
        gr3 gr3Var2 = k21Var.I0;
        if (k21Var.w0) {
            er3Var2 = k21Var.G0;
        }
        return w4a.f(gr3Var2, er3Var2) != er3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr0)) {
            return false;
        }
        fr0 fr0Var = (fr0) obj;
        return oz3.d(this.a, fr0Var.a) && this.b == fr0Var.b && oz3.d(this.c, fr0Var.c) && oz3.d(this.d, fr0Var.d) && oz3.d(this.e, fr0Var.e) && oz3.d(this.f, fr0Var.f) && this.g == fr0Var.g;
    }

    @Override // defpackage.er0
    public final String f(Resources resources) {
        resources.getClass();
        return h(ym1.h(this.a), resources);
    }

    @Override // defpackage.er0
    public final String g(Resources resources) {
        resources.getClass();
        return h(ym1.k(this.a), resources);
    }

    public final String h(dm1 dm1Var, Resources resources) {
        iu0 iu0Var = dm1Var.c;
        if (this.g && iu0Var == iu0.E0) {
            return null;
        }
        if (iu0Var == iu0.R0) {
            return q39.i(resources, this.a.g1);
        }
        return taa.k(dm1Var, resources, this.b, this.c, this.d, this.e, this.f);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + kq5.f(kq5.f(kq5.f(kq5.f(kq5.g(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CapsuleContentCard(cardItem=");
        sb.append(this.a);
        sb.append(", timeHasHours=");
        sb.append(this.b);
        sb.append(", appName=");
        hi0.w(sb, this.c, ", personName=", this.d, ", chipTemplate=");
        hi0.w(sb, this.e, ", percentTemplate=", this.f, ", noTime=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
