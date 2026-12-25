package defpackage;

import android.app.Application;
import android.app.Service;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bm6 implements ab3 {
    public final Service U;
    public wu1 V;

    public bm6(Service service) {
        this.U = service;
    }

    @Override // defpackage.ab3
    public final Object d() {
        if (this.V == null) {
            Application application = this.U.getApplication();
            boolean z = application instanceof ab3;
            Class<?> cls = application.getClass();
            if (!z) {
                e83.z(cls, "Hilt service must be attached to an @HiltAndroidApp Application. Found: ");
                return null;
            }
            this.V = new wu1(((yu1) ((am6) at9.c(application, am6.class))).n, new tm9(11), new tm9(12), new k6a(12), new tm9(15), new tm9(18), new tm9(25), new cn2(26));
        }
        return this.V;
    }
}
