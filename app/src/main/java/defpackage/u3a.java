package defpackage;

import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u3a extends sr9 {
    public final /* synthetic */ v5a W;

    public u3a(v5a v5aVar) {
        this.W = v5aVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        v5a v5aVar = this.W;
        o89.c(i, v5aVar.Y);
        Object[] objArr = v5aVar.X;
        int i2 = i + i;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.W.Y;
    }
}
