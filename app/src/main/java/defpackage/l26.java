package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l26 extends we1 {
    public final pb1 b;
    public final ps c;

    public l26(pb1 pb1Var, p34 p34Var) {
        super(p34Var);
        this.b = pb1Var;
        rl6 rl6VarC = p34Var.c();
        rl6VarC.getClass();
        this.c = new ps(rl6VarC, 0);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return this.c;
    }

    @Override // defpackage.z
    public final Object e() {
        return new ArrayList();
    }

    @Override // defpackage.z
    public final int f(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // defpackage.z
    public final Iterator g(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return new i0(objArr);
    }

    @Override // defpackage.z
    public final int h(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return objArr.length;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        throw null;
    }

    @Override // defpackage.z
    public final Object l(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        Object objNewInstance = Array.newInstance((Class<?>) a7a.b(this.b), arrayList.size());
        objNewInstance.getClass();
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        array.getClass();
        return array;
    }

    @Override // defpackage.we1
    public final void m(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        arrayList.add(i, obj2);
    }
}
