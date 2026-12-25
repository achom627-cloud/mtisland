package defpackage;

import java.io.Serializable;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mv2 implements eg4, Serializable {
    public s37 U;
    public Queue V;

    @Override // defpackage.eg4
    public final boolean a() {
        return true;
    }

    @Override // defpackage.eg4
    public final boolean b() {
        return true;
    }

    @Override // defpackage.eg4
    public final void c(String str, Throwable th) {
        k(5);
    }

    @Override // defpackage.eg4
    public final void d(String str, Throwable th) {
        k(4);
    }

    @Override // defpackage.eg4
    public final void e(String str) {
        k(2);
    }

    @Override // defpackage.eg4
    public final void f(String str) {
        k(5);
    }

    @Override // defpackage.eg4
    public final boolean g() {
        return true;
    }

    @Override // defpackage.eg4
    public final boolean i() {
        return true;
    }

    @Override // defpackage.eg4
    public final boolean j() {
        return true;
    }

    public final void k(int i) {
        u37 u37Var = new u37();
        System.currentTimeMillis();
        u37Var.a = i;
        u37Var.b = this.U;
        Thread.currentThread().getName();
        this.V.add(u37Var);
    }
}
