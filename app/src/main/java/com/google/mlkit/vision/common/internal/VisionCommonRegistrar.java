package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.b66;
import defpackage.fn9;
import defpackage.hc2;
import defpackage.hu4;
import defpackage.ki1;
import defpackage.kq5;
import defpackage.p01;
import defpackage.rv4;
import defpackage.sr9;
import defpackage.sv4;
import defpackage.z1a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List a() {
        p01 p01VarA = ki1.a(sv4.class);
        p01VarA.b(new hc2(2, 0, rv4.class));
        p01VarA.e = hu4.d0;
        Object[] objArr = {p01VarA.g()};
        for (int i = 0; i < 1; i++) {
            fn9 fn9Var = sr9.V;
            if (objArr[i] == null) {
                b66.d(kq5.n("at index ", i));
                return null;
            }
        }
        fn9 fn9Var2 = sr9.V;
        return new z1a(1, objArr);
    }
}
