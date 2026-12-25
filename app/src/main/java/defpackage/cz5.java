package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cz5 {
    public final ArrayList a;

    public cz5(ArrayList arrayList) {
        this.a = new ArrayList(arrayList);
    }

    public static String d(cz5 cz5Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = cz5Var.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((yy5) obj).getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    public final boolean a(Class cls) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (cls.isAssignableFrom(((yy5) obj).getClass())) {
                return true;
            }
        }
        return false;
    }

    public final yy5 b(Class cls) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yy5 yy5Var = (yy5) obj;
            if (yy5Var.getClass() == cls) {
                return yy5Var;
            }
        }
        return null;
    }

    public final ArrayList c(Class cls) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            yy5 yy5Var = (yy5) obj;
            if (cls.isAssignableFrom(yy5Var.getClass())) {
                arrayList.add(yy5Var);
            }
        }
        return arrayList;
    }
}
