package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pg1 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;

    public pg1(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        list7.getClass();
        list8.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        this.f = list6;
        this.g = list7;
        this.h = list8;
    }

    public final ff1 a() {
        Object next;
        List list = this.g;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ff1) next).a != 0);
        ff1 ff1Var = (ff1) next;
        return ff1Var == null ? (ff1) df1.H(list) : ff1Var;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    public final if1 b(Boolean bool, Long l) {
        List list;
        Object next;
        boolean zBooleanValue = bool.booleanValue();
        List list2 = this.c;
        if (zBooleanValue) {
            list = list2;
        } else {
            list = this.d;
            if (list.isEmpty()) {
                list = list2;
            }
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((if1) next).a != l.longValue());
        if1 if1Var = (if1) next;
        if (if1Var != null) {
            return if1Var;
        }
        if1 if1Var2 = (if1) df1.H(list2);
        if (if1Var2 != null) {
            return if1Var2;
        }
        return new if1(0, 0, 31, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final ff1 c(Boolean bool, Long l) {
        List list;
        Object next;
        if (bool != null ? bool.booleanValue() : false) {
            list = this.g;
        } else {
            list = this.h;
            if (list.isEmpty()) {
                list = this.g;
            }
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ff1) next).a != l.longValue());
        ff1 ff1Var = (ff1) next;
        if (ff1Var != null) {
            return ff1Var;
        }
        ff1 ff1VarA = a();
        return ff1VarA == null ? new ff1(0, 3) : ff1VarA;
    }

    public final hf1 d(Long l) {
        Object next;
        long jLongValue = l.longValue();
        List list = this.a;
        Iterator it = (jLongValue >= 1000000 ? this.b : list).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((hf1) next).a != l.longValue());
        hf1 hf1Var = (hf1) next;
        if (hf1Var != null) {
            return hf1Var;
        }
        hf1 hf1Var2 = (hf1) df1.H(list);
        if (hf1Var2 == null) {
            return new hf1(0, 0, 0, 127, 0L);
        }
        return hf1Var2;
    }

    public final if1 e() {
        if1 if1Var = (if1) df1.I(0, this.c);
        if (if1Var != null) {
            return if1Var;
        }
        return new if1(0, 0, 31, 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pg1)) {
            return false;
        }
        pg1 pg1Var = (pg1) obj;
        return oz3.d(this.a, pg1Var.a) && oz3.d(this.b, pg1Var.b) && oz3.d(this.c, pg1Var.c) && oz3.d(this.d, pg1Var.d) && oz3.d(this.e, pg1Var.e) && oz3.d(this.f, pg1Var.f) && oz3.d(this.g, pg1Var.g) && oz3.d(this.h, pg1Var.h);
    }

    public final gf1 f(Long l) {
        Object next;
        long jLongValue = l.longValue();
        List list = this.e;
        Iterator it = (jLongValue >= 1000000 ? this.f : list).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((gf1) next).a != l.longValue());
        gf1 gf1Var = (gf1) next;
        if (gf1Var != null) {
            return gf1Var;
        }
        gf1 gf1Var2 = (gf1) df1.H(list);
        return gf1Var2 == null ? new gf1(0, 7, 0L) : gf1Var2;
    }

    public final long g(float f, long j, boolean z) {
        Object next;
        Iterator it = (z ? this.g : this.h).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ff1) next).a != j);
        ff1 ff1VarA = (ff1) next;
        if (ff1VarA == null && (ff1VarA = a()) == null) {
            ff1VarA = new ff1(hw4.j(ef1.b), 1);
        }
        return ef1.b(1.0f - f, hw4.b(ff1VarA.b));
    }

    public final int hashCode() {
        return this.h.hashCode() + uq1.d(this.g, uq1.d(this.f, uq1.d(this.e, uq1.d(this.d, uq1.d(this.c, uq1.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ColorsContainer(defaultThreeDayNight=" + this.a + ", userThreeDayNight=" + this.b + ", defaultTwoDayNight=" + this.c + ", userTwoDayNight=" + this.d + ", defaultOneDayNight=" + this.e + ", userOneDayNight=" + this.f + ", defaultOne=" + this.g + ", userOne=" + this.h + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ pg1() {
        kr2 kr2Var = kr2.U;
        this(kr2Var, kr2Var, kr2Var, kr2Var, kr2Var, kr2Var, kr2Var, kr2Var);
    }
}
