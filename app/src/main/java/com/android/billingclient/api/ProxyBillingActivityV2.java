package com.android.billingclient.api;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import defpackage.a4;
import defpackage.b4;
import defpackage.h4;
import defpackage.i36;
import defpackage.py3;
import defpackage.ui1;
import defpackage.uq8;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivityV2 extends ui1 {
    public ResultReceiver A0;
    public h4 p0;
    public h4 q0;
    public h4 r0;
    public h4 s0;
    public h4 t0;
    public h4 u0;
    public ResultReceiver v0;
    public ResultReceiver w0;
    public ResultReceiver x0;
    public ResultReceiver y0;
    public ResultReceiver z0;

    public static final i36 p() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            i36 i36Var = new i36(5, activityOptionsMakeBasic);
            if (i >= 34) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
                return i36Var;
            }
            if (i >= 33) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityLaunchAllowed(true);
            }
            return i36Var;
        }
        if (i < 34) {
            return null;
        }
        ActivityOptions activityOptionsMakeBasic2 = ActivityOptions.makeBasic();
        i36 i36Var2 = new i36(5, activityOptionsMakeBasic2);
        if (i >= 34) {
            activityOptionsMakeBasic2.setPendingIntentBackgroundActivityStartMode(1);
            return i36Var2;
        }
        if (i >= 33) {
            activityOptionsMakeBasic2.setPendingIntentBackgroundActivityLaunchAllowed(true);
        }
        return i36Var2;
    }

    @Override // defpackage.ui1, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        final int i = 0;
        this.p0 = o(new b4(5), new a4(this) { // from class: gw8
            public final /* synthetic */ ProxyBillingActivityV2 V;

            {
                this.V = this;
            }

            @Override // defpackage.a4
            public final void a(Object obj) {
                int i2 = i;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.V;
                z3 z3Var = (z3) obj;
                switch (i2) {
                    case 0:
                        Intent intent = z3Var.V;
                        int i3 = uq8.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.v0;
                        if (resultReceiver != null) {
                            resultReceiver.send(i3, intent != null ? intent.getExtras() : null);
                        }
                        int i4 = z3Var.U;
                        if (i4 != -1 || i3 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i4 + " and billing's responseCode: " + i3);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = z3Var.V;
                        int i5 = z3Var.U;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i5 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            uq8.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i5);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i5);
                        }
                        int i6 = uq8.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.x0;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i6, extras);
                        } else {
                            uq8.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                        }
                        if (i6 != 0) {
                            uq8.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i6);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = z3Var.V;
                        int i7 = uq8.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.z0;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i7, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i8 = z3Var.U;
                        if (i8 != -1 || i7 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Billing program info dialog finished with resultCode " + i8 + " and billing's responseCode: " + i7);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        this.q0 = o(new b4(5), new a4(this) { // from class: iw8
            public final /* synthetic */ ProxyBillingActivityV2 V;

            {
                this.V = this;
            }

            @Override // defpackage.a4
            public final void a(Object obj) {
                int i2 = i;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.V;
                z3 z3Var = (z3) obj;
                switch (i2) {
                    case 0:
                        Intent intent = z3Var.V;
                        int i3 = uq8.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.w0;
                        if (resultReceiver != null) {
                            resultReceiver.send(i3, intent != null ? intent.getExtras() : null);
                        }
                        int i4 = z3Var.U;
                        if (i4 != -1 || i3 != 0) {
                            uq8.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i4 + " and billing's responseCode: " + i3);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = z3Var.V;
                        int i5 = z3Var.U;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i5 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            uq8.h("ProxyBillingActivityV2", "Launch external link flow finished with resultCode: " + i5);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i5);
                        }
                        int i6 = uq8.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.y0;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i6, extras);
                        } else {
                            uq8.h("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
                        }
                        if (i6 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Launch external link flow finished with billing responseCode: " + i6);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = z3Var.V;
                        int i7 = uq8.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.A0;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i7, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i8 = z3Var.U;
                        if (i8 != -1 || i7 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Subscription management action finished with resultCode: " + i8 + " and billing's responseCode: " + i7);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.r0 = o(new b4(5), new a4(this) { // from class: gw8
            public final /* synthetic */ ProxyBillingActivityV2 V;

            {
                this.V = this;
            }

            @Override // defpackage.a4
            public final void a(Object obj) {
                int i3 = i2;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.V;
                z3 z3Var = (z3) obj;
                switch (i3) {
                    case 0:
                        Intent intent = z3Var.V;
                        int i4 = uq8.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.v0;
                        if (resultReceiver != null) {
                            resultReceiver.send(i4, intent != null ? intent.getExtras() : null);
                        }
                        int i5 = z3Var.U;
                        if (i5 != -1 || i4 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i5 + " and billing's responseCode: " + i4);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = z3Var.V;
                        int i6 = z3Var.U;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i6 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            uq8.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i6);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i6);
                        }
                        int i7 = uq8.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.x0;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i7, extras);
                        } else {
                            uq8.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                        }
                        if (i7 != 0) {
                            uq8.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i7);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = z3Var.V;
                        int i8 = uq8.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.z0;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i8, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i9 = z3Var.U;
                        if (i9 != -1 || i8 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Billing program info dialog finished with resultCode " + i9 + " and billing's responseCode: " + i8);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        this.s0 = o(new b4(5), new a4(this) { // from class: iw8
            public final /* synthetic */ ProxyBillingActivityV2 V;

            {
                this.V = this;
            }

            @Override // defpackage.a4
            public final void a(Object obj) {
                int i3 = i2;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.V;
                z3 z3Var = (z3) obj;
                switch (i3) {
                    case 0:
                        Intent intent = z3Var.V;
                        int i4 = uq8.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.w0;
                        if (resultReceiver != null) {
                            resultReceiver.send(i4, intent != null ? intent.getExtras() : null);
                        }
                        int i5 = z3Var.U;
                        if (i5 != -1 || i4 != 0) {
                            uq8.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i5 + " and billing's responseCode: " + i4);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = z3Var.V;
                        int i6 = z3Var.U;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i6 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            uq8.h("ProxyBillingActivityV2", "Launch external link flow finished with resultCode: " + i6);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i6);
                        }
                        int i7 = uq8.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.y0;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i7, extras);
                        } else {
                            uq8.h("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
                        }
                        if (i7 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Launch external link flow finished with billing responseCode: " + i7);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = z3Var.V;
                        int i8 = uq8.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.A0;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i8, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i9 = z3Var.U;
                        if (i9 != -1 || i8 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Subscription management action finished with resultCode: " + i9 + " and billing's responseCode: " + i8);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        final int i3 = 2;
        this.t0 = o(new b4(5), new a4(this) { // from class: gw8
            public final /* synthetic */ ProxyBillingActivityV2 V;

            {
                this.V = this;
            }

            @Override // defpackage.a4
            public final void a(Object obj) {
                int i4 = i3;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.V;
                z3 z3Var = (z3) obj;
                switch (i4) {
                    case 0:
                        Intent intent = z3Var.V;
                        int i5 = uq8.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.v0;
                        if (resultReceiver != null) {
                            resultReceiver.send(i5, intent != null ? intent.getExtras() : null);
                        }
                        int i6 = z3Var.U;
                        if (i6 != -1 || i5 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i6 + " and billing's responseCode: " + i5);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = z3Var.V;
                        int i7 = z3Var.U;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i7 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            uq8.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i7);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i7);
                        }
                        int i8 = uq8.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.x0;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i8, extras);
                        } else {
                            uq8.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                        }
                        if (i8 != 0) {
                            uq8.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i8);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = z3Var.V;
                        int i9 = uq8.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.z0;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i9, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i10 = z3Var.U;
                        if (i10 != -1 || i9 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Billing program info dialog finished with resultCode " + i10 + " and billing's responseCode: " + i9);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        this.u0 = o(new b4(5), new a4(this) { // from class: iw8
            public final /* synthetic */ ProxyBillingActivityV2 V;

            {
                this.V = this;
            }

            @Override // defpackage.a4
            public final void a(Object obj) {
                int i4 = i3;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.V;
                z3 z3Var = (z3) obj;
                switch (i4) {
                    case 0:
                        Intent intent = z3Var.V;
                        int i5 = uq8.e(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.w0;
                        if (resultReceiver != null) {
                            resultReceiver.send(i5, intent != null ? intent.getExtras() : null);
                        }
                        int i6 = z3Var.U;
                        if (i6 != -1 || i5 != 0) {
                            uq8.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i6 + " and billing's responseCode: " + i5);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = z3Var.V;
                        int i7 = z3Var.U;
                        Bundle extras = intent2 != null ? intent2.getExtras() : null;
                        if (i7 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            uq8.h("ProxyBillingActivityV2", "Launch external link flow finished with resultCode: " + i7);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i7);
                        }
                        int i8 = uq8.e(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.y0;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i8, extras);
                        } else {
                            uq8.h("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
                        }
                        if (i8 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Launch external link flow finished with billing responseCode: " + i8);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = z3Var.V;
                        int i9 = uq8.e(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.A0;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i9, intent3 != null ? intent3.getExtras() : null);
                        }
                        int i10 = z3Var.U;
                        if (i10 != -1 || i9 != 0) {
                            uq8.h("ProxyBillingActivityV2", "Subscription management action finished with resultCode: " + i10 + " and billing's responseCode: " + i9);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.v0 = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.w0 = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.x0 = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.y0 = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
            }
            if (bundle.containsKey("billing_program_information_dialog_result_receiver")) {
                this.z0 = (ResultReceiver) bundle.getParcelable("billing_program_information_dialog_result_receiver");
            }
            if (bundle.containsKey("subscription_management_action_result_receiver")) {
                this.A0 = (ResultReceiver) bundle.getParcelable("subscription_management_action_result_receiver");
                return;
            }
            return;
        }
        uq8.g("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.v0 = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            h4 h4Var = this.p0;
            pendingIntent.getClass();
            IntentSender intentSender = pendingIntent.getIntentSender();
            intentSender.getClass();
            h4Var.d(new py3(intentSender, null, 0, 0), p());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.w0 = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            h4 h4Var2 = this.q0;
            pendingIntent2.getClass();
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            intentSender2.getClass();
            h4Var2.d(new py3(intentSender2, null, 0, 0), p());
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.x0 = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            h4 h4Var3 = this.r0;
            pendingIntent3.getClass();
            IntentSender intentSender3 = pendingIntent3.getIntentSender();
            intentSender3.getClass();
            h4Var3.d(new py3(intentSender3, null, 0, 0), p());
            return;
        }
        if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.y0 = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            h4 h4Var4 = this.s0;
            pendingIntent4.getClass();
            IntentSender intentSender4 = pendingIntent4.getIntentSender();
            intentSender4.getClass();
            h4Var4.d(new py3(intentSender4, null, 0, 0), p());
            return;
        }
        if (getIntent().hasExtra("billing_program_information_dialog_pending_intent")) {
            PendingIntent pendingIntent5 = (PendingIntent) getIntent().getParcelableExtra("billing_program_information_dialog_pending_intent");
            this.z0 = (ResultReceiver) getIntent().getParcelableExtra("billing_program_information_dialog_result_receiver");
            h4 h4Var5 = this.t0;
            pendingIntent5.getClass();
            IntentSender intentSender5 = pendingIntent5.getIntentSender();
            intentSender5.getClass();
            h4Var5.d(new py3(intentSender5, null, 0, 0), p());
            return;
        }
        if (getIntent().hasExtra("SUBSCRIPTION_MANAGEMENT_INTENT")) {
            PendingIntent pendingIntent6 = (PendingIntent) getIntent().getParcelableExtra("SUBSCRIPTION_MANAGEMENT_INTENT");
            this.A0 = (ResultReceiver) getIntent().getParcelableExtra("subscription_management_action_result_receiver");
            h4 h4Var6 = this.u0;
            pendingIntent6.getClass();
            IntentSender intentSender6 = pendingIntent6.getIntentSender();
            intentSender6.getClass();
            h4Var6.d(new py3(intentSender6, null, 0, 0), p());
        }
    }

    @Override // defpackage.ui1, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.v0;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.w0;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.x0;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.y0;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
        ResultReceiver resultReceiver5 = this.z0;
        if (resultReceiver5 != null) {
            bundle.putParcelable("billing_program_information_dialog_result_receiver", resultReceiver5);
        }
        ResultReceiver resultReceiver6 = this.A0;
        if (resultReceiver6 != null) {
            bundle.putParcelable("subscription_management_action_result_receiver", resultReceiver6);
        }
    }
}
