package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fl5 {
    public static final ArrayList e = new ArrayList();
    public final nn1 a;
    public final dc9 b;
    public List c;
    public boolean d;

    public fl5(nn1 nn1Var, dc9 dc9Var) {
        nn1Var.getClass();
        ArrayList arrayList = e;
        arrayList.getClass();
        if ((arrayList instanceof h34) && !(arrayList instanceof j34)) {
            qj7.j(arrayList, "kotlin.collections.MutableList");
            throw null;
        }
        this.a = nn1Var;
        this.b = dc9Var;
        this.c = arrayList;
        this.d = true;
        if (arrayList.isEmpty()) {
            return;
        }
        ev2.r("The shared empty array list has been modified");
        throw null;
    }

    public final String toString() {
        return "Phase `" + this.a.V + "`, " + this.c.size() + " handlers";
    }
}
