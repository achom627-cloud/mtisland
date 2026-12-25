package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a03 implements ll6 {
    public final ll6 a;
    public final boolean b;
    public final z83 c;

    public a03(ll6 ll6Var, boolean z, z83 z83Var) {
        this.a = ll6Var;
        this.b = z;
        this.c = z83Var;
    }

    @Override // defpackage.ll6
    public final Iterator iterator() {
        return new zz2(this);
    }
}
