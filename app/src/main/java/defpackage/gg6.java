package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gg6 extends e67 implements z83 {
    public int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ jg6 b0;
    public final /* synthetic */ fi7 c0;
    public final /* synthetic */ float d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg6(Object obj, Object obj2, jg6 jg6Var, fi7 fi7Var, float f, rp1 rp1Var) {
        super(1, rp1Var);
        this.Z = obj;
        this.a0 = obj2;
        this.b0 = jg6Var;
        this.c0 = fi7Var;
        this.d0 = f;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        return ((gg6) u((rp1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        return new gg6(this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            fg6 fg6Var = new fg6(this.Z, this.a0, this.b0, this.c0, this.d0, null);
            this.Y = 1;
            Object objD = l69.d(fg6Var, this);
            hr1 hr1Var = hr1.U;
            if (objD == hr1Var) {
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
