package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qv2 implements ay2 {
    public final /* synthetic */ int a;
    public final ix5 b;

    public /* synthetic */ qv2(ix5 ix5Var, int i) {
        this.a = i;
        this.b = ix5Var;
    }

    @Override // defpackage.ix5
    public final Object get() {
        int i = this.a;
        ix5 ix5Var = this.b;
        switch (i) {
            case 0:
                String packageName = ((Context) ix5Var.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                b66.d("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new zb6(Integer.valueOf(zb6.X).intValue(), (Context) ix5Var.get(), "com.google.android.datatransport.events");
        }
    }
}
