package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class x13 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ tw0 Z;
    public u13 a0;
    public Iterator b0;
    public int c0;
    public int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x13(tw0 tw0Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = tw0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
