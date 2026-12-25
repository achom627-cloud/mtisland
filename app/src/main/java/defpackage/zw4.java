package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zw4 extends e67 implements o93 {
    public /* synthetic */ xc3 Y;
    public /* synthetic */ xc3 Z;
    public final /* synthetic */ bx4 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw4(bx4 bx4Var, rp1 rp1Var) {
        super(3, rp1Var);
        this.a0 = bx4Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        zw4 zw4Var = new zw4(this.a0, (rp1) obj3);
        zw4Var.Y = (xc3) obj;
        zw4Var.Z = (xc3) obj2;
        return zw4Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        xc3 xc3Var = this.Y;
        xc3 xc3Var2 = this.Z;
        fy9.e(obj);
        return Boolean.valueOf(xc3Var.a && xc3Var.c == 23 && xc3Var.v == pv4.a0 && xc3Var2.a && xc3Var2.c == 23 && xc3Var2.v == pv4.b0);
    }
}
