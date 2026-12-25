package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ca6 implements Iterable {
    public z96 U;
    public z96 V;
    public final WeakHashMap W = new WeakHashMap();
    public int X = 0;

    public final boolean equals(Object obj) {
        y96 y96Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ca6)) {
            return false;
        }
        ca6 ca6Var = (ca6) obj;
        if (this.X != ca6Var.X) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = ca6Var.iterator();
        while (true) {
            y96Var = (y96) it;
            if (!y96Var.hasNext()) {
                break;
            }
            y96 y96Var2 = (y96) it2;
            if (!y96Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) y96Var.next();
            Object next = y96Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (y96Var.hasNext() || ((y96) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            y96 y96Var = (y96) it;
            if (!y96Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) y96Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        z96 z96Var = this.U;
        z96 z96Var2 = this.V;
        y96 y96Var = new y96();
        y96Var.U = z96Var2;
        y96Var.V = z96Var;
        this.W.put(y96Var, Boolean.FALSE);
        return y96Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            y96 y96Var = (y96) it;
            if (!y96Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) y96Var.next()).toString());
            if (y96Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
