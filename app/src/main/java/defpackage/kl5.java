package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kl5 {
    public final ArrayList a;
    public int b;
    public boolean c;
    public nn1 d;
    private volatile /* synthetic */ Object interceptors$delegate;

    public kl5(nn1... nn1VarArr) {
        new wl1();
        this.a = qz8.m(Arrays.copyOf(nn1VarArr, nn1VarArr.length));
        this.interceptors$delegate = null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[LOOP:2: B:33:0x007d->B:34:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b A[LOOP:1: B:26:0x005b->B:36:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x008e A[EDGE_INSN: B:48:0x008e->B:37:0x008e BREAK  A[LOOP:1: B:26:0x005b->B:36:0x008b], SYNTHETIC] */
    public final Object a(Object obj, Object obj2, sp1 sp1Var) {
        ArrayList arrayList;
        int i;
        int i2;
        Object obj3;
        fl5 fl5Var;
        List list;
        int size;
        int i3;
        int i4;
        xq1 xq1VarI = sp1Var.i();
        if (((List) this.interceptors$delegate) == null) {
            int i5 = this.b;
            if (i5 == 0) {
                this.interceptors$delegate = kr2.U;
                this.c = false;
                this.d = null;
            } else {
                ArrayList arrayList2 = this.a;
                if (i5 != 1 || (i4 = qz8.i(arrayList2)) < 0) {
                    arrayList = new ArrayList();
                    i = qz8.i(arrayList2);
                    if (i >= 0) {
                        i2 = 0;
                        while (true) {
                            obj3 = arrayList2.get(i2);
                            if (obj3 instanceof fl5) {
                                fl5Var = (fl5) obj3;
                            } else {
                                fl5Var = null;
                            }
                            if (fl5Var != null) {
                                list = fl5Var.c;
                                arrayList.ensureCapacity(list.size() + arrayList.size());
                                size = list.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    arrayList.add(list.get(i3));
                                }
                            }
                            if (i2 != i) {
                                break;
                            }
                            i2++;
                        }
                    }
                    this.interceptors$delegate = arrayList;
                    this.c = false;
                    this.d = null;
                } else {
                    int i6 = 0;
                    while (true) {
                        Object obj4 = arrayList2.get(i6);
                        fl5 fl5Var2 = obj4 instanceof fl5 ? (fl5) obj4 : null;
                        if (fl5Var2 != null && !fl5Var2.c.isEmpty()) {
                            List list2 = fl5Var2.c;
                            fl5Var2.d = true;
                            this.interceptors$delegate = list2;
                            this.c = false;
                            this.d = fl5Var2.a;
                        } else if (i6 != i4) {
                            i6++;
                        } else {
                            arrayList = new ArrayList();
                            i = qz8.i(arrayList2);
                            if (i >= 0) {
                                i2 = 0;
                                while (true) {
                                    obj3 = arrayList2.get(i2);
                                    if (obj3 instanceof fl5) {
                                        fl5Var = (fl5) obj3;
                                    } else {
                                        fl5Var = null;
                                    }
                                    if (fl5Var != null) {
                                        list = fl5Var.c;
                                        arrayList.ensureCapacity(list.size() + arrayList.size());
                                        size = list.size();
                                        while (i3 < size) {
                                            arrayList.add(list.get(i3));
                                        }
                                    }
                                    if (i2 != i) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            this.interceptors$delegate = arrayList;
                            this.c = false;
                            this.d = null;
                        }
                    }
                }
            }
        }
        this.c = true;
        List list3 = (List) this.interceptors$delegate;
        list3.getClass();
        boolean zD = d();
        obj.getClass();
        obj2.getClass();
        xq1VarI.getClass();
        return ((ml5.a || zD) ? new n82(obj, list3, obj2, xq1VarI) : new d67(obj2, obj, list3)).a(obj2, sp1Var);
    }

    public final fl5 b(nn1 nn1Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == nn1Var) {
                fl5 fl5Var = new fl5(nn1Var, pl5.b);
                arrayList.set(i, fl5Var);
                return fl5Var;
            }
            if (obj instanceof fl5) {
                fl5 fl5Var2 = (fl5) obj;
                if (fl5Var2.a == nn1Var) {
                    return fl5Var2;
                }
            }
        }
        return null;
    }

    public final int c(nn1 nn1Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == nn1Var || ((obj instanceof fl5) && ((fl5) obj).a == nn1Var)) {
                return i;
            }
        }
        return -1;
    }

    public abstract boolean d();

    public final boolean e(nn1 nn1Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == nn1Var) {
                return true;
            }
            if ((obj instanceof fl5) && ((fl5) obj).a == nn1Var) {
                return true;
            }
        }
        return false;
    }

    public final void f(nn1 nn1Var, o93 o93Var) {
        nn1Var.getClass();
        fl5 fl5VarB = b(nn1Var);
        if (fl5VarB == null) {
            throw new w0("Phase " + nn1Var + " was not registered for this pipeline", 2);
        }
        List list = (List) this.interceptors$delegate;
        if (!this.a.isEmpty() && list != null && !this.c && (!(list instanceof h34) || (list instanceof j34))) {
            if (oz3.d(this.d, nn1Var)) {
                list.add(o93Var);
            } else if (nn1Var == df1.P(this.a) || c(nn1Var) == qz8.i(this.a)) {
                fl5 fl5VarB2 = b(nn1Var);
                fl5VarB2.getClass();
                if (fl5VarB2.d) {
                    fl5VarB2.c = df1.o0(fl5VarB2.c);
                    fl5VarB2.d = false;
                }
                fl5VarB2.c.add(o93Var);
                list.add(o93Var);
            }
            this.b++;
            return;
        }
        if (fl5VarB.d) {
            fl5VarB.c = df1.o0(fl5VarB.c);
            fl5VarB.d = false;
        }
        fl5VarB.c.add(o93Var);
        this.b++;
        this.interceptors$delegate = null;
        this.c = false;
        this.d = null;
    }
}
