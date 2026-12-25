package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ey3 extends sp1 {
    public boolean X;
    public String Y;
    public m45 Z;
    public my3 a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ fy3 c0;
    public int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey3(fy3 fy3Var, sp1 sp1Var) {
        super(sp1Var);
        this.c0 = fy3Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.b0 = obj;
        this.d0 |= Integer.MIN_VALUE;
        Object objA = this.c0.a(false, this);
        return objA == hr1.U ? objA : new j66(objA);
    }
}
