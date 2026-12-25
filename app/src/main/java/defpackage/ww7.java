package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ww7 extends e67 implements o93 {
    public /* synthetic */ long Y;
    public final /* synthetic */ bv6 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww7(bv6 bv6Var, rp1 rp1Var) {
        super(3, rp1Var);
        this.Z = bv6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        long j = ((p95) obj2).a;
        ww7 ww7Var = new ww7(this.Z, (rp1) obj3);
        ww7Var.Y = j;
        mm7 mm7Var = mm7.a;
        ww7Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        long j = this.Y;
        fy9.e(obj);
        this.Z.f(j);
        return mm7.a;
    }
}
