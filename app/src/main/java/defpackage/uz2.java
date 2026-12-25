package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uz2 extends mz2 implements m08 {
    @Override // defpackage.m08
    public final Object b(rp1 rp1Var, Object obj) throws IOException {
        if (this.b.get()) {
            ev2.r("This scope has already been closed.");
            return null;
        }
        Object objD = py9.d(this.a, new kz1(this, obj, null), (sp1) rp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }
}
