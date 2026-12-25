package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iu7 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        Map mapJ = xl4.j(linkedHashMap);
        linkedHashMap.clear();
        Iterator it = mapJ.values().iterator();
        while (it.hasNext()) {
            ((cu7) it.next()).b();
        }
    }

    public final String toString() {
        String strD = m26.a(iu7.class).d();
        if (strD == null) {
            strD = "ViewModelStore";
        }
        int iHashCode = hashCode();
        n58.b(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return strD + "@" + string + "(keys=" + df1.r0(this.a.keySet()) + ")";
    }
}
