package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wj0 {
    public static final wj0 b;
    public static final wj0 c;
    public final LinkedHashSet a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new lb4(0));
        b = new wj0(linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new lb4(1));
        c = new wj0(linkedHashSet2);
    }

    public wj0(LinkedHashSet linkedHashSet) {
        this.a = linkedHashSet;
    }

    public final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (lb4 lb4Var : this.a) {
            List<mi0> listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            lb4Var.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (mi0 mi0Var : listUnmodifiableList) {
                bj9.b("The camera info doesn't contain internal implementation.", mi0Var instanceof mi0);
                if (mi0Var.e() == lb4Var.a) {
                    arrayList3.add(mi0Var);
                }
            }
            arrayList2 = arrayList3;
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer b() {
        Integer num = null;
        for (lb4 lb4Var : this.a) {
            if (lb4Var instanceof lb4) {
                Integer numValueOf = Integer.valueOf(lb4Var.a);
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    ev2.r("Multiple conflicting lens facing requirements exist.");
                    return null;
                }
            }
        }
        return num;
    }

    public final oi0 c(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((oi0) it.next()).b());
        }
        ArrayList arrayListA = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            oi0 oi0Var = (oi0) it2.next();
            if (arrayListA.contains(oi0Var.b())) {
                linkedHashSet2.add(oi0Var);
            }
        }
        Iterator it3 = linkedHashSet2.iterator();
        if (it3.hasNext()) {
            return (oi0) it3.next();
        }
        StringBuilder sb = new StringBuilder("Cams:");
        sb.append(linkedHashSet.size());
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            mi0 mi0VarM = ((oi0) it4.next()).m();
            sb.append(" Id:" + mi0VarM.i() + "  Lens:" + mi0VarM.e());
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        LinkedHashSet<lb4> linkedHashSet3 = this.a;
        sb2.append("PhyId:null  Filters:" + linkedHashSet3.size());
        for (lb4 lb4Var : linkedHashSet3) {
            sb2.append(" Id:");
            lb4Var.getClass();
            sb2.append(lb4.b);
            if (lb4Var instanceof lb4) {
                sb2.append(" LensFilter:");
                sb2.append(lb4Var.a);
            }
        }
        throw new IllegalArgumentException("No available camera can be found. " + string + " " + sb2.toString());
    }
}
