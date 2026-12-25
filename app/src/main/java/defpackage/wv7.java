package defpackage;

import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wv7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ xv7 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wv7(xv7 xv7Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = xv7Var;
    }

    public static final void z(cv5 cv5Var, xv7 xv7Var) {
        AudioManager audioManager = xv7Var.b;
        float fY = xq7.y(audioManager);
        if (fY < 1.0f) {
            fY = 1.0f;
        }
        audioManager.getClass();
        String str = Build.MANUFACTURER;
        cv5Var.c(Float.valueOf(xu9.b(audioManager.getStreamVolume((y27.n(str, "Xiaomi", true) || y27.n(str, "poco", true)) ? 10 : 3), 0.0f, fY) / fY));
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
        return ((wv7) v(rp1Var, cv5Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        xv7 xv7Var = this.b0;
        switch (i) {
            case 0:
                wv7 wv7Var = new wv7(xv7Var, rp1Var, 0);
                wv7Var.a0 = obj;
                return wv7Var;
            default:
                wv7 wv7Var2 = new wv7(xv7Var, rp1Var, 1);
                wv7Var2.a0 = obj;
                return wv7Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        xv7 xv7Var = this.b0;
        int i2 = 1;
        switch (i) {
            case 0:
                cv5 cv5Var = (cv5) this.a0;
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
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                intentFilter.addAction("android.media.STREAM_MUTE_CHANGED_ACTION");
                vv7 vv7Var = new vv7(xv7Var, cv5Var);
                xv7Var.a.registerReceiver(vv7Var, intentFilter);
                z(cv5Var, xv7Var);
                uv7 uv7Var = new uv7(0, xv7Var, vv7Var);
                this.a0 = null;
                this.Z = 1;
                return es9.d(cv5Var, uv7Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                cv5 cv5Var2 = (cv5) this.a0;
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                vv7 vv7Var2 = new vv7(cv5Var2, xv7Var);
                cv5Var2.c(new Integer(xv7Var.b.getRingerMode()));
                xv7Var.a.registerReceiver(vv7Var2, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                uv7 uv7Var2 = new uv7(i2, xv7Var, vv7Var2);
                this.a0 = null;
                this.Z = 1;
                return es9.d(cv5Var2, uv7Var2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
