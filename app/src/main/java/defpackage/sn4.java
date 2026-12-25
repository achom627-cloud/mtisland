package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface sn4 {
    default int a(fz3 fz3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new n92((nn4) list.get(i3), gz3.V, kz3.V, i2));
        }
        return f(new vz3(fz3Var, fz3Var.getLayoutDirection()), arrayList, jn1.b(0, i, 0, 0, 13)).b();
    }

    default int b(fz3 fz3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new n92((nn4) list.get(i3), gz3.V, kz3.U, i2));
        }
        return f(new vz3(fz3Var, fz3Var.getLayoutDirection()), arrayList, jn1.b(0, 0, 0, i, 7)).c();
    }

    un4 f(vn4 vn4Var, List list, long j);

    default int g(fz3 fz3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new n92((nn4) list.get(i3), gz3.U, kz3.V, i2));
        }
        return f(new vz3(fz3Var, fz3Var.getLayoutDirection()), arrayList, jn1.b(0, i, 0, 0, 13)).b();
    }

    default int i(fz3 fz3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new n92((nn4) list.get(i3), gz3.U, kz3.U, i2));
        }
        return f(new vz3(fz3Var, fz3Var.getLayoutDirection()), arrayList, jn1.b(0, 0, 0, i, 7)).c();
    }
}
