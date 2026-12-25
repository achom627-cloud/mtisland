package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class nl6 extends ol6 {
    public static ll6 b(Iterator it) {
        it.getClass();
        return new hn1(new v24(it, 1));
    }

    public static a03 c(cf1 cf1Var, z83 z83Var) {
        return new a03(cf1Var, true, z83Var);
    }

    public static ll6 d(Object obj, z83 z83Var) {
        if (obj == null) {
            return pr2.a;
        }
        return new bc2(2, new fa5(16, obj), z83Var);
    }

    public static String e(ll6 ll6Var, String str) {
        ll6Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : ll6Var) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            s27.b(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static List f(ll6 ll6Var) {
        Iterator it = ll6Var.iterator();
        if (!it.hasNext()) {
            return kr2.U;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return qz8.k(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
