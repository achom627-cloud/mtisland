package defpackage;

import android.content.ContentResolver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y70 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ z70 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y70(z70 z70Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = z70Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        cv5 cv5Var = (cv5) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((y70) v(rp1Var, cv5Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        z70 z70Var = this.b0;
        switch (i) {
            case 0:
                y70 y70Var = new y70(z70Var, rp1Var, 0);
                y70Var.a0 = obj;
                return y70Var;
            default:
                y70 y70Var2 = new y70(z70Var, rp1Var, 1);
                y70Var2.a0 = obj;
                return y70Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        z70 z70Var = this.b0;
        switch (i) {
            case 0:
                cv5 cv5Var = (cv5) this.a0;
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ContentResolver contentResolver = z70Var.a.getContentResolver();
                Handler handler = new Handler(Looper.getMainLooper());
                cv5Var.c(Boolean.valueOf(z70Var.c()));
                x70 x70Var = new x70(handler, cv5Var, z70Var, 0);
                contentResolver.registerContentObserver(Settings.System.getUriFor("screen_brightness_mode"), false, x70Var);
                p3 p3Var = new p3(18, contentResolver, x70Var);
                this.a0 = null;
                this.Z = 1;
                return es9.d(cv5Var, p3Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                cv5 cv5Var2 = (cv5) this.a0;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                x70 x70Var2 = new x70(new Handler(Looper.getMainLooper()), cv5Var2, z70Var, 1);
                cv5Var2.c(new Float(z70.a(z70Var)));
                z70Var.b.registerContentObserver(Settings.System.getUriFor("screen_brightness"), false, x70Var2);
                p3 p3Var2 = new p3(19, z70Var, x70Var2);
                this.a0 = null;
                this.Z = 1;
                return es9.d(cv5Var2, p3Var2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
