package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class q27 implements o27 {
    public static final /* synthetic */ int i = 0;
    public final boolean c;
    public final String[] d;
    public final List[] e;
    public final int f;
    public final int[] g;
    public final int[] h;

    public q27(Map map, boolean z) {
        map.getClass();
        this.c = z;
        if (map.isEmpty()) {
            this.f = 0;
            this.d = new String[0];
            this.e = new List[0];
            this.g = new int[0];
            this.h = new int[0];
            return;
        }
        if (!z) {
            int size = map.size();
            this.f = size;
            this.d = new String[size];
            this.e = new List[size];
            int iL = cn2.l(size);
            int[] iArr = new int[iL];
            for (int i2 = 0; i2 < iL; i2++) {
                iArr[i2] = -1;
            }
            this.g = iArr;
            int i3 = this.f;
            int[] iArr2 = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr2[i4] = -1;
            }
            this.h = iArr2;
            int i5 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                this.d[i5] = str;
                List[] listArr = this.e;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i6 = 0; i6 < size2; i6++) {
                    arrayList.add((String) list.get(i6));
                }
                listArr[i5] = arrayList;
                int iF = f(str) & (iL - 1);
                int[] iArr3 = this.h;
                int[] iArr4 = this.g;
                iArr3[i5] = iArr4[iF];
                iArr4[iF] = i5;
                i5++;
            }
            return;
        }
        z51 z51Var = new z51();
        z51Var.U = z51.c0;
        z51Var.V = z51.d0;
        z51Var.X = z51.e0;
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            List list2 = (List) entry2.getValue();
            List list3 = (List) z51Var.get(str2);
            if (list3 != null) {
                z51Var.put(df1.U(list3, list2), str2);
            } else {
                z51Var.put(list2, str2);
            }
        }
        int i7 = z51Var.W;
        this.f = i7;
        this.d = new String[i7];
        this.e = new List[i7];
        int iL2 = cn2.l(i7);
        int[] iArr5 = new int[iL2];
        for (int i8 = 0; i8 < iL2; i8++) {
            iArr5[i8] = -1;
        }
        this.g = iArr5;
        int i9 = this.f;
        int[] iArr6 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr6[i10] = -1;
        }
        this.h = iArr6;
        int i11 = 0;
        for (Map.Entry entry3 : (w51) z51Var.entrySet()) {
            String str3 = (String) entry3.getKey();
            List list4 = (List) entry3.getValue();
            this.d[i11] = str3;
            List[] listArr2 = this.e;
            int size3 = list4.size();
            ArrayList arrayList2 = new ArrayList(size3);
            for (int i12 = 0; i12 < size3; i12++) {
                arrayList2.add((String) list4.get(i12));
            }
            listArr2[i11] = arrayList2;
            int iF2 = f(str3) & (iL2 - 1);
            int[] iArr7 = this.h;
            int[] iArr8 = this.g;
            iArr7[i11] = iArr8[iF2];
            iArr8[iF2] = i11;
            i11++;
        }
    }

    @Override // defpackage.o27
    public final Set a() {
        int i2 = this.f;
        if (i2 == 0) {
            return qr2.U;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i3 = 0; i3 < i2; i3++) {
            linkedHashSet.add(new ml4(this.d[i3], this.e[i3]));
        }
        return linkedHashSet;
    }

    @Override // defpackage.o27
    public final List b(String str) {
        str.getClass();
        return g(str);
    }

    @Override // defpackage.o27
    public final boolean c() {
        return this.c;
    }

    @Override // defpackage.o27
    public final void d(n93 n93Var) {
        for (int i2 = 0; i2 < this.f; i2++) {
            n93Var.k(this.d[i2], this.e[i2]);
        }
    }

    @Override // defpackage.o27
    public final String e(String str) {
        List listG = g(str);
        if (listG != null) {
            return (String) df1.H(listG);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o27)) {
            return false;
        }
        o27 o27Var = (o27) obj;
        if (this.c != o27Var.c()) {
            return false;
        }
        return a().equals(o27Var.a());
    }

    public final int f(String str) {
        if (!this.c) {
            return str.hashCode();
        }
        int length = str.length();
        int lowerCase = 0;
        for (int i2 = 0; i2 < length; i2++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i2));
        }
        return lowerCase;
    }

    public final List g(String str) {
        if (this.f == 0) {
            return null;
        }
        int iF = f(str);
        int[] iArr = this.g;
        int i2 = iArr[iF & (iArr.length - 1)];
        while (i2 >= 0) {
            if (y27.n(this.d[i2], str, this.c)) {
                return this.e[i2];
            }
            i2 = this.h[i2];
        }
        return null;
    }

    public final int hashCode() {
        Set setA = a();
        return setA.hashCode() + (Boolean.hashCode(this.c) * 961);
    }

    @Override // defpackage.o27
    public final boolean isEmpty() {
        return this.f == 0;
    }

    @Override // defpackage.o27
    public final Set names() {
        int i2 = this.f;
        if (i2 == 0) {
            return qr2.U;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i3 = 0; i3 < i2; i3++) {
            linkedHashSet.add(this.d[i3]);
        }
        return linkedHashSet;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StringValues(case=");
        sb.append(!this.c);
        sb.append(") ");
        sb.append(a());
        return sb.toString();
    }
}
