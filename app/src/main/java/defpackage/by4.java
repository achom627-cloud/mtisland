package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class by4 extends f66 implements n93 {
    public kb3 W;
    public cy4 X;
    public long[] Y;
    public int Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ cy4 c0;
    public final /* synthetic */ kb3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by4(cy4 cy4Var, kb3 kb3Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = cy4Var;
        this.d0 = kb3Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((by4) v((rp1) obj2, (ml6) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        by4 by4Var = new by4(this.c0, this.d0, rp1Var);
        by4Var.b0 = obj;
        return by4Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        ml6 ml6Var;
        cy4 cy4Var;
        long[] jArr;
        int i;
        kb3 kb3Var;
        int i2 = this.a0;
        if (i2 == 0) {
            fy9.e(obj);
            ml6Var = (ml6) this.b0;
            cy4Var = this.c0;
            ay4 ay4Var = cy4Var.V;
            jArr = ay4Var.c;
            i = ay4Var.e;
            kb3Var = this.d0;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.Z;
            jArr = this.Y;
            cy4Var = this.X;
            kb3Var = this.W;
            ml6Var = (ml6) this.b0;
            fy9.e(obj);
        }
        if (i == Integer.MAX_VALUE) {
            return mm7.a;
        }
        int i3 = (int) ((jArr[i] >> 31) & 2147483647L);
        kb3Var.V = i;
        Object obj2 = cy4Var.V.b[i];
        this.b0 = ml6Var;
        this.W = kb3Var;
        this.X = cy4Var;
        this.Y = jArr;
        this.Z = i3;
        this.a0 = 1;
        ml6Var.c(this, obj2);
        return hr1.U;
    }
}
