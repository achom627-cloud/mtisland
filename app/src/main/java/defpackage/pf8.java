package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pf8 implements Callable {
    public final /* synthetic */ qf8 a;
    public final /* synthetic */ int b;

    public /* synthetic */ pf8(qf8 qf8Var, int i) {
        this.a = qf8Var;
        this.b = i;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        return this.a.t.a(this.b);
    }
}
