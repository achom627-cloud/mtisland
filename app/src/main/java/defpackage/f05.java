package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f05 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Bundle V;

    public /* synthetic */ f05(int i, Bundle bundle) {
        this.U = i;
        this.V = bundle;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        boolean zContainsKey;
        int i = this.U;
        Bundle bundle = this.V;
        String str = (String) obj;
        switch (i) {
            case 0:
                str.getClass();
                zContainsKey = bundle.containsKey(str);
                break;
            default:
                str.getClass();
                zContainsKey = bundle.containsKey(str);
                break;
        }
        return Boolean.valueOf(!zContainsKey);
    }
}
