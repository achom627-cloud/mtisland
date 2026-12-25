package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class aq5 implements rl6, xc0 {
    public final String a;
    public final jb3 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final m74 i;
    public final m74 j;
    public final m74 k;

    public aq5(String str, jb3 jb3Var, int i) {
        this.a = str;
        this.b = jb3Var;
        this.c = i;
        String[] strArr = new String[i];
        final int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            strArr[i3] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i4 = this.c;
        this.f = new List[i4];
        this.g = new boolean[i4];
        this.h = lr2.U;
        x83 x83Var = new x83(this) { // from class: zp5
            public final /* synthetic */ aq5 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i5 = i2;
                aq5 aq5Var = this.V;
                switch (i5) {
                    case 0:
                        jb3 jb3Var2 = aq5Var.b;
                        return jb3Var2 != null ? jb3Var2.a() : ph9.a;
                    case 1:
                        return hg9.b(aq5Var.b != null ? new ArrayList(0) : null);
                    default:
                        return Integer.valueOf(qf9.b(aq5Var, (rl6[]) aq5Var.j.getValue()));
                }
            }
        };
        ya4 ya4Var = ya4.U;
        this.i = u8a.d(ya4Var, x83Var);
        final int i5 = 1;
        this.j = u8a.d(ya4Var, new x83(this) { // from class: zp5
            public final /* synthetic */ aq5 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i6 = i5;
                aq5 aq5Var = this.V;
                switch (i6) {
                    case 0:
                        jb3 jb3Var2 = aq5Var.b;
                        return jb3Var2 != null ? jb3Var2.a() : ph9.a;
                    case 1:
                        return hg9.b(aq5Var.b != null ? new ArrayList(0) : null);
                    default:
                        return Integer.valueOf(qf9.b(aq5Var, (rl6[]) aq5Var.j.getValue()));
                }
            }
        });
        final int i6 = 2;
        this.k = u8a.d(ya4Var, new x83(this) { // from class: zp5
            public final /* synthetic */ aq5 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i7 = i6;
                aq5 aq5Var = this.V;
                switch (i7) {
                    case 0:
                        jb3 jb3Var2 = aq5Var.b;
                        return jb3Var2 != null ? jb3Var2.a() : ph9.a;
                    case 1:
                        return hg9.b(aq5Var.b != null ? new ArrayList(0) : null);
                    default:
                        return Integer.valueOf(qf9.b(aq5Var, (rl6[]) aq5Var.j.getValue()));
                }
            }
        });
    }

    @Override // defpackage.rl6
    public final int a(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.rl6
    public final String b() {
        return this.a;
    }

    @Override // defpackage.rl6
    public c2a c() {
        return c37.b;
    }

    @Override // defpackage.rl6
    public final int d() {
        return this.c;
    }

    @Override // defpackage.rl6
    public final String e(int i) {
        return this.e[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aq5) {
            rl6 rl6Var = (rl6) obj;
            if (this.a.equals(rl6Var.b()) && Arrays.equals((rl6[]) this.j.getValue(), (rl6[]) ((aq5) obj).j.getValue())) {
                int iD = rl6Var.d();
                int i = this.c;
                if (i == iD) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (oz3.d(j(i2).b(), rl6Var.j(i2).b()) && oz3.d(j(i2).c(), rl6Var.j(i2).c())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.xc0
    public final Set g() {
        return this.h.keySet();
    }

    @Override // defpackage.rl6
    public final List getAnnotations() {
        return kr2.U;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // defpackage.rl6
    public final List i(int i) {
        List list = this.f[i];
        return list == null ? kr2.U : list;
    }

    @Override // defpackage.rl6
    public rl6 j(int i) {
        return ((p34[]) this.i.getValue())[i].c();
    }

    @Override // defpackage.rl6
    public final boolean k(int i) {
        return this.g[i];
    }

    public final void l(String str, boolean z) {
        str.getClass();
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public String toString() {
        return qf9.c(this);
    }
}
