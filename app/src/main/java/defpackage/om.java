package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class om {
    public static final nm a = new nm("");

    public static final List a(nm nmVar, int i, int i2, zl zlVar) {
        List list;
        if (i == i2 || (list = nmVar.U) == null) {
            return null;
        }
        int i3 = 0;
        if (i == 0 && i2 >= nmVar.V.length()) {
            if (zlVar == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            while (i3 < size) {
                Object obj = list.get(i3);
                if (((Boolean) zlVar.n(((mm) obj).a)).booleanValue()) {
                    arrayList.add(obj);
                }
                i3++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        while (i3 < size2) {
            mm mmVar = (mm) list.get(i3);
            if (zlVar != null ? ((Boolean) zlVar.n(mmVar.a)).booleanValue() : true) {
                int i4 = mmVar.b;
                int i5 = mmVar.c;
                if (b(i, i2, i4, i5)) {
                    arrayList2.add(new mm((jm) mmVar.a, xu9.c(mmVar.b, i, i2) - i, xu9.c(i5, i, i2) - i, mmVar.d));
                }
            }
            i3++;
        }
        return arrayList2;
    }

    public static final boolean b(int i, int i2, int i3, int i4) {
        return ((i < i4) & (i3 < i2)) | (((i == i2) | (i3 == i4)) & (i == i3));
    }
}
