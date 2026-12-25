package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q73 implements p73 {
    public final int a;
    public final /* synthetic */ r73 b;

    public q73(r73 r73Var, int i) {
        this.b = r73Var;
        this.a = i;
    }

    @Override // defpackage.p73
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        r73 r73Var = this.b;
        e73 e73Var = r73Var.w;
        int i = this.a;
        if (e73Var == null || i >= 0 || !e73Var.g().M()) {
            return r73Var.N(i, 1, arrayList, arrayList2);
        }
        return false;
    }
}
