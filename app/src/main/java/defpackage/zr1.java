package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zr1 implements ay2 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ zr1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ix5
    public final Object get() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return new ic1(15, (Context) ((zr1) obj).b, new ro3(26), new g68(25));
            default:
                return obj;
        }
    }
}
