package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k85 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ m85 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ long c0;
    public final /* synthetic */ boolean d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k85(m85 m85Var, boolean z, boolean z2, long j, boolean z3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = m85Var;
        this.a0 = z;
        this.b0 = z2;
        this.c0 = j;
        this.d0 = z3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((k85) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new k85(this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            d12 d12Var = this.Z.c;
            this.Y = 1;
            Object objK = d12Var.k(this.a0, this.b0, this.c0, this.d0, this);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}
