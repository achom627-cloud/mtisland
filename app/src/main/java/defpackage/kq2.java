package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kq2 extends cs9 {
    public final /* synthetic */ cs9 b;
    public final /* synthetic */ ThreadPoolExecutor c;

    public kq2(cs9 cs9Var, ThreadPoolExecutor threadPoolExecutor) {
        this.b = cs9Var;
        this.c = threadPoolExecutor;
    }

    @Override // defpackage.cs9
    public final void f(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.c;
        try {
            this.b.f(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.cs9
    public final void g(gh5 gh5Var) {
        ThreadPoolExecutor threadPoolExecutor = this.c;
        try {
            this.b.g(gh5Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
