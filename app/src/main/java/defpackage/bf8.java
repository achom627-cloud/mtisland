package defpackage;

import android.content.Intent;
import android.os.UserHandle;
import java.net.SocketAddress;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bf8 extends SocketAddress {
    public final Intent U;
    public final UserHandle V;

    public bf8(Intent intent, UserHandle userHandle) {
        boolean z = true;
        if (intent.getComponent() == null && intent.getPackage() == null) {
            z = false;
        }
        c89.e("'bindIntent' must be explicit. Specify either a package or ComponentName.", z);
        this.U = intent;
        this.V = userHandle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bf8) {
            bf8 bf8Var = (bf8) obj;
            if (this.U.filterEquals(bf8Var.U) && Objects.equals(this.V, bf8Var.V)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Intent intent = this.U;
        if (intent.getPackage() != null) {
            intent = intent.cloneFilter().setPackage(null);
        }
        return intent.filterHashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidComponentAddress[");
        UserHandle userHandle = this.V;
        if (userHandle != null) {
            sb.append(userHandle);
            sb.append('@');
        }
        sb.append(this.U);
        sb.append(']');
        return sb.toString();
    }
}
