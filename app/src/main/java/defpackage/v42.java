package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v42 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ b52 a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v42(b52 b52Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = b52Var;
        this.b0 = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        dy4 dy4Var = (dy4) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((v42) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            default:
                ((v42) v(rp1Var, dy4Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.b0;
        b52 b52Var = this.a0;
        switch (i) {
            case 0:
                v42 v42Var = new v42(b52Var, z, rp1Var, 0);
                v42Var.Z = obj;
                return v42Var;
            default:
                v42 v42Var2 = new v42(b52Var, z, rp1Var, 1);
                v42Var2.Z = obj;
                return v42Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.b0;
        b52 b52Var = this.a0;
        dy4 dy4Var = (dy4) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                dy4Var.e(b52Var.b.G, Boolean.valueOf(z));
                break;
            default:
                fy9.e(obj);
                dy4Var.e(b52Var.b.z, Boolean.valueOf(z));
                break;
        }
        return mm7Var;
    }
}
