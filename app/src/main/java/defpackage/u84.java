package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u84 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ w84 c;

    public u84(w84 w84Var, int i) {
        this.c = w84Var;
        this.a = i;
    }

    public final void a(int i) {
        w84 w84Var = this.c;
        j30 j30Var = w84Var.c;
        if (j30Var == null) {
            return;
        }
        this.b.add(new ns5(j30Var, i, w84Var.b, null));
    }
}
