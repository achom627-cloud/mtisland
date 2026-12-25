package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class we6 implements pf5 {
    public final int U;
    public final List V;
    public Float W = null;
    public Float X = null;
    public le6 Y = null;
    public le6 Z = null;

    public we6(int i, ArrayList arrayList) {
        this.U = i;
        this.V = arrayList;
    }

    @Override // defpackage.pf5
    public final boolean D() {
        return this.V.contains(this);
    }
}
