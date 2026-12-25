package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o44 {
    public static final ds1 a = ds1.R("k");

    public static ArrayList a(u24 u24Var, ji4 ji4Var, float f, jr7 jr7Var, boolean z) {
        u24 u24Var2;
        ji4 ji4Var2;
        float f2;
        jr7 jr7Var2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (u24Var.I() == 6) {
            ji4Var.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        u24Var.h();
        while (u24Var.y()) {
            if (u24Var.R(a) != 0) {
                u24Var.U();
            } else if (u24Var.I() == 1) {
                u24Var.g();
                if (u24Var.I() == 7) {
                    u24 u24Var3 = u24Var;
                    ji4 ji4Var3 = ji4Var;
                    float f3 = f;
                    jr7 jr7Var3 = jr7Var;
                    boolean z3 = z;
                    l44 l44VarB = n44.b(u24Var3, ji4Var3, f3, jr7Var3, false, z3);
                    u24Var2 = u24Var3;
                    ji4Var2 = ji4Var3;
                    f2 = f3;
                    jr7Var2 = jr7Var3;
                    z2 = z3;
                    arrayList.add(l44VarB);
                } else {
                    u24Var2 = u24Var;
                    ji4Var2 = ji4Var;
                    f2 = f;
                    jr7Var2 = jr7Var;
                    z2 = z;
                    while (u24Var2.y()) {
                        arrayList.add(n44.b(u24Var2, ji4Var2, f2, jr7Var2, true, z2));
                    }
                }
                u24Var2.m();
                u24Var = u24Var2;
                ji4Var = ji4Var2;
                f = f2;
                jr7Var = jr7Var2;
                z = z2;
            } else {
                u24 u24Var4 = u24Var;
                arrayList.add(n44.b(u24Var4, ji4Var, f, jr7Var, false, z));
                u24Var = u24Var4;
            }
        }
        u24Var.r();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i;
        Object obj;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            l44 l44Var = (l44) arrayList.get(i2);
            i2++;
            l44 l44Var2 = (l44) arrayList.get(i2);
            l44Var.h = Float.valueOf(l44Var2.g);
            if (l44Var.c == null && (obj = l44Var2.b) != null) {
                l44Var.c = obj;
                if (l44Var instanceof ej5) {
                    ((ej5) l44Var).d();
                }
            }
        }
        l44 l44Var3 = (l44) arrayList.get(i);
        if ((l44Var3.b == null || l44Var3.c == null) && arrayList.size() > 1) {
            arrayList.remove(l44Var3);
        }
    }
}
