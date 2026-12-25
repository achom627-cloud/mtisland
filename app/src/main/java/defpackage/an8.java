package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class an8 {
    public final boolean a;
    public final List b;
    public final Collection c;
    public final Collection d;
    public final int e;
    public final cn8 f;
    public final boolean g;
    public final boolean h;

    public an8(List list, Collection collection, Collection collection2, cn8 cn8Var, boolean z, boolean z2, boolean z3, int i) {
        this.b = list;
        c89.n(collection, "drainedSubstreams");
        this.c = collection;
        this.f = cn8Var;
        this.d = collection2;
        this.g = z;
        this.a = z2;
        this.h = z3;
        this.e = i;
        c89.k("passThrough should imply buffer is null", !z2 || list == null);
        c89.k("passThrough should imply winningSubstream != null", (z2 && cn8Var == null) ? false : true);
        c89.k("passThrough should imply winningSubstream is drained", !z2 || (collection.size() == 1 && collection.contains(cn8Var)) || (collection.size() == 0 && cn8Var.b));
        c89.k("cancelled should imply committed", (z && cn8Var == null) ? false : true);
    }

    public final an8 a(cn8 cn8Var) {
        List list;
        c89.k("Already passThrough", !this.a);
        boolean z = cn8Var.b;
        Collection collectionUnmodifiableCollection = this.c;
        if (!z) {
            if (collectionUnmodifiableCollection.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(cn8Var);
            } else {
                ArrayList arrayList = new ArrayList(collectionUnmodifiableCollection);
                arrayList.add(cn8Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection = collectionUnmodifiableCollection;
        cn8 cn8Var2 = this.f;
        boolean z2 = cn8Var2 != null;
        if (z2) {
            c89.k("Another RPC attempt has already committed", cn8Var2 == cn8Var);
            list = null;
        } else {
            list = this.b;
        }
        return new an8(list, collection, this.d, cn8Var2, this.g, z2, this.h, this.e);
    }

    public final an8 b(cn8 cn8Var) {
        Collection collectionUnmodifiableCollection;
        boolean z = this.h;
        c89.k("hedging frozen", !z);
        cn8 cn8Var2 = this.f;
        c89.k("already committed", cn8Var2 == null);
        Collection collection = this.d;
        if (collection == null) {
            collectionUnmodifiableCollection = Collections.singleton(cn8Var);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(cn8Var);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new an8(this.b, this.c, collectionUnmodifiableCollection, cn8Var2, this.g, this.a, z, this.e + 1);
    }
}
