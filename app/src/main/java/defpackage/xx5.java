package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xx5 extends sp1 {
    public String X;
    public b56 Y;
    public Iterator Z;
    public s3 a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ yx5 c0;
    public int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx5(yx5 yx5Var, sp1 sp1Var) {
        super(sp1Var);
        this.c0 = yx5Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.b0 = obj;
        this.d0 |= Integer.MIN_VALUE;
        return this.c0.i(null, null, this);
    }
}
