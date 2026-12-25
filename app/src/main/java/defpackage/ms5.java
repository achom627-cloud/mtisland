package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ms5 {
    public final List a;
    public final List[] b;
    public int c;
    public int d;
    public boolean e;
    public final /* synthetic */ ns5 f;

    public ms5(ns5 ns5Var, List list) {
        this.f = ns5Var;
        this.a = list;
        this.b = new List[list.size()];
        if (list.isEmpty()) {
            yv3.a("NestedPrefetchController shouldn't be created with no states");
        }
    }
}
