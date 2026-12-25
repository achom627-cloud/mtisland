package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ro extends x1 {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ vo d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro(vo voVar, Context context) {
        super(voVar);
        this.d = voVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // defpackage.x1
    public final IntentFilter e() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // defpackage.x1
    public final int g() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        int i = this.c;
        Object obj = this.e;
        switch (i) {
            case 0:
                return no.a((PowerManager) obj) ? 2 : 1;
            default:
                uu4 uu4Var = (uu4) obj;
                rg rgVar = (rg) uu4Var.X;
                LocationManager locationManager = (LocationManager) uu4Var.W;
                if (rgVar.b <= System.currentTimeMillis()) {
                    Context context = (Context) uu4Var.V;
                    Location lastKnownLocation2 = null;
                    if (z99.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (z99.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (mj7.e == null) {
                            mj7.e = new mj7();
                        }
                        mj7 mj7Var = mj7.e;
                        mj7Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - 86400000);
                        mj7Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z = mj7Var.b == 1;
                        long j2 = mj7Var.d;
                        long j3 = mj7Var.c;
                        mj7Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j4 = mj7Var.d;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        rgVar.a = z;
                        rgVar.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 < 6 || i2 >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = rgVar.a;
                }
                return z ? 2 : 1;
        }
    }

    @Override // defpackage.x1
    public final void p() {
        int i = this.c;
        vo voVar = this.d;
        switch (i) {
            case 0:
                voVar.r(true, true);
                break;
            default:
                voVar.r(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro(vo voVar, uu4 uu4Var) {
        super(voVar);
        this.d = voVar;
        this.e = uu4Var;
    }
}
