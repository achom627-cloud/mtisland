package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tw6 implements Parcelable, zz6, List, RandomAccess, j34 {
    public static final Parcelable.Creator<tw6> CREATOR = new sw6(0);
    public xz6 U;

    public tw6(s0 s0Var) {
        dw6 dw6VarJ = iw6.j();
        xz6 xz6Var = new xz6(dw6VarJ.g(), s0Var);
        if (!(dw6VarJ instanceof oe3)) {
            xz6Var.b = new xz6(1L, s0Var);
        }
        this.U = xz6Var;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        s0 s0Var;
        dw6 dw6VarJ;
        boolean zD;
        do {
            synchronized (os9.a) {
                xz6 xz6Var = this.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            s0 s0VarE = s0Var.e(obj);
            if (s0VarE.equals(s0Var)) {
                return false;
            }
            xz6 xz6Var3 = this.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = os9.d((xz6) iw6.w(xz6Var3, this, dw6VarJ), i, s0VarE, true);
            }
            iw6.n(dw6VarJ, this);
        } while (!zD);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        s0 s0Var;
        dw6 dw6VarJ;
        boolean zD;
        do {
            synchronized (os9.a) {
                xz6 xz6Var = this.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            s0 s0VarH = s0Var.h(collection);
            if (oz3.d(s0VarH, s0Var)) {
                return false;
            }
            xz6 xz6Var3 = this.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = os9.d((xz6) iw6.w(xz6Var3, this, dw6VarJ), i, s0VarH, true);
            }
            iw6.n(dw6VarJ, this);
        } while (!zD);
        return true;
    }

    @Override // defpackage.zz6
    public final c07 b() {
        return this.U;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        dw6 dw6VarJ;
        xz6 xz6Var = this.U;
        xz6Var.getClass();
        synchronized (iw6.c) {
            dw6VarJ = iw6.j();
            xz6 xz6Var2 = (xz6) iw6.w(xz6Var, this, dw6VarJ);
            synchronized (os9.a) {
                xz6Var2.c = nv6.V;
                xz6Var2.d++;
                xz6Var2.e++;
            }
        }
        iw6.n(dw6VarJ, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return os9.e(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return os9.e(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.zz6
    public final void e(c07 c07Var) {
        c07Var.b = this.U;
        this.U = (xz6) c07Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return os9.e(this).c.get(i);
    }

    public final void h(int i, int i2) {
        int i3;
        s0 s0Var;
        dw6 dw6VarJ;
        boolean zD;
        do {
            synchronized (os9.a) {
                xz6 xz6Var = this.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i3 = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            cl5 cl5VarI = s0Var.i();
            cl5VarI.subList(i, i2).clear();
            s0 s0VarE = cl5VarI.e();
            if (oz3.d(s0VarE, s0Var)) {
                return;
            }
            xz6 xz6Var3 = this.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = os9.d((xz6) iw6.w(xz6Var3, this, dw6VarJ), i3, s0VarE, true);
            }
            iw6.n(dw6VarJ, this);
        } while (!zD);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return os9.e(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return os9.e(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return os9.e(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new hk3(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        s0 s0Var;
        dw6 dw6VarJ;
        boolean zD;
        do {
            synchronized (os9.a) {
                xz6 xz6Var = this.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            int iIndexOf = s0Var.indexOf(obj);
            s0 s0VarK = iIndexOf != -1 ? s0Var.k(iIndexOf) : s0Var;
            if (s0VarK.equals(s0Var)) {
                return false;
            }
            xz6 xz6Var3 = this.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = os9.d((xz6) iw6.w(xz6Var3, this, dw6VarJ), i, s0VarK, true);
            }
            iw6.n(dw6VarJ, this);
        } while (!zD);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        s0 s0Var;
        dw6 dw6VarJ;
        boolean zD;
        do {
            synchronized (os9.a) {
                xz6 xz6Var = this.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            s0 s0VarJ = s0Var.j(new r0(0, collection));
            if (oz3.d(s0VarJ, s0Var)) {
                return false;
            }
            xz6 xz6Var3 = this.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = os9.d((xz6) iw6.w(xz6Var3, this, dw6VarJ), i, s0VarJ, true);
            }
            iw6.n(dw6VarJ, this);
        } while (!zD);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return os9.g(this, new r0(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        s0 s0Var;
        dw6 dw6VarJ;
        boolean zD;
        Object obj2 = get(i);
        do {
            synchronized (os9.a) {
                xz6 xz6Var = this.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i2 = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            s0 s0VarL = s0Var.l(i, obj);
            if (s0VarL.equals(s0Var)) {
                break;
            }
            xz6 xz6Var3 = this.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = os9.d((xz6) iw6.w(xz6Var3, this, dw6VarJ), i2, s0VarL, false);
            }
            iw6.n(dw6VarJ, this);
        } while (!zD);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return os9.e(this).c.b();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            wr5.a("fromIndex or toIndex are out of bounds");
        }
        return new i37(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return x58.d(this);
    }

    public final String toString() {
        xz6 xz6Var = this.U;
        xz6Var.getClass();
        return "SnapshotStateList(value=" + ((xz6) iw6.h(xz6Var)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        s0 s0Var = os9.e(this).c;
        int iB = s0Var.b();
        parcel.writeInt(iB);
        for (int i2 = 0; i2 < iB; i2++) {
            parcel.writeValue(s0Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return x58.e(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new hk3(this, i);
    }

    public tw6() {
        this(nv6.V);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        s0 s0Var;
        dw6 dw6VarJ;
        boolean zD;
        do {
            synchronized (os9.a) {
                xz6 xz6Var = this.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i2 = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            s0 s0VarC = s0Var.c(i, obj);
            if (s0VarC.equals(s0Var)) {
                return;
            }
            xz6 xz6Var3 = this.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = os9.d((xz6) iw6.w(xz6Var3, this, dw6VarJ), i2, s0VarC, true);
            }
            iw6.n(dw6VarJ, this);
        } while (!zD);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return os9.g(this, new lt1(i, collection, 6));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        s0 s0Var;
        dw6 dw6VarJ;
        boolean zD;
        Object obj = get(i);
        do {
            synchronized (os9.a) {
                xz6 xz6Var = this.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i2 = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            s0 s0VarK = s0Var.k(i);
            if (s0VarK.equals(s0Var)) {
                break;
            }
            xz6 xz6Var3 = this.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = os9.d((xz6) iw6.w(xz6Var3, this, dw6VarJ), i2, s0VarK, true);
            }
            iw6.n(dw6VarJ, this);
        } while (!zD);
        return obj;
    }
}
