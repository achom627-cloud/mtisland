package defpackage;

import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jh8 extends xh8 {
    public final /* synthetic */ int V = 0;
    public final /* synthetic */ uu4 W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh8(uu4 uu4Var, od8 od8Var) {
        super(((mh8) uu4Var.X).e);
        this.X = od8Var;
        this.W = uu4Var;
    }

    @Override // defpackage.xh8
    public final void a() {
        int i = this.V;
        Object obj = this.X;
        uu4 uu4Var = this.W;
        switch (i) {
            case 0:
                int i2 = ko8.a;
                if (((pe8) uu4Var.W) == null) {
                    try {
                        ((ra8) uu4Var.V).a((od8) obj);
                    } catch (Throwable th) {
                        pe8 pe8VarE = pe8.f.d(th).e("Failed to read headers");
                        uu4Var.W = pe8VarE;
                        ((mh8) uu4Var.X).i.v(pe8VarE);
                        return;
                    }
                }
                break;
            default:
                xf8 xf8Var = (xf8) obj;
                int i3 = ko8.a;
                mh8 mh8Var = (mh8) uu4Var.X;
                if (((pe8) uu4Var.W) != null) {
                    Logger logger = dj8.a;
                    while (true) {
                        InputStream inputStreamF = xf8Var.f();
                        if (inputStreamF != null) {
                            dj8.d(inputStreamF);
                        }
                        break;
                    }
                } else {
                    while (true) {
                        try {
                            InputStream inputStreamF2 = xf8Var.f();
                            if (inputStreamF2 == null) {
                                break;
                            } else {
                                try {
                                    ((ra8) uu4Var.V).b(mh8Var.a.b(inputStreamF2));
                                    inputStreamF2.close();
                                } catch (Throwable th2) {
                                    dj8.d(inputStreamF2);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            Logger logger2 = dj8.a;
                            while (true) {
                                InputStream inputStreamF3 = xf8Var.f();
                                if (inputStreamF3 == null) {
                                    pe8 pe8VarE2 = pe8.f.d(th3).e("Failed to read message.");
                                    uu4Var.W = pe8VarE2;
                                    ((mh8) uu4Var.X).i.v(pe8VarE2);
                                }
                                dj8.d(inputStreamF3);
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh8(uu4 uu4Var, xf8 xf8Var) {
        super(((mh8) uu4Var.X).e);
        this.X = xf8Var;
        this.W = uu4Var;
    }
}
