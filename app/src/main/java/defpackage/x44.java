package defpackage;

import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x44 extends sp1 {
    public Charset X;
    public pj7 Y;
    public d90 Z;
    public Iterator a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ b54 c0;
    public int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x44(b54 b54Var, sp1 sp1Var) {
        super(sp1Var);
        this.c0 = b54Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.b0 = obj;
        this.d0 |= Integer.MIN_VALUE;
        return this.c0.a(null, null, null, this);
    }
}
