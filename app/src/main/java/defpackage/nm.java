package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nm implements CharSequence {
    public final List U;
    public final String V;
    public final ArrayList W;
    public final ArrayList X;

    static {
        e26 e26Var = ib6.a;
    }

    public nm(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.U = list;
        this.V = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                mm mmVar = (mm) list.get(i);
                Object obj = mmVar.a;
                if (obj instanceof px6) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(mmVar);
                } else if (obj instanceof yh5) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(mmVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.W = arrayList;
        this.X = arrayList2;
        List listG0 = arrayList2 != null ? df1.g0(arrayList2, new e53(7)) : null;
        if (listG0 == null || listG0.isEmpty()) {
            return;
        }
        int i2 = ((mm) df1.F(listG0)).c;
        kx4 kx4Var = ix3.a;
        kx4 kx4Var2 = new kx4(1);
        kx4Var2.a(i2);
        int size2 = listG0.size();
        for (int i3 = 1; i3 < size2; i3++) {
            mm mmVar2 = (mm) listG0.get(i3);
            while (kx4Var2.b != 0) {
                int iD = kx4Var2.d();
                if (mmVar2.b < iD) {
                    int i4 = mmVar2.c;
                    if (i4 > iD) {
                        wv3.a("Paragraph overlap not allowed, end " + i4 + " should be less than or equal to " + iD);
                        break;
                    }
                    break;
                }
                kx4Var2.f(kx4Var2.b - 1);
            }
            kx4Var2.a(mmVar2.c);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final nm subSequence(int i, int i2) {
        ArrayList arrayList;
        if (!(i <= i2)) {
            wv3.a("start (" + i + ") should be less or equal to end (" + i2 + ")");
        }
        String str = this.V;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        nm nmVar = om.a;
        if (i > i2) {
            wv3.a("start (" + i + ") should be less than or equal to end (" + i2 + ")");
        }
        List list = this.U;
        if (list == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                mm mmVar = (mm) list.get(i3);
                int i4 = mmVar.b;
                int i5 = mmVar.c;
                if (om.b(i, i2, i4, i5)) {
                    arrayList.add(new mm(mmVar.a, Math.max(i, mmVar.b) - i, Math.min(i2, i5) - i, mmVar.d));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
        }
        return new nm(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.V.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nm)) {
            return false;
        }
        nm nmVar = (nm) obj;
        return oz3.d(this.V, nmVar.V) && oz3.d(this.U, nmVar.U);
    }

    public final int hashCode() {
        int iHashCode = this.V.hashCode() * 31;
        List list = this.U;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.V.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.V;
    }

    public /* synthetic */ nm(String str) {
        this(str, kr2.U);
    }

    public nm(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
