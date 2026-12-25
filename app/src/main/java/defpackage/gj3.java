package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gj3 implements Iterable, h34 {
    public static final gj3 V = new gj3(new String[0]);
    public final String[] U;

    public gj3(String[] strArr) {
        strArr.getClass();
        this.U = strArr;
    }

    public final String b(String str) {
        String[] strArr = this.U;
        strArr.getClass();
        int length = strArr.length - 2;
        int iD = ws9.d(length, 0, -2);
        if (iD > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == iD) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String c(int i) {
        String str = (String) bt.A(i * 2, this.U);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i + ']');
    }

    public final oj e() {
        oj ojVar = new oj(2);
        ArrayList arrayList = ojVar.a;
        arrayList.getClass();
        String[] strArr = this.U;
        strArr.getClass();
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        arrayList.addAll(listAsList);
        return ojVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gj3) {
            return Arrays.equals(this.U, ((gj3) obj).U);
        }
        return false;
    }

    public final String h(int i) {
        String str = (String) bt.A((i * 2) + 1, this.U);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i + ']');
    }

    public final int hashCode() {
        return Arrays.hashCode(this.U);
    }

    public final List i(String str) {
        str.getClass();
        int size = size();
        List listUnmodifiableList = null;
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(c(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(h(i));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        }
        return listUnmodifiableList == null ? kr2.U : listUnmodifiableList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        ch5[] ch5VarArr = new ch5[size];
        for (int i = 0; i < size; i++) {
            ch5VarArr[i] = new ch5(c(i), h(i));
        }
        return new i0(ch5VarArr);
    }

    public final int size() {
        return this.U.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strC = c(i);
            String strH = h(i);
            sb.append(strC);
            sb.append(": ");
            if (l18.k(strC)) {
                strH = "██";
            }
            sb.append(strH);
            sb.append("\n");
        }
        return sb.toString();
    }
}
