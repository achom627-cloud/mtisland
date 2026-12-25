package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gn2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ ln2 Z;
    public final /* synthetic */ pq3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gn2(ln2 ln2Var, pq3 pq3Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = ln2Var;
        this.a0 = pq3Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((gn2) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((gn2) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        pq3 pq3Var = this.a0;
        ln2 ln2Var = this.Z;
        switch (i) {
            case 0:
                return new gn2(ln2Var, pq3Var, rp1Var, 0);
            default:
                return new gn2(ln2Var, pq3Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object value;
        Object value2;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        ln2 ln2Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                tz6 tz6Var = ln2Var.j;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, nv2.a((nv2) value, null, null, this.a0, null, 0L, 0L, 0L, 0L, false, false, false, false, 0, 0, null, null, null, null, 0L, 0L, false, false, null, null, 1073741807)));
                break;
            default:
                fy9.e(obj);
                tz6 tz6Var2 = ln2Var.j;
                do {
                    value2 = tz6Var2.getValue();
                } while (!tz6Var2.j(value2, nv2.a((nv2) value2, null, null, null, this.a0, 0L, 0L, 0L, 0L, false, false, false, false, 0, 0, null, null, null, null, 0L, 0L, false, false, null, null, 1073741791)));
                break;
        }
        return mm7Var;
    }
}
