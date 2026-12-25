package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mb7 extends e67 implements z83 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ rb7 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mb7(rb7 rb7Var, rp1 rp1Var, int i) {
        super(1, rp1Var);
        this.Y = i;
        this.Z = rb7Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = (rp1) obj;
        switch (i) {
            case 0:
                ((mb7) u(rp1Var)).x(mm7Var);
                break;
            case 1:
                ((mb7) u(rp1Var)).x(mm7Var);
                break;
            case 2:
                ((mb7) u(rp1Var)).x(mm7Var);
                break;
            default:
                ((mb7) u(rp1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        int i = this.Y;
        rb7 rb7Var = this.Z;
        switch (i) {
            case 0:
                return new mb7(rb7Var, rp1Var, 0);
            case 1:
                return new mb7(rb7Var, rp1Var, 1);
            case 2:
                return new mb7(rb7Var, rp1Var, 2);
            default:
                return new mb7(rb7Var, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rb7 rb7Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                rb7Var.A = false;
                break;
            case 1:
                fy9.e(obj);
                rb7Var.f();
                break;
            case 2:
                fy9.e(obj);
                rb7Var.d(rb7Var.A);
                break;
            default:
                fy9.e(obj);
                rb7Var.p();
                break;
        }
        return mm7Var;
    }
}
