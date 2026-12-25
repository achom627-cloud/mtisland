package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zm7 extends zq1 {
    public static final zm7 W = new zm7();

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        da2.X.W.h(runnable, true, false);
    }

    @Override // defpackage.zq1
    public final void o0(xq1 xq1Var, Runnable runnable) {
        da2.X.W.h(runnable, true, true);
    }

    @Override // defpackage.zq1
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.zq1
    public final zq1 u0(int i) {
        gaa.a(i);
        return i >= v87.d ? this : super.u0(i);
    }
}
