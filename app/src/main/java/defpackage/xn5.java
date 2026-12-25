package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xn5 extends e67 implements n93 {
    public final /* synthetic */ long Y;
    public final /* synthetic */ cp5 Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ oy4 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn5(long j, cp5 cp5Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = j;
        this.Z = cp5Var;
        this.a0 = oy4Var;
        this.b0 = oy4Var2;
        this.c0 = oy4Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        xn5 xn5Var = (xn5) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        xn5Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new xn5(this.Y, this.Z, this.a0, this.b0, this.c0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        fy9.e(obj);
        if (!((Boolean) this.a0.getValue()).booleanValue() && ((Long) this.b0.getValue()) == null) {
            this.c0.setValue(Long.valueOf(xu9.d(this.Y, 0L, this.Z.b)));
        }
        return mm7.a;
    }
}
