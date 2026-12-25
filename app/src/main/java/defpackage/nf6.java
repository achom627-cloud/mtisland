package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nf6 extends e67 implements z83 {
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nf6(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = (rp1) obj;
        switch (i) {
            case 0:
                ((nf6) u(rp1Var)).x(mm7Var);
                break;
            case 1:
                ((nf6) u(rp1Var)).x(mm7Var);
                break;
            default:
                ((nf6) u(rp1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        switch (this.Y) {
            case 0:
                return new nf6(1, 0, rp1Var);
            case 1:
                return new nf6(1, 1, rp1Var);
            default:
                return new nf6(1, 2, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                fy9.e(obj);
                break;
            case 1:
                fy9.e(obj);
                break;
            default:
                fy9.e(obj);
                break;
        }
        return mm7Var;
    }
}
