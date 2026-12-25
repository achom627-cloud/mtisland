package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qi8 extends wc8 {
    public final nc8 f;
    public final /* synthetic */ ri8 g;

    public qi8(ri8 ri8Var, nc8 nc8Var) {
        this.g = ri8Var;
        Objects.requireNonNull(nc8Var, "helper");
        this.f = nc8Var;
    }

    @Override // defpackage.wc8
    public final pe8 a(sc8 sc8Var) {
        ri8 ri8Var = this.g;
        this.f.b(ri8Var.b, ri8Var.c);
        return ri8Var.d;
    }

    @Override // defpackage.wc8
    public final void b(pe8 pe8Var) {
        ri8 ri8Var = this.g;
        this.f.b(ri8Var.b, ri8Var.c);
    }

    @Override // defpackage.wc8
    public final void c() {
    }
}
