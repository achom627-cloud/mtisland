package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wr1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ xr1 Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wr1(int i, rp1 rp1Var, xr1 xr1Var, String str) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = xr1Var;
        this.a0 = str;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((wr1) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((wr1) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((wr1) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        String str = this.a0;
        xr1 xr1Var = this.Z;
        switch (i) {
            case 0:
                return new wr1(0, rp1Var, xr1Var, str);
            case 1:
                return new wr1(1, rp1Var, xr1Var, str);
            default:
                return new wr1(2, rp1Var, xr1Var, str);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object value3;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        xr1 xr1Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                tz6 tz6Var = xr1Var.f;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, mr6.a((mr6) value, 0L, null, null, null, null, this.a0, null, 0, 66977791)));
                break;
            case 1:
                fy9.e(obj);
                tz6 tz6Var2 = xr1Var.f;
                do {
                    value2 = tz6Var2.getValue();
                } while (!tz6Var2.j(value2, mr6.a((mr6) value2, 0L, null, null, this.a0, null, null, null, 0, 67076095)));
                break;
            default:
                fy9.e(obj);
                tz6 tz6Var3 = xr1Var.f;
                do {
                    value3 = tz6Var3.getValue();
                } while (!tz6Var3.j(value3, mr6.a((mr6) value3, 0L, null, null, null, this.a0, null, null, 0, 67043327)));
                break;
        }
        return mm7Var;
    }
}
