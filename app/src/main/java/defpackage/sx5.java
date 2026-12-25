package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sx5 extends sp1 {
    public String X;
    public List Y;
    public gr1 Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ yx5 b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx5(yx5 yx5Var, sp1 sp1Var) {
        super(sp1Var);
        this.b0 = yx5Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        return this.b0.d(null, null, null, null, this);
    }
}
