package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fe5 {
    public final ArrayList a;
    public final LinkedHashMap b;
    public final pf c;
    public final LinkedHashMap d;

    public fe5(ArrayList arrayList, LinkedHashMap linkedHashMap, pf pfVar, LinkedHashMap linkedHashMap2) {
        this.a = arrayList;
        this.b = linkedHashMap;
        this.c = pfVar;
        this.d = linkedHashMap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fe5)) {
            return false;
        }
        fe5 fe5Var = (fe5) obj;
        return this.a.equals(fe5Var.a) && this.b.equals(fe5Var.b) && oz3.d(this.c, fe5Var.c) && this.d.equals(fe5Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        pf pfVar = this.c;
        return this.d.hashCode() + ((iHashCode + (pfVar == null ? 0 : pfVar.hashCode())) * 31);
    }

    public final String toString() {
        return "OutputConfigurations(all=" + this.a + ", deferred=" + this.b + ", postviewOutput=" + this.c + ", outputSurfaceMap=" + this.d + ')';
    }
}
