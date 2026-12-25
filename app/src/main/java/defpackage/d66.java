package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d66 extends jy9 {
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final jy9 f;

    public d66(ki1 ki1Var, jy9 jy9Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<hc2> set = ki1Var.b;
        Set set2 = ki1Var.e;
        for (hc2 hc2Var : set) {
            int i = hc2Var.c;
            int i2 = hc2Var.b;
            boolean z = i == 0;
            Class cls = hc2Var.a;
            if (z) {
                if (i2 == 2) {
                    hashSet4.add(cls);
                } else {
                    hashSet.add(cls);
                }
            } else if (i == 2) {
                hashSet3.add(cls);
            } else if (i2 == 2) {
                hashSet5.add(cls);
            } else {
                hashSet2.add(cls);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(by5.class);
        }
        this.b = Collections.unmodifiableSet(hashSet);
        this.c = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = jy9Var;
    }

    @Override // defpackage.jy9
    public final Object b(Class cls) {
        if (!this.b.contains(cls)) {
            b66.g("Attempting to request an undeclared dependency ", cls, ".");
            return null;
        }
        Object objB = this.f.b(cls);
        if (!cls.equals(by5.class)) {
            return objB;
        }
        return new c66();
    }

    @Override // defpackage.jy9
    public final jx5 d(Class cls) {
        if (this.c.contains(cls)) {
            return this.f.d(cls);
        }
        b66.g("Attempting to request an undeclared dependency Provider<", cls, ">.");
        return null;
    }

    @Override // defpackage.jy9
    public final Set e(Class cls) {
        if (this.d.contains(cls)) {
            return this.f.e(cls);
        }
        b66.g("Attempting to request an undeclared dependency Set<", cls, ">.");
        return null;
    }

    @Override // defpackage.jy9
    public final jx5 f(Class cls) {
        if (this.e.contains(cls)) {
            return this.f.f(cls);
        }
        b66.g("Attempting to request an undeclared dependency Provider<Set<", cls, ">>.");
        return null;
    }
}
