package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sk8 extends ce8 {
    public final /* synthetic */ tk8 b;

    public sk8(tk8 tk8Var) {
        this.b = tk8Var;
    }

    @Override // defpackage.ce8
    public final String a() {
        return this.b.b;
    }

    @Override // defpackage.ce8
    public final void b(yd8 yd8Var) {
        bf8 bf8Var = this.b.a;
        zd8 zd8Var = new zd8();
        fa8 fa8Var = fa8.b;
        zd8Var.a = new se8(null, Collections.singletonList(new rb8(Collections.singletonList(bf8Var), fa8Var)));
        zd8Var.b = fa8Var;
        yd8Var.a(zd8Var.a());
    }

    @Override // defpackage.ce8
    public final void c() {
    }
}
