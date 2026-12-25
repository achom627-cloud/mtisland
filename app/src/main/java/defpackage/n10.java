package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n10 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ u10 Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n10(u10 u10Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = u10Var;
        this.a0 = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((n10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((n10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((n10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new n10(this.Z, this.a0, rp1Var, 0);
            case 1:
                return new n10(this.Z, this.a0, rp1Var, 1);
            default:
                return new n10(this.Z, this.a0, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.a0;
        u10 u10Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                g77 g77Var = k21.h1;
                k21 k21VarA = v90.a();
                t41 t41VarM = u10Var.e.m();
                long j = u10Var.w;
                if (!z) {
                    long j2 = k21VarA.B0;
                    boolean z2 = k21VarA.C0;
                    c86 c86Var = t41VarM.a;
                    c86 c86Var2 = t41VarM.a;
                    f89.g(c86Var, false, true, new g41(j2, z2, j, 1));
                    f89.g(c86Var2, false, true, new g41(k21VarA.D0, k21VarA.E0, u10Var.w, 0));
                    f89.g(c86Var2, false, true, new i41(7, u10Var.w, k21VarA.N0));
                } else {
                    long j3 = k21VarA.x0;
                    boolean z3 = k21VarA.y0;
                    c86 c86Var3 = t41VarM.a;
                    c86 c86Var4 = t41VarM.a;
                    f89.g(c86Var3, false, true, new g41(j3, z3, j, 8));
                    f89.g(c86Var4, false, true, new g41(k21VarA.z0, k21VarA.A0, u10Var.w, 2));
                    f89.g(c86Var4, false, true, new i41(4, u10Var.w, k21VarA.M0));
                }
                break;
            case 1:
                fy9.e(obj);
                g77 g77Var2 = k21.h1;
                k21 k21VarA2 = v90.a();
                t41 t41VarM2 = u10Var.e.m();
                long j4 = u10Var.w;
                if (!z) {
                    t41VarM2.h0(j4, k21VarA2.I0);
                    t41VarM2.i0(u10Var.w, k21VarA2.G0);
                    t41VarM2.g0(u10Var.w, k21VarA2.V0);
                } else {
                    t41VarM2.e0(j4, k21VarA2.H0);
                    t41VarM2.f0(u10Var.w, k21VarA2.F0);
                    t41VarM2.d0(u10Var.w, k21VarA2.U0);
                }
                break;
            default:
                fy9.e(obj);
                u10Var.p(z);
                break;
        }
        return mm7Var;
    }
}
