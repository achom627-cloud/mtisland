package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v47 {
    public final ArrayList a = new ArrayList();

    public static void b(ArrayList arrayList, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    iArr[i2] = i3;
                    b(arrayList, i, iArr, i2 + 1);
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    public final void a(z47 z47Var) {
        this.a.add(z47Var);
    }

    public final List c(ArrayList arrayList) {
        b27 b27Var;
        b27 b27Var2;
        b27 b27Var3;
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        int size = arrayList.size();
        ArrayList arrayList2 = this.a;
        if (size != arrayList2.size()) {
            return null;
        }
        int size2 = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        b(arrayList3, size2, new int[size2], 0);
        z47[] z47VarArr = new z47[arrayList.size()];
        int size3 = arrayList3.size();
        int i = 0;
        while (i < size3) {
            Object obj = arrayList3.get(i);
            i++;
            int[] iArr = (int[]) obj;
            boolean z = true;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                if (iArr[i2] < arrayList.size()) {
                    z47 z47Var = (z47) arrayList2.get(i2);
                    z47 z47Var2 = (z47) arrayList.get(iArr[i2]);
                    z47Var.getClass();
                    z47Var2.getClass();
                    z &= z47Var2.b.U <= z47Var.b.U && z47Var2.a == z47Var.a && ((b27Var = z47Var.c) == (b27Var2 = b27.V) || (b27Var3 = z47Var2.c) == b27Var2 || b27Var3 == b27Var);
                    if (!z) {
                        break;
                    }
                    z47VarArr[iArr[i2]] = (z47) arrayList2.get(i2);
                }
            }
            if (z) {
                return Arrays.asList(z47VarArr);
            }
        }
        return null;
    }
}
