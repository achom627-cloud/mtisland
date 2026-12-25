package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x38 extends f28 implements IInterface {
    public final /* synthetic */ int e;
    public final /* synthetic */ p87 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x38(p87 p87Var, int i) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", 1);
        this.e = i;
        this.f = p87Var;
    }

    @Override // defpackage.f28
    public final boolean f(int i, Parcel parcel, Parcel parcel2) {
        p87 p87Var = this.f;
        int i2 = this.e;
        if (i == 1) {
            Status status = (Status) a38.a(parcel, Status.CREATOR);
            ru4 ru4Var = (ru4) a38.a(parcel, ru4.CREATOR);
            a38.b(parcel);
            switch (i2) {
                case 0:
                    s8a.d(status, ru4Var, p87Var);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i == 2) {
            Status status2 = (Status) a38.a(parcel, Status.CREATOR);
            tu4 tu4Var = (tu4) a38.a(parcel, tu4.CREATOR);
            a38.b(parcel);
            switch (i2) {
                case 1:
                    s8a.d(status2, tu4Var, p87Var);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i == 3) {
            a38.b(parcel);
            b66.b();
            return false;
        }
        if (i != 4) {
            return false;
        }
        a38.b(parcel);
        b66.b();
        return false;
    }
}
