package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ka5 implements hj3 {
    public final /* synthetic */ gj3 c;

    public ka5(gj3 gj3Var) {
        this.c = gj3Var;
    }

    @Override // defpackage.o27
    public final Set a() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        gj3 gj3Var = this.c;
        int size = gj3Var.size();
        for (int i = 0; i < size; i++) {
            String strC = gj3Var.c(i);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strC.toLowerCase(locale);
            lowerCase.getClass();
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(gj3Var.h(i));
        }
        return treeMap.entrySet();
    }

    @Override // defpackage.o27
    public final List b(String str) {
        str.getClass();
        List listI = this.c.i(str);
        if (listI.isEmpty()) {
            return null;
        }
        return listI;
    }

    @Override // defpackage.o27
    public final boolean c() {
        return true;
    }

    @Override // defpackage.o27
    public final Set names() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeSet treeSet = new TreeSet(comparator);
        gj3 gj3Var = this.c;
        int size = gj3Var.size();
        for (int i = 0; i < size; i++) {
            treeSet.add(gj3Var.c(i));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }
}
