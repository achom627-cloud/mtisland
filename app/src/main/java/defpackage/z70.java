package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z70 {
    public final Context a;
    public final ContentResolver b;
    public final y37 c;
    public final g06 d;
    public final g06 e;

    public z70(Context context, v22 v22Var) {
        this.a = context;
        this.b = context.getContentResolver();
        y37 y37VarA = e7a.a();
        this.c = y37VarA;
        da2 da2Var = af2.a;
        lc0 lc0VarA = l69.a(e69.h(y37VarA, o92.W));
        ov1 ov1Var = v22Var.a;
        h12 h12Var = new h12(ov1Var.v(), v22Var, 2);
        Integer numValueOf = Integer.valueOf(Build.VERSION.SDK_INT >= 33 ? 90 : 255);
        k6a k6aVar = jq6.a;
        this.d = pz9.s(h12Var, lc0VarA, k6aVar, numValueOf);
        this.e = pz9.s(pz9.i(new h12(ov1Var.v(), v22Var, 3)), lc0VarA, k6aVar, Boolean.FALSE);
    }

    public static final float a(z70 z70Var) {
        float fB;
        int i = -1;
        try {
            i = Settings.System.getInt(z70Var.b, "screen_brightness", -1);
        } catch (Throwable unused) {
        }
        if (i < 0) {
            return 0.0f;
        }
        int iIntValue = ((Number) z70Var.d.U.getValue()).intValue();
        if (((Boolean) z70Var.e.U.getValue()).booleanValue()) {
            int i2 = iIntValue - 1;
            float fB2 = xu9.b(xu9.b((i - 1) / (i2 >= 1 ? i2 : 1), 0.0f, 1.0f), 0.0f, 1.0f) * 12.0f;
            fB = xu9.b(fB2 <= 1.0f ? ((float) Math.sqrt(fB2)) * 0.5f : (((float) Math.log(fB2 - 0.28466892f)) * 0.17883277f) + 0.5599107f, 0.0f, 1.0f);
        } else {
            fB = xu9.b(i / iIntValue, 0.0f, 1.0f);
        }
        return fB;
    }

    public final void b(float f) {
        float fExp;
        int i;
        if (Settings.System.canWrite(this.a)) {
            int iIntValue = ((Number) this.d.U.getValue()).intValue();
            if (((Boolean) this.e.U.getValue()).booleanValue()) {
                float fB = xu9.b(f, 0.0f, 1.0f);
                if (fB <= 0.5f) {
                    float f2 = fB / 0.5f;
                    fExp = f2 * f2;
                } else {
                    fExp = ((float) Math.exp((fB - 0.5599107f) / 0.17883277f)) + 0.28466892f;
                }
                i = ln4.i(((xu9.b(fExp, 0.0f, 12.0f) / 12.0f) * (iIntValue - 1)) + 1.0f);
            } else {
                i = ln4.i(iIntValue * f);
            }
            ContentResolver contentResolver = this.b;
            if (Settings.System.getInt(contentResolver, "screen_brightness", -1) != i) {
                Settings.System.putInt(contentResolver, "screen_brightness", i);
            }
            if (c()) {
                Settings.System.putInt(contentResolver, "screen_brightness_mode", 0);
            }
        }
    }

    public final boolean c() {
        try {
            return Settings.System.getInt(this.b, "screen_brightness_mode") == 1;
        } catch (Settings.SettingNotFoundException unused) {
        }
    }
}
