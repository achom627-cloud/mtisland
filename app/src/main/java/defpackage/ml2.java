package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ml2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ sl2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ml2(sl2 sl2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = sl2Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((ml2) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((ml2) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((ml2) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        sl2 sl2Var = this.Z;
        switch (i) {
            case 0:
                return new ml2(sl2Var, rp1Var, 0);
            case 1:
                return new ml2(sl2Var, rp1Var, 1);
            default:
                return new ml2(sl2Var, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        sl2 sl2Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                tz6 tz6Var = sl2Var.k;
                Boolean bool = Boolean.FALSE;
                tz6Var.getClass();
                tz6Var.l(null, bool);
                break;
            case 1:
                fy9.e(obj);
                f89.g(sl2Var.b.m().a, false, true, new c60(21));
                break;
            default:
                fy9.e(obj);
                tz6 tz6Var2 = sl2Var.k;
                Boolean bool2 = Boolean.TRUE;
                tz6Var2.getClass();
                tz6Var2.l(null, bool2);
                break;
        }
        return mm7Var;
    }
}
