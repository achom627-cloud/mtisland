package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jm6 {
    public static final List j = Arrays.asList(1, 5, 3);
    public final ArrayList a;
    public final ex b;
    public final List c;
    public final List d;
    public final List e;
    public final hm6 f;
    public final q01 g;
    public final int h;
    public final InputConfiguration i;

    public jm6(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, q01 q01Var, hm6 hm6Var, InputConfiguration inputConfiguration, int i, ex exVar) {
        this.a = arrayList;
        this.c = Collections.unmodifiableList(arrayList2);
        this.d = Collections.unmodifiableList(arrayList3);
        this.e = Collections.unmodifiableList(arrayList4);
        this.f = hm6Var;
        this.g = q01Var;
        this.i = inputConfiguration;
        this.h = i;
        this.b = exVar;
    }

    public static jm6 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        zx4 zx4VarE = zx4.e();
        ArrayList arrayList5 = new ArrayList();
        ry4 ry4VarA = ry4.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        td5 td5VarD = td5.d(zx4VarE);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        u77 u77Var = u77.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = ry4VarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new jm6(arrayList, arrayList2, arrayList3, arrayList4, new q01(arrayList6, td5VarD, -1, arrayList7, new u77(arrayMap)), null, null, 0, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ex exVar = (ex) obj;
            arrayList.add(exVar.a);
            Iterator it = exVar.b.iterator();
            while (it.hasNext()) {
                arrayList.add((db2) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
