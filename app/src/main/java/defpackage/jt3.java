package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jt3 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final it3 j;
    public boolean k;

    public jt3(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        long j2 = (i2 & 32) != 0 ? ef1.j : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = j2;
        this.g = i3;
        this.h = z;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        it3 it3Var = new it3(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = it3Var;
        arrayList.add(it3Var);
    }

    public static void a(jt3 jt3Var, ArrayList arrayList, int i, ex6 ex6Var) {
        if (jt3Var.k) {
            vv3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ArrayList arrayList2 = jt3Var.i;
        ((it3) arrayList2.get(arrayList2.size() - 1)).j.add(new ds7("", arrayList, i, ex6Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final kt3 b() {
        if (this.k) {
            vv3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.size() <= 1) {
                it3 it3Var = this.j;
                kt3 kt3Var = new kt3(this.a, this.b, this.c, this.d, this.e, new zr7(it3Var.a, it3Var.b, it3Var.c, it3Var.d, it3Var.e, it3Var.f, it3Var.g, it3Var.h, it3Var.i, it3Var.j), this.f, this.g, this.h);
                this.k = true;
                return kt3Var;
            }
            if (this.k) {
                vv3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            it3 it3Var2 = (it3) arrayList.remove(arrayList.size() - 1);
            ((it3) arrayList.get(arrayList.size() - 1)).j.add(new zr7(it3Var2.a, it3Var2.b, it3Var2.c, it3Var2.d, it3Var2.e, it3Var2.f, it3Var2.g, it3Var2.h, it3Var2.i, it3Var2.j));
        }
    }
}
