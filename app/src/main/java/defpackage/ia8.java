package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ia8 {
    public static final ia8 h;
    public final ob8 a;
    public final Executor b;
    public final Object[][] c;
    public final List d;
    public final Boolean e;
    public final Integer f;
    public final Integer g;

    static {
        ga8 ga8Var = new ga8();
        ga8Var.c = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        ga8Var.d = Collections.EMPTY_LIST;
        h = new ia8(ga8Var);
    }

    public /* synthetic */ ia8(ga8 ga8Var) {
        this.a = ga8Var.a;
        this.b = ga8Var.b;
        this.c = ga8Var.c;
        this.d = ga8Var.d;
        this.e = ga8Var.e;
        this.f = ga8Var.f;
        this.g = ga8Var.g;
    }

    public static ga8 d(ia8 ia8Var) {
        ga8 ga8Var = new ga8();
        ga8Var.a = ia8Var.a;
        ga8Var.b = ia8Var.b;
        ga8Var.c = ia8Var.c;
        ga8Var.d = ia8Var.d;
        ga8Var.e = ia8Var.e;
        ga8Var.f = ia8Var.f;
        ga8Var.g = ia8Var.g;
        return ga8Var;
    }

    public final ia8 a(ha8 ha8Var, Object obj) {
        Object[][] objArr;
        int length;
        ga8 ga8VarD = d(this);
        int i = 0;
        while (true) {
            objArr = this.c;
            length = objArr.length;
            if (i >= length) {
                i = -1;
                break;
            }
            if (ha8Var.equals(objArr[i][0])) {
                break;
            }
            i++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, (i == -1 ? 1 : 0) + length, 2);
        ga8VarD.c = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, length);
        Object[][] objArr3 = ga8VarD.c;
        if (i == -1) {
            objArr3[length] = new Object[]{ha8Var, obj};
        } else {
            objArr3[i] = new Object[]{ha8Var, obj};
        }
        return new ia8(ga8VarD);
    }

    public final Object b(ha8 ha8Var) {
        c89.n(ha8Var, "key");
        int i = 0;
        while (true) {
            Object[][] objArr = this.c;
            if (i >= objArr.length) {
                return ha8Var.c;
            }
            Object[] objArr2 = objArr[i];
            if (ha8Var == objArr2[0]) {
                return objArr2[1];
            }
            i++;
        }
    }

    public final boolean c() {
        return Boolean.TRUE.equals(this.e);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a, "deadline");
        j30VarC.i(null, "authority");
        j30VarC.i(null, "callCredentials");
        Executor executor = this.b;
        j30VarC.i(executor != null ? executor.getClass() : null, "executor");
        j30VarC.i(null, "compressorName");
        j30VarC.i(Arrays.deepToString(this.c), "customOptions");
        j30VarC.k("waitForReady", c());
        j30VarC.i(this.f, "maxInboundMessageSize");
        j30VarC.i(this.g, "maxOutboundMessageSize");
        j30VarC.i(null, "onReadyThreshold");
        j30VarC.i(this.d, "streamTracerFactories");
        return j30VarC.toString();
    }
}
