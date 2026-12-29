package com.anewyear.jordan;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int INK = Color.rgb(25, 39, 67);
    private static final int MUTED = Color.rgb(105, 117, 139);
    private static final int BLUE = Color.rgb(40, 91, 220);
    private static final int PALE = Color.rgb(242, 246, 255);
    private static final int BORDER = Color.rgb(224, 231, 242);

    private String selectedService = "Free Fire";
    private EditText recipientInput;
    private EditText amountInput;
    private TextView selectedLabel;
    private Button[] serviceButtons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(248, 250, 255));
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        setContentView(createScreen());
    }

    private View createScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.rgb(248, 250, 255));

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(22), dp(20), dp(22), dp(30));
        page.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        scroll.addView(page);

        TextView eyebrow = text("خدمات الأردن الرقمية", 13, BLUE, false);
        page.addView(eyebrow, bottom(8));

        TextView title = text("أهلاً بك 👋", 29, INK, true);
        page.addView(title, bottom(7));

        TextView intro = text("اختر الخدمة وجرّب خطوات الطلب", 15, MUTED, false);
        page.addView(intro, bottom(20));

        LinearLayout banner = card(PALE, BORDER);
        TextView bannerText = text(
                "نسخة تجريبية فقط\nلا يتم تنفيذ شحن أو تحويل أموال حقيقي.",
                14, INK, true);
        bannerText.setLineSpacing(dp(4), 1f);
        banner.addView(bannerText);
        page.addView(banner, bottom(20));

        TextView section = text("اختر الخدمة", 17, INK, true);
        page.addView(section, bottom(10));

        String[] services = {"Free Fire", "PUBG Mobile", "Orange", "Umniah", "تحويل محفظة"};
        serviceButtons = new Button[services.length];
        for (int i = 0; i < services.length; i++) {
            String service = services[i];
            Button serviceButton = new Button(this);
            serviceButton.setAllCaps(false);
            serviceButton.setText(service);
            serviceButton.setTextSize(15);
            serviceButton.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
            serviceButton.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
            serviceButton.setPadding(dp(16), 0, dp(16), 0);
            serviceButton.setTextColor(service.equals(selectedService) ? Color.WHITE : INK);
            serviceButton.setBackground(background(
                    service.equals(selectedService) ? BLUE : Color.WHITE,
                    service.equals(selectedService) ? BLUE : BORDER,
                    14));
            serviceButton.setOnClickListener(v -> selectService(service));
            serviceButtons[i] = serviceButton;
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(52));
            params.bottomMargin = dp(8);
            page.addView(serviceButton, params);
        }

        selectedLabel = text("تفاصيل الخدمة: " + selectedService, 16, INK, true);
        selectedLabel.setPadding(0, dp(16), 0, dp(10));
        page.addView(selectedLabel);

        recipientInput = input("رقم الهاتف أو معرّف اللاعب");
        page.addView(recipientInput, bottom(12));

        amountInput = input("المبلغ بالدينار الأردني");
        amountInput.setInputType(android.text.InputType.TYPE_CLASS_NUMBER
                | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        page.addView(amountInput, bottom(16));

        Button submit = new Button(this);
        submit.setAllCaps(false);
        submit.setText("متابعة تجريبية");
        submit.setTextSize(16);
        submit.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        submit.setTextColor(Color.WHITE);
        submit.setBackground(background(BLUE, BLUE, 14));
        submit.setOnClickListener(v -> showDemoMessage());
        page.addView(submit, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));

        TextView footer = text("لا تدخل كلمات مرور أو بيانات بطاقات الدفع.", 12, MUTED, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        footerParams.topMargin = dp(18);
        page.addView(footer, footerParams);
        return scroll;
    }

    private void selectService(String service) {
        selectedService = service;
        selectedLabel.setText("تفاصيل الخدمة: " + service);
        for (Button button : serviceButtons) {
            boolean selected = button.getText().toString().equals(service);
            button.setTextColor(selected ? Color.WHITE : INK);
            button.setBackground(background(selected ? BLUE : Color.WHITE,
                    selected ? BLUE : BORDER, 14));
        }
    }

    private void showDemoMessage() {
        ((InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE))
                .hideSoftInputFromWindow(recipientInput.getWindowToken(), 0);
        new AlertDialog.Builder(this)
                .setTitle("محاكاة فقط")
                .setMessage("هذا نموذج تجريبي. لم يتم إرسال بياناتك أو تنفيذ شحن أو تحويل أموال.")
                .setPositiveButton("حسناً", null)
                .show();
    }

    private EditText input(String hint) {
        EditText field = new EditText(this);
        field.setSingleLine(true);
        field.setTextSize(15);
        field.setTextColor(INK);
        field.setHintTextColor(MUTED);
        field.setHint(hint);
        field.setPadding(dp(15), 0, dp(15), 0);
        field.setBackground(background(Color.WHITE, BORDER, 14));
        field.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        return field;
    }

    private LinearLayout card(int color, int stroke) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(15), dp(16), dp(15));
        box.setBackground(background(color, stroke, 14));
        return box;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        view.setGravity(Gravity.RIGHT);
        view.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        return view;
    }

    private LinearLayout.LayoutParams bottom(int margin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.bottomMargin = dp(margin);
        return params;
    }

    private GradientDrawable background(int fill, int stroke, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(fill);
        drawable.setCornerRadius(dp(radius));
        drawable.setStroke(dp(1), stroke);
        return drawable;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
