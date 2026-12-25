package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oh5 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ lj e0;
    public final /* synthetic */ lj f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oh5(oy4 oy4Var, boolean z, lj ljVar, lj ljVar2, lj ljVar3, lj ljVar4, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = oy4Var;
        this.b0 = z;
        this.c0 = ljVar;
        this.d0 = ljVar2;
        this.e0 = ljVar3;
        this.f0 = ljVar4;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((oh5) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((oh5) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                oh5 oh5Var = new oh5(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, rp1Var, 0);
                oh5Var.Z = obj;
                return oh5Var;
            default:
                oh5 oh5Var2 = new oh5(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, rp1Var, 1);
                oh5Var2.Z = obj;
                return oh5Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        lj ljVar = this.c0;
        boolean z = this.b0;
        oy4 oy4Var = this.a0;
        rp1 rp1Var = null;
        lj ljVar2 = this.d0;
        lj ljVar3 = this.e0;
        lj ljVar4 = this.f0;
        int i2 = 3;
        gr1 gr1Var = (gr1) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                if (!((Boolean) oy4Var.getValue()).booleanValue()) {
                    if (!z) {
                        t7a.e(gr1Var, null, null, new dr(ljVar, rp1Var, 22), 3);
                        t7a.e(gr1Var, null, null, new dr(ljVar2, rp1Var, 23), 3);
                        t7a.e(gr1Var, null, null, new dr(ljVar3, rp1Var, 24), 3);
                        t7a.e(gr1Var, null, null, new dr(ljVar4, rp1Var, 25), 3);
                    } else {
                        t7a.e(gr1Var, null, null, new dr(ljVar, rp1Var, 18), 3);
                        t7a.e(gr1Var, null, null, new dr(ljVar2, rp1Var, 19), 3);
                        t7a.e(gr1Var, null, null, new dr(ljVar3, rp1Var, 20), 3);
                        t7a.e(gr1Var, null, null, new dr(ljVar4, rp1Var, 21), 3);
                    }
                }
                break;
            default:
                fy9.e(obj);
                if (!((Boolean) oy4Var.getValue()).booleanValue()) {
                    if (!z) {
                        t7a.e(gr1Var, null, null, new qh5(ljVar, rp1Var, 6), 3);
                        t7a.e(gr1Var, null, null, new qh5(ljVar2, rp1Var, 7), 3);
                        t7a.e(gr1Var, null, null, new qh5(ljVar3, rp1Var, 8), 3);
                        t7a.e(gr1Var, null, null, new qh5(ljVar4, rp1Var, 9), 3);
                    } else {
                        t7a.e(gr1Var, null, null, new qh5(ljVar, rp1Var, 2), 3);
                        t7a.e(gr1Var, null, null, new qh5(ljVar2, rp1Var, i2), 3);
                        t7a.e(gr1Var, null, null, new qh5(ljVar3, rp1Var, 4), 3);
                        t7a.e(gr1Var, null, null, new qh5(ljVar4, rp1Var, 5), 3);
                    }
                }
                break;
        }
        return mm7Var;
    }
}
