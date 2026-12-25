package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s10 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ u10 Z;
    public final /* synthetic */ pq3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s10(u10 u10Var, pq3 pq3Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = u10Var;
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
                ((s10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((s10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        pq3 pq3Var = this.a0;
        u10 u10Var = this.Z;
        switch (i) {
            case 0:
                return new s10(u10Var, pq3Var, rp1Var, 0);
            default:
                return new s10(u10Var, pq3Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        pq3 pq3Var = this.a0;
        u10 u10Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                u10Var.e.m().d0(u10Var.w, pq3Var);
                break;
            default:
                fy9.e(obj);
                u10Var.e.m().g0(u10Var.w, pq3Var);
                break;
        }
        return mm7Var;
    }
}
