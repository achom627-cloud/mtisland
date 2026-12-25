package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ki1 {
    public final Set a;
    public final Set b;
    public final int c;
    public final zi1 d;
    public final Set e;

    public ki1(HashSet hashSet, HashSet hashSet2, int i, zi1 zi1Var, HashSet hashSet3) {
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = i;
        this.d = zi1Var;
        this.e = Collections.unmodifiableSet(hashSet3);
    }

    public static p01 a(Class cls) {
        return new p01(cls, new Class[0]);
    }

    public static ki1 b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            ti9.c(cls2, "Null interface");
        }
        Collections.addAll(hashSet, clsArr);
        return new ki1(new HashSet(hashSet), new HashSet(hashSet2), 0, new ji1(obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.a.toArray()) + ">{0, type=" + this.c + ", deps=" + Arrays.toString(this.b.toArray()) + "}";
    }
}
