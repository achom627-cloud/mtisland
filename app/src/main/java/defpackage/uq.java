package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uq implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;

    public /* synthetic */ uq(int i, Context context, String str) {
        this.U = i;
        this.V = context;
        this.W = str;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        String str = this.W;
        Context context = this.V;
        switch (i) {
            case 0:
                xq7.M(context, str);
                break;
            case 1:
                xq7.a0(context, str);
                break;
            default:
                xq7.a0(context, str);
                break;
        }
        return mm7Var;
    }
}
