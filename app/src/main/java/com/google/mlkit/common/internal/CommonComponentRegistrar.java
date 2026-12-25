package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.g68;
import defpackage.h36;
import defpackage.h88;
import defpackage.hc2;
import defpackage.hq6;
import defpackage.ht4;
import defpackage.hu4;
import defpackage.i36;
import defpackage.i48;
import defpackage.j69;
import defpackage.jt4;
import defpackage.k6a;
import defpackage.ki1;
import defpackage.m7a;
import defpackage.nw2;
import defpackage.p01;
import defpackage.ro3;
import defpackage.tm9;
import defpackage.vb1;
import defpackage.wd1;
import defpackage.z09;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List a() {
        ki1 ki1Var = hq6.b;
        p01 p01VarA = ki1.a(hu4.class);
        p01VarA.b(new hc2(1, 0, ht4.class));
        p01VarA.e = ro3.y0;
        ki1 ki1VarG = p01VarA.g();
        p01 p01VarA2 = ki1.a(jt4.class);
        p01VarA2.e = hu4.e0;
        ki1 ki1VarG2 = p01VarA2.g();
        p01 p01VarA3 = ki1.a(i36.class);
        p01VarA3.b(new hc2(2, 0, h36.class));
        p01VarA3.e = k6a.f0;
        ki1 ki1VarG3 = p01VarA3.g();
        p01 p01VarA4 = ki1.a(nw2.class);
        p01VarA4.b(new hc2(1, 1, jt4.class));
        p01VarA4.e = wd1.g0;
        ki1 ki1VarG4 = p01VarA4.g();
        p01 p01VarA5 = ki1.a(vb1.class);
        p01VarA5.e = ro3.x0;
        ki1 ki1VarG5 = p01VarA5.g();
        p01 p01VarA6 = ki1.a(wd1.class);
        p01VarA6.b(new hc2(1, 0, vb1.class));
        p01VarA6.e = g68.f0;
        ki1 ki1VarG6 = p01VarA6.g();
        p01 p01VarA7 = ki1.a(z09.class);
        p01VarA7.b(new hc2(1, 0, ht4.class));
        p01VarA7.e = tm9.e0;
        ki1 ki1VarG7 = p01VarA7.g();
        p01 p01VarA8 = ki1.a(h36.class);
        p01VarA8.c = 1;
        p01VarA8.b(new hc2(1, 1, z09.class));
        p01VarA8.e = m7a.j0;
        ki1 ki1VarG8 = p01VarA8.g();
        int i = i48.Z;
        Object[] objArr = {ki1Var, ki1VarG, ki1VarG2, ki1VarG3, ki1VarG4, ki1VarG5, ki1VarG6, ki1VarG7, ki1VarG8};
        j69.c(9, objArr);
        return new h88(9, objArr);
    }
}
