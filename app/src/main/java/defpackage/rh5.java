package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rh5 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ lj d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh5(oy4 oy4Var, boolean z, lj ljVar, lj ljVar2, lj ljVar3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = oy4Var;
        this.a0 = z;
        this.b0 = ljVar;
        this.c0 = ljVar2;
        this.d0 = ljVar3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        rh5 rh5Var = (rh5) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        rh5Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        rh5 rh5Var = new rh5(this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
        rh5Var.Y = obj;
        return rh5Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        if (!((Boolean) this.Z.getValue()).booleanValue()) {
            lj ljVar = this.d0;
            lj ljVar2 = this.c0;
            boolean z = this.a0;
            lj ljVar3 = this.b0;
            if (z) {
                t7a.e(gr1Var, null, null, new dr(ljVar3, null, 26), 3);
                t7a.e(gr1Var, null, null, new dr(ljVar2, null, 27), 3);
                t7a.e(gr1Var, null, null, new dr(ljVar, null, 28), 3);
            } else {
                t7a.e(gr1Var, null, null, new dr(ljVar3, null, 29), 3);
                t7a.e(gr1Var, null, null, new qh5(ljVar2, null, 0), 3);
                t7a.e(gr1Var, null, null, new qh5(ljVar, null, 1), 3);
            }
        }
        return mm7.a;
    }
}
