package com.google.mlkit.vision.barcode.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.b66;
import defpackage.cn2;
import defpackage.hc2;
import defpackage.ht4;
import defpackage.hu4;
import defpackage.ki1;
import defpackage.kq5;
import defpackage.ns8;
import defpackage.nw2;
import defpackage.p01;
import defpackage.us8;
import defpackage.v09;
import defpackage.vu8;
import defpackage.x69;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List a() {
        p01 p01VarA = ki1.a(x69.class);
        p01VarA.b(new hc2(1, 0, ht4.class));
        p01VarA.e = new cn2(28);
        ki1 ki1VarG = p01VarA.g();
        p01 p01VarA2 = ki1.a(v09.class);
        p01VarA2.b(new hc2(1, 0, x69.class));
        p01VarA2.b(new hc2(1, 0, nw2.class));
        p01VarA2.b(new hc2(1, 0, ht4.class));
        p01VarA2.e = new hu4(28);
        ki1 ki1VarG2 = p01VarA2.g();
        ns8 ns8Var = us8.V;
        Object[] objArr = {ki1VarG, ki1VarG2};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                b66.d(kq5.n("at index ", i));
                return null;
            }
        }
        return new vu8(2, objArr);
    }
}
