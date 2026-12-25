package defpackage;

import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.widget.Toast;
import com.pryshedko.mtisland.AppActivity;
import com.pryshedko.mtisland.CallPermissionActivity;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.notes.voice.VoiceNoteService;
import com.pryshedko.mtisland.service.GlobalActionBarService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jn2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn2(int i, gi5 gi5Var, fi5 fi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 7;
        this.Z = i;
        this.a0 = gi5Var;
        this.b0 = fi5Var;
    }

    public static final void A(int i, n03 n03Var, cv5 cv5Var, int i2, Boolean bool) {
        float fB = 1.0f;
        if (Build.VERSION.SDK_INT >= 33) {
            fB = xu9.b(i2 / i, 0.0f, 1.0f);
        } else if (!oz3.d(bool, Boolean.TRUE)) {
            fB = 0.0f;
        }
        n03Var.b = fB;
        cv5Var.c(Float.valueOf(fB));
    }

    /* JADX WARN: Code duplicated, block: B:227:0x0495 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object z(Object obj) throws Throwable {
        Object g66Var;
        int iL;
        float f;
        int i;
        Object g66Var2;
        tm0 tm0Var = (tm0) this.a0;
        final GlobalActionBarService globalActionBarService = (GlobalActionBarService) this.b0;
        int i2 = this.Z;
        hr0 hr0Var = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        mm7 mm7Var = mm7.a;
        int i3 = 2;
        final int i4 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            if (i2 == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        try {
            if (tm0Var instanceof hm0) {
                String str = ((hm0) tm0Var).a;
                str.getClass();
                if (aa9.c(globalActionBarService)) {
                    i07 i07Var = xq7.a;
                    Intent intent = new Intent("android.intent.action.CALL");
                    intent.setData(Uri.parse("tel:".concat(str)));
                    intent.addFlags(268435456);
                    globalActionBarService.startActivity(intent);
                } else {
                    i07 i07Var2 = xq7.a;
                    Intent intent2 = new Intent(globalActionBarService, (Class<?>) CallPermissionActivity.class);
                    intent2.addFlags(268435456);
                    globalActionBarService.startActivity(intent2);
                }
            } else if (tm0Var instanceof im0) {
                String str2 = ((im0) tm0Var).a;
                i07 i07Var3 = xq7.a;
                str2.getClass();
                Intent launchIntentForPackage = globalActionBarService.getPackageManager().getLaunchIntentForPackage(str2);
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(268435456);
                }
                globalActionBarService.startActivity(launchIntentForPackage);
            } else {
                final int i5 = 0;
                if (tm0Var instanceof rm0) {
                    rm0 rm0Var = (rm0) tm0Var;
                    String str3 = rm0Var.a;
                    String str4 = rm0Var.b;
                    String str5 = rm0Var.c;
                    i07 i07Var4 = xq7.a;
                    str3.getClass();
                    str4.getClass();
                    str5.getClass();
                    Intent intent3 = new Intent(str3);
                    if (str4.length() > 0) {
                        int iOrdinal = xq7.g(str5).ordinal();
                        if (iOrdinal == 0) {
                            Integer numU = y27.u(str5);
                            if (numU != null) {
                                intent3.putExtra(str4, numU.intValue());
                            }
                        } else if (iOrdinal == 1) {
                            Long lV = y27.v(str5);
                            if (lV != null) {
                                intent3.putExtra(str4, lV.longValue());
                            }
                        } else if (iOrdinal == 2) {
                            Double dJ = x27.j(str5);
                            if (dJ != null) {
                                intent3.putExtra(str4, dJ.doubleValue());
                            }
                        } else if (iOrdinal == 3) {
                            intent3.putExtra(str4, Boolean.parseBoolean(str5));
                        } else {
                            if (iOrdinal != 4) {
                                throw new ii1();
                            }
                            intent3.putExtra(str4, str5);
                        }
                    }
                    try {
                        globalActionBarService.sendBroadcast(intent3);
                        g66Var2 = mm7Var;
                    } catch (Throwable th) {
                        g66Var2 = new g66(th);
                    }
                    if (j66.a(g66Var2) != null) {
                        Toast.makeText(c3a.a(globalActionBarService), R.string.send_intent_error, 0).show();
                    }
                } else {
                    if (tm0Var instanceof sm0) {
                        dt7 dt7Var = globalActionBarService.a0;
                        if (dt7Var != null) {
                            dt7Var.i(((sm0) tm0Var).a);
                            return mm7Var;
                        }
                        oz3.i("vibrationManager");
                        throw null;
                    }
                    if (tm0Var instanceof lm0) {
                        globalActionBarService.f().o();
                        if (!((Boolean) globalActionBarService.f().P.getValue()).booleanValue()) {
                            Intent intent4 = new Intent("android.settings.panel.action.INTERNET_CONNECTIVITY");
                            intent4.addFlags(268435456);
                            globalActionBarService.startActivity(intent4);
                        }
                    } else if (tm0Var instanceof om0) {
                        globalActionBarService.f().o();
                        Intent intent5 = new Intent("android.settings.panel.action.VOLUME");
                        intent5.addFlags(268435456);
                        globalActionBarService.startActivity(intent5);
                    } else if (tm0Var instanceof pm0) {
                        globalActionBarService.f().o();
                        if (!((Boolean) globalActionBarService.f().P.getValue()).booleanValue()) {
                            Intent intent6 = new Intent("android.settings.panel.action.WIFI");
                            intent6.addFlags(268435456);
                            globalActionBarService.startActivity(intent6);
                        }
                    } else if (tm0Var instanceof jm0) {
                        globalActionBarService.f().o();
                        if (!((Boolean) globalActionBarService.f().P.getValue()).booleanValue()) {
                            Intent intent7 = new Intent("android.settings.BLUETOOTH_SETTINGS");
                            intent7.addFlags(268435456);
                            globalActionBarService.startActivity(intent7);
                        }
                    } else if (tm0Var instanceof km0) {
                        globalActionBarService.f().o();
                        if (!((Boolean) globalActionBarService.f().P.getValue()).booleanValue()) {
                            Intent intent8 = new Intent("android.settings.DEVICE_INFO_SETTINGS");
                            intent8.addFlags(268435456);
                            globalActionBarService.startActivity(intent8);
                        }
                    } else if (tm0Var instanceof nm0) {
                        globalActionBarService.f().o();
                        if (!((Boolean) globalActionBarService.f().P.getValue()).booleanValue()) {
                            Intent intent9 = new Intent("android.settings.SECURITY_SETTINGS");
                            intent9.addFlags(268435456);
                            globalActionBarService.startActivity(intent9);
                        }
                    } else if (tm0Var instanceof mm0) {
                        i07 i07Var5 = xq7.a;
                        Intent intent10 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                        intent10.addFlags(268435456);
                        globalActionBarService.startActivity(intent10);
                    } else if (tm0Var instanceof qm0) {
                        qm0 qm0Var = (qm0) tm0Var;
                        int i6 = qm0Var.a;
                        int i7 = qm0Var.b + 1;
                        i07 i07Var6 = xq7.a;
                        float f2 = globalActionBarService.getResources().getDisplayMetrics().widthPixels;
                        float f3 = globalActionBarService.getResources().getDisplayMetrics().heightPixels;
                        float fIntValue = ((Number) new g77(new nk7(13)).getValue()).intValue();
                        float fZ = xq7.z(globalActionBarService);
                        int i8 = st6.a;
                        float fH = xq7.h(56.0f, globalActionBarService);
                        float f4 = fIntValue + fH;
                        float f5 = (f3 - fZ) - fH;
                        float f6 = f2 - fH;
                        float f7 = (fH + f6) / 2.0f;
                        float f8 = (f4 + f5) / 2.0f;
                        float f9 = 2.0f * (f5 - f4);
                        float f10 = f6 - fH;
                        if (i7 < 1) {
                            i = 1;
                            f = f8;
                        } else {
                            f = f8;
                            i = i7;
                        }
                        xq7.b0(f7, f10, f, f9, i6, i, globalActionBarService);
                    } else {
                        if (tm0Var instanceof em0) {
                            k1 k1Var = ((em0) tm0Var).a;
                            k1Var.getClass();
                            int iOrdinal2 = k1Var.ordinal();
                            if (iOrdinal2 == 0) {
                                globalActionBarService.performGlobalAction(1);
                                return mm7Var;
                            }
                            if (iOrdinal2 == 1) {
                                globalActionBarService.performGlobalAction(2);
                                return mm7Var;
                            }
                            if (iOrdinal2 == 2) {
                                globalActionBarService.performGlobalAction(3);
                                return mm7Var;
                            }
                            ev2.m();
                            return null;
                        }
                        if (oz3.d(tm0Var, fm0.a)) {
                            if (globalActionBarService.a0 != null) {
                                return mm7Var;
                            }
                            oz3.i("vibrationManager");
                            throw null;
                        }
                        if (oz3.d(tm0Var, fm0.c)) {
                            qx0 qx0VarF = globalActionBarService.f();
                            qx0VarF.u0.c(Float.valueOf(qx0VarF.v0));
                            return mm7Var;
                        }
                        if (oz3.d(tm0Var, fm0.d)) {
                            qx0 qx0VarF2 = globalActionBarService.f();
                            if (!aa9.d(globalActionBarService)) {
                                qx0VarF2.b(new sm0(et7.Z));
                                return mm7Var;
                            }
                            AudioManager audioManager = qx0VarF2.d.b;
                            int ringerMode = audioManager.getRingerMode();
                            if (ringerMode != 0) {
                                if (ringerMode == 1) {
                                    i3 = 0;
                                } else if (ringerMode == 2) {
                                    i3 = 1;
                                }
                            }
                            audioManager.setRingerMode(i3);
                            return mm7Var;
                        }
                        if (oz3.d(tm0Var, fm0.b)) {
                            z70 z70Var = globalActionBarService.f().e;
                            if (Settings.System.canWrite(z70Var.a)) {
                                Settings.System.putInt(z70Var.b, "screen_brightness_mode", !z70Var.c() ? 1 : 0);
                                return mm7Var;
                            }
                        } else {
                            if (oz3.d(tm0Var, fm0.e)) {
                                globalActionBarService.f().o();
                                return mm7Var;
                            }
                            if (oz3.d(tm0Var, fm0.o)) {
                                globalActionBarService.o((zz0) globalActionBarService.f().I.U.getValue());
                                return mm7Var;
                            }
                            boolean zD = oz3.d(tm0Var, fm0.p);
                            hr1 hr1Var = hr1.U;
                            if (zD) {
                                da2 da2Var = af2.a;
                                ei3 ei3Var = yj4.a.Z;
                                be3 be3Var = new be3(i5, objArr2 == true ? 1 : 0, globalActionBarService);
                                this.Z = 1;
                                if (t7a.g(ei3Var, be3Var, this) == hr1Var) {
                                    return hr1Var;
                                }
                            } else {
                                if (oz3.d(tm0Var, fm0.m)) {
                                    globalActionBarService.f().o();
                                    int iOrdinal3 = globalActionBarService.c().O.ordinal();
                                    if (iOrdinal3 == 0) {
                                        iL = globalActionBarService.c().l();
                                    } else {
                                        if (iOrdinal3 != 1 && iOrdinal3 != 2 && iOrdinal3 != 3) {
                                            ev2.m();
                                            return null;
                                        }
                                        iL = globalActionBarService.c().l() + globalActionBarService.c().n();
                                    }
                                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: yd3
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i9 = i5;
                                            GlobalActionBarService globalActionBarService2 = globalActionBarService;
                                            switch (i9) {
                                                case 0:
                                                    int i10 = GlobalActionBarService.C0;
                                                    globalActionBarService2.performGlobalAction(9);
                                                    break;
                                                default:
                                                    int i11 = GlobalActionBarService.C0;
                                                    globalActionBarService2.performGlobalAction(9);
                                                    break;
                                            }
                                        }
                                    }, (long) (iL * 1.2f));
                                    return mm7Var;
                                }
                                if (oz3.d(tm0Var, fm0.n)) {
                                    dt7 dt7Var2 = globalActionBarService.a0;
                                    if (dt7Var2 == null) {
                                        oz3.i("vibrationManager");
                                        throw null;
                                    }
                                    dt7Var2.e();
                                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: yd3
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i9 = i4;
                                            GlobalActionBarService globalActionBarService2 = globalActionBarService;
                                            switch (i9) {
                                                case 0:
                                                    int i10 = GlobalActionBarService.C0;
                                                    globalActionBarService2.performGlobalAction(9);
                                                    break;
                                                default:
                                                    int i11 = GlobalActionBarService.C0;
                                                    globalActionBarService2.performGlobalAction(9);
                                                    break;
                                            }
                                        }
                                    }, 0L);
                                    return mm7Var;
                                }
                                if (oz3.d(tm0Var, fm0.g)) {
                                    globalActionBarService.performGlobalAction(8);
                                    return mm7Var;
                                }
                                if (oz3.d(tm0Var, fm0.h)) {
                                    i07 i07Var7 = xq7.a;
                                    Intent intent11 = new Intent(globalActionBarService, (Class<?>) AppActivity.class);
                                    intent11.addFlags(335544320);
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("showUnlock", true);
                                    intent11.putExtras(bundle);
                                    globalActionBarService.startActivity(intent11);
                                } else if (oz3.d(tm0Var, fm0.k)) {
                                    i07 i07Var8 = xq7.a;
                                    Intent intent12 = new Intent("android.intent.action.POWER_USAGE_SUMMARY");
                                    intent12.addFlags(268435456);
                                    globalActionBarService.startActivity(intent12);
                                } else if (oz3.d(tm0Var, fm0.l)) {
                                    i07 i07Var9 = xq7.a;
                                    Intent intent13 = new Intent("android.settings.DISPLAY_SETTINGS");
                                    intent13.addFlags(268435456);
                                    globalActionBarService.startActivity(intent13);
                                } else if (oz3.d(tm0Var, fm0.f)) {
                                    this.Z = 2;
                                    da2 da2Var2 = af2.a;
                                    Object objG = t7a.g(yj4.a.Z, new be3(i3, objArr == true ? 1 : 0, globalActionBarService), this);
                                    if (objG != hr1Var) {
                                        objG = mm7Var;
                                    }
                                    if (objG == hr1Var) {
                                        return hr1Var;
                                    }
                                } else if (oz3.d(tm0Var, fm0.i)) {
                                    i07 i07Var10 = xq7.a;
                                    Intent intent14 = new Intent("android.intent.action.VIEW");
                                    intent14.setClassName("com.openai.chatgpt", "com.openai.voice.assistant.AssistantActivity");
                                    intent14.addFlags(268435456);
                                    intent14.addCategory("android.intent.category.DEFAULT");
                                    try {
                                        globalActionBarService.startActivity(intent14);
                                        g66Var = mm7Var;
                                    } catch (Throwable th2) {
                                        g66Var = new g66(th2);
                                    }
                                    if (j66.a(g66Var) != null) {
                                        Intent intent15 = new Intent("android.intent.action.VIEW", Uri.parse("https://chat.openai.com"));
                                        intent15.addFlags(268435456);
                                        globalActionBarService.startActivity(intent15);
                                    }
                                } else if (oz3.d(tm0Var, fm0.j)) {
                                    qx0 qx0VarF3 = globalActionBarService.f();
                                    Object value = qx0VarF3.x0.getValue();
                                    hr0 hr0Var2 = value instanceof hr0 ? (hr0) value : null;
                                    if (hr0Var2 == null) {
                                        Object value2 = qx0VarF3.w0.getValue();
                                        if (value2 instanceof hr0) {
                                            hr0Var = (hr0) value2;
                                        }
                                    } else {
                                        hr0Var = hr0Var2;
                                    }
                                    if (hr0Var != null) {
                                        qx0.q(qx0VarF3, hr0Var.b);
                                        return mm7Var;
                                    }
                                } else {
                                    if (!(tm0Var instanceof gm0)) {
                                        ev2.m();
                                        return null;
                                    }
                                    a55 a55Var = ((gm0) tm0Var).a;
                                    int i9 = GlobalActionBarService.C0;
                                    int iOrdinal4 = a55Var.ordinal();
                                    if (iOrdinal4 != 0) {
                                        if (iOrdinal4 == 1) {
                                            tz6 tz6Var = VoiceNoteService.d0;
                                            u19.e(globalActionBarService);
                                        } else {
                                            if (iOrdinal4 != 2) {
                                                ev2.m();
                                                return null;
                                            }
                                            tz6 tz6Var2 = g55.a;
                                            Intent intentPutExtra = new Intent(globalActionBarService, (Class<?>) AppActivity.class).addFlags(872415232).putExtra("open_capsule_notes", true);
                                            intentPutExtra.getClass();
                                            globalActionBarService.startActivity(intentPutExtra);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return mm7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws Exception {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 3:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 4:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 5:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 6:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 7:
                ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 8:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 9:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 10:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 11:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 12:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 13:
                return ((jn2) v((rp1) obj2, (cv5) obj)).x(mm7Var);
            case 14:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 15:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 16:
                return ((jn2) v((rp1) obj2, (cv5) obj)).x(mm7Var);
            case 17:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 18:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 19:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 20:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 21:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 22:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 23:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 24:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 25:
                return ((jn2) v((rp1) obj2, (tm0) obj)).x(mm7Var);
            case 26:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return ((jn2) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((jn2) v((rp1) obj2, (ch5) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                return new jn2((ln2) this.a0, (ff1) obj2, rp1Var, 0);
            case 1:
                return new jn2((tn2) this.a0, (vr4) obj2, rp1Var, 1);
            case 2:
                return new jn2((tn2) this.a0, (mt0) obj2, rp1Var, 2);
            case 3:
                return new jn2((tn2) this.a0, (bx2) obj2, rp1Var, 3);
            case 4:
                return new jn2((eo2) this.a0, (tl7) obj2, rp1Var, 4);
            case 5:
                return new jn2((zo2) this.a0, (ff1) obj2, rp1Var, 5);
            case 6:
                return new jn2((yp2) this.a0, (lj) obj2, rp1Var, 6);
            case 7:
                return new jn2(this.Z, (gi5) this.a0, (fi5) obj2, rp1Var);
            case 8:
                return new jn2((av2) this.a0, (xr0) obj2, rp1Var, 8);
            case 9:
                return new jn2((av2) this.a0, (ur0) obj2, rp1Var, 9);
            case 10:
                return new jn2((av2) this.a0, (ff1) obj2, rp1Var, 10);
            case 11:
                return new jn2((cw2) this.a0, (rv2) obj2, rp1Var, 11);
            case 12:
                return new jn2((ic1) this.a0, (yh0) obj2, rp1Var, 12);
            case 13:
                jn2 jn2Var = new jn2((n03) obj2, rp1Var, 13);
                jn2Var.a0 = obj;
                return jn2Var;
            case 14:
                return new jn2((o13) this.a0, (l13) obj2, rp1Var, 14);
            case 15:
                return new jn2((o13) this.a0, (qy3) obj2, rp1Var, 15);
            case 16:
                jn2 jn2Var2 = new jn2((t13) obj2, rp1Var, 16);
                jn2Var2.a0 = obj;
                return jn2Var2;
            case 17:
                return new jn2((qc3) this.a0, (rr) obj2, rp1Var, 17);
            case 18:
                return new jn2((qc3) this.a0, (k1) obj2, rp1Var, 18);
            case 19:
                return new jn2((qc3) this.a0, (rc3) obj2, rp1Var, 19);
            case 20:
                return new jn2((qc3) this.a0, (pv4) obj2, rp1Var, 20);
            case 21:
                return new jn2((qc3) this.a0, (a55) obj2, rp1Var, 21);
            case 22:
                return new jn2((qd3) this.a0, (jl7) obj2, rp1Var, 22);
            case 23:
                return new jn2((GlobalActionBarService) obj2, rp1Var, 23);
            case 24:
                return new jn2((tm0) this.a0, (GlobalActionBarService) obj2, rp1Var, 24);
            case 25:
                jn2 jn2Var3 = new jn2((GlobalActionBarService) obj2, rp1Var, 25);
                jn2Var3.a0 = obj;
                return jn2Var3;
            case 26:
                return new jn2((nx4) this.a0, (dt7) obj2, rp1Var, 26);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new jn2((dt7) this.a0, (oy4) obj2, rp1Var, 27);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new jn2((vi3) this.a0, (pi3) obj2, rp1Var, 28);
            default:
                jn2 jn2Var4 = new jn2((pj3) obj2, rp1Var, 29);
                jn2Var4.a0 = obj;
                return jn2Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:428:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x01ad A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x019b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x014a A[PHI: r0
      0x014a: PHI (r0v83 g90) = (r0v96 g90), (r0v101 g90) binds: [B:76:0x0185, B:65:0x0143] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x0170 A[PHI: r0 r8
      0x0170: PHI (r0v96 g90) = (r0v97 g90), (r0v99 g90) binds: [B:71:0x016c, B:67:0x014c] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r8v23 java.lang.Object) = (r8v28 java.lang.Object), (r8v29 java.lang.Object) binds: [B:71:0x016c, B:67:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0178  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a1 A[Catch: all -> 0x01d1, TryCatch #0 {all -> 0x01d1, blocks: (B:79:0x0193, B:80:0x019b, B:82:0x01a1, B:85:0x01ae, B:87:0x01b4, B:89:0x01ba, B:91:0x01c0, B:96:0x01ca), top: B:425:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0163 -> B:70:0x0164). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r36) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jn2.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn2(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn2(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.b0 = obj2;
    }
}
