package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x58 {
    public static final Object[] a = new Object[0];
    public static kt3 b;

    public static final void a(long j, vd5 vd5Var) {
        if (vd5Var == vd5.U) {
            if (in1.g(j) != Integer.MAX_VALUE) {
                return;
            }
            yv3.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (in1.h(j) != Integer.MAX_VALUE) {
                return;
            }
            yv3.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static final bi5 b(p27 p27Var) {
        p27Var.getClass();
        ij3 ij3Var = new ij3(1);
        for (String str : p27Var.names()) {
            List listB = p27Var.b(str);
            if (listB == null) {
                listB = kr2.U;
            }
            String strE = je1.e(0, 0, 15, str);
            ArrayList arrayList = new ArrayList(ye1.r(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(je1.e(0, 0, 11, (String) it.next()));
            }
            ij3Var.d(strE, arrayList);
        }
        return ij3Var.I();
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Memory", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(15.0f, 9.0f);
        bj5Var.h(9.0f, 9.0f);
        bj5Var.o(6.0f);
        bj5Var.g(6.0f);
        bj5Var.h(15.0f, 9.0f);
        bj5Var.c();
        hi0.B(bj5Var, 13.0f, 13.0f, -2.0f, -2.0f);
        uq1.y(bj5Var, 2.0f, 2.0f, 21.0f, 11.0f);
        bj5Var.h(21.0f, 9.0f);
        bj5Var.g(-2.0f);
        bj5Var.h(19.0f, 7.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        uq1.C(bj5Var, -2.0f, 15.0f, 3.0f, -2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-2.0f);
        bj5Var.h(11.0f, 3.0f);
        bj5Var.h(9.0f, 3.0f);
        bj5Var.o(2.0f);
        bj5Var.h(7.0f, 5.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(2.0f);
        bj5Var.h(3.0f, 9.0f);
        bj5Var.o(2.0f);
        hi0.u(bj5Var, 2.0f, 2.0f, 3.0f, 13.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.0f);
        bj5Var.c();
        bj5Var.j(17.0f, 17.0f);
        bj5Var.h(7.0f, 17.0f);
        uq1.A(bj5Var, 7.0f, 7.0f, 10.0f, 10.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final Object[] d(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i2);
            }
            i = i2;
        }
    }

    public static final Object[] e(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }
}
