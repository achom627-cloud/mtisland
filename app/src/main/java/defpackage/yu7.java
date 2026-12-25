package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yu7 implements oi0 {
    public final oi0 U;
    public final r4 V;
    public final av7 W;
    public final zu7 X;

    public yu7(oi0 oi0Var, zu7 zu7Var, b66 b66Var) {
        this.U = oi0Var;
        this.X = zu7Var;
        this.V = new r4(oi0Var.o());
        this.W = new av7(oi0Var.m());
    }

    @Override // defpackage.oi0
    public final le4 a() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.oi0
    public final g95 c() {
        return this.U.c();
    }

    @Override // defpackage.so7
    public final void e(to7 to7Var) {
        saa.a();
        this.X.e(to7Var);
    }

    @Override // defpackage.oi0
    public final void g(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.oi0
    public final void i(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.oi0
    public final boolean k() {
        return false;
    }

    @Override // defpackage.oi0
    public final mi0 m() {
        return this.W;
    }

    @Override // defpackage.so7
    public final void n(to7 to7Var) {
        saa.a();
        this.X.n(to7Var);
    }

    @Override // defpackage.oi0
    public final gh0 o() {
        return this.V;
    }

    @Override // defpackage.so7
    public final void p(to7 to7Var) {
        saa.a();
        this.X.p(to7Var);
    }

    @Override // defpackage.so7
    public final void r(to7 to7Var) {
        saa.a();
        this.X.r(to7Var);
    }
}
