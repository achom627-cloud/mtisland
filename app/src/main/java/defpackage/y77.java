package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y77 implements ll6 {
    public final /* synthetic */ int a;
    public final ll6 b;
    public final z83 c;

    public /* synthetic */ y77(ll6 ll6Var, z83 z83Var, int i) {
        this.a = i;
        this.b = ll6Var;
        this.c = z83Var;
    }

    @Override // defpackage.ll6
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new zz2(this);
            default:
                return new xh7(this);
        }
    }
}
