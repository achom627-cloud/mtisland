package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ss extends we1 {
    public final /* synthetic */ int b;
    public final yd4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss(p34 p34Var, int i) {
        super(p34Var);
        this.b = i;
        p34Var.getClass();
        switch (i) {
            case 1:
                super(p34Var);
                rl6 rl6VarC = p34Var.c();
                rl6VarC.getClass();
                this.c = new ps(rl6VarC, 2);
                break;
            case 2:
                super(p34Var);
                rl6 rl6VarC2 = p34Var.c();
                rl6VarC2.getClass();
                this.c = new ps(rl6VarC2, 3);
                break;
            default:
                rl6 rl6VarC3 = p34Var.c();
                rl6VarC3.getClass();
                this.c = new ps(rl6VarC3, 1);
                break;
        }
    }

    @Override // defpackage.p34
    public final rl6 c() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
        }
        return (ps) this.c;
    }

    @Override // defpackage.z
    public final Object e() {
        switch (this.b) {
            case 0:
                return new ArrayList();
            case 1:
                return new HashSet();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // defpackage.z
    public final int f(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList.size();
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet.size();
        }
    }

    @Override // defpackage.z
    public final Iterator g(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    @Override // defpackage.z
    public final int h(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        switch (this.b) {
            case 0:
                throw null;
            case 1:
                throw null;
            default:
                throw null;
        }
    }

    @Override // defpackage.z
    public final Object l(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet;
        }
    }

    @Override // defpackage.we1
    public final void m(int i, Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                arrayList.add(i, obj2);
                break;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                linkedHashSet.add(obj2);
                break;
        }
    }
}
