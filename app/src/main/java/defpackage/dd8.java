package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dd8 {
    public final String a;
    public final jx8 b;
    public final jx8 c;

    public dd8(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = str;
        int i2 = nw8.Z;
        Object[] array = arrayList.toArray();
        int length = array.length;
        m89.j(length, array);
        this.b = nw8.r(length, array);
        Object[] array2 = arrayList2.toArray();
        int length2 = array2.length;
        m89.j(length2, array2);
        this.c = nw8.r(length2, array2);
    }

    public final String toString() {
        String name = getClass().getName();
        int length = name.length() + 1;
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + length + 1);
        sb.append(name);
        sb.append('(');
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }
}
