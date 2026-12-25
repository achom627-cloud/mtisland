package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xy5 extends e67 implements n93 {
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ bx6 a0;
    public final /* synthetic */ qx0 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ j55 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy5(boolean z, oy4 oy4Var, bx6 bx6Var, qx0 qx0Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, j55 j55Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = z;
        this.Z = oy4Var;
        this.a0 = bx6Var;
        this.b0 = qx0Var;
        this.c0 = oy4Var2;
        this.d0 = oy4Var3;
        this.e0 = oy4Var4;
        this.f0 = j55Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        xy5 xy5Var = (xy5) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        xy5Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new xy5(this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        fy9.e(obj);
        boolean z = this.Y;
        oy4 oy4Var = this.Z;
        if (z) {
            oy4Var.setValue(Boolean.TRUE);
        } else if (((Boolean) oy4Var.getValue()).booleanValue()) {
            lu9.g(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, true);
        }
        return mm7.a;
    }
}
